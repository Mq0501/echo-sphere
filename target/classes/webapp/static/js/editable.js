const chooseFileBtn = document.getElementsByClassName("chooseFileBtn")[0]
const file = document.getElementById("file")
chooseFileBtn.onclick = function (){
    document.getElementById("file").name = "file"
    file.click()
}

// 渲染照片
$(function() {
    // input选取文件后会触发change事件
    $('#file').on('change', function(event) {
        let name=event.target.value;
        let fileName = name.substring(name.lastIndexOf(".")+1).toLowerCase();
        let fileSize = 0;
        fileSize = event.target.files[0].size;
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
        let reader = new FileReader()
        console.log(reader)
        reader.onload = function(e) {
            let img = new Image()
            img.src = e.target.result //读取结果会转为base64数据格式
        }
        reader.readAsDataURL(event.target.files[0])

        let imageUrl = URL.createObjectURL(event.target.files[0])
        const chooseFileInp = document.getElementsByClassName("chooseFileInp")[0]
        chooseFileInp.style.display = "none"
        if(fileName == "jpg" || fileName == "png"){
            const img2 = document.getElementById("img2")
            const photo = document.getElementsByClassName("photo")[0]
            photo.style.display = "block"
            img2.src = `${imageUrl}`
            document.getElementById("img").value = `${imageUrl}`
        }else if(fileName == "mp4"){
            const longVideo = document.getElementsByClassName("longVideo")[0]
            const longVi = document.getElementById("longVideo")
            longVideo.style.display = "block"
            longVi.src = `${imageUrl}`
            document.getElementById("video").value = `${imageUrl}`
        }

    })
})

// 删除长文章中的照片
const longImgDelete = document.getElementById("longImgDelete")
const longVideoDelete = document.getElementById("longVideoDelete")
const chooseFileInp = document.getElementsByClassName("chooseFileInp")[0]
const photo = document.getElementsByClassName("photo")[0]
const longVideo = document.getElementsByClassName("longVideo")[0]
const img = document.getElementById("img")
const video = document.getElementById("video")
function a(btn){
    btn.onclick = function (){
        chooseFileInp.style.display = "block"
        if(btn == longImgDelete){
            const img2 = document.getElementById("img2")
            photo.style.display = "none"
            img2.src = ``
            document.getElementById("img").value = ""
            document.getElementById("file").value = ""
            document.getElementById("file").name = "file"
        }else if(btn == longVideoDelete){
            const longVi = document.getElementById("longVideo")
            longVideo.style.display = "none"
            longVi.src = ``
            document.getElementById("video").value = ""
            document.getElementById("file").value = ""
            document.getElementById("file").name = "file"

        }
    }
}
a(longImgDelete)
a(longVideoDelete)

// 渲染显示图片或视频
if(img.value != ""){
    chooseFileInp.style.display = "none"
    photo.style.display = "block"
    longVideo.style.display = "none"
}
if(video.value != ""){
    chooseFileInp.style.display = "none"
    longVideo.style.display = "block"
    photo.style.display = "none"
}
if(img.value == "" && video.value == ""){
    chooseFileInp.style.display = "block"
    longVideo.style.display = "none"
    photo.style.display = "none"
}

// 限制字数
function residualFigure(txt, residue, max){
    $(txt).on("keyup",function(){
        let content = $(txt).val().replace(/\s/g,''),//获取输入内容容器中的值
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

const textNum = document.getElementsByClassName("textNum")
const titleNum = document.getElementsByClassName("titleNum")
const bodyInput = document.getElementById("bodyInput")
const titleInp = document.getElementsByClassName("titleInp")[0]
residualFigure(bodyInput, textNum[0], 1000)
residualFigure(titleInp, titleNum[0], 10)

// 出现草稿
const userDraft = document.getElementsByClassName("userDraft")[0]
const returnDraft = document.getElementsByClassName("returnDraft")[0]
userDraft.onclick = function (){
    returnDraft.style.display = "block"
    // 点其余地方隐藏
    let all = document.getElementsByTagName('body')[0]
    all.onclick = function (e) {
        let elem = e.target
        if (all && !userDraft.contains(elem)) {
            returnDraft.style.display = "none"
        }
    }
}

// 发布
function jump(){
    let file = document.getElementById("file").value
    let bodyInput = document.getElementById("bodyInput").value
    const pub = document.getElementById("pub")
    if(bodyInput == "" && video.value == "" && img.value == ""){
        prompt("请输入正文内容或选择文件！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    } else{
        pub.disabled = true
        return true
    }
}

// 跳转回页面
const isHTML = document.getElementsByClassName("isHTML")[0]
if(isHTML.value == "0"){
    document.getElementById("isToHTML").value = "0"
}else{
    document.getElementById("isToHTML").value = "1"
}



