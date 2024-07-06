
// 切换话题展开/收起状态
function toggleTopic() {
    const topicBox = document.querySelector('.postTopic');
    if (topicBox.style.display === 'none') {
        topicBox.style.display = 'block';
        slideDown(topicBox);
    } else {
        slideUp(topicBox, function() {
            topicBox.style.display = 'none';
        });
    }
}
function slideDown(element) {
    var height = 120; // 始终伸展到120px
    var duration = 300;
    var interval = 10;
    var step = height / (duration / interval);
    var currentHeight = 0;
    var timer = setInterval(function() {
        currentHeight += step;
        if (currentHeight >= height) {
            clearInterval(timer);
            element.style.height = height + 'px';
        } else {
            element.style.height = currentHeight + 'px';
        }
    }, interval);
}
function slideUp(element, callback) {
    var height = element.scrollHeight; // 获取当前实际高度
    var duration = 300;
    var interval = 10;
    var step = height / (duration / interval);
    var currentHeight = height;
    var timer = setInterval(function() {
        currentHeight -= step;
        if (currentHeight <= 0) {
            clearInterval(timer);
            element.style.height = '0';
            if (callback) callback();
        } else {
            element.style.height = currentHeight + 'px';
        }
    }, interval);
}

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

//查看全文跳转帖子详情
function  PostDetails(event) {
    let forumId = event.closest('.MainText').id;
    let Num = 1;
    $.ajax({
        url:`http://localhost:8080/select/getForumById`,
        type:'get',
        data:{
            forumId:forumId,
            isToPostDetails:Num,
        },
        success:function (data){
            //后端跳页面

        },
        error:function (data){
            console.log(data)
        },
    })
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

//关闭举报页
let html = document.getElementsByTagName('html')[0]

function guanbiReport(event) {
    let Report = document.querySelector('.xiugai')
    html.classList.remove('hidenn')
    Report.style.transition = 'all 2s linear';
    Report.style.display = 'none'


}

// 打开举报页
let ForumId ;
let Receiveld;
function openReport(event) {
    let Report = document.querySelector('.xiugai')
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
                html.classList.remove('hidenn')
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


//打开评论页
let Remarksize;
function OpenRemark(event) {
    Remarksize=10;
    event.closest('.MainText').nextElementSibling.classList.add('height')
    event.closest('.MainText').nextElementSibling.firstElementChild.classList.add('height')
    let InvitationText = event.closest('.InvitationText')
    let InvitationBox = event.closest('.InvitationBox')
    InvitationText.classList.add('height')
    InvitationBox.classList.add('height')

    event.closest('.MainText').nextElementSibling.classList.remove('none')
    // console.log(  event.closest('.MainText').nextElementSibling,111)


    // console.log(event.closest('.MainText').nextElementSibling.firstElementChild)
    //渲染评论

    let AddFather =event.closest('.MainText').nextElementSibling.firstElementChild.firstElementChild.nextElementSibling
    AddFather.innerHTML =''
    let InvitationId=event.closest('.MainText').id
    RemarkPage(AddFather,InvitationId,1)






}
// 渲染评论页函数
let RemarkStr;
let RemarkArr =[];
function RemarkPage(AddFather,InvitationId,AddSize){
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
            if(RemarkArr.length == 0){
                prompt( "暂无更多评论!","#a94442","#ebccd1","#f2dede")
            }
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
    event.closest('.RemarkBox').classList.add('none')
    event.closest('.RemarkBox').classList.remove('height')
    // console.log( event.closest('.RemarkBox'))
    let InvitationText = event.closest('.InvitationText')
    let InvitationBox = event.closest('.InvitationBox')
    console.log(1111)
    console.log(event.closest('.RemarkBox').previousElementSibling.className)
    if(event.closest('.RemarkBox').previousElementSibling.className !='MainText height'){
        InvitationText.classList.remove('height')
        InvitationBox.classList.remove('height')
    }

}
//查看更多评论

function MoreRemark(event) {
    Remarksize=5;
    //渲染评论
    let InvitationId=event.closest('.RemarkBox').previousElementSibling.id
    let AddFather =event.previousElementSibling
    RemarkPage(AddFather,InvitationId,3)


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

// 检查用户是否参与话题
document.addEventListener('DOMContentLoaded', function() {
    const userList = document.getElementById('userList');

    if (userList.children.length === 0) {
        // 如果列表为空，添加文本节点
        const noUsersText = document.createElement('div');
        const textNode = document.createTextNode('暂无用户参与');
        noUsersText.appendChild(textNode);
        // 添加样式
        noUsersText.style.fontSize = '20px';
        noUsersText.style.fontWeight = 'bold';
        noUsersText.style.textAlign = 'center';
        noUsersText.style.color = 'gray';
        noUsersText.style.paddingTop = '20px';
        userList.appendChild(noUsersText);
    }
});

//暂无贴子发布
function noPost() {
    const Topic = document.querySelector('.postCon');
    if (!Topic.querySelector('.InvitationBox')) {
        const noPostText = document.createElement('span');
        noPostText.classList.add('Letter');
        noPostText.style.display = 'block';
        noPostText.style.fontSize = '30px';
        noPostText.style.color = 'grey';
        noPostText.style.fontWeight = 'bold';
        noPostText.style.textAlign = 'center';
        noPostText.textContent = '暂无贴子发布';
        noPostText.style.marginTop = '50px';
        noPostText.style.marginLeft = '100px';
        Topic.appendChild(noPostText);
    }
}

document.addEventListener("DOMContentLoaded", function() {
    noPost();
});

// 删除文章
// 删除草稿箱中的帖子
const draftDelete = document.getElementsByClassName("draftDelete")
for (let i = 0; i < draftDelete.length; i++) {
    draftDelete[i].onclick = function (){
        let draftId = draftDelete[i].value
        confirm("确定删除该帖子吗?").then(() => {
            $.ajax({
                url: `http://localhost:8080/option/deleteForumSite`,
                type: "POST",
                data: {
                    forumId: draftId,
                    HTMLname: 'draftBox',
                },
                success: function (result) {
                    prompt("删除成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    time()
                },
                error: function (error) {
                    console.log(error);
                },
            })
        })
            .catch(function () {})
    }

}

//滑动一定距离显示侧边栏
window.addEventListener('scroll', function () {
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 800) {
        returnbtn.style.opacity = "1"
    } else {
        returnbtn.style.opacity = "0"
    }
})