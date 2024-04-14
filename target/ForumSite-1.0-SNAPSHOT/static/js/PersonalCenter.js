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

//评论输入框
let comments = document.getElementById("comments");
comments.onclick = function () {
    comments.style.height = "150px"
}

//搜索框
let searchText = document.getElementsByClassName("searchText")[0]
let personSearch = document.getElementsByClassName("personSearch")[0]

searchText.onclick = function () {

    searchText.style.display = "none"
    personSearch.style.display = "block"
    document.getElementsByClassName("personSearch")[0].focus();
    //点击除更多之外隐藏
    let all = document.getElementsByTagName('body')[0]
    all.onclick = function (e) {
        let search = document.getElementsByClassName("search")[0]
        let elem = e.target
        if (all && !search.contains(elem)) {
            searchText.style.display = ""
            personSearch.style.display = "none"
        }
    }
}