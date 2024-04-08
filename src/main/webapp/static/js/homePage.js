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

//滑动一定距离显示侧边栏
window.addEventListener('scroll', function () {
    let cenPer = this.document.getElementsByClassName("cenPer")[0];
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 780) {
        cenPer.style.position = "fixed"
        returnbtn.style.opacity = "1"
    }else {
        cenPer.style.position = ""
        returnbtn.style.opacity = "0"
    }
})

//搜索框
