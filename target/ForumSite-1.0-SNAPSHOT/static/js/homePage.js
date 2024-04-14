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
    if (h > 800) {
        cenPer.style.position = "fixed"
        returnbtn.style.opacity = "1"
    } else {
        cenPer.style.position = ""
        returnbtn.style.opacity = "0"
    }
})

// 发布文章样式变化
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
        setTimeout(function () {
            mask.style.opacity = "0.7"
        }, 1)
        publishOut.style.zIndex = "1000"
        pubAll.style.opacity = "0"
        setTimeout(function () {
            publish.style.height = h
            cenAvatarimg.style.height = "60px"
            cenAvatarimg.style.width = "60px"
        }, 250)
        setTimeout(function () {
            postText.style.display = "block"
            box.style.display = "block"
            if(btn.className == "pubEssay pubNav" || btn.className == "pubPhoto pubNav"){
                postImg.style.display = "block"
            }else{
                postImg.style.display = "none"
            }
        }, 750)
    }
}
const pubNav = document.getElementsByClassName("pubNav")
const editText = document.getElementsByClassName("editText")[0]
const postImg = document.getElementsByClassName("postImg")[0]
const postVideo = document.getElementsByClassName("postVideo")[0]
pubstyle(pubNav[0], editText, "480px")
pubstyle(pubNav[1], postImg, "480px")
pubstyle(pubNav[2], postVideo, "480px")
pubstyle(pubNav[3], editText, "780px")

// 取消
function collapse(btn) {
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
        }, 1000)
    }
}
const liftedbtn = document.getElementsByClassName("liftedbtn")[0]
collapse(liftedbtn)

// 显示标签搜索结果
const tabSearch = document.getElementsByClassName("tabSearch")[0]
tabSearch.onclick = function () {
    const editTab = document.getElementsByClassName("editTab")[0]
    const outcome = document.getElementsByClassName("outcome")[0]
    editTab.style.height = "84px"
}

function choose() {
    const choosebtn = document.getElementsByClassName("choosebtn")[0]
    // 发布选择
    choosebtn.onclick = function () {
        const editFun = document.getElementsByClassName("editFun")[0]
        editFun.style.display = "block"
        // 定时发布
        const editTime = document.getElementsByClassName("editTime")[0]
        editTime.onclick = function () {
            const truebtn = document.getElementsByClassName("truebtn")[0]
            editTime.style.height = "70px"
            for (let i = 0; i < editFunNav.length; i++) {
                icon = editFunNav[i].getElementsByClassName("iconfont")[0]
                icon.className = "iconfont";
            }
            icon = editFunNav[1].getElementsByClassName("iconfont")[0]
            icon.className = "iconfont selected";
            truebtn.style.letterSpacing = "0"
            truebtn.innerHTML = "定时发布"
        }



        // 点其余地方隐藏
        let all = document.getElementsByTagName('body')[0]
        all.onclick = function (e) {
            const selectFun = document.getElementsByClassName("selectFun")[0]
            // console.log(e.target)
            let elem = e.target
            if (all && !selectFun.contains(elem)) {
                editFun.style.display = "none"
            }
        }

    }
}
choose();


// 选中
const editFunNav = document.getElementsByClassName("editFunNav")
let index = 0;
let icon = editFunNav[index].getElementsByClassName("iconfont")[0]
icon.className = "iconfont selected";
for (let i = 0; i < editFunNav.length; i++) {
    editFunNav[i].num = i;
    editFunNav[i].onclick = function () {
        for (let i = 0; i < editFunNav.length; i++) {
            icon = editFunNav[i].getElementsByClassName("iconfont")[0]
            icon.className = "iconfont";
        }
        index = this.num;
        icon = editFunNav[index].getElementsByClassName("iconfont")[0]
        icon.className = "iconfont selected";
    }
}


//  添加照片
function addImg() {
    const imgputstyle = document.getElementsByClassName("imgputstyle")[0];
    imgputstyle.onclick = function () {
        const chooseImage = document.getElementById("chooseImage")
        chooseImage.click()
        let imgPath = chooseImage.value;
        console.log(imgPath)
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