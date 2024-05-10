// 移除粉丝
function removeFans(btn){
    let fansId = btn.value
    btn.onclick = function (){
        confirm("确定将其移除粉丝吗?").then(() => {
            $.ajax({
                url: `http://localhost:8080/follow/deleteFollowMe`,
                type: "GET",
                data: {
                    followedUserId: fansId,
                },
                success: function (result) {
                    prompt("移除成功！！", "#507a49", "#cfdcc3", "#e2efda");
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

const removeFansBtn = document.getElementsByClassName("removeFans")
for(let i = 0; i < removeFansBtn.length; i++){
    removeFans(removeFansBtn[i])
}
function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
}