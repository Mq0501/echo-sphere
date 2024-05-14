// 删除帖子
function postDelete(){
    // 删除帖子
    const draftDelete = document.getElementsByClassName("draftDelete")
    for(let i = 0; i < draftDelete.length; i++){
        draftDelete[i].onclick = function(){
            confirm("确认删除该帖子?").then(() => {
                let forumId = draftDelete[i].value
                $.ajax({
                    url: `http://localhost:8080/option/deleteForumSite`,
                    type: "POST",
                    data: {
                        HTMLname: 'myPost',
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
                .catch(function () {})
        }
    }
}
postDelete()
