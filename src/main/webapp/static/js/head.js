//更多
let headMove = document.getElementsByClassName("headMove")[0];
let timer;
headMove.onclick = function () {
    let moveAdd = document.getElementsByClassName("moveAdd")[0];
    moveAdd.style.top = "70px"
    clearInterval(timer);
    timer = setTimeout(function () {
        moveAdd.style.opacity = "1"
    }, 300)
    //点击除更多之外隐藏
    let all = document.getElementsByTagName('body')[0]
    all.onclick = function (e) {
        let elem = e.target
        if (all && !headMove.contains(elem)) {
            moveAdd.style.opacity = "0"
            clearInterval(timer);
            timer = setTimeout(function () {
                moveAdd.style.top = "-172px"
            }, 500)
        }
    }
}