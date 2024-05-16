document.getElementById("topicIdInp").value = topicId


// 话题样式变化
const publishOut = document.getElementsByClassName("publishOut")[0]
const pubAll = document.getElementsByClassName("pubAll")[0]
const cenAvatarimg = document.getElementsByClassName("cenAvatarimg")[0]
publishOut.style.display = "none"
publishOut.style.opacity = "0"
pubAll.style.display = "none"
cenAvatarimg.style.height = "60px"
cenAvatarimg.style.width = "60px"
function pubstyle(btn, box, h) {
    const publish = document.getElementsByClassName("publish")[0]
    publish.style.height = h
    btn.onclick = function () {
        const mask = document.getElementsByClassName("mask")[0]
        const publishOut = document.getElementsByClassName("publishOut")[0]
        const postText = document.getElementsByClassName("postText")[0]
        mask.style.display = "block"
        editText.style.display = "none"
        postVideo.style.display = "none"
        postImg.style.display = "none"
        longText.style.display = "none"
        publishOut.style.display = "flex"
        postText.style.display = "block"
        box.style.display = "block"
        maskTime = setTimeout(function () {
            mask.style.opacity = "0.7"
        }, 1)
        publishOut.style.zIndex = "1000"
        pushTime = setTimeout(function () {
            publishOut.style.opacity = "1"
        }, 250)
    }
}

// 取消
function collapse(btn, trueBtn, fun) {
    btn.onclick = function () {
        const postText = document.getElementsByClassName("postText")[0]
        const mask = document.getElementsByClassName("mask")[0]
        const publishOut = document.getElementsByClassName("publishOut")[0]
        publishOut.style.opacity = "0"
        setTimeout(function () {
            mask.style.opacity = "0"
        }, 200)
        setTimeout(function () {
            mask.style.display = "none"
            publishOut.style.display = "none"
            postText.style.display = "none"
        }, 300)
        for (let i = 0; i < editFunNav.length; i++) {
            icon = editFunNav[i].getElementsByClassName("iconfont")[0]
            icon.className = "iconfont";
        }
        trueBtn.value = "发布"
        start(fun)
    }
}

const po = document.getElementsByClassName("po")
const editText = document.getElementsByClassName("editText")[0]
const postImg = document.getElementsByClassName("postImg")[0]
const postVideo = document.getElementsByClassName("postVideo")[0]
const longText = document.getElementsByClassName("longText")[0]
pubstyle(po[0], editText, "480px")
pubstyle(po[1], postImg, "480px")
pubstyle(po[2], postVideo, "480px")
pubstyle(po[3], longText, "780px")