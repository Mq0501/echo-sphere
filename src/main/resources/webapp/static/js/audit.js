//过滤标签，空格
function setText(val) {
    if (val != null && val != "") {
        var re1 = new RegExp("<.+?>|&.+?;", "g"); //匹配html标签的正则表达式，"g"是搜索匹配多个符合的内容
        var msg = val.replace(re1, ""); //执行替换成空字符
        msg = msg.replace(/[\r\n]/g, ""); //去掉所有的换行符
        return msg //获文本文字内容的前100个字符
    }
}

// 显示文章详情页
const original = document.getElementsByClassName("original")
const detail = document.getElementsByClassName("detail")
for(let i = 0; i < original.length; i++){
    original[i].onclick = function (){
        detail[i].style.display = "block"
        // 隐藏文章详情页
        const closeHandle = document.getElementsByClassName("closeHandle")
        closeHandle[i].onclick = function (){
            detail[i].style.display = "none"
        }
    }
}

// 显示反馈窗口
const deletebtn = document.getElementsByClassName("delete")
const feedbackOut = document.getElementsByClassName("feedbackOut")
for(let i = 0; i < original.length; i++){
    deletebtn[i].onclick = function (){
        feedbackOut[i].style.display = "block"
    }

}

// 隐藏反馈
const cancel = document.getElementsByClassName("cancel")
for(let i = 0; i < cancel.length; i++){
    cancel[i].onclick = function (){
        feedbackOut[i].style.display = "none"
    }
}



//  通过帖子审核
const revise = document.getElementsByClassName("revise")
for(let i = 0; i < revise.length; i++){
    revise[i].onclick = function (){
        let userId = revise[i].value
        confirm("确定通过该帖子的审核吗?").then(() => {
            $.ajax({
                url: `http://localhost:8080/forumManager/updateForumStatus?id=${userId}`,
                type: "GET",
                data: {
                    id: userId,
                },
                success: function (result) {
                    prompt("已通过审核！！", "#507a49", "#cfdcc3", "#e2efda");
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

// 渲染弹窗帖子详情


// 反馈信息
const feedbackNot = document.getElementsByClassName("feedbackNotice")
const feedbackTrue = document.getElementsByClassName("feedbackTrue")
const feedbackId = document.getElementsByClassName("feedbackId")
for(let i = 0; i < feedbackTrue.length; i++){
    let id = feedbackTrue[i].value
    let messageId = feedbackId[i].value
    feedbackTrue[i].onclick = function (){
        let content = setText(feedbackNot[i].value)
        if(content == undefined){
            prompt("内容不得为空", "#a94442", "#ebccd1", "#f2dede");
        }else{
            $.ajax({
                url: "http://localhost:8080/forumManager/feedbackWillPutForum",
                type: "POST",
                data: {
                    content: content,
                    id: id,
                    messageId: messageId,
                },
                success: function (result) {
                    prompt("反馈成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    time()
                },
                error: function (error) {
                    console.log(error);
                },
            })
        }
    }
}

const feedbackNotice = document.getElementsByClassName("feedbackNotice")
const wordsNum = document.getElementsByClassName("wordsNum")
for(let i = 0; i < feedbackNotice.length; i++){
    residualFigure(feedbackNotice[i], wordsNum[i], 100)
}


function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
}