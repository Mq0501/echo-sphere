const userId = document.getElementsByClassName("userId")[0].value
const concernBtn = document.getElementsByClassName("concern")[0]
if(isFollow == "true"){
    concernBtn.innerHTML = "<i class=\"iconfont\">&#xe72c;</i>取消关注"
}

// 个人信息
const motto = document.getElementsByClassName("motto")[0]
if(motto.innerHTML == "undefined"){
    document.getElementsByClassName("motto")[0].innerHTML = ""
}

//过滤标签，空格
function setText(val) {
    if (val != null && val != "") {
        let re1 = new RegExp("<.+?>|&.+?;", "g"); //匹配html标签的正则表达式，"g"是搜索匹配多个符合的内容
        let msg = val.replace(re1, ""); //执行替换成空字符
        msg = msg.replace(/\s/g, ""); //去掉所有的空格（中文空格、英文空格都会被替换）
        msg = msg.replace(/[\r\n]/g, ""); //去掉所有的换行符
        return msg //获文本文字内容的前100个字符
    }
}

//修改个人信息弹窗
const perInformation = document.getElementById("perInformation")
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

// 渲染照片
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
        }
        reader.readAsDataURL(event.target.files[0])

        let imageUrl = URL.createObjectURL(event.target.files[0])
        const headImg = document.getElementsByClassName("headImg")[0]
        headImg.src = `${imageUrl}`
    })
})

const limitNum = document.getElementsByClassName("limitNum")[0]
const introduce = document.getElementById("introduce")
residualFigure(introduce, limitNum, 100)

// 提交修改信息
function jump(){
    const nickname = setText(document.getElementById("nickname").value)
    if(nickname == "" || nickname == undefined){
        prompt("用户昵称不得为空！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    }else{
        return true
    }
}

// 提交信息时标签过滤
const save = document.getElementsByClassName("save")[0]
save.onclick = function (){
    document.getElementById("introduce").value = setText(document.getElementById("introduce").value)
    document.getElementById("nickname").value = setText(document.getElementById("nickname").value)
}

// 删除帖子
function postDelete(){
    // 删除帖子
    const textDelete = document.getElementsByClassName("textDelete")
    const deleteId = document.getElementsByClassName("deleteId")
    for(let i = 0; i < textDelete.length; i++){
        textDelete[i].onclick = function(){
            confirm("确认删除该帖子?").then(() => {
                let forumId = deleteId[i].value
                $.ajax({
                    url: `http://localhost:8080/option/deleteForumSite`,
                    type: "POST",
                    data: {
                        HTMLname: 'PersonalCenter',
                        forumId: forumId,
                    },
                    success: function (result) {
                        prompt("删除成功！！", "#507a49", "#cfdcc3", "#e2efda");
                        time()
                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
            })
                .catch(function () {})
        }
        if(id != userId){
            perInformation.style.display = "none"
            for(let i = 0; i < textDelete.length; i++){
                textDelete[i].style.display = "none"
            }
        }
    }
}
postDelete()


// 添加关注
function concern(btn){
    btn.onclick = function (){
        let followedUserId = btn.value
        if(isFollow == "true"){
            confirm("确认取消关注该用户吗?").then(() => {
                $.ajax({
                    url: `http://localhost:8080/follow/deleteFollow`,
                    type: "GET",
                    data: {
                        followedUserId: followedUserId,
                    },
                    success: function (result) {
                        prompt("已取消关注！！", "#507a49", "#cfdcc3", "#e2efda");
                        btn.innerHTML = "<i class=\"iconfont\">&#xe60e;</i>添加关注"
                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
            })
                .catch(function () {})
        }else if(isFollow == "false"){
            $.ajax({
                url: `http://localhost:8080/follow/addFollow`,
                type: "GET",
                data: {
                    followedUserId: followedUserId,
                },
                success: function (result) {
                    prompt("添加关注成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    btn.innerHTML = "<i class=\"iconfont\">&#xe72c;</i>取消关注"
                },
                error: function (error) {
                    console.log(error);
                },
            })
        }
    }
}

if(id != userId) {
    concern(concernBtn)
}

function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
}

// 返回
const returnBtn = document.getElementsByClassName("returnBtn")
returnBtn[0].onclick = function (){
    window.history.back()
}

