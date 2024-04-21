//修改个人信息弹窗
let information = document.getElementsByClassName("information")[0];
information.onclick = function () {
    let reviseInform = document.getElementsByClassName("reviseInform")[0]
    reviseInform.style.display = "block"
    let all = document.getElementsByTagName('body')[0]
    let perInformation = document.getElementsByClassName("perInformation")[0]
    all.onclick = function (e) {
        // console.log(e.target)
        if (reviseInform.style.display == "block") {
            let elem = e.target
            // 点击除个人信息外的地方隐藏修改盒子
            if (all && !perInformation.contains(elem)) {
                reviseInform.style.display = "none"
                prompt("信息尚未保存！", "#a94442", "#ebccd1", "#f2dede")
            }
            if (elem.className == "save") {
                prompt("修改成功！！", "#507a49", "#cfdcc3", "#e2efda");
                reviseInform.style.display = "none"
            }
            if (elem.className == "cancel") {
                prompt("修改失败！！", "#a94442", "#ebccd1", "#f2dede");
                reviseInform.style.display = "none"
            }
        }
    }
}

// 上传头像
const upBtn = document.getElementById("upBtn")
upBtn.onclick = function (){
    const loadImg = document.getElementById("loadImg")
    loadImg.click()
}

