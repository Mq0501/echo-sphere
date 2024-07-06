//过滤标签，空格
function setText(val) {
    if (val != null && val != "") {
        let re1 = new RegExp("<.+?>|&.+?;", "g"); //匹配html标签的正则表达式，"g"是搜索匹配多个符合的内容
        let msg = val.replace(re1, ""); //执行替换成空字符
        msg = msg.replace(/[\r\n]/g, ""); //去掉所有的换行符
        return msg //获文本文字内容的前100个字符
    }
}
// 搜索框
const searchVal = document.getElementById("searchVal")
searchVal.onclick= function(){
    const searchResult = document.getElementsByClassName("searchResult")[0]
    searchResult.style.display = "flex"
    setTimeout(function(){
        searchResult.style.width = "900px"
    },1)
    let all = document.getElementsByTagName('html')[0]
    all.onclick = function (e) {
        const searchBox = document.getElementsByClassName("searchBox")[0]
        let elem = e.target
        if (all && !searchBox.contains(elem)) {
            searchResult.style.display = "none"
            searchResult.style.width = "0"
        }
    }

    // 搜索
    searchVal.onkeyup = function (event) {
        let e = event || window.event;
        if (e && e.keyCode == 13) { //回车键的键值为13
            let content = setText(searchVal.value)
            if(content == "" || content == undefined){
                prompt("请输入搜索内容！！", "#a94442", "#ebccd1", "#f2dede");
            }else{
                const relatedPeople = document.getElementsByClassName("relatedPeople")[0]
                const relatedArt = document.getElementsByClassName("relatedArt")[0]
                const searchName = document.getElementsByClassName("searchName")
                const peopleNav = document.getElementsByClassName("peopleNav")[0]
                const artNavOut = document.getElementsByClassName("artNavOut")[0]
                searchName[0].innerHTML = `${content}`
                searchName[1].innerHTML = `${content}`
                $.ajax({
                    url: `http://localhost:8080/select/selectForumSiteAndUser`,
                    type: "POST",
                    data: {
                        content: content,
                    },
                    success: function (date) {
                        let resultUser = []
                        let resultForums = []
                        resultUser = date.users
                        resultForums = date.forums
                        peopleNav.innerHTML = ""
                        artNavOut.innerHTML = ""
                        console.log(date)
                        console.log(resultUser)
                        console.log(resultForums)
                        if(resultUser.length == ""){
                            peopleNav.innerHTML = "暂无搜索用户"
                        }else{
                            for(let i = 0; i < resultUser.length; i++){
                                let introduce = resultUser[i].introduce
                                if(introduce == null || introduce == "undefined"){
                                    introduce = ""
                                }
                                peopleNav.innerHTML =peopleNav.innerHTML + `<div class="aPeople">
                                <a class="peopleVat" href="http://localhost:8080/personalCenter/getSpecialUserMessage?userId=${resultUser[i].id}"><img src="${resultUser[i].vatar}"></a>
                                <div class="peopleInform">
                                    <p class="peopleName">${resultUser[i].nickname}</p>
                                    <p class="peopleId">${introduce}</p>
                                </div>
                            </div>`
                            }
                        }
                        if(resultForums == ""){
                            artNavOut.innerHTML = "暂无搜索文章"
                        }else{
                            for(let i = 0; i < resultForums.length; i++){
                                if(resultForums[i].textVideoPath != null){
                                    artNavOut.innerHTML = artNavOut.innerHTML + `<a class="artNav"  href="http://localhost:8080/select/getForumById?forumId=${resultForums[i].id}">
                                <div class="peopleInform">
                                    <div class="peovideo"><video class="peopleVideo" src="${resultForums[i].textVideoPath}"></video></div>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </a>`
                                }else if(resultForums[i].textImgPath != null){
                                    artNavOut.innerHTML = artNavOut.innerHTML + `<a class="artNav"  href="http://localhost:8080/select/getForumById?forumId=${resultForums[i].id}">
                                <div class="peopleImg"><img class="resultImg" src="${resultForums[i].textImgPath}"></div>
                                <div class="peopleInform">
                                    <p class="resultText">${resultForums[i].text}</p>
                                    <p class="kindOftext">${resultForums[i].kindOfForumText}</p>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </a>`
                                }else if(resultForums[i].textImgPath == null){
                                    artNavOut.innerHTML = artNavOut.innerHTML + `<a class="artNav" href="http://localhost:8080/select/getForumById?forumId=${resultForums[i].id}">
                                <div class="peopleInform">
                                    <p class="resultText">${resultForums[i].text}</p>
                                    <p class="kindOftext">${resultForums[i].kindOfForumText}</p>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </a>`
                                }
                            }
                        }


                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
            }

        }
    }
}

// 退出登录
const signOut = document.getElementsByClassName("signOut")[0]
signOut.onclick = function (){
    confirm("确定退出登录吗?").then(() => {
        window.location.replace("/Login/LoginOut");
        $.ajax({
            url: `http://localhost:8080/Login/LoginOut`,
            type: "GET",
        })
    })
        .catch(function () {})
}

