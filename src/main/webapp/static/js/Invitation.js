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
            url: "http://localhost:8080/select/selectAllAllowForumsLast?pageNumber="+ PageNumber,
            type: 'get',
            data: {

            },
            success: function (data) {

                PageNumber++;
                pagesize = data.pages;
                pageMassageArr = data.list;
                for(var  i = 0; i < pageMassageArr.length;i ++) {
                    let Article;
                    let Textpicture;
                    let conent;
                    let collect;
                    let like;
                    let kind;
                    //判断是否有标题内容
                    if(pageMassageArr[i].textTitle){
                        if(!pageMassageArr[i].textImgPath && !pageMassageArr[i].textVideoPath){
                            Textpicture = `<div class="Textpicturechange">${pageMassageArr[i].textTitle}</div>`
                        }else{
                            Textpicture = `<div class="Textpicture">${pageMassageArr[i].textTitle}</div>`
                        }

                    }else{
                        Textpicture=''
                    }
                    //判断是否有文章内容
                    if(pageMassageArr[i].text){
                        Article = `<div class="Article">${pageMassageArr[i].text}</div>`
                    }else{
                        Article=''
                    }
                    //判断有没有视频与图片传过来
                    if(pageMassageArr[i].textImgPath && pageMassageArr[i].textVideoPath ){
                        conent=` <div class="InvitationPicture" align="center">
                        <video class="Invitationsmall" src=" ${pageMassageArr[i].textVideoPath}" id="2" controls></video>
                    </div>
                   <div class="InvitationPicture" align="center">
                       <img  class="Invitationsmall"  src="${pageMassageArr[i].textImgPath}" id="3">
                   </div>`


                    }else if(pageMassageArr[i].textImgPath && !pageMassageArr[i].textVideoPath){
                        conent=` <div class="InvitationPicture" align="center">
                       <img  class="Invitationsmall" src="${pageMassageArr[i].textImgPath}" id="3">
                   </div>`


                    }else if(!pageMassageArr[i].textImgPath && pageMassageArr[i].textVideoPath){
                        conent=`<div class="InvitationPicture" align="center">
                        <video class="Invitationsmall" src=" ${pageMassageArr[i].textVideoPath}" id="2" controls></video>
                    </div>`
                    }else if(!pageMassageArr[i].textImgPath && !pageMassageArr[i].textVideoPath){
                        conent=``

                    }

                    //判断用户是否点赞或收藏
                    if(pageMassageArr[i].collectionForum != null){
                        collect=`<div class="CollectInvitationYellow" onClick="Hoarding(this)" >&#xe644;</div>`

                    }else{
                        collect=`<div class="CollectInvitation" onClick="Hoarding(this)" >&#xe644;</div>`

                    }
                    if(pageMassageArr[i].likeForumId != null){

                        like=`    <div class="UpvoteInvitationRed" onClick="Like(this)">&#xec7f;</div>`


                    }else{
                        like=`    <div class="UpvoteInvitation" onClick="Like(this)">&#xec7f;</div>`

                    }
                    //判断是否有标签内容
                    if(pageMassageArr[i].kindOfForumText){
                        kind=`<div class="LableText" >${pageMassageArr[i].kindOfForumText}</div>`
                    }else{
                        kind=``
                    }
                    strs += ` <div class="InvitationBox" >
        <form class="UserCenter" action="/personalCenter/getSpecialUserMessage" enctype="multipart/form-data" method="GET" onsubmit = "return true">
            <img class="HeadPortrait" " id='${pageMassageArr[i].id}' src="${pageMassageArr[i].sendUserVatar}">
            <input type="text" class="id" value="${pageMassageArr[i].userId}" name="userId" style="display: none">
            <input type="submit" class="putId" style="display: none">
        </form>
            <div class="InvitationText" id='${pageMassageArr[i].userId}'>
            <div class="SmallTriangle" ></div>
            <!-- 正文 -->
            <div class="MainText" id='${pageMassageArr[i].id}'>
                <!-- 用户名字 -->
                <div class="UserName" >${pageMassageArr[i].userNickname}</div>
                <!-- 正文 -->
                <div class="WriteText">
                   ${conent}
                    ${Textpicture}
                    ${Article}
                </div>
                <!-- 展开 -->
                <div class="Unfold" onclick="Spread(this)">
                    <div class="UnfoldText">展开</div>
                    <div class="UnfoldIconfont iconfont">&#xe8db;</div>
                </div>
                <!-- 收起 -->
                <div class="Fewer none" onclick="PutAway(this)">
                    <div class="FewerText">收起</div>
                    <div class="FewerIconfont iconfont">&#xe8db;</div>
                </div>
                <!-- 标签,评论.... -->
                <div class="InvitationFunctionBox">
                    <div class="InvitationLable">
                        <div id="LableIconfont" class="iconfont">&#xeb47;</div>
                        ${kind}
                        
                    </div>
                    <div class="Function">
                        <div class="ReportInvitation"  onclick="openReport(this)" >举报</div>
                        <div class="RemarkInvitation" onclick="OpenRemark(this)">评论</div>
                        <div class="CheckInvitation">查看全文</div>
                      <div class="collectionBox">
                               ${collect}
                            
                          <div class="Count">(<div >${pageMassageArr[i].collectionCount}</div>)</div>
                        </div>
                        <div class="RewardInvitation">打赏</div>
                       <div class="likeBox">
                               ${like}
                       
                       
                         <div class="Count">(<div >${pageMassageArr[i].likeCount}</div>)</div>
                        </div>
                    </div>
                </div>
                <!-- 评论页 -->
            </div>
            <div class="RemarkBox none">
                
                <!-- 我发布评论 -->
                <div class="Remark" >
                    <div class="EnterCommentsBox">
                        <input type="text" placeholder="请输入评论" class="inputRemark" id="${data.pageNum}">
                        <button class="PostComments" onclick="PostUp(this)" id="${pageMassageArr[i].id}">发布</button>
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
                strs='';
                personalCenter()
            },
            error: function (data) {
                console.log(data)
            }
        })
    }
})


//帖子展开按钮

function Spread(event) {
    //调整盒子高度为内容撑开
    let InvitationText = event.closest('.InvitationText')
    let InvitationBox = event.closest('.InvitationBox')
    InvitationText.classList.add('height')
    InvitationBox.classList.add('height')
    event.closest('.MainText').classList.add('height')
    event. previousElementSibling .classList.add('height')
    //展开隐藏
    event.classList.add('none');
    event.nextElementSibling.classList.remove('none');

}
//帖子收起按钮
function PutAway(event) {
    let InvitationText = event.closest('.InvitationText')
    let InvitationBox = event.closest('.InvitationBox')
    InvitationText.classList.remove('height')
    InvitationBox.classList.remove('height')
    event.closest('.MainText').classList.remove('height')
    event. previousElementSibling .previousElementSibling.classList.remove('height')
    //展开隐藏
    event.classList.add('none');
    event.previousElementSibling.classList.remove('none');

}
//收藏
function Hoarding(event) {
    let forumId =event.closest('.MainText').id
    let collectCount = event.nextElementSibling.firstElementChild.innerHTML
    let count = collectCount
    console.log(event)
    if (event.className == 'CollectInvitationYellow') {
        $.ajax({
            url:"http://localhost:8080/collection/deleteCollectionForumSite",
            type:"post",
            data:{
                id:forumId,
            },
            success:function (data){

                count--;
                if(count < 0){
                    count =0;
                }
                event.nextElementSibling.firstElementChild.innerHTML=count;
                prompt('取消收藏成功',"#507a49", "#cfdcc3", "#e2efda");
                event.className='CollectInvitation'


            },
            error:function (data){
                console.log(data)
            }
        })

    } else {
        $.ajax({
            url:"http://localhost:8080/collection/addCollectionForumSite",
            type:"get",
            data:{
                forumId:forumId,
            },
            success:function (data){
                const context="收藏了您的帖子"
                const isNotice=1
                const receive=event.closest('.InvitationText').id
                console.log(receive)
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/sendPersonMessage`,
                    data:{
                        content:context,
                        receiveId:receive,
                        isNotice:isNotice,
                        fotumId:forumId
                    },
                    success:function(){
                        console.log(121)
                        // prompt("发送成功","#07cd66","#07cd66","white")
                        // time()
                    },
                    error:function(){
                        console.log(122)
                    }
                })
                count ++
                event.nextElementSibling.firstElementChild.innerHTML=count;
                prompt('收藏成功！',"#507a49", "#cfdcc3", "#e2efda");
                event.className='CollectInvitationYellow'


            },
            error:function (data){
                console.log(data)
            }
        })
    }
}
//点赞
function Like(event) {
    let forumId =event.closest('.MainText').id
    let likeCount =  event.nextElementSibling.firstElementChild.innerHTML
    let count = likeCount
    console.log(event.className)

    if (event.className=='UpvoteInvitationRed') {

        $.ajax({
            url:"http://localhost:8080/forum/downUserLikeForum",
            type:"get",
            data:{
                id:forumId,
            },
            success:function (data){

                count--
                if(count < 0){
                    count =0;
                }
                event.nextElementSibling.firstElementChild.innerHTML=count
                prompt('取消点赞成功',"#507a49", "#cfdcc3", "#e2efda");

                event.className='UpvoteInvitation'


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
                const context="点赞了您的帖子"
                const isNotice=1
                const receive=event.closest('.InvitationText').id
                console.log(receive)
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/sendPersonMessage`,
                    data:{
                        content:context,
                        receiveId:receive,
                        isNotice:isNotice,
                        fotumId:forumId
                    },
                    success:function(){
                        console.log(121)
                        // prompt("发送成功","#07cd66","#07cd66","white")
                        // time()
                    },
                    error:function(){
                        console.log(122)
                    }
                })
                count++
                event.nextElementSibling.firstElementChild.innerHTML=count
                prompt('点赞成功！',"#507a49", "#cfdcc3", "#e2efda");
                event.className='UpvoteInvitationRed'


            },
            error:function (data){
                console.log(data)
            }
        })

    }
}
//打开评论页
function OpenRemark(event) {

//     event.parentNode.parentNode.parentNode.nextElementSibling.classList.remove('none');
//     event.parentNode.parentNode.parentNode.nextElementSibling.classList.add('block');
//     if( event.parentNode.parentNode.parentNode.nextElementSibling.clientHeight==0 || event.parentNode.parentNode.parentNode.nextElementSibling.clientHeight == "0px"){
//
//         setTimeout(function(){
//             event.parentNode.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight +60+'px';//+500
//             event.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight + 60+'px'
//
//         },50)
//
//
//         setTimeout(function () {
//             event.parentNode.parentNode.parentNode.nextElementSibling.style.height = event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight+60+'px'
//         }, 100)
//         setTimeout(function () {
//             event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.style.opacity = '1'
//         }, 110)
//         let a=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.nextElementSibling
//         let b=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.nextElementSibling.id
//         let c=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.id
//         if(event.title==''){
//         event.title='1'
//         RemarkPage(a,b,1);
//
// }
//
//
//
//
//
//
//         }else {
// //             setTimeout(function(){
// //                 event.parentNode.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight +60+'px';//+500
// //                 event.parentNode.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.parentNode.clientHeight + event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight + 60+'px'
// //
// //             },50)
// //
// //             setTimeout(function () {
// //                 event.parentNode.parentNode.parentNode.nextElementSibling.style.height = event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.clientHeight+60+'px'
// //             }, 100)
// //         setTimeout(function () {
// //             event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.style.opacity = '1'
// //         }, 110)
// //         let a=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.nextElementSibling
// // let b=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.nextElementSibling.id
// //         let c=event.parentNode.parentNode.parentNode.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.firstChild.nextElementSibling.id
// //
// //         if(event.title==''){
// //             event.title='1'
// //             RemarkPage(a,b,1);
//
//         // }


    // }





}
// 渲染评论页函数
let Remarksize=10;
let RemarkStr;
let RemarkArr =[];
function RemarkPage(AddFather,InvitationId,AddSize){

    let commentId=document.querySelector('.PostComments').id//b
    let pageNumber = document.querySelector('.HeadPortrait').id//c

    $.ajax({
        url:"http://localhost:8080/message/selectCommentMessage",
        type:'post',
        data:{
            commentCount:Remarksize,
            commentId:InvitationId,
            pageNumber:AddSize,
        },
    success:function (data){
        RemarkStr=''
        RemarkArr=data.list
            for(let i = 0; i<RemarkArr.length; i ++){
                RemarkStr += `<div class="OtherRemarkBox">
                            <div class="flexbox">
                                <img class="OtherHeader" src="${RemarkArr[i].sendVatar}">&nbsp;&nbsp;&nbsp;
                                <div class="OtherName">${RemarkArr[i].sendNickname}</div>&nbsp;&nbsp;&nbsp;
                                <div class="OtherRemark">${RemarkArr[i].context}</div>

                            </div>

                            <div class="Reply">回复</div>
                        </div>`

            }

        $(AddFather).append(RemarkStr);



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
let moreremark =3;

function MoreRemark(event) {
    event.parentNode.parentNode.parentNode.parentNode.style.height = event.parentNode.parentNode.parentNode.parentNode.clientHeight+200+'px'
    let NewBoxHeight = event.parentNode.parentNode.clientHeight;
    let NewRemarkHeight = event.parentNode.clientHeight;
    event.parentNode.parentNode.style.height = NewBoxHeight + 200 + 'px'
    event.parentNode.style.height = NewRemarkHeight + 200+ 'px'
    event.parentNode.parentNode.parentNode.style.height =  event.parentNode.parentNode.parentNode.clientHeight+200+'px'
        let page = event.previousElementSibling.previousElementSibling.firstChild.nextElementSibling.id
        let id = event.previousElementSibling.previousElementSibling.firstChild.nextElementSibling.nextElementSibling.id
    let moreremarkstr=''
    let MoreRemarkArr=[]

    $.ajax({
        url:"http://localhost:8080/message/selectCommentMessage",
        type:"post",
        data:{
            commentCount:5,
            commentId:id,
            pageNumber:moreremark,
        },
        success:function (data){
            moreremarkstr=''
            moreremark ++;
            MoreRemarkArr=data.list
            for(let i = 0; i < MoreRemarkArr.length;i ++){
                moreremarkstr += `<div class="OtherRemarkBox">
                            <div class="flexbox">
                                <img class="OtherHeader" src="${MoreRemarkArr[i].sendVatar}">&nbsp;&nbsp;&nbsp;
                                <div class="OtherName">${MoreRemarkArr[i].sendNickname}</div>&nbsp;&nbsp;&nbsp;
                                <div class="OtherRemark">${MoreRemarkArr[i].context}</div>

                            </div>

                            <div class="Reply">回复</div>
                        </div>`
            }
            let bigRemark = event.previousElementSibling
            $(bigRemark).append(moreremarkstr);
        },
        error:function (data){
            console.log(data)
        }

    })


}


//发布评论
function PostUp(event){
    let CommentsValue=event.previousElementSibling.value
    let receiveld= event.id
    $.ajax({
        url:"http://localhost:8080/message/sendCommentMessage",
        type:'post',
        data:{
            content:CommentsValue,
            receiveId :receiveld,
        },
        success:function (data){

            const context="评论了您的帖子"
            const isNotice=1
            const receive=event.closest('.InvitationText').id
            console.log(receive)
            $.ajax({
                type:"POST",
                url:`http://localhost:8080/message/sendPersonMessage`,
                data:{
                    content:context,
                    receiveId:receive,
                    isNotice:isNotice,
                    fotumId:receiveld
                },
                success:function(){
                    // prompt("发送成功","#07cd66","#07cd66","white")
                    // time()
                },
                error:function(){
                }
            })

            event.previousElementSibling.value=''
            let b =event.id
            let c=event.previousElementSibling.id
            let a =event.parentNode.nextElementSibling
            a.innerHTML=''
            RemarkPage(a,b,1)
            prompt('发布评论成功！',"#507a49", "#cfdcc3", "#e2efda");

        },
        error:function (data){
            console.log(data)

        }


    })

}

//关闭举报页
function guanbiReport(event) {
    html.classList.remove('hidenn')
    Report.style.transition = 'all 2s linear';
    Report.style.display = 'none'


}
// 打开举报页
let Report = document.querySelector('.xiugai')
let html = document.getElementsByTagName('html')[0]
let ForumId ;
let Receiveld;
function openReport(event) {
    html.classList.add('hidenn')
    ForumId= event.closest(".MainText").id
    Receiveld= event.closest(".InvitationText").id
    Report.style.transition = 'all 2s linear';
    Report.style.display = 'block'



    }
    //确定举报
function ReportOnclick(event){
 let ReportMassage = document.querySelector('.searchbox').value
    if(!ReportMassage){
        prompt( "请输入举报信息!","#a94442","#ebccd1","#f2dede")
    }else{
        $.ajax({
            url:"http://localhost:8080//message/reportForum",
            type:"post",
            data:{
                forumId:ForumId,
                message:ReportMassage,
                receiveId:Receiveld,
            },
            success:function (data){

                const context="您的帖子可能存在某种不合理原因而被他人举报，请耐心等待管理员的处理结果"
                const isNotice=1
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/sendPersonMessage`,
                    data:{
                        content:context,
                        receiveId:Receiveld,
                        isNotice:isNotice,
                        fotumId:ForumId
                    },
                    success:function(){
                        console.log(121)
                        // prompt("发送成功","#07cd66","#07cd66","white")
                        // time()
                    },
                    error:function(){
                        console.log(122)
                    }
                })
                let mas =document.querySelector('.searchbox')
                mas.value=''
                Report.style.transition = 'all 2s linear';
                Report.style.display = 'none'
                prompt('举报帖子成功！',"#507a49", "#cfdcc3", "#e2efda");
            },
            error:function(data){
                console.log(data)
            }


        })

    }

}

// 点击头像跳转个人中心
function personalCenter(){
    let HeadPortrait = document.getElementsByClassName("HeadPortrait")
    let putId = document.getElementsByClassName("putId")
    const id = document.getElementsByClassName("id")
    for(let i = 0; i < HeadPortrait.length; i++){
        HeadPortrait[i].onclick = function (){
            putId[i].click()
        }
    }
}
personalCenter()

//举报理由限制字数
function Wordlimit(){
    let maxWorld = 100;
    let searchboxInner = document.querySelector('.searchbox').value.length
    if(searchboxInner >maxWorld)
    {
        prompt( "输入字数超过限制!","#a94442","#ebccd1","#f2dede")
        document.querySelector(('.searchbox')).value = document.querySelector(('.searchbox')).value.substring(1,101)
    }

}