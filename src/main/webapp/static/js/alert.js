//提示框
let timimg
function prompt(part, color, borColor, bacColor) {
    clearInterval(timimg);
    let time = 50;
    timimg = setInterval(function () {
        time--;
        let waring = document.getElementsByClassName("waring")[0];
        let alert = document.getElementsByClassName("alert")[0];
        alert.innerHTML = part;
        alert.style.color = color;
        alert.style.borderColor = borColor;
        alert.style.backgroundColor = bacColor;
        waring.style.opacity = "1";
        waring.style.top = "1%";
        if (time == 0) {
            clearInterval(timimg);
            waring.style.opacity = "0";
            waring.style.top = "-100px";
        }
    }, 30)
}


// 红  "#a94442", "#ebccd1", "#f2dede"
// 蓝  "#084298", "#b6d4fe", "#cfe2ff"
// 绿  "#507a49", "#cfdcc3", "#e2efda"