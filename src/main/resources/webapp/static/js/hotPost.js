function textNull(){
    function abc(box){
        if(box.innerHTML == ""){
            box.style.display = "none"
        }
    }
    const textTitleBox = document.getElementsByClassName("textTitle")
    const textCenter = document.getElementsByClassName("textCenter")
    for(let i = 0; i < textCenter.length; i++){
        abc(textCenter[i])
        abc(textTitleBox[i])
    }
}

// 帖子功能
function postFun(){
    //关注
    const concern = document.getElementsByClassName("concern")
    let likeBtn = document.getElementsByClassName("likeBtn")
    let likeForumId = document.getElementsByClassName("likeForumId")
    let likeNum = document.getElementsByClassName("likeNum")
    for(let i = 0; i < likeForumId.length; i++){
        let isLike = likeForumId[i].value
        clickLike(likeBtn[i],isLike,likeNum[i])
        // concern[i].onclick = function (){
        //     let followedUserId = concern[i].value
        //     $.ajax({
        //         url: `http://localhost:8080/follow/addFollow`,
        //         type: "GET",
        //         data: {
        //             followedUserId: followedUserId,
        //         },
        //         success: function (result) {
        //             prompt("添加关注成功！！", "#507a49", "#cfdcc3", "#e2efda");
        //
        //         },
        //         error: function (error) {
        //             console.log(error);
        //         },
        //     })
        // }
    }

    //点赞
    function clickLike(btn,isLike,likeNum){
        if(isLike != "" && isLike != "null"){
            btn.style.color = "red"

        }
        function Like(event,likeNum) {
            event.onclick = function (){
                let likes = likeNum.innerHTML
                console.log(likes)
                let forumId =event.value
                if (event.style.color == 'red') {
                    $.ajax({
                        url:"http://localhost:8080/forum/downUserLikeForum",
                        type:"get",
                        data:{
                            id:forumId,
                        },
                        success:function (data){
                            likes--;
                            prompt('已取消点赞',"#507a49", "#cfdcc3", "#e2efda");
                            event.style.color = 'black'
                            likeNum.innerHTML = likes
                        },
                        error:function (data){
                            console.log(data)
                        }
                    })


                } else {
                    $.ajax({
                        url:"http://localhost:8080/forum/addUserLikeForum",
                        type:"get",
                        data:{
                            id:forumId,
                        },
                        success:function (data){
                            likes++;
                            prompt('点赞成功！',"#507a49", "#cfdcc3", "#e2efda");
                            event.style.color = 'red'
                            likeNum.innerHTML = likes
                        },
                        error:function (data){
                            console.log(data)
                        }
                    })

                }
            }
        }
        Like(btn,likeNum)
    }
}
postFun()

// 盒子合理摆放
function fWaterFall(){
    let center = document.getElementsByClassName("center")[0]
    // 获取可视区域的宽
    let clientWidth = document.documentElement.clientWidth
    let allItem = document.getElementsByClassName("itemOut")
    // 一个item的宽
    let itemWidth = allItem[0].offsetWidth
    // 一行的个数
    let num = Math.floor(clientWidth/itemWidth)
    // 设置center的宽
    center.style.width = num * itemWidth + 'px'

    // 承载盒子高度的数组
    let hrr = []

    for(let i = 0; i < allItem.length; i++){
        if(i < num){
            //第一排
            hrr.push(allItem[i].offsetHeight)
        }else{
            //第一排之后
            // 得到高度最小值
            let minHeigth = Math.min(...hrr)
            // 得到最小值的索引
            let index = fInArray(minHeigth,hrr)
            // 设置定位样式
            allItem[i].style.position = 'absolute'
            allItem[i].style.top = minHeigth + 'px'
            allItem[i].style.left = index*itemWidth + 'px'
            // 改变数组最小值
            hrr[index] += allItem[i].offsetHeight
        }
    }
}

// 计算数组最小值的位置
function fInArray(min,hrr){
    for(let i= 0; i < hrr.length; i++){
        if(hrr[i] == min){
            return i;
        }
    }
}

let flag = true

let PageNumber =2;

let isLoading = 0
window.onload = function (){
    fWaterFall()
    // 加载页面
    window.onscroll = function (){
        function load(){
            if(fscrollTop()){
                myAjax = $.ajax({
                    url: `http://localhost:8080/select/selectAllAllowForumsWaterfallLast`,
                    type: "GET",
                    data: {
                        pageNumber: PageNumber,
                    },
                    success: function (date) {
                        let center = document.getElementsByClassName("center")[0]
                        PageNumber++;
                        let postList = [];
                        postList = date.list
                        let textTitle
                        let text
                        for(let i = 0; i < postList.length; i++) {
                            if(postList[i].textTitle == null){
                                textTitle = ""
                            }else{
                                textTitle = postList[i].textTitle
                            }
                            if(postList[i].text == null){
                                text = ""
                            }else{
                                text = postList[i].text
                            }
                            if(postList[i].textVideoPath == null && postList[i].textImgPath == null){
                                center.innerHTML = center.innerHTML + `<div class="itemOut">
                        <div class="item">
                            <div class="itemHead">
                                <a class="userImg" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}"><img src="${postList[i].sendUserVatar}"></a>
                                <a class="userName" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}">${postList[i].userNickname}</a>
                                <a class="concern" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}">查看原文</a>
                            </div>
                            <a class="itemText">
                                <div class="textTitle">${textTitle}</div>
                                <p class="textCenter">${text}</p>
                            </a>
                                <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span class="likeNum">${postList[i].likeCount}</span>人点赞</div>
                                <input class="likeForumId" value="${postList[i].likeForumId}" style="display: none">
                        </div>
                    </div>`
                            }
                            if(postList[i].textVideoPath != null){
                                center.innerHTML = center.innerHTML + `<div class="itemOut">
                    <div class="item">
                        <div class="itemHead">
                            <a class="userImg" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}"><img src="${postList[i].sendUserVatar}"></a>
                             <a class="userName" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}">${postList[i].userNickname}</a>
                                <a class="concern" href="http://localhost:8080/select/getForumById?forumId=${postList[i].id}">查看更多</a>
                       </div>
                       <a class="itemVideo" href="http://localhost:8080/select/getForumById?forumId=${postList[i].id}">
                        <div class="play"><i class="iconfont">&#xe8a3;</i></div>
                        <video id="itemVideo" class="video" src="${postList[i].textVideoPath}">
                             <source type="video/mp4">
                            </video>
                        </a>
                        <a class="itemText">
                            <div class="textTitle">${textTitle}</div>
                            <p class="textCenter">${text}</p>
                           </a>
                        <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span class="likeNum">${postList[i].likeCount}</span>人点赞</div>
                        <input class="likeForumId" value="${postList[i].likeForumId}" style="display: none">
                    </div>
                </div>`
                            }
                            if(postList[i].textImgPath != null){
                                center.innerHTML = center.innerHTML + `<div class="itemOut">
                    <div class="item">
                        <div class="itemHead">
                         <a class="userImg" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}"><img src="${postList[i].sendUserVatar}"></a>
                            <a class="userName" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}">${postList[i].userNickname}</a>
                                <a class="concern" href="http://localhost:8080/select/getForumById?forumId=${postList[i].id}">查看更多</a>
                        </div>
                        <a class="itemImg" href="http://localhost:8080/select/getForumById?forumId=${postList[i].id}">
                            <img src="${postList[i].textImgPath}">
                        </a>
                        <a class="itemText">
                             <div class="textTitle">${textTitle}</div>
                            <p class="textCenter">${text}</p>
                         </a>
                        <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span class="likeNum">${postList[i].likeCount}</span>人点赞</div>
                        <input class="likeForumId" value="${postList[i].likeForumId}" style="display: none">
                         </div>
                            </div>`
                            }
                        }
                        if(postList.length == 0){
                            prompt('暂时没有更多文章了~',"#a94442", "#ebccd1", "#f2dede");
                            isLoading = 1
                        }
                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
                $.when(myAjax).done(function () {
                    //要执行的操作
                    textNull()
                    postFun()
                    flag = true
                    fWaterFall()
                })
            }
        }
        load()
    }
}

// 判断什么时候加载图片
function fscrollTop(){
    let allItem = document.getElementsByClassName("itemOut")
    let lastItem = allItem[allItem.length-1]
    let clientHeight = document.documentElement.clientHeight
    let scrollTop = document.documentElement.scrollTop
    if(lastItem.offsetTop < clientHeight + scrollTop){
        if(flag == true && isLoading == 0){
            flag = false
            return true
        }else{
            return false
        }
    }else{
        return false
    }
}

