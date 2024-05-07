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
const liftedbtn = document.getElementsByClassName("liftedbtn")
const editFunNav = document.getElementsByClassName("editFunNav")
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
const editFun = document.getElementsByClassName("editFun")
const truebtn = document.getElementsByClassName("truebtn")
for (let i = 0; i < liftedbtn.length; i++) {
    collapse(liftedbtn[i], truebtn[i], editFun[i])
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

// 文章普通发布
function valueNone(){
    document.getElementsByClassName("textTitle")[0].value = "";
    document.getElementById("bodyInput").value = ""
    document.getElementsByClassName("textTag")[0].value = ""
    document.getElementById("chooseImage").value = ""
    document.getElementById("chooseVideo").value = ""
    resdual()
}

// 文本发布判空
// 文字
function jump(){
    let bodyInput = document.getElementById("bodyInput").value
    const truebtn = document.getElementsByClassName("truebtn")[0]
    if(bodyInput == ""){
        prompt("请输入文章内容！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    } else if(truebtn.value == "存为草稿"){
        document.getElementsByClassName("isOnlyMe")[0].value = "0"
        document.getElementsByClassName("isDraft")[0].value = "1"
        dosubmit(truebtn)
        return true
    } else if(truebtn.value == "仅自己可见"){
        document.getElementsByClassName("isOnlyMe")[0].value = "1"
        document.getElementsByClassName("isDraft")[0].value = "0"
        dosubmit(truebtn)
        return true
    }
    else{
        document.getElementsByClassName("isOnlyMe")[0].value = "0"
        document.getElementsByClassName("isDraft")[0].value = "0"
        dosubmit(truebtn)
        return true
    }
}
// 图片
function judgment(){
    let chooseImage = document.getElementById("chooseImage").value
    const truebtn = document.getElementsByClassName("truebtn")[1]
    if(chooseImage == ""){
        prompt("请选择照片！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    }else if(truebtn.value == "存为草稿"){
        document.getElementsByClassName("isOnlyMe")[1].value = "0"
        document.getElementsByClassName("isDraft")[1].value = "1"
        dosubmit(truebtn)
        return true
    } else if(truebtn.value == "仅自己可见"){
        document.getElementsByClassName("isOnlyMe")[1].value = "1"
        document.getElementsByClassName("isDraft")[1].value = "0"
        dosubmit(truebtn)
        return true
    }
    else{
        document.getElementsByClassName("isOnlyMe")[1].value = "0"
        document.getElementsByClassName("isDraft")[1].value = "0"
        dosubmit(truebtn)
        return true
    }
}
// 视频
function jumping(){
    let chooseVideo = document.getElementById("chooseVideo").value
    const truebtn = document.getElementsByClassName("truebtn")[2]
    if(chooseVideo == ""){
        prompt("请选择视频！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    }else if(truebtn.value == "存为草稿"){
        document.getElementsByClassName("isOnlyMe")[2].value = "0"
        document.getElementsByClassName("isDraft")[2].value = "1"
        dosubmit(truebtn)
        return true
    } else if(truebtn.value == "仅自己可见"){
        document.getElementsByClassName("isOnlyMe")[2].value = "1"
        document.getElementsByClassName("isDraft")[2].value = "0"
        dosubmit(truebtn)
        return true
    }else{
        document.getElementsByClassName("isOnlyMe")[2].value = "0"
        document.getElementsByClassName("isDraft")[2].value = "0"
        dosubmit(truebtn)
        return true
    }
}
// 长文章
function judg(){
    let chooseImg = document.getElementById("chooseImg").value
    let textInput = document.getElementById("textInput").value
    const truebtn = document.getElementsByClassName("truebtn")[3]
    if(textInput == "" && chooseImg == ""){
        prompt("请输入文章内容或选择文件！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    }else if(truebtn.value == "存为草稿") {
        document.getElementsByClassName("isOnlyMe")[3].value = "0"
        document.getElementsByClassName("isDraft")[3].value = "1"
        dosubmit(truebtn)
        return true
    }else if(truebtn.value == "仅自己可见"){
        document.getElementsByClassName("isOnlyMe")[3].value = "1"
        document.getElementsByClassName("isDraft")[3].value = "0"
        dosubmit(truebtn)
        return true
    }else if(truebtn.value == "定时发布"){
        document.getElementsByClassName("isOnlyMe")[3].value = "0"
        document.getElementsByClassName("isDraft")[3].value = "0"
        dosubmit(truebtn)
        return true
    }
    else{
        document.getElementsByClassName("isOnlyMe")[3].value = "0"
        document.getElementsByClassName("isDraft")[3].value = "0"
        dosubmit(truebtn)
        return true
    }
}

function dosubmit(btn){
    //将表单提交按钮设置为不可用，这样就可以避免用户再次点击提交按钮
    btn.disabled = true;
}

// 防抖
// function debounce(fn, delay = 3000) {
//     let timer = null;
//     // 这里返回的函数是每次用户实际调用的防抖函数
//     return function(...args) {
//         // 如果已经设定过定时器了就清空上一次的定时器
//         if(timer) {
//             clearTimeout(timer);
//         }
//         // 开始一个新的定时器，延迟执行用户传入的方法，这里必须是箭头函数，要让this指向fn的调用者
//         timer = setTimeout(() => {
//             fn.apply(this, args);
//         }, delay)
//     }
// }
//
// truebtn[0].addEventListener('click',debounce(jump, 300))
// truebtn[1].addEventListener('click', debounce(judgment, 300))
// truebtn[2].addEventListener('click', debounce(jumping, 300))
// truebtn[3].addEventListener('click', debounce(judg, 300))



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
    const chooseImgbtn = document.getElementsByClassName("chooseImgbtn");
    const chooseImage = document.getElementsByClassName("chooseImage")
    chooseImgbtn[0].onclick = function () {
        chooseImage[0].click()
    }
    chooseImgbtn[1].onclick = function () {
        chooseImage[1].click()
    }
}

// 添加视频
function addVideo() {
    const chooseVideobtn = document.getElementsByClassName("chooseVideobtn")[0]
    chooseVideobtn.onclick = function () {
        const chooseVideo = document.getElementById("chooseVideo")
        chooseVideo.click()
    }
}

addImg();
addVideo();

// 仅图片上传图片并渲染html
$(function() {
    // input选取文件后会触发change事件
    $('#chooseImage').on('change', function(event) {
        console.log(event.target.files) //选取的文件对象数组
        var name=event.target.value;
        var fileName = name.substring(name.lastIndexOf(".")+1).toLowerCase();
        var fileSize = 0;
        fileSize = event.target.files[0].size;
        console.log(fileSize)
        var size = fileSize / 1024;
        if(fileName !="jpg" && fileName !="png"){
            prompt("请选择jpg、png格式图片上传！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return
        }else if(size>5000){
            prompt("图片不得大于5M！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return   //阻止submit提交
        }
        // 通过FileReader读取文件对象信息
        var reader = new FileReader()
        reader.onload = function(e) {
            var img = new Image()
            img.src = e.target.result //读取结果会转为base64数据格式
        }
        reader.readAsDataURL(event.target.files[0])

        let imageUrl = URL.createObjectURL(event.target.files[0])
        // const imgputstyle = document.getElementsByClassName("imgputstyle")[0]
        // imgputstyle.innerHtml = ``
        const chooseImgbtn = document.getElementsByClassName("chooseImgbtn")[0]
        chooseImgbtn.style.display = "none"
        const img1 = document.getElementById("img1")
        const photo = document.getElementsByClassName("photo")[0]
        photo.style.display = "block"
        img1.src = `${imageUrl}`
    })
})

// 上传视频并渲染html
$(function() {
    // input选取文件后会触发change事件
    $('#chooseVideo').on('change', function(event) {
        console.log(event.target.files) //选取的文件对象数组
        var name=event.target.value;
        var fileName = name.substring(name.lastIndexOf(".")+1).toLowerCase();
        var fileSize = 0;
        fileSize = event.target.files[0].size;
        var size = fileSize / 1024;
        // 判断视频格式
        if(fileName !="mp4"){
            prompt("请选择mp4格式视频上传！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return
        }
            else if(size>10000){
            prompt("视频不得大于10M！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return   //阻止submit提交
        }
        // 通过FileReader读取文件对象信息
        var reader = new FileReader()
        reader.onload = function(e) {
            var video = new FileReader()
            video.src = e.target.result //读取结果会转为base64数据格式
            // document.body.appendChild(video)
        }
        reader.readAsDataURL(event.target.files[0])
        let videoUrl = URL.createObjectURL(event.target.files[0])
        console.log(event.target.files[0])
        // const imgputstyle = document.getElementsByClassName("imgputstyle")[0]
        // imgputstyle.innerHtml = ``
        const chooseVideobtn = document.getElementsByClassName("chooseVideobtn")[0]
        chooseVideobtn.style.display = "none"
        const showVideo = document.getElementById("showVideo")
        const chooseVideo = document.getElementsByClassName("chooseVideo")[0]
        chooseVideo.style.display = "block"
        console.log(videoUrl)
        showVideo.src = `${videoUrl}`
    })
})

// 长文章   上传图片渲染html
$(function() {
    // input选取文件后会触发change事件
    $('#chooseImg').on('change', function(event) {
        console.log(event.target.files) //选取的文件对象数组
        var name=event.target.value;
        var fileName = name.substring(name.lastIndexOf(".")+1).toLowerCase();
        var fileSize = 0;
        fileSize = event.target.files[0].size;
        console.log(fileSize)
        var size = fileSize / 1024;
        if(fileName != "jpg" && fileName != "png" && fileName != "mp4"){
            prompt("请选择jpg、png、mp4格式图片或视频上传！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return
        }
        else if(size>10000){
            prompt("文件不得大于10M！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return   //阻止submit提交
        }
        // 通过FileReader读取文件对象信息
        var reader = new FileReader()
        reader.onload = function(e) {
            var img = new Image()
            img.src = e.target.result //读取结果会转为base64数据格式
        }
        reader.readAsDataURL(event.target.files[0])

        let imageUrl = URL.createObjectURL(event.target.files[0])
        // const imgputstyle = document.getElementsByClassName("imgputstyle")[0]
        // imgputstyle.innerHtml = ``
        const chooseImgbtn = document.getElementsByClassName("chooseImgbtn")[1]
        chooseImgbtn.style.display = "none"
        if(fileName == "jpg" || fileName == "png"){
            const img2 = document.getElementById("img2")
            const photo = document.getElementsByClassName("photo")[1]
            photo.style.display = "block"
            img2.src = `${imageUrl}`
        }else if(fileName == "mp4"){
            const longVideo = document.getElementsByClassName("longVideo")[0]
            const longVi = document.getElementById("longVideo")
            longVideo.style.display = "block"
            longVi.src = `${imageUrl}`
        }

    })
})


// 删除照片
const imgDelete = document.getElementById("imgDelete")
imgDelete.onclick = function (){
    const chooseImage = document.getElementById("chooseImage")
    chooseImage.value = ""
    const chooseImgbtn = document.getElementsByClassName("chooseImgbtn")[0]
    chooseImgbtn.style.display = "flex"
    const img1 = document.getElementById("img1")
    const photo = document.getElementsByClassName("photo")[0]
    photo.style.display = "none"
    img1.src = ``
}

// 删除视频
const videoDelete = document.getElementById("videoDelete")
videoDelete.onclick = function (){
    const showVideo = document.getElementById("showVideo")
    showVideo.value = ""
    const chooseVideobtn = document.getElementsByClassName("chooseVideobtn")[0]
    chooseVideobtn.style.display = "flex"
    const img1 = document.getElementById("img1")
    const chooseVideo = document.getElementsByClassName("chooseVideo")[0]
    chooseVideo.style.display = "none"
    showVideo.src = ``
}

// 删除长文章中的照片
const longImgDelete = document.getElementById("longImgDelete")
const longVideoDelete = document.getElementById("longVideoDelete")
function a(btn){
    btn.onclick = function (){
        const chooseImg = document.getElementById("chooseImg")
        chooseImg.value = ""
        const chooseImgbtn = document.getElementsByClassName("chooseImgbtn")[1]
        chooseImgbtn.style.display = "flex"
        if(btn == longImgDelete){
            const img2 = document.getElementById("img2")
            const photo = document.getElementsByClassName("photo")[1]
            photo.style.display = "none"
            img2.src = ``
        }else if(btn == longVideoDelete){
            const longVideo = document.getElementsByClassName("longVideo")[0]
            const longVi = document.getElementById("longVideo")
            longVideo.style.display = "none"
            longVi.src = ``
        }
    }
}
a(longImgDelete)
a(longVideoDelete)


//过滤标签，空格
function setText(val) {
    if (val != null && val != "") {
        let re1 = new RegExp("<.+?>|&.+?;", "g"); //匹配html标签的正则表达式，"g"是搜索匹配多个符合的内容
        let msg = val.replace(re1, ""); //执行替换成空字符
        msg = msg.replace(/[\r\n]/g, ""); //去掉所有的换行符
        return msg //获文本文字内容的前100个字符
    }
}

for (let i = 0; i < truebtn.length; i++){
    truebtn[i].onclick = function (){
        const textTitle = document.getElementsByClassName("textTitle")[0].value
        if(textTitle != ""){
            document.getElementsByClassName("textTitle")[0].value = setText(textTitle)
        }
        const bodyInput = document.getElementById("bodyInput").value
        if(bodyInput != ""){
            document.getElementById("bodyInput").value = setText(bodyInput)
        }
        const textTag = document.getElementsByClassName("textTag")[0].value
        if(textTag != ""){
            document.getElementsByClassName("textTag")[0].value = setText(textTag)
        }
        const longTitle =  document.getElementsByClassName("longTitle")[0].value
        if(longTitle != ""){
            document.getElementsByClassName("longTitle")[0].value = setText(longTitle)
        }
        const longtextTab = document.getElementsByClassName("longtextTab")[0].value
        if(longtextTab != ""){
            document.getElementsByClassName("longtextTab")[0].value = setText(longtextTab)
        }
        const textInput = document.getElementById("textInput").value
        if(textInput != ""){
            document.getElementById("textInput").value = setText(textInput)
        }


    }
}

// 限制字数
function residualFigure(txt, residue, max){
    $(txt).on("keyup",function(){
        var content = $(txt).val().replace(/\s/g,''),//获取输入内容容器中的值
            len = content.length,//获取输入容器中值的长度
            residual_number = max - len;//最大输入限制的数值-获取输入容器中值的长度，得到改变剩余数字的值
        if(residual_number < 0){
            residual_number = 0;//防止剩余数字的值出现负数情况
        }
        //判断 若输入框里的内容长度大于给定限制的数值，则只保留给定限制的数值长度的内容
        if(len > max){
            $(txt).val(content.substring(0,max));
        }
        //更改剩余数字数值
        $(residue).text(residual_number);
    });
}
function resdual(){
    const editFill = document.getElementsByClassName("editFill")
    const titleNum = document.getElementsByClassName("titleNum")
    const bodyInput = document.getElementById("bodyInput")
    const textInput = document.getElementById("textInput")
    const textNum = document.getElementsByClassName("textNum")
    const tabNum = document.getElementsByClassName("tabNum")
    residualFigure(editFill[0], titleNum[0], 10)
    residualFigure(editFill[2], titleNum[1], 10)
    residualFigure(editFill[1], tabNum[0], 5)
    residualFigure(editFill[3], tabNum[1], 5)
    residualFigure(bodyInput, textNum[0], 1000)
    residualFigure(textInput, textNum[1], 1000)
}
resdual()

// 显示字数限制
// 文字标题
const textTitle = document.getElementsByClassName("textTitle")[0]
const titleWords = document.getElementsByClassName("titleWords")
textTitle.onfocus = function (){
    titleWords[0].style.display = "block"
}
textTitle.addEventListener('blur',function (){
    titleWords[0].style.display = "none"
})
// 文字内容
const textWords = document.getElementsByClassName("textWords")
bodyInput.onfocus = function (){
    textWords[0].style.display = "block"
}
bodyInput.addEventListener('blur',function (){
    textWords[0].style.display = "none"
})
// 标题
const textTag = document.getElementsByClassName("textTag")[0]
const tabWords = document.getElementsByClassName("tabWords")
textTag.onfocus = function (){
    tabWords[0].style.display = "block"
}
textTag.addEventListener('blur',function (){
    tabWords[0].style.display = "none"
})
//长文章
const longTitle = document.getElementsByClassName("longTitle")[0]
longTitle.onfocus = function (){
    titleWords[1].style.display = "block"
}
longTitle.addEventListener('blur',function (){
    titleWords[1].style.display = "none"
})
textInput.onfocus = function (){
    textWords[1].style.display = "block"
}
textInput.addEventListener('blur',function (){
    textWords[1].style.display = "none"
})
const longtextTab = document.getElementsByClassName("longtextTab")[0]
longtextTab.onfocus = function (){
    tabWords[0].style.display = "block"
}
longtextTab.addEventListener('blur',function (){
    tabWords[0].style.display = "none"
})