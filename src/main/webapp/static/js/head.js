// 搜索框
const searchVal = document.getElementById("searchVal")
searchVal.onclick= function(){
    const searchResult = document.getElementsByClassName("searchResult")[0]
    searchResult.style.display = "flex"
    setTimeout(function(){
        searchResult.style.width = "900px"
    },1)
    let all = document.getElementsByTagName('body')[0]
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
            let content = searchVal.value
            const relatedPeople = document.getElementsByClassName("relatedPeople")[0]
            const relatedArt = document.getElementsByClassName("relatedArt")[0]
            const searchName = document.getElementsByClassName("searchName")
            const peopleNav = document.getElementsByClassName("peopleNav")[0]
            const artNav = document.getElementsByClassName("artNav")[0]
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
                    peopleNav.innerHtml = ""
                    artNav.innerHTML = ""
                    console.log(date)
                    console.log(resultUser)
                    console.log(resultForums)
                    if(resultUser.length == ""){
                        peopleNav.innerHtml = "暂无搜索用户"
                    }else{
                        for(let i = 0; i < resultUser.length; i++){
                            peopleNav.innerHtml =peopleNav.innerHtml + `<div class="aPeople">
                                <img alt="${resultUser[i].vatar}">
                                <div class="peopleInform">
                                    <p class="peopleName">${resultUser[i].nickname}</p>
                                    <p class="peopleId">${resultUser[i].introduce}</p>
                                </div>
                            </div>`
                        }
                    }
                    if(resultForums == ""){
                        artNav.innerHTML = "暂无搜索文章"
                    }else{
                       for(let i = 0; i < resultForums.length; i++){
                           console.log(resultForums[i].textImgPath)
                           if(resultForums[i].textVideoPath != null){
                               artNav.innerHTML = artNav.innerHTML + `<div class="artNav">
                                <div class="peopleInform">
                                    <video class="peopleVideo" src="${resultForums[i].textVideoPath}"></video>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </div>`
                           }else if(resultForums[i].textImgPath != null){
                                   artNav.innerHTML = artNav.innerHTML + `<div class="artNav">
                                <img class="resultImg" src="${resultForums[i].textImgPath}">
                                <div class="peopleInform">
                                    <p class="resultText">${resultForums[i].text}</p>
                                    <p class="kindOftext">${resultForums[i].kindOfForumText}</p>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </div>`
                           }else if(resultForums[i].textImgPath == null){
                               artNav.innerHTML = artNav.innerHTML + `<div class="artNav">
                                <div class="peopleInform">
                                    <p class="resultText">${resultForums[i].text}</p>
                                    <p class="kindOftext">${resultForums[i].kindOfForumText}</p>
                                    <p class="putTime">${resultForums[i].putTime}</p>
                                </div>
                            </div>`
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

// 退出登录
const signOut = document.getElementsByClassName("signOut")[0]
signOut.onclick = function (){
    window.location.replace("/Login/LoginOut");
    $.ajax({
        url: `http://localhost:8080/Login/LoginOut`,
        type: "GET",
    })
}

