//用户私信框的删除事件
function deleteMessage(){
    //获取用户私信框和删除按钮
    const deleteBtn=document.getElementsByClassName("messDelete");
    for(let i=0;i<deleteBtn.length;i++){
        deleteBtn[i].onclick = function(){
            confirm("确定删除吗?").then(() => {
                const sendId = deleteBtn[i].value;
                console.log(sendId)
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/deletePrivateMessage`,
                    data:{
                        sendId:sendId
                    },
                    success:function (){
                        prompt("删除完成","red","red","white")
                        time()
                    },
                    error:function(){

                    }
                })
            })
                .catch(function () {})
        }
    }

}deleteMessage()

//点击查看每个用户发来的私信
function checkMessage(){
    const checkBtn=document.querySelectorAll("total");


}checkMessage()
function dataConfirm(){
    const box=document.querySelector(".box")
    const pageQuery=document.querySelector(".pageQuery")
    // 检查数据是否为空
    if (box.innerHTML.trim() === '') {
        box.innerHTML = '<span class="Letter" style="display: block; font-size: 30px; color: grey; font-weight: bold; text-align: center;">暂时没有私信</span>';
        pageQuery.style.display = 'none';
    }
}dataConfirm()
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
function confirm(part) {
    let pickOut = document.getElementsByClassName("pickOut")[0];
    let pickCen = document.getElementsByClassName("pickCen")[0];
    pickOut.style.display = "flex";
    let pickText = document.getElementsByClassName("pickText")[0];
    pickText.innerHTML = part;
    let timer = setInterval(function () {
        pickCen.style.opacity = "1";
        pickCen.style.top = "50px";
    }, 50)
    let p = new Promise((resolve, reject) => {
        let pickbtn = document.getElementsByClassName("pickbtn");
        pickbtn[0].onclick = function () {
            resolve();
            clearInterval(timer);
            pickCen.style.opacity = "0";
            pickCen.style.top = "0";
            pickOut.style.display = "none";
        };
        pickbtn[1].onclick = function () {
            reject();
            clearInterval(timer);
            pickCen.style.opacity = "0";
            pickCen.style.top = "0";
            pickOut.style.display = "none";
        };
    });
    return p;
}

//新消息显示逻辑
function newMess() {
    const newNum = document.getElementsByClassName('newNum');
    const newMess = document.getElementsByClassName('newMess');
    const newCon= document.getElementsByClassName('newCon');
    for (let i = 0; i < newNum.length; i++) {
        const value = parseInt(newNum[i].getAttribute('value'));
        if (value === 0) {
            newMess[i].style.display = 'none';
            newCon[i].style.display = 'none';
        } else {
            newMess[i].style.display = 'block';
            newCon[i].style.display = 'block';
        }
    }
}newMess()
