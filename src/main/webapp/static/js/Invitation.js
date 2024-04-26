let Unfold = document.querySelector('.Unfold');
let Fewer = document.querySelector('.Fewer')
let InvitationBox = document.querySelector('.InvitationBox')
let MainText = document.querySelector('.MainText')
let WriteText = document.querySelector('.WriteText')
let CollectInvitation = document.querySelector('.CollectInvitation')
let UpvoteInvitation = document.querySelector('.UpvoteInvitation')
let InvitationText = document.querySelector('.InvitationText')
let RemarkBox = document.querySelector('.RemarkBox')
let Remark = document.querySelector('.Remark')
//帖子渲染页面
let pageMassageArr = [];
let dataarr = [];

let LockMore = false;
let PageNumber =2;
let strs = ''
let pagesize;
window.addEventListener('scroll',function (){

    let wScrollY = window.scrollY;//当前滚动条的位置
    let wInnerH = window.innerHeight;//设备窗口的高度
    let bScrollY = document.body.scrollHeight;//滚动条总高度
    if (wScrollY + wInnerH >= bScrollY) {
        $.ajax({
            url: "http://localhost:8080/select/selectAllAllowForumsLast?pageNumber=" + PageNumber,
            type: 'get',
            data: {
            },
            success: function (data) {
                PageNumber++;
                pagesize = data.pages;
                pageNumber=data.pageNumber;
                pageMassageArr = data.list;
                for(let  i = 0; i < data.pageSize;i ++) {

                    strs += ` <div class="InvitationBox" >
        <div class="HeadPortrait" " id="${pageNumber}"></div>
        <div class="InvitationText">
            <div class="SmallTriangle" onclick="Spread()"></div>
            <!-- 正文 -->
            <div class="MainText" >
                <!-- 用户名字 -->
                <div class="UserName" >${pageMassageArr[i].kindOfForumText}</div>
                <!-- 正文 -->
                <div class="WriteText">
                    <div class="Textpicture">${pageMassageArr[i].textTitle}</div>
                    
                    <div class="Article">${pageMassageArr[i].text}</div>
                </div>
                <!-- 展开 -->
                <div class="Unfold" onclick="Spread(this)">
                    <div class="UnfoldText">展开</div>
                    <div id="UnfoldIconfont" class="iconfont">&#xe8db;</div>
                </div>
                <!-- 收起 -->
                <div class="Fewer none" onclick="PutAway(this)">
                    <div class="FewerText">收起</div>
                    <div id="FewerIconfont" class="iconfont">&#xe8db;</div>
                </div>
                <!-- 标签,评论.... -->
                <div class="InvitationFunctionBox">
                    <div class="InvitationLable">
                        <div id="LableIconfont" class="iconfont">&#xeb47;</div>
                        <div class="LableText">${pageMassageArr[i].textTitle}</div>
                    </div>
                    <div class="Function">
                        <div class="ReportInvitation">举报</div>
                        <div class="RemarkInvitation" onclick="OpenRemark(this)">评论</div>
                        <div class="CheckInvitation">查看全文</div>
                        <div class="CollectInvitation iconfont" onclick="Hoarding(this)">&#xe644;</div>
                        <div class="RewardInvitation">打赏</div>
                        <div id="UpvoteInvitation" class="iconfont" onclick="Like(this)">&#xec7f;</div>
                    </div>
                </div>
                <!-- 评论页 -->
            </div>
            <div class="RemarkBox none">
                <!-- <table></table> -->
                <!-- 我发布评论 -->
                <div class="Remark" >
                    <div class="EnterCommentsBox">
                        <input type="text" placeholder="请输入评论" class="inputRemark">
                        <button class="PostComments" onclick="PostUp(this)" id="${pageMassageArr.id}">发布</button>
                    </div>
                    <!-- 别人的评论 -->
                    <!-- 第一条 -->
                    <div class="OtherBig">
                    
                    </div>
                <!-- 查看更多 -->
                    <div class="CheckMore" onclick="MoreRemark(this)">查看更多&nbsp;&nbsp;
                        <div class="iconfont checkmore">&#xe65a;</div>
                    </div>
                    <!-- 收起 -->
                    <div class="RemarkPack" onclick="Retract(this)">
                        <div class="Pack">收起</div>
                        <div class="iconfont pack">&#xe8db;</div>
                    </div>
                </div>
            </div>
        </div>
    </div>`

                }
                $('.BigInvitationBox').append(strs)

            },
            error: function (data) {
                console.log(data)
            }
        })
    }
})


//帖子展开按钮
function Spread(event) {
    if( event. previousElementSibling.firstChild.nextElementSibling.id==2){
        event. previousElementSibling.firstChild.nextElementSibling.style.height='600px'
        event. previousElementSibling.firstChild.nextElementSibling.style.width='100%'
    }

    event.parentNode.parentNode.parentNode.style.height = "auto";//+500
    event.parentNode.parentNode.style.height = 'auto'
    event.parentNode.style.height = "auto";//+500
    event. previousElementSibling .style.height = 'auto'//+480
    event.classList.add('none');
    event.nextElementSibling.classList.remove('none');
}
//帖子收起按钮
function PutAway(event) {
    if( event. previousElementSibling.previousElementSibling.firstChild.nextElementSibling.id==2){
        event. previousElementSibling.previousElementSibling.firstChild.nextElementSibling.style.height='250px'
        event.previousElementSibling. previousElementSibling.firstChild.nextElementSibling.style.width='200px'
    }


    event.parentNode.parentNode.parentNode.style.height = "500px";
    event.parentNode.parentNode.style.height = '500px'
    event.parentNode.style.height= "450px";
    event. previousElementSibling.previousElementSibling .style.height = '360px'//+480
    event.classList.add('none');
    event.previousElementSibling.classList.remove('none');
}
//收藏
function Hoarding(event) {
    if (event.style.color == 'yellow') {
        event.style.color = 'black'
    } else {
        event.style.color = 'yellow'
    }
}
//点赞
function Like(event) {
    if (event.style.color == 'red') {
        event.style.color = 'black'
    } else {
        event.style.color = 'red'
    }
}
//打开评论页
function OpenRemark(event) {
    if( event.parentNode.parentNode.parentNode.nextElementSibling.style.height == 0 || event.parentNode.parentNode.parentNode.nextElementSibling.style.height == "0px"){
        setTimeout(function(){
            event.parentNode.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight +60+'px';//+500
            event.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight + 60+'px'

        },50)

        event.parentNode.parentNode.parentNode.nextElementSibling.classList.remove('none');
        event.parentNode.parentNode.parentNode.nextElementSibling.classList.add('block');
        setTimeout(function () {
            event.parentNode.parentNode.parentNode.nextElementSibling.style.height = '600px'
        }, 100)
        setTimeout(function () {
            event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.style.opacity = '1'
        }, 110)


    }else{

    }


}
// 渲染评论页函数
let Remarksize =10 ;
let RemarkStr;
function RemarkPage(event){
    let commentId=document.querySelector('.PostComments').id
    let pageNumber = document.querySelector('.HeadPortrait').id


    $.ajax({
        url:"http://localhost:8000/message/selectCommentMessage",
        type:'post',
        data:{
            commentCount:Remarksize,
            commentId:commentId,
            pageNumber:pageNumber,
        },
    success:function (data){
        RemarkStr += `<div class="OtherRemarkBox">
                            <div class="flexbox">
                                <div class="OtherHeader" ></div>&nbsp;&nbsp;&nbsp;
                                <div class="OtherName"></div>&nbsp;&nbsp;&nbsp;
                                <div class="OtherRemark"></div>

                            </div>

                            <div class="Reply">回复</div>
                        </div>`

    },
    error:function (data){
        console.log(data)

    }
    })

}



//关闭评论页
function Retract(event){
    console.log(event.parentNode.parentNode);
    event.parentNode.parentNode.parentNode.parentNode.style.height = event.parentNode.parentNode.parentNode.parentNode.clientHeight-event.parentNode.parentNode.clientHeight+'px'
    event.parentNode.parentNode.parentNode.style.height = event.parentNode.parentNode.parentNode.clientHeight-event.parentNode.parentNode.clientHeight+'px'
    event.parentNode.parentNode.classList.add('none');
    event.parentNode.parentNode.classList.remove('block');
    setTimeout(function () {
        event.parentNode.parentNode.style.height = 0
    }, 110)
    setTimeout(function () {
        event.parentNode.style.opacity = '0'
    }, 100)

}
//查看更多评论
function MoreRemark(event) {
    event.parentNode.parentNode.parentNode.parentNode.style.height = event.parentNode.parentNode.parentNode.parentNode.clientHeight+200+'px'
    let NewBoxHeight = event.parentNode.parentNode.clientHeight;
    let NewRemarkHeight = event.parentNode.clientHeight;
    event.parentNode.parentNode.style.height = NewBoxHeight + 200 + 'px'
    event.parentNode.style.height = NewRemarkHeight + 200+ 'px'
    event.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.clientHeight+200+'px'
    let a =`<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>&nbsp;&nbsp;&nbsp;
    <div class="OtherName">我是崔凡桂的小迷妹</div>&nbsp;&nbsp;&nbsp;
    <div class="OtherRemark">啊啊啊啊，好帅！！！！！</div>
</div>
<div class="Reply">回复</div>
</div>
<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>
    <div class="OtherName">我是崔凡桂的小迷妹</div>
    <div class="OtherRemark">啊啊啊啊，好帅！！！！！</div>

</div>

<div class="Reply">回复</div>
</div>
<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>
    <div class="OtherName">我是崔凡桂的小迷妹</div>
    <div class="OtherRemark">啊啊啊啊，好帅！！！！！</div>

</div>

<div class="Reply">回复</div>
</div>
<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>
    <div class="OtherName">我是崔凡桂的小迷妹</div>
    <div class="OtherRemark">啊啊啊啊，好帅！！！！！</div>

</div>

<div class="Reply">回复</div>
</div>

<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>
    <div class="OtherName">我是崔凡桂的小迷妹</div>
    <div class="OtherRemark">啊啊啊啊，好帅！！！！！</div>

</div>

<div class="Reply">回复</div>
</div>`
    let OtherBig = event.previousElementSibling;
    $(OtherBig).append(a);

}


//发布评论
function PostUp(event){
    let CommentsValue = event.previousElementSibling.value
    let receiveld= event.id
    $.ajax({
        url:"http://localhost:8080/message/sendCommentMessage",
        type:'post',
        data:{
            content:CommentsValue,
            receiveld:receiveld,
        },
        success:function (data){
            let Remarkstrs = `<div class="OtherRemarkBox">
<div class="flexbox">
    <div class="OtherHeader"></div>
    <div class="OtherName"></div>
    <div class="OtherRemark"></div>

</div>

<div class="Reply">回复</div>
</div>`

        },
        error:function (){

        }


    })

}