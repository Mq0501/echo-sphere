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

// 简介渲染
const fansUpdate = document.getElementsByClassName("fansUpdate")
for(let i = 0; i < fansUpdate.length; i++){
    if(fansUpdate[i].innerHTML == "undefined"){
        document.getElementsByClassName("fansUpdate")[i].innerHTML = ""
    }
}


// 移除粉丝
function removeFans(btn){
    let fansId = btn.value
    btn.onclick = function (){
        confirm("确定将其移除粉丝吗?").then(() => {
            $.ajax({
                url: `http://localhost:8080/follow/deleteFollowMe`,
                type: "GET",
                data: {
                    followedUserId: fansId,
                },
                success: function (result) {
                    prompt("移除成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    time()
                },
                error: function (error) {
                    console.log(error);
                },
            })
        })
            .catch(function () {})
    }
}

const removeFansBtn = document.getElementsByClassName("removeFans")
for(let i = 0; i < removeFansBtn.length; i++){
    removeFans(removeFansBtn[i])
}
function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
}

// 搜索粉丝
const searchBtn = document.getElementsByClassName("searchBtn")[0]
searchBtn.onclick = function (){
    let contentFans = setText(document.getElementById("searchFans").value)
    const fansAll = document.getElementsByClassName("fansAll")[0]
    const cxbox = document.getElementsByClassName("cxbox")[0]
    console.log(contentFans)
    if(contentFans != undefined && contentFans != ""){
        $.ajax({
            url: `http://localhost:8080/follow/queryFuzzyFollowMe`,
            type: "POST",
            data: {
                content: contentFans,
            },
            success: function (result) {
                console.log(result)
                let fansNav = result
                if(fansNav.length == 0){
                    prompt("暂无搜索粉丝！！", "#084298", "#b6d4fe", "#cfe2ff");
                }else{
                    fansAll.innerHTML = ""
                    cxbox.style.display = "none"
                    for(let i = 0; i < fansNav.length; i++){
                        if(fansNav[i].introduce == null){
                            fansNav[i].introduce = ""
                        }
                        fansAll.innerHTML = fansAll.innerHTML + `<div class="fansNav">
                    <a class="fansVatar" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${fansNav[i].id}"><img src="${fansNav[i].vatar}" alt="粉丝用户头像"></a>
                    <div class="fansText">
                        <a th:href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${fansNav[i].id}" class="fansName">${fansNav[i].nickname}</a>
                        <button class="removeFans" value="${fansNav[i].id}">移除粉丝</button>
                        <p class="fansUpdate">${fansNav[i].introduce}</p>
                    </div>
                </div>`
                    }
                }

            },
            error: function (error) {
                console.log(error);
            },
        })
    }else if(contentFans == undefined || contentFans == ""){
        prompt("请输入搜索内容！", "#a94442", "#ebccd1", "#f2dede");
    }
}

// 添加关注
const concernBtn = document.getElementsByClassName("concernBtn")
const fansUserId = document.getElementsByClassName("followedUserId")
for(let i = 0; i < concernBtn.length; i++){
    concernBtn[i].onclick = function (){
        let followedUserId = fansUserId[i].value
        $.ajax({
            url: `http://localhost:8080/follow/addFollow`,
            type: "GET",
            data: {
                followedUserId: followedUserId,
            },
            success: function (result) {
                prompt("添加关注成功！！", "#507a49", "#cfdcc3", "#e2efda");
                concernBtn[i].style.display = "none"
            },
            error: function (error) {
                console.log(error);
            },
        })
    }
}
