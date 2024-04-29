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
const draftPublish = document.getElementsByClassName("draftPublish")[0]
draftPublish.onclick = function (){
    let draftId = draftPublish.value
    $.ajax({
        url: `http://localhost:8080/option/putOwnDraft`,
        type: "POST",
        data: {
            forumId : draftId,
        },
        success: function (result) {
            prompt("文章正在审核中！！", "#507a49", "#cfdcc3", "#e2efda");
            valueNone();
            // window.location.reload();
        },
        error: function (error) {
            console.log(error);
        },
    })
}
