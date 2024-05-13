//点击对应li实现显示边框
function clickShow(clicked){
    const li=document.querySelectorAll(".navHeader li");
    li.forEach(item => {
        item.style.borderBottom = "none"; // 清除所有li的边框样式
    });
    clicked.style.borderBottom = "3px solid #1b9c35"; // 添加点击的li的边框样式
}