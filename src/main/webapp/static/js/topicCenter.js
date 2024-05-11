// 添加话题
const add = document.getElementById("add")
const  addCenterOut = document.getElementsByClassName("addCenterOut")[0]
add.onclick = function (){
    addCenterOut.style.display = "block"
}
const cancel = document.getElementsByClassName("cancel")[0]
const addCancel = document.getElementsByClassName("addCancel")[0]
hide(cancel)
hide(addCancel)
function hide(btn){
    btn.onclick = function (){
        confirm("确定退出吗?退出后数据将清空").then(() => {
        addCenterOut.style.display = "none"
        document.getElementById("addTitle").value = ""
        document.getElementById("addBriefly").value = ""
        })
            .catch(function () {})
    }
}

