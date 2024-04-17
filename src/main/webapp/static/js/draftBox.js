let draftHead = document.getElementsByClassName("draftHead")[0];
draftHead.onclick = function (e){
    let headleft = document.getElementsByClassName("headleft")[0];
    let headright = document.getElementsByClassName("headright")[0];
    let elem = e.target;
    if(headleft.contains(elem)){
        headleft.style.color = "yellowgreen"
        headright.style.color = "#999"
    }
    if(headright.contains(elem)){
        headleft.style.color = "#999"
        headright.style.color = "yellowgreen"
    }
}