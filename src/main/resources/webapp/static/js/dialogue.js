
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
                    prompt("发送成功","#507a49", "#cfdcc3", "#e2efda")
                    dialogBox.value = '';
                    time()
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
        prompt("内容不能为空","#a94442", "#ebccd1", "#f2dede")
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
function dialogueList() {
    const talksPush = document.querySelector('.talksPush');
    const sendId = talksPush.getAttribute('value');
    const sessionId = document.querySelector('.sessionId');
    const receiveId = sessionId.getAttribute('value');
    const session = document.querySelector('.sessionUser');
    const sessionValue = session.getAttribute('value');
    const more = document.querySelector('.more');
    let pageNumber = 2;

    more.onclick = function () {
        $.ajax({
            type: "GET",
            url: 'http://localhost:8080/message/selectPrivateMessageThree',
            data: {
                sendId: sendId,
                pageNumber: pageNumber
            },
            success: function (data) {
                const messageArr = data.list;
                console.log(messageArr)
                for (let i = 0; i < messageArr.length; i++) {
                    let str = '';
                    if (messageArr[i].sendId == sessionValue) {
                        str += `<div class="myTalks aTalks" id="dia">
                                    <div class="mytalksPart talksPart">
                                        <div class="talkLeft">
                                            <div class="TalksText">${messageArr[i].context}</div>
                                            <div class="TalksTime">${messageArr[i].time}</div>
                                        </div>
                                        <div class="talkRight">
                                            <button class="delete" value="${messageArr[i].id}">删除</button>
                                        </div>
                                    </div>
                                    <div class="myAvatar">
                                        <img src="${messageArr[i].sendVatar}" alt="">
                                    </div>
                                </div>`;
                    } else {
                        str += `<div class="hisTalks aTalks" id="dia">
                                    <div class="hisAvatar">
                                        <img src="${messageArr[i].sendVatar}" alt="">
                                    </div>
                                    <div class="histalksPart talksPart">
                                        <div class="talkLeft">
                                            <div class="TalksText">${messageArr[i].context}</div>
                                            <div class="TalksTime">${messageArr[i].time}</div>
                                        </div>
                                        <div class="talkRight" >
                                            <button class="replay">回复</button>
                                            <button class="delete" value="${messageArr[i].id}">删除</button>
                                        </div>
                                    </div>
                                </div>`;
                    }
                    $('.dialogueBox').append(str);
                }
                pageNumber++;
                if (data.hasNextPage) {
                    // 如果值为true，保持more盒子里的文字不变
                } else {
                    // 如果值为false，替换more盒子里的文字为"没有更多消息了"
                    document.querySelector('.more').innerText = '没有更多消息了';
                    document.querySelector('.packUp').innerText = '收起';
                    // 添加点击事件
                    document.querySelector('.packUp').addEventListener('click', () => {
                        window.location.reload()
                        document.querySelector('.more').innerText = '查看更多消息';
                        document.querySelector('.packUp').innerText = '';
                    });
                }

                deleteOne()
            },
            error: function () {

            }
        });
    }
}

dialogueList();

//删除某一条私信
function deleteOne(){
    const deleteBttn=document.getElementsByClassName('delete')
    for(let i=0;i<deleteBttn.length;i++){
        deleteBttn[i].onclick = function (){
            confirm("确定删除吗?").then(() => {
                const messageId=deleteBttn[i].value
                console.log(messageId)
                $.ajax({
                    type:"POST",
                    url:'http://localhost:8080/message/deletePrivateMessageOne',
                    data:{
                        messageId:messageId
                    },
                    success:function (){
                        prompt("删除完成","#a94442", "#ebccd1", "#f2dede")
                        time()
                    },
                    error:function(){

                    }
                })
            })
                .catch(function () {})

        }
    }
}deleteOne()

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
function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
