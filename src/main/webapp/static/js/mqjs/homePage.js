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
        if (elem.parentNode.id == "headMove" || elem.id == "moveNav" || elem.parentNode.id == "moveNav") {
        } else {
            moveAdd.style.opacity = "0"
            clearInterval(timer);
            timer = setTimeout(function () {
                moveAdd.style.top = "-172px"
            }, 500)
        }
    }
}

window.addEventListener('scroll', function () {
    let cenPer = this.document.getElementsByClassName("cenPer")[0];
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 1000) {
        cenPer.style.position = "fixed"
        returnbtn.style.opacity = "1"
    }else {
        cenPer.style.position = ""
        returnbtn.style.opacity = "0"
    }
})

