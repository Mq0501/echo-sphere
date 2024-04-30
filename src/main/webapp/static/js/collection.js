// 取消收藏
const collectDelete = document.getElementsByClassName("collectDelete")
for(let i = 0; i < collectDelete.length; i++){
    collectDelete[i].onclick = function (){
        let collectionId = collectDelete[i].value
        $.ajax({
            url: `http://localhost:8080/collection/deleteCollectionForumSite`,
            type: "POST",
            data: {
                id: collectionId,
            },
            success: function (result) {
                prompt("已取消收藏！！", "#084298", "#b6d4fe", "#cfe2ff");
                time()
            },
            error: function (error) {
                console.log(error);
            },
        })
    }
}

function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
