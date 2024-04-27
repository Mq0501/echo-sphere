//修改个人信息弹窗
let information = document.getElementsByClassName("information")[0];
information.onclick = function () {
    let reviseInform = document.getElementsByClassName("reviseInform")[0]
    reviseInform.style.display = "block"
    let all = document.getElementsByTagName('body')[0]
    let perInformation = document.getElementsByClassName("perInformation")[0]
    all.onclick = function (e) {
        // console.log(e.target)
        if (reviseInform.style.display == "block") {
            let elem = e.target
            // 点击除个人信息外的地方隐藏修改盒子
            if (all && !perInformation.contains(elem)) {
                reviseInform.style.display = "none"
                prompt("信息尚未保存！", "#a94442", "#ebccd1", "#f2dede")
            }
            if (elem.className == "save") {
                prompt("修改成功！！", "#507a49", "#cfdcc3", "#e2efda");
                reviseInform.style.display = "none"
            }
            if (elem.className == "cancel") {
                prompt("修改失败！！", "#a94442", "#ebccd1", "#f2dede");
                reviseInform.style.display = "none"
            }
        }
    }
}

// 上传头像
const upBtn = document.getElementById("upBtn")
upBtn.onclick = function (){
    const loadImg = document.getElementById("loadImg")
    loadImg.click()
}

$(function() {
    // input选取文件后会触发change事件
    $('#loadImg').on('change', function(event) {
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
        }
        else if(size>10000){
            prompt("图片不得大于10M！", "#a94442", "#ebccd1", "#f2dede");
            event.target.value="";
            return   //阻止submit提交
        }
        // 通过FileReader读取文件对象信息
        var reader = new FileReader()
        reader.onload = function(e) {
            var img = new Image()
            img.src = e.target.result //读取结果会转为base64数据格式
            img.style.width = '200px'
            document.body.appendChild(img)
        }
        reader.readAsDataURL(event.target.files[0])

        let imageUrl = URL.createObjectURL(event.target.files[0])
        const headImg = document.getElementsByClassName("headImg")[0]
        headImg.src = `${imageUrl}`
    })
})

