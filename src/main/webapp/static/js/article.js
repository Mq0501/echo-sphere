//评论输入框
let comments = document.getElementById("comments");
comments.onclick = function () {
    comments.style.height = "150px"
}

//收藏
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
const collection = document.getElementsByClassName("collection")[0]
Hoarding(collection)


//点赞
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
const tsan = document.getElementsByClassName("tsan")[0]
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
    console.log(comments)
    $.ajax({
        url:"http://localhost:8080/message/sendCommentMessageInPersonCentry",
        type:'post',
        data:{
            content:comments,
            receiveId:receiveId,
            otherUserId : id,
        },
        success:function (data){
            prompt('发布评论成功！',"#507a49", "#cfdcc3", "#e2efda");
            document.getElementById("comments").value = ""
        },
        error:function (data){
            console.log(data)

        }
    })
}
const commentsPush = document.getElementsByClassName("commentsPush")[0]
commentsPush.onclick = function (){
    PostUp()
}

// 渲染评论
let Remarksize=10;
let RemarkStr;
let RemarkArr =[];
function RemarkPage(c){
    let commentId=commentsPush.value
    console.log(commentId)
    console.log(Remarksize)
    console.log(c)

    $.ajax({
        url:"http://localhost:8080/message/selectCommentMessage",
        type:'POST',
        data:{
            commentCount:Remarksize,
            commentId:commentId,
            pageNumber:c,
        },
        success:function (data){
            console.log(data)
            // RemarkStr=''
            RemarkArr=data.list
            // for(let i = 0; i<RemarkArr.length; i ++){
            //     RemarkStr += `<div class="oneComment">
            //             <a class="comUserimgOut"><img class="comUserimg" th:src="${forum.sendUserVatar}"></a>
            //             <div class="comCenter">
            //                 <a class="comUsername"><span>用户名</span></a>
            //                 <span>:</span>
            //                 <span class="comContent">评论的内容</span>
            //             </div>
            //         </div>`
            // }

            // $(a).append(RemarkStr);



        },
        error:function (data){
            console.log(data)

        }
    })

}
RemarkPage(1)