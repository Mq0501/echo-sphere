const userId = document.getElementsByClassName("userId")[0].value
const concernBtn = document.getElementsByClassName("concern")[0]
if(isFollow == "true"){
    concernBtn.innerHTML = "<i class=\"iconfont\">&#xe72c;</i>取消关注"
}
function confirm(part) {
    let pickOut = document.getElementsByClassName("pickOut")[0];
    let pickCen = document.getElementsByClassName("pickCen")[0];
    pickOut.style.display = "flex";
    let pickText = document.getElementsByClassName("pickText")[0];
    pickText.innerHTML = part;
    let timer = setInterval(function () {
        pickCen.style.opacity = "1";
        pickCen.style.top = "50px";
    }, 50)
    let p = new Promise((resolve, reject) => {
        let pickbtn = document.getElementsByClassName("pickbtn");
        pickbtn[0].onclick = function () {
            resolve();
            clearInterval(timer);
            pickCen.style.opacity = "0";
            pickCen.style.top = "0";
            pickOut.style.display = "none";
        };
        pickbtn[1].onclick = function () {
            reject();
            clearInterval(timer);
            pickCen.style.opacity = "0";
            pickCen.style.top = "0";
            pickOut.style.display = "none";
        };
    });
    return p;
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

const limitNum = document.getElementsByClassName("limitNum")[0]
const introduce = document.getElementById("introduce")
residualFigure(introduce, limitNum, 100)

// 提交修改信息
function jump(){
    const nickname = document.getElementById("nickname").value
    if(nickname == ""){
        prompt("用户昵称不得为空！！", "#a94442", "#ebccd1", "#f2dede");
        return false
    }else{
        return true
    }
}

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
                        time()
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
                    time()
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

