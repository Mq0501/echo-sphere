//点击对应li实现显示边框
function clickShow(clicked){
    const li=document.querySelectorAll(".navHeader li");
    li.forEach(item => {
        item.style.borderBottom = "none"; // 清除所有li的边框样式
    });
    clicked.style.borderBottom = "3px solid #1b9c35"; // 添加点击的li的边框样式
}
// 实现初始效果在第二个li上
document.addEventListener("DOMContentLoaded", function() {
    const secondLi = document.querySelector(".navHeader li:nth-child(2)");
    clickShow(secondLi); // 模拟点击第二个li元素
});

window.addEventListener('DOMContentLoaded', function() {
    var imgBoxes = document.querySelectorAll('.imgBox');

    imgBoxes.forEach(function(imgBox) {
        var containers = imgBox.querySelectorAll('.container');

        var allHidden = true;

        containers.forEach(function(container) {
            var img = container.querySelector('img');
            if (!img || !img.getAttribute('src')) {
                container.style.display = 'none';
            } else {
                allHidden = false;
            }
        });

        if (allHidden) {
            imgBox.style.display = 'none';
        }
    });
});

//滑动一定距离显示侧边栏
window.addEventListener('scroll', function () {
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 800) {
        returnbtn.style.opacity = "1"
    } else {
        returnbtn.style.opacity = "0"
    }
})

