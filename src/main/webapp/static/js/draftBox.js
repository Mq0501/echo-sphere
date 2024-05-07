let draftHead = document.getElementsByClassName("draftHead")[0];
draftHead.onclick = function (e){
    const headleft = document.getElementsByClassName("headleft")[0];
    const headright = document.getElementsByClassName("headright")[0];
    const draftPost = document.getElementsByClassName("draftPost")[0]
    const auditCenter = document.getElementsByClassName("auditCenter")[0]
    let elem = e.target;
    if(headleft.contains(elem)){
        headleft.style.color = "yellowgreen"
        headright.style.color = "#999"
        draftPost.style.display = "flex"
        auditCenter.style.display = "none"
    }
    if(headright.contains(elem)){
        headleft.style.color = "#999"
        headright.style.color = "yellowgreen"
        auditCenter.style.display = "flex"
        draftPost.style.display = "none"
    }
}

//发布草稿箱中的文章
const draftPublish = document.getElementsByClassName("draftPublish")
for(let i = 0; i < draftPublish.length; i++){
    draftPublish[i].onclick = function (){
        let draftId = draftPublish[i].value
        $.ajax({
            url: `http://localhost:8080/option/putOwnDraft`,
            type: "GET",
            data: {
                forumId : draftId,
            },
            success: function (result) {
                prompt("发布成功，文章正在审核中！！", "#507a49", "#cfdcc3", "#e2efda");
                time()
            },
            error: function (error) {
                console.log(error);
            },
        })
    }
}

// 删除草稿箱中的帖子
const draftDelete = document.getElementsByClassName("draftDelete")
for (let i = 0; i < draftDelete.length; i++) {
    draftDelete[i].onclick = function (){
        let draftId = draftPublish[i].value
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

// 取消定时发布
const clearTime = document.getElementsByClassName("clearTime")

for (let i = 0; i < clearTime.length; i++) {
    clearTime[i].onclick = function (){
        let draftId = clearTime[i].value
        console.log(draftId)
        confirm("确定取消定时发布吗?").then(() => {
            $.ajax({
                url: `http://localhost:8080/option/cancelTiming`,
                type: "GET",
                data: {
                    forumId : draftId,
                },
                success: function (result) {
                    prompt("取消成功！！", "#507a49", "#cfdcc3", "#e2efda");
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

// 刷新页面
function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
