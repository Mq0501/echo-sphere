const userId = document.getElementsByClassName("userId")[0].value
//评论输入框
let comments = document.getElementById("comments");
comments.onclick = function () {
    comments.style.height = "150px"
}

//收藏
const collection = document.getElementsByClassName("collection")[0]
if(collectionForum != null){
    collection.style.color = "yellow"
}
function Hoarding(event) {
    event.onclick = function (){
        let forumId =event.value
        if (event.style.color == 'yellow') {
            $.ajax({
                url:"http://localhost:8080/collection/deleteCollectionForumSite",
                type:"post",
                data:{
                    id:forumId,
                },
                success:function (data){
                    prompt('取消收藏成功',"#507a49", "#cfdcc3", "#e2efda");
                    event.style.color = 'white'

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
                    prompt('收藏成功！',"#507a49", "#cfdcc3", "#e2efda");
                    event.style.color = 'yellow'

                },
                error:function (data){
                    console.log(data)
                }
            })
        }
    }
}
Hoarding(collection)


//点赞
const tsan = document.getElementsByClassName("tsan")[0]
if(likeForumId != null){
    tsan.style.color = "red"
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
                    event.style.color = 'white'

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
Like(tsan)

// 限制字数
function residualFigure(txt, residue, max){
    $(txt).on("keyup",function(){
        var content = $(txt).val().replace(/\s/g,''),//获取输入内容容器中的值
            len = content.length,//获取输入容器中值的长度
            residual_number = max - len;//最大输入限制的数值-获取输入容器中值的长度，得到改变剩余数字的值
        if(residual_number < 0){
            residual_number = 0;//防止剩余数字的值出现负数情况
        }
        //判断 若输入框里的内容长度大于给定限制的数值，则只保留给定限制的数值长度的内容
        if(len > max){
            $(txt).val(content.substring(0,max));
        }
        //更改剩余数字数值
        $(residue).text(residual_number);
    });
}
const limitNum = document.getElementsByClassName("limitNum")[0]
const amendcoursename = document.getElementById("amendcoursename")
residualFigure(amendcoursename, limitNum, 200)

// 举报帖子
// 举报弹窗的显示
const report = document.getElementsByClassName("report")[0]
const reportOut = document.getElementsByClassName("reportOut")[0]
report.onclick = function (){
    reportOut.style.display = "flex"
}
const divrest = document.getElementsByClassName("divrest")[0]
const restbuttona = document.getElementsByClassName("restbuttona")[0]
divrest.onclick = function (){
    reportOut.style.display = "none"
}
restbuttona.onclick = function (){
    divrest.onclick()
}

// 举报信息提交
function ReportOnclick(){
    let forumId = forumIdbtn.value
    let ReportMassage = document.getElementById("amendcoursename").value
    console.log(ReportMassage)
    let receiveId = document.getElementsByClassName("restbuttona")[0].value
    $.ajax({
        url:"http://localhost:8080//message/reportForum",
        type:"post",
        data:{
            forumId:forumId,
            message:ReportMassage,
            receiveId:receiveId,
        },
        success:function (data){
            divrest.onclick()
            prompt('举报帖子成功！',"#507a49", "#cfdcc3", "#e2efda");
        },
        error:function(data){
            console.log(data)
        }


    })
}
let forumIdbtn = document.getElementsByClassName("searchbuttonupdate")[0]

forumIdbtn.onclick = function (){
    ReportOnclick()
}

// 发布评论
function PostUp(){
    const receiveId =  commentsPush.value
    const comments = document.getElementById("comments").value
    if(comments == ""){
        prompt("请输入评论内容！", "#a94442", "#ebccd1", "#f2dede");
    }else{
        $.ajax({
            url:"http://localhost:8080/message/sendCommentMessageInPersonCentry",
            type:'post',
            data:{
                content:comments,
                receiveId:receiveId,
                otherUserId : id,
            },
            success:function (data){
                console.log(290)
                const context="评论了您的帖子"
                const isNotice=1
                const receive=document.querySelector('.userId').value
                console.log(receive)
                console.log(111)
                $.ajax({
                    type:"POST",
                    url:`http://localhost:8080/message/sendPersonMessage`,
                    data:{
                        content:context,
                        receiveId:receive,
                        isNotice:isNotice,
                        fotumId:receiveId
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
                prompt('发布评论成功！',"#507a49", "#cfdcc3", "#e2efda");
                document.getElementById("comments").value = ""
                time()
            },
            error:function (data){
                console.log(data)

            }
        })
    }

}
const commentsPush = document.getElementsByClassName("commentsPush")[0]
commentsPush.onclick = function (){
    PostUp()
}

// 渲染评论
let Remarksize=10
let pageNum = 1
let RemarkArr =[]
function RemarkPage(c){
    let commentId=commentsPush.value
    let commentsOut = document.getElementsByClassName("commentsOut")[0]
    $.ajax({
        url:"http://localhost:8080/message/selectCommentMessage",
        type:'POST',
        data:{
            commentCount:Remarksize,
            commentId:commentId,
            pageNumber:c,
        },
        success:function (data){
            RemarkArr=data.list
            for(let i = 0; i<RemarkArr.length; i ++){
                commentsOut.innerHTML = commentsOut.innerHTML + `<div class="oneComment">
                        <a class="comUserimgOut" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${RemarkArr[i].sendId}"><img class="comUserimg" src="${RemarkArr[i].sendVatar}"></a>
                        <div class="comCenter">
                            <a class="comUsername" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${RemarkArr[i].sendId}"><span>${RemarkArr[i].sendNickname}</span></a>
                            <span>:</span>
                            <span class="comContent">${RemarkArr[i].context}</span>
                        </div>
                    </div>`
            }
        },
        error:function (data){
            console.log(data)

        }
    })

}
RemarkPage(pageNum)

// 点击查看更多渲染
const seeMore = document.getElementsByClassName("seeMore")[0]
seeMore.onclick = function (){
    pageNum++;
    RemarkPage(pageNum);
    if(RemarkArr.length == 0){
        prompt('暂无更多评论！',"#084298", "#b6d4fe", "#cfe2ff");
    }
}

// 删除自己帖子
const deleteBtn = document.getElementsByClassName("delete")[0]
deleteBtn.onclick = function (){
    confirm("确认删除该帖子?").then(() => {
        let forumId = deleteBtn.value
        $.ajax({
            url: `http://localhost:8080/option/deleteForumSite`,
            type: "POST",
            data: {
                HTMLname: 'PersonalCenter',
                forumId: forumId,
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
}

function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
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

// 返回
const returnCenter = document.getElementsByClassName("returnCenter")
for(let i = 0;i < returnCenter.length;i++){
    returnCenter[i].onclick = function (){
        window.history.back()
    }
}
