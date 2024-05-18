// 获取所有类名为con的元素
const contentElements = document.querySelectorAll('.con');

// 定义需要隐藏的类名
const hideClass = 'user_Mess';

// 定义需要检查的关键词
const keywords = ['评论', '点赞', '收藏', '关注'];

// 函数用来检查并隐藏元素
function hideUserMessIfContainsKeyword(contentElements, hideClass, keywords) {
    contentElements.forEach(contentElement => {
        // 检查contentElement文本是否包含关键词
        keywords.forEach(keyword => {
            if (contentElement.textContent.includes(keyword)) {
                // 如果包含关键词，则隐藏user_Mess类名的元素
                const userMessElements = document.querySelectorAll(`.${hideClass}`);
                userMessElements.forEach(userMessElement => {
                    userMessElement.style.display = 'none';
                    const comments_Contents=document.querySelectorAll('.comments_Content')
                    comments_Contents.forEach(comments_Content => {
                    comments_Content.style.display = 'none';
                    });
                });
            }
        });
    });
}

// 调用函数
hideUserMessIfContainsKeyword(contentElements, hideClass, keywords);

function dataConfirm(){
    const box=document.querySelector(".noticeBox")
    const pageQuery=document.querySelector(".more")
    // 检查数据是否为空
    if (box.innerHTML.trim() === '') {
        box.innerHTML = '<span class="Letter" style="display: block; font-size: 30px; color: grey; font-weight: bold; text-align: center;margin-top:50px; margin-bottom: 20px;" >暂时没有通知</span>';
        pageQuery.style.display = 'none';
    }
}dataConfirm()

function hideReportBox() {
    const commentsContents = document.querySelectorAll('.comments_Content');
    const informBoxes = document.querySelectorAll('.inform');
    const userMessBoxes = document.querySelectorAll('.user_Mess');

    for (let i = 0; i < commentsContents.length; i++) {
        if (commentsContents[i].textContent.includes('举报')) {
            informBoxes[i].style.display = 'none';
            userMessBoxes[i].style.display = 'block';
            commentsContents[i].style.display = 'block';
        }
    }
}hideReportBox()
function checkImages() {
    // 选择所有类名为 'ownImg' 的图片元素
    const images = document.querySelectorAll('.ownImg');

    // 遍历所有选中的图片元素
    images.forEach(function(img) {
        // 检查图片的 src 属性是否为空
        if (img.getAttribute('src') === null || img.getAttribute('src') === "") {
            // 移除 th:src 属性（如果存在）
            img.removeAttribute('th:src');
            // 设置默认图片 src
            img.src = '/static/img/letter.png';
        }
    });
}

checkImages();

//删除通知
function deleteNotice(){
    const deleteBtn=document.getElementsByClassName('reply')
    for(let i=0;i<deleteBtn.length;i++){
        deleteBtn[i].onclick = function (){
            confirm("确定删除吗?").then(() => {
                const messageId=deleteBtn[i].getAttribute('value')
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
                        console.log(121)
                    }
                })
                console.log(999)
            })
                .catch(function () {})

        }
    }
}deleteNotice()

//渲染通知内容
function allNotice(){
    const more = document.querySelector('.more');
    const isNotice=1
    let pageNumber=2
    more.onclick = function () {
        $.ajax({
            type: "GET",
            url: 'http://localhost:8080/message/selectPrivateMessageThree',
            data: {
                sendId: isNotice,
                pageNumber: pageNumber
            },
            success: function (data) {
                const messageArr = data.list;
                console.log(messageArr)
                for (let i = 0; i < messageArr.length; i++) {
                    let str = '';
                    if(messageArr[i].forumImg == null){
                        str+=`<div class="noticeNav">
                <p class="date">${messageArr[i].time}</p>
                <div class="oneNotice">
                    <div class="noticeFun">
                        <div class="content">
                        <div class="user_Mess">
                            <img src="${messageArr[i].sendVatar}" alt="评论者头像">
                            <i class="iconfont">&#xe623;</i>
                            <span class="user_name">${messageArr[i].sendNickname}</span>
<!--                            <span class="noticeDetail">帖子</span>-->
                        </div>
                            <div class="inform">
                                <img src="${messageArr[i].receiveVatar}" alt="评论者头像">
                                <span class="name">${messageArr[i].receiveNickname}</span>
                                <span class="con">${messageArr[i].context}</span>
                            </div>
                        <p class="comments_Content">${messageArr[i].context}</p>
                        </div>
                        <div class="own">
                            <a href="/select/getForumById?forumId=${messageArr[i].forumId}"><img src="/static/img/letter.png"  alt="文章照片" class="ownImg"></a>
                            <span class="reply" value="${messageArr[i].id}">删除</span>
                        </div>
                    </div>
                </div>
            </div>`
                    }else{
                        str+=`<div class="noticeNav">
                <p class="date">${messageArr[i].time}</p>
                <div class="oneNotice">
                    <div class="noticeFun">
                        <div class="content">
                        <div class="user_Mess">
                            <img src="${messageArr[i].sendVatar}" alt="评论者头像">
                            <i class="iconfont">&#xe623;</i>
                            <span class="user_name">${messageArr[i].sendNickname}</span>
<!--                            <span class="noticeDetail">帖子</span>-->
                        </div>
                            <div class="inform">
                                <img src="${messageArr[i].receiveVatar}" alt="评论者头像">
                                <span class="name">${messageArr[i].receiveNickname}</span>
                                <span class="con">${messageArr[i].context}</span>
                            </div>
                        <p class="comments_Content">${messageArr[i].context}</p>
                        </div>
                        <div class="own">
                            <a href="/select/getForumById?forumId=${messageArr[i].forumId}"><img src="${messageArr[i].forumImg}"  alt="文章照片" class="ownImg"></a>
                            <span class="reply" value="${messageArr[i].id}">删除</span>
                        </div>
                    </div>
                </div>
            </div>`
                        checkImages();
                        hideReportBox()
                    }

                    $('.noticeBox').append(str);
                }
                pageNumber++;
                hideReportBox()
                // 获取所有类名为con的元素
                const contentElements = document.querySelectorAll('.con');
                // 定义需要隐藏的类名
                const hideClass = 'user_Mess';
                // 定义需要检查的关键词
                const keywords = ['评论', '点赞', '收藏', '关注'];

                hideUserMessIfContainsKeyword(contentElements, hideClass, keywords)
                if (data.hasNextPage) {
                    // 如果值为true，保持more盒子里的文字不变
                    hideReportBox()
                } else {
                    // 如果值为false，替换more盒子里的文字为"没有更多消息了"
                    hideReportBox()
                    document.querySelector('.more').innerText = '没有更多了';
                    document.querySelector('.packUp').innerText = '收起';
                    // 添加点击事件
                    document.querySelector('.packUp').addEventListener('click', () => {
                        window.location.reload()
                        document.querySelector('.more').innerText = '查看更多';
                        document.querySelector('.packUp').innerText = '';
                    });
                }

                deleteNotice()
            },
            error: function () {

            }
        });
    }
}allNotice()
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