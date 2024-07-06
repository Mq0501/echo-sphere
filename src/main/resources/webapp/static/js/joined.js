document.addEventListener("DOMContentLoaded", function() {
    // 封装显示或隐藏超链接的逻辑
    function toggleLinks(imgs, links) {
        imgs.forEach((img, index) => {
            if (img.getAttribute('src') === '' || img.getAttribute('src') === null) {
                links[index].style.display = 'none';
            } else {
                links[index].style.display = 'inline';
            }
        });
    }

    // 获取所有的 imgThree 盒子
    const imgThreeBoxes = document.querySelectorAll('.imgThree');

    // 遍历每个 imgThree 盒子
    imgThreeBoxes.forEach(imgThree => {
        // 获取当前盒子内的所有图片元素和对应的超链接元素
        const imgs = imgThree.querySelectorAll('img');
        const links = imgThree.querySelectorAll('a');

        // 显示或隐藏超链接
        toggleLinks(imgs, links);

        // 检查当前盒子内是否所有图片路径为空或为 null
        const allNullOrBlank = Array.from(imgs).every(img => !img.getAttribute('src') || img.getAttribute('src') === 'null');

        // 如果所有图片路径为空或为 null，则隐藏当前盒子，否则显示
        if (allNullOrBlank) {
            imgThree.style.display = 'none';
        } else {
            imgThree.style.display = 'block';
        }
    });
});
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

//还没有参与话题
function noTopic(){
    const box=document.querySelector(".Topic")
    // 检查数据是否为空
    if (box.innerHTML.trim() === '') {
        box.innerHTML = '<span class="Letter" style="display: block; font-size: 30px; color: grey; font-weight: bold; text-align: center;margin-top:50px; margin-bottom: 70px;" >还没有参与过话题</span>';
    }
}noTopic()

window.addEventListener('scroll', function () {
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 800) {
        returnbtn.style.opacity = "1"
    } else {
        returnbtn.style.opacity = "0"
    }
})