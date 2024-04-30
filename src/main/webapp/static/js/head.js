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