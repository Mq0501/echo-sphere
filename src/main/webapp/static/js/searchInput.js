//搜索框
let searchText = document.getElementsByClassName("searchText")[0]
let personSearch = document.getElementsByClassName("personSearch")[0]
searchText.onclick = function () {
    searchText.style.display = "none"
    personSearch.style.display = "block"
    document.getElementsByClassName("personSearch")[0].focus();
    //点击除更多之外隐藏
    let all = document.getElementsByTagName('body')[0]
    all.onclick = function (e) {
        let search = document.getElementsByClassName("search")[0]
        let elem = e.target
        if (all && !search.contains(elem)) {
            searchText.style.display = ""
            personSearch.style.display = "none"
        }
    }
    // 搜索
    personSearch.onkeyup = function (event) {
        let e = event || window.event;
        if (e && e.keyCode == 13) { //回车键的键值为13
            let content = personSearch.value
            const personEssays = document.getElementsByClassName("personEssays")[0]
            $.ajax({
                url: `http://localhost:8080/select/fuzzyQueryOwnForums`,
                type: "POST",
                data: {
                    content: content,
                },
                success: function (date) {
                    personEssays.innerHTML = ""
                    let personResult = [];
                    personResult = date
                    console.log(date)
                    for(let i = 0; i < personResult.length; i++) {
                        if (personResult[i].textVideoPath != null) {
                            personEssays.innerHTML =personEssays.innerHTML + `<div class="personPost">
                <div class="category">
                    <div class="videoPost postCate"><i class="iconfont">&#xe62a;</i></div>
                    <div class="textDelete"><i class="iconfont">&#xe6a0;</i></div>
                    <button class="deleteId" value="${personResult[i].id}" style="display: none"></button>
                </div>
                <div class="postPart">
                    <div>
                        <video id="showVideo" src="${personResult[i].textVideoPath}" controls style="width: 300px; height: auto">
                            <source type="video/mp4">
                        </video>
                    </div>
                </div>
                <a class="postTime"><span>${personResult[i].putTime}</span></a>
            </div>`
                        } else if (personResult[i].text == null && personResult[i].textImgPath != null) {
                            personEssays.innerHTML =personEssays.innerHTML + `<div class="personPost">
                <div class="category">
                    <div class="imgPost postCate"><i class="iconfont">&#xe694;</i></div>
                    <div class="textDelete"><i class="iconfont">&#xe6a0;</i></div>
                    <button class="deleteId" value="${personResult[i].id}" style="display: none"></button>
                </div>
                <div class="postPart">
                    <div>
                        <img src="${personResult[i].textImgPath}" alt="帖子">
                    </div>
                </div>
                <a class="postTime"><span>${personResult[i].putTime}</span></a>
            </div>`
                        } else if (personResult[i].text != null && personResult[i].textsImgPath == null) {
                            personEssays.innerHTML =personEssays.innerHTML + `<div class="personPost">
                <div class="category">
                    <div class="textPost postCate"><i class="iconfont">&#xe60b;</i></div>
                    <div class="textDelete"><i class="iconfont">&#xe6a0;</i></div>
                    <button class="deleteId" value="${personResult[i].id}" style="display: none"></button>
                </div>
                <div class="postPart">
                    <h3>${personResult[i].textTitle}</h3>
                    <div>
                        <span>${personResult[i].text}</span>
                    </div>
                </div>
                <a class="postTime"><span>${personResult[i]}</span></a>
            </div>`
                        } else if (personResult[i].text == null && personResult[i].textsImgPath == null) {
                            personEssays.innerHTML =personEssays.innerHTML + `<div class="personPost">
                <div class="category">
                    <div class="textPost postCate"><i class="iconfont">&#xe60b;</i></div>
                    <div class="textDelete"><i class="iconfont">&#xe6a0;</i></div>
                    <button class="deleteId" value="${personResult[i].id}" style="display: none"></button>
                </div>
                <div class="postPart">
                    <h3>${personResult[i].textTitle}</h3>
                    <div>
                        <imgsrc="${personResult[i].textImgPath}" alt="帖子">
                        <span>${personResult[i].text}</span>
                    </div>
                </div>
                <a class="postTime"><span>${personResult[i]}</span></a>
            </div>`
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

// if(id == userId){
//     document.getElementsByClassName("sendMessage")[0].href = "@{/message/selectPrivateMessage?pageNumber=1}"
// }else{
//     document.getElementsByClassName("sendMessage")[0].href = "@{/message/sendPersonMessage}"
// }
