// 首页样式变化
// 发布文章样式变化
let maskTime
let publishTime
let pushTime

function pubstyle(btn, box, h) {
    btn.onclick = function () {
        const mask = document.getElementsByClassName("mask")[0]
        const publishOut = document.getElementsByClassName("publishOut")[0]
        const pubAll = document.getElementsByClassName("pubAll")[0]
        const publish = document.getElementsByClassName("publish")[0]
        const postText = document.getElementsByClassName("postText")[0]
        const cenAvatarimg = document.getElementsByClassName("cenAvatarimg")[0]
        mask.style.display = "block"
        editText.style.display = "none"
        postVideo.style.display = "none"
        postImg.style.display = "none"
        longText.style.display = "none"
        maskTime = setTimeout(function () {
            mask.style.opacity = "0.7"
        }, 1)
        publishOut.style.zIndex = "1000"
        pubAll.style.opacity = "0"
        publishTime = setTimeout(function () {
            publish.style.height = h
            cenAvatarimg.style.height = "60px"
            cenAvatarimg.style.width = "60px"
        }, 250)
        pushTime = setTimeout(function () {
            postText.style.display = "block"
            box.style.display = "block"
        }, 750)
    }
}

// 取消
function collapse(btn, trueBtn, fun) {
    btn.onclick = function () {
        const postText = document.getElementsByClassName("postText")[0]
        const publish = document.getElementsByClassName("publish")[0]
        const mask = document.getElementsByClassName("mask")[0]
        const publishOut = document.getElementsByClassName("publishOut")[0]
        const pubAll = document.getElementsByClassName("pubAll")[0]
        const cenAvatarimg = document.getElementsByClassName("cenAvatarimg")[0]
        postText.style.display = "none"
        publish.style.height = "126px"
        cenAvatarimg.style.height = "126px"
        cenAvatarimg.style.width = "130px"
        pubAll.style.opacity = "1"
        setTimeout(function () {
            mask.style.opacity = "0"
        }, 400)
        setTimeout(function () {
            mask.style.display = "none"
            publishOut.style.zIndex = ""
        }, 500)
        for (let i = 0; i < editFunNav.length; i++) {
            icon = editFunNav[i].getElementsByClassName("iconfont")[0]
            icon.className = "iconfont";
        }
        trueBtn.value = "发布"
        start(fun)
    }
}

const pubNav = document.getElementsByClassName("pubNav")
const editText = document.getElementsByClassName("editText")[0]
const postImg = document.getElementsByClassName("postImg")[0]
const postVideo = document.getElementsByClassName("postVideo")[0]
const longText = document.getElementsByClassName("longText")[0]
pubstyle(pubNav[0], editText, "480px")
pubstyle(pubNav[1], postImg, "480px")
pubstyle(pubNav[2], postVideo, "480px")
pubstyle(pubNav[3], longText, "780px")