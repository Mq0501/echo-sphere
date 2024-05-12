//confirm
function confirm(part,cue) {
    let pickOut = document.getElementsByClassName("pickOut")[0];
    let pickCen = document.getElementsByClassName("pickCen")[0];
    pickOut.style.display = "flex";
    let pickText = document.getElementsByClassName("pickText")[0];
    let pickCenter = document.getElementsByClassName("pickCenter")[0]
    pickText.innerHTML = part;
    if(cue == undefined){
        cue = ""
    }
    pickCenter.innerHTML = cue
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
// let btn = document.getElementsByClassName("btn")[0];
// btn.onclick = function(){
//     confirm("请选择?","一些提示").then(() => {
//         console.log(true)
//     })
//         .catch(function () {})
// }

function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}