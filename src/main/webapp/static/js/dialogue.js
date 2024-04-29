//渲染用户的所有私信
// function allMessage(){
//
// }
document.addEventListener('DOMContentLoaded', function() {
    const dialogBox = document.getElementById('dialogBox');
    const limitElement = document.querySelector('.limit');

    dialogBox.addEventListener('input', function() {
        const maxLength = 200;
        const currentLength = dialogBox.value.length;
        const remaining = maxLength - currentLength;
        limitElement.textContent = "你还可以输入"+remaining+"字";


        // 当剩余字数为0时，禁止输入，但允许删除已有文字
        if (remaining < 0) {
            dialogBox.value = dialogBox.value.slice(0, maxLength);
        }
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
        console.log(content)
        console.log(receiveId)
        $.ajax({
            type:"POST",
            url:`http://localhost:8080/message/sendPersonMessage`,
            data:{
                content:content,
                receiveId:receiveId
            },
            success:function(){
                console.log(111)
            },
            error:function(){

            }
        })
    });

}sendMessage()