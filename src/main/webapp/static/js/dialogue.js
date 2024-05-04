

//给其他人发私信
function sendMessage(){
    const dialogBox = document.getElementById('dialogBox');
    const talksPush = document.querySelector('.talksPush');

    talksPush.addEventListener('click', function(e) {
        e.preventDefault();
        const inputValue = dialogBox.value;

        // 进行标签过滤
        const content = inputValue.replace(/<[^>]*>?/gm, '');

        // 获取按钮的value值
        const receiveId = talksPush.getAttribute('value');
        if(!checkEmpty(content)){
            $.ajax({
                type:"POST",
                url:`http://localhost:8080/message/sendPersonMessage`,
                data:{
                    content:content,
                    receiveId:receiveId
                },
                success:function(){
                    prompt("发送成功","#07cd66","#07cd66","white")
                    dialogBox.value = '';
                },
                error:function(){

                }
            })
        }


    });

}sendMessage()

document.addEventListener('DOMContentLoaded', function() {
    const dialogBox = document.getElementById('dialogBox');
    const limitElement = document.querySelector('.limit');
    dialogBox.addEventListener('input', function() {
        const maxLength = 200;
        const currentLength = dialogBox.value.length;
        let remaining = maxLength - currentLength;
        if (remaining < 0) {
            remaining = 0;
            dialogBox.value = dialogBox.value.slice(0, maxLength);
        }
        limitElement.textContent = "你还可以输入" + remaining + "字";
    });

    const talksPush = document.querySelector('.talksPush');
    talksPush.addEventListener('click', function() {
        dialogBox.value = ''; // 清空文本框内容
        let remaining = maxLength; // 重置剩余字数为最大长度
        limitElement.textContent = "你还可以输入" + remaining + "字";
    });
});
function checkEmpty(text) {
    if (!text.trim()) {
        // 如果文本为空，弹出提示框并返回true
        prompt("内容不能为空","red","red","white")
        return true;
    }
    return false;
}
function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
function prompt(part, color, borColor, bacColor) {
    let waring = document.getElementsByClassName("waring")[0];
    let alert = document.getElementsByClassName("alert")[0];
    waring.style.display='block';
    let timer;
    let time = 50;
    timer = setInterval(function () {
        time--;
        let waring = document.getElementsByClassName("waring")[0];
        let alert = document.getElementsByClassName("alert")[0];
        alert.innerHTML = part;
        alert.style.color = color;
        alert.style.borderColor = borColor;
        alert.style.backgroundColor = bacColor;
        waring.style.opacity = "1";
        waring.style.top = "5%";
        if (time == 0) {
            clearInterval(timer);
            waring.style.opacity = "0";
            waring.style.top = "0";
        }
    }, 20)
}

//渲染与用户对话内容
function dialogueList(){
    let pageSize;
    let messageArr=[]
    //获取登录用户和对话用户的id
    //对话用户id
    const talksPush = document.querySelector('.talksPush');
    const sendId = talksPush.getAttribute('value');
    //登录用户id
    const sessionId=document.querySelector('.sessionId')
    const reveiveId=sessionId.getAttribute('value')
    $.ajax({
        type: "GET",
        url: 'http://localhost:8080/message/selectPrivateMessageTwo',
        data:{
            sendId:sendId
        },
        success:function(data){
            pageSize=data.list.total

        },
        error:function(){

        }
    })
}//dialogueList()