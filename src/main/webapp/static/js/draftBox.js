let draftHead = document.getElementsByClassName("draftHead")[0];
draftHead.onclick = function (e){
    let headleft = document.getElementsByClassName("headleft")[0];
    let headright = document.getElementsByClassName("headright")[0];
    let elem = e.target;
    if(headleft.contains(elem)){
        headleft.style.color = "yellowgreen"
        headright.style.color = "#999"
    }
    if(headright.contains(elem)){
        headleft.style.color = "#999"
        headright.style.color = "yellowgreen"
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
    }

}

// 刷新页面
function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
