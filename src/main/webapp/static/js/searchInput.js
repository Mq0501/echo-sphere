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
}