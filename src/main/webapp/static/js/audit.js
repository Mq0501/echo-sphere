// 显示文章详情页
const original = document.getElementsByClassName("original")
const modalBox = document.getElementsByClassName("modalBox")[0]
for(let i = 0; i < original.length; i++){
    original[i].onclick = function (){
        modalBox.style.display = "block"
    }
}

// 隐藏文章详情页
const closeHandle = document.getElementsByClassName("closeHandle")[0]
closeHandle.onclick = function (){
    modalBox.style.display = "none"
}



