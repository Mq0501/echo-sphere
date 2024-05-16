// 查看弹窗显示逻辑
function clickModal() {
    const lookButtons = document.getElementsByClassName('look');
    const modals = document.getElementsByClassName('modal');
    const spanClose = document.querySelectorAll('.close');

    for (let i = 0; i < lookButtons.length; i++) {
        lookButtons[i].onclick = function () {
            modals[i].style.display = 'block';
        };

        spanClose[i].addEventListener('click', function() {
            modals[i].style.display = 'none';

        });

        window.addEventListener('click', function(event) {
            if (event.target == modals[i]) {
                modals[i].style.display = 'none';

            }
        });
    }
}clickModal()
//处理弹窗
function clickHandle(){
    const handleButtons = document.getElementsByClassName('handOut');
    const modal = document.getElementsByClassName('modalBox');
    const toReport=document.getElementsByClassName("toReport")
    const toReported=document.getElementsByClassName('toReported')
    const spanClose = document.querySelectorAll('.closeHandle');
    for (let i = 0; i < handleButtons.length; i++){
        handleButtons[i].onclick = function () {
            modal[i].style.display = 'block';

        };

        spanClose[i].addEventListener('click', function() {
            modal[i].style.display = 'none';
            toReport[i].style.display='block'
            toReported[i].style.display='block'
        });

        window.addEventListener('click', function(event) {
            if (event.target == modal[i]) {
                modal[i].style.display = 'none';
                toReport[i].style.display='block'
                toReported[i].style.display='block'
            }
        });
    }
}clickHandle()

function backResult(){
    const backLetter = document.getElementById('back');
    const feedBackLetter = document.getElementById('feedBack');
    const backBtns=document.getElementsByClassName('backBtn')
    const feedbackBtns=document.getElementsByClassName('feedbackBtn')
    for(let i=0;i<backBtns.length;i++){
        backBtns[i].onclick = function (){
            const reportId=backBtns[i].getAttribute('value');
            const backLetterValue=backLetter.value
            // 进行标签过滤
            const content = backLetterValue.replace(/<[^>]*>?/gm, '');
            if(!checkEmpty(content)){
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/sendPersonMessage`,
                    data:{
                        content:content,
                        receiveId:reportId
                    },
                    success:function(){
                        prompt("反馈成功","#507a49", "#cfdcc3", "#e2efda")

                    },
                    error:function(){
                        prompt("反馈失败","#a94442", "#ebccd1", "#f2dede")
                    }
                })
            }

        }
    }
    for(let i=0;i<feedbackBtns.length;i++){
        feedbackBtns[i].onclick = function (){
            const reportedId=feedbackBtns[i].getAttribute('value');
            const feedBackLetterValue=feedBackLetter.value
            // 进行标签过滤
            const content = feedBackLetterValue.replace(/<[^>]*>?/gm, '');
           if(!checkEmpty(content)){
               $.ajax({
                   type:"POST",
                   url:`http://localhost:8080/message/sendPersonMessage`,
                   data:{
                       content:content,
                       receiveId:reportedId
                   },
                   success:function(){
                       prompt("反馈成功","#507a49", "#cfdcc3", "#e2efda")
                   },
                   error:function(){
                       prompt("反馈失败","#a94442", "#ebccd1", "#f2dede")
                   }
               })
            }

        }
    }


}backResult()

//拒收举报处理
function rejectReport() {
    const rejectBtns = document.getElementsByClassName("reject");
    const fourmIds=document.getElementsByClassName('.forumId')
    const sendIds=document.getElementsByClassName('.sendId')
    for(let i=0;i<rejectBtns.length;i++){
        rejectBtns[i].onclick = function() {
            confirm("确定拒收这条举报吗？").then(() => {
                const messageId=rejectBtns[i].value;
                const pageNumber = document.querySelector('input[name="pageNumber"]').value;
                $.ajax({
                    type:"POST",
                    url: `http://localhost:8080/forumManager/refuseReportMessage`,
                    data: {
                        messageId: messageId,
                        pageNumber: pageNumber
                    },
                    success: function (result) {
                        const listItem = rejectBtns[i].closest("li");
                        listItem.remove();
                        const sendId= sendIds[i].getAttribute('value')
                        const fourmId=fourmIds[i].getAttribute('value')
                        const context="现判定您的举报内容不合理，管理员将不予处理"
                        const isNotice=1
                        $.ajax({
                            type:"POST",
                            url:`http://localhost:8080/message/sendPersonMessage`,
                            data:{
                                content:context,
                                receiveId:sendId,
                                isNotice:isNotice,
                                fotumId:fourmId
                            },
                            success:function(){
                                console.log(121)
                            },
                            error:function(){
                                console.log(122)
                            }
                        })
                        prompt("拒收完成","#a94442", "#ebccd1", "#f2dede")
                        time()
                    },
                    error: function (error) {

                    }
                })
            })
                .catch(function () {})

        }
    }
}
rejectReport();
//取消反馈
function cancleBack(){
    const backCancle=document.getElementsByClassName(" backCancle")
    const feedbackCancle=document.getElementsByClassName(" feedbackCancle")
    const toReport=document.getElementsByClassName("toReport")
    const toReported=document.getElementsByClassName('toReported')
    for(let i=0;i<backCancle.length;i++){
        backCancle[i].onclick = function(){
            toReport[i].style.display='none'
        }
    }
    for(let i=0;i<feedbackCancle.length;i++){
        feedbackCancle[i].onclick = function(){
            toReported[i].style.display='none'
        }
    }

}cancleBack()

function checkEmpty(text) {
    if (!text.trim()) {
        // 如果文本为空，弹出提示框并返回true
        prompt("内容不能为空","#a94442", "#ebccd1", "#f2dede")
        return true;
    }
    return false;
}

//处理完成
function handleEnd(){
    const end = document.getElementsByClassName("end");
    for(let i=0;i<end.length;i++){
        end[i].onclick = function() {
            const messageId=end[i].value;
            const pageNumber = document.querySelector('input[name="pageNumber"]').value;
            $.ajax({
                type:"POST",
                url: `http://localhost:8080/forumManager/refuseReportMessage`,
                data: {
                    messageId: messageId,
                    pageNumber: pageNumber
                },
                success: function (result) {
                    const listItem = end[i].closest("li");
                    listItem.remove();
                    prompt("处理完成","#507a49", "#cfdcc3", "#e2efda")
                    time()
                },
                error: function (error) {
                    prompt("处理失败","#a94442", "#ebccd1", "#f2dede")
                }
            })

        }
    }
}handleEnd()

// 封装函数，实现目标功能
function handleReportMessages() {
    const unhandledReports = document.getElementsByClassName('totalMess')[0].innerText;
    const total = parseInt(unhandledReports);
    console.log(total);

    if (total === 0) {
        const messageBox = document.querySelector('.messageBox');
        messageBox.innerHTML = "暂无未处理举报消息";
        messageBox.style.color = "grey";
        messageBox.style.fontSize = "30px";
        messageBox.style.fontWeight = "bold";
        messageBox.style.textAlign = "center";
        messageBox.style.display = "flex";
        messageBox.style.justifyContent = "center";
        messageBox.style.alignItems = "center"; // 垂直居中
    }
}

// 调用封装的函数
handleReportMessages();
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
