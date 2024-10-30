//滑动一定距离显示侧边栏
window.addEventListener('scroll', function () {
    let cenPer = this.document.getElementsByClassName("cenPer")[0];
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 800) {
        cenPer.style.position = "fixed"
        returnbtn.style.opacity = "1"
    } else {
        cenPer.style.position = ""

        returnbtn.style.opacity = "0"
    }
})