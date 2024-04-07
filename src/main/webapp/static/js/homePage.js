//提示框
let timer
function prompt(part, color, borColor, bacColor) {
    clearInterval(timer);
    let time = 50;
    timer = setInterval(function () {
        time--;
        let waring = document.getElementsByClassName("waring")[0];
        let alert = document.getElementsByClassName("alert")[0];
        alert.innerHTML = part;
        alert.style.color = color;
        alert.style.borderColor = borColor;
        alert.style.backgroundColor = bacColor;
        waring.style.opacity = "1";
        waring.style.top = "5%";
        if (time == 0) {
            clearInterval(timer);
            waring.style.opacity = "0";
            waring.style.top = "-50px";
        }
    }, 30)
}

//修改个人信息弹窗
let information = document.getElementsByClassName("information")[0];
information.onclick = function () {
    let reviseInform = document.getElementsByClassName("reviseInform")[0]
    reviseInform.style.display = "block"
    let all = document.getElementsByTagName('body')[0]
    let perInformation = document.getElementsByClassName("perInformation")[0]
    all.onclick = function (e) {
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
        }
    }
}

//搜索框
