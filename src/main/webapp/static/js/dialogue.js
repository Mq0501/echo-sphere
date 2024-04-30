//渲染用户的所有私信
function allMessage(){
    const talksPush = document.querySelector('.talksPush');
    const sendId=talksPush.getAttribute('value');
    const more=document.querySelector(".more")
    let pageNumber=more.value
    let messageArr=[];
    console.log(sendId)
    $.ajax({
        type:"GET",
        url:'http://localhost:8080/message/selectPrivateMessageTwo',
        data:{
            pageNumber:pageNumber,
            sendId:sendId
        },
        success:function (data){
            pageNumber++;
            console.log(data.list)
        },
        error:function(){

        }
    })
}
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
});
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
                },
                error:function(){

                }
            })
        }


    });

}sendMessage()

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