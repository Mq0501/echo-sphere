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
const pubNav = document.getElementsByClassName("pubNav")
const editText = document.getElementsByClassName("editText")[0]
const postImg = document.getElementsByClassName("postImg")[0]
const postVideo = document.getElementsByClassName("postVideo")[0]
const longText = document.getElementsByClassName("longText")[0]
pubstyle(pubNav[0], editText, "480px")
pubstyle(pubNav[1], postImg, "480px")
pubstyle(pubNav[2], postVideo, "480px")
pubstyle(pubNav[3], longText, "780px")

// 发布功能默认选中
function start(fun){
    let now = fun.getElementsByClassName("editFunNav")[0]
    now.getElementsByClassName("iconfont")[0].className = "iconfont selected"
}

// 取消
const editFunNav = document.getElementsByClassName("editFunNav")
function collapse(btn,trueBtn,fun) {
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
const editFun = document.getElementsByClassName("editFun")
const liftedbtn = document.getElementsByClassName("liftedbtn")
const truebtn = document.getElementsByClassName("truebtn")
for (let i = 0; i < liftedbtn.length; i++) {
    collapse(liftedbtn[i],truebtn[i],editFun[i])
    start(editFun[i])
}





// 显示标签搜索结果
const tabSearch = document.getElementsByClassName("tabSearch")[0]
tabSearch.onclick = function () {
    const editTab = document.getElementsByClassName("editTab")[0]
    const outcome = document.getElementsByClassName("outcome")[0]
    editTab.style.height = "84px"
}

// 定时发布
function choose(btn, funbtn, time, trueBtn, selectbtn) {
    // 发布选择
    btn.onclick = function () {
        funbtn.style.display = "block"
        time.onclick = function () {
            const editFunNav = funbtn.getElementsByClassName("editFunNav")
            time.style.height = "70px"
            for (let i = 0; i < editFunNav.length; i++) {
                icon = editFunNav[i].getElementsByClassName("iconfont")[0]
                icon.className = "iconfont";
                if (icon.className == "iconfont selected") {
                    icon.style.opacity = "1"
                }
            }
            trueBtn.style.letterSpacing = "0"
            trueBtn.value = "定时发布"
            let i = time.getElementsByClassName("iconfont")[0]
            i.className = "iconfont selected";
        }

        // 点其余地方隐藏
        let all = document.getElementsByTagName('body')[0]
        all.onclick = function (e) {
            let elem = e.target
            if (all && !selectbtn.contains(elem)) {
                funbtn.style.display = "none"
            }
        }
    }
}

const choosebtn = document.getElementsByClassName("choosebtn")
const editTime = document.getElementsByClassName("editTime")
const selectFun = document.getElementsByClassName("selectFun")
for (let i = 0; i < choosebtn.length; i++) {
    choose(choosebtn[i], editFun[i], editTime[i], truebtn[i], selectFun[i]);
}

// 文本发布判空
function jump(){
    let bodyInput = document.getElementById("bodyInput").value
    if(bodyInput == ""){
        console.log(111)
        return false
    }else{
        console.log(222)
        return true
    }
}

// function push(btn){
//     btn.onclick = function() {
//         console.log(111)
//         var isPut =/*[[${isPut}]]*/{}
//         console.log(isPut)
//     }
// }

// 选中
function selected(btn,text,trueBtn){
    btn.onclick = function () {
        for (let i = 0; i < editFunNav.length; i++) {
            icon = editFunNav[i].getElementsByClassName("iconfont")[0]
            icon.className = "iconfont";
        }
        icon = btn.getElementsByClassName("iconfont")[0]
        icon.className = "iconfont selected";
        trueBtn.style.letterSpacing = "0"
        trueBtn.value = text
    }
}

const nowPub = document.getElementsByClassName("nowPub")
const draft = document.getElementsByClassName("draft")
const onlyme = document.getElementsByClassName("onlyme")
for(let i = 0; i < 4;i++){
    selected(nowPub[i],"发布",truebtn[i])
    selected(draft[i],"存为草稿",truebtn[i])
    selected(onlyme[i],"仅自己可见",truebtn[i])
}

//  添加照片
function addImg() {
    const imgputstyle = document.getElementsByClassName("imgputstyle");
    const chooseImage = document.getElementsByClassName("chooseImage")
    imgputstyle[0].onclick = function () {
        chooseImage[0].click()
    }
    imgputstyle[2].onclick = function () {
        chooseImage[1].click()
    }
}

// 添加视频
function addVideo() {
    const imgputstyle = document.getElementsByClassName("imgputstyle")[1]
    imgputstyle.onclick = function () {
        const chooseVideo = document.getElementById("chooseVideo")
        chooseVideo.click()
        let imgPath = chooseVideo.value;
        console.log(imgPath)
    }
}

addImg();
addVideo();


// var isPut=/*[[${isPut}]]*/{}
// console.log(isPut)



// $('#chooseImage').on('change',  function () { //PictureUrl为input file 的id
//     //console.log(this.files[0]);
//     function getObjectURL(file) {
//         var url = null;
//         if (window.createObjcectURL != undefined) {
//             url = window.createOjcectURL(file);
//         } else if (window.URL != undefined) {
//             url = window.URL.createObjectURL(file);
//         } else if (window.webkitURL != undefined) {
//             url = window.webkitURL.createObjectURL(file);
//         }
//         return url;
//     }
//     var objURL = getObjectURL(this.files[0]);//这里的objURL就是input file的真实路径
//     $('.imgputstyle').html("<img src='" + objURL + "' alt='Alternate Text' width='640px' height='350px' id='target' />");
// });