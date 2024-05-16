//
function postFun(){
    //关注
    const concern = document.getElementsByClassName("concern")
    const likeBtn = document.getElementsByClassName("likeBtn")
    const likeForumId = document.getElementsByClassName("likeForumId")
    for(let i = 0; i < concern.length; i++){
        concern[i].onclick = function (){
            let followedUserId = concern[i].value
            $.ajax({
                url: `http://localhost:8080/follow/addFollow`,
                type: "GET",
                data: {
                    followedUserId: followedUserId,
                },
                success: function (result) {
                    prompt("添加关注成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    time()
                },
                error: function (error) {
                    console.log(error);
                },
            })
        }
        clickLike(likeBtn[i],likeForumId[i])
    }

    //点赞
    function clickLike(btn,likeId){
        if(likeId.value != null){
            btn.style.color = "red"
        }
        function Like(event) {
            event.onclick = function (){
                let forumId =event.value
                if (event.style.color == 'red') {
                    $.ajax({
                        url:"http://localhost:8080/forum/downUserLikeForum",
                        type:"get",
                        data:{
                            id:forumId,
                        },
                        success:function (data){
                            prompt('取消点赞成功',"#507a49", "#cfdcc3", "#e2efda");
                            event.style.color = 'black'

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
                            prompt('点赞成功！',"#507a49", "#cfdcc3", "#e2efda");
                            event.style.color = 'red'

                        },
                        error:function (data){
                            console.log(data)
                        }
                    })

                }
            }
        }
        Like(btn)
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

window.onscroll = function (){
    fWaterFall()
}

// 加载页面
let PageNumber =2;
window.onscroll = function (){
    function load(){
        if(fscrollTop()){
            $.ajax({
                url: `http://localhost:8080/select/selectAllAllowForumsWaterfallLast`,
                type: "GET",
                data: {
                    pageNumber: PageNumber,
                },
                success: function (date) {
                    const center = document.getElementsByClassName("center")[0]
                    PageNumber++;
                    let postList = [];
                    postList = date
                    console.log(postList)
                    for(let i = 0; i < postList.length; i++) {
                        if(postList[i].textVideoPath == null && postList[i].textImgPath == null){
                            center.innerHTML = center.innerHTML + `<div class="itemOut">
            <div class="item">
                <div class="itemHead">
                    <a class="userImg" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}"><img src="${postList[i].sendUserVatar}"></a>
                    <a class="userName" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}">${postList[i].userNickname}</a>
                    <button class="concern" value="${postList[i].userId}">关注</button>
                </div>
                <a class="itemText" href="@{http://localhost:8080/select/getForumById?forumId=${postList[i].id}}">
                    <div class="textTitle">${postList[i].textTitle}</div>
                    <p class="textCenter">${postList[i].text}</p>
                </a>
                <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span>${postList[i].likeCount}</span>人点赞</div>
            </div>
        </div>`
                        }
                        if(postList[i].textVideoPath != null){
                            center.innerHTML = center.innerHTML + `<div class="itemOut">
            <div class="item">
                <div class="itemHead">
                    <a class="userImg" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}"><img src="${postList[i].sendUserVatar}"></a>
                    <a class="userName" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}">${postList[i].userNickname}</a>
                    <button class="concern" value="${postList[i].userId}">关注</button>
                </div>
                <a class="itemVideo" href="@{http://localhost:8080/select/getForumById?forumId=${postList[i].id}}">
                    <div class="play"><i class="iconfont">&#xe8a3;</i></div>
                    <video id="itemVideo" class="video" src="${postList[i].textVideoPath}">
                        <source type="video/mp4">
                    </video>
                </a>
                <a class="itemText" href="@{http://localhost:8080/select/getForumById?forumId=${postList[i].id}}">
                    <div class="textTitle">${postList[i].textTitle}</div>
                    <p class="textCenter">${postList[i].text}</p>
                </a>
                <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span>${postList[i].likeCount}</span>人点赞</div>
            </div>
        </div>`
                        }
                        if(postList[i].textImgPath != null){
                            center.innerHTML = center.innerHTML + `<div class="itemOut">
            <div class="item">
                <div class="itemHead">
                    <a class="userImg" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}"><img src="${postList[i].sendUserVatar}"></a>
                    <a class="userName" href="@{http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${postList[i].userId}}">${postList[i].userNickname}</a>
                    <button class="concern" value="${postList[i].userId}">关注</button>
                </div>
                <a class="itemImg" href="@{http://localhost:8080/select/getForumById?forumId=${postList[i].id}}">
                    <img src="${postList[i].textImgPath}">
                </a>
                <a class="itemText" href="@{http://localhost:8080/select/getForumById?forumId=${postList[i].id}}">
                    <div class="textTitle">${postList[i].textTitle}</div>
                    <p class="textCenter">${postList[i].text}</p>
                </a>
                <div class="like"><button class="likeBtn" value="${postList[i].id}"><i class="iconfont">&#xec7f;</i></button><span>${postList[i].likeCount}</span>人点赞</div>
            </div>
        </div>`
                        }
                    }
                },
                error: function (error) {
                    console.log(error);
                },
            })

        }
        fWaterFall()
        postFun()
    }
    load()
}

// 判断什么时候加载图片
function fscrollTop(){
    let allItem = document.getElementsByClassName("itemOut")
    let lastItem = allItem[allItem.length-1]
    let clientHeight = document.documentElement.clientHeight
    let scrollTop = document.documentElement.scrollTop
    if(lastItem.offsetTop < (clientHeight + scrollTop)){
        // 执行加载
        return true
    }else{
        return false
    }
}

