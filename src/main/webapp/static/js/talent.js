//点击对应li实现显示边框
function clickShow(clicked){
    const li=document.querySelectorAll(".navHeader li");
    li.forEach(item => {
        item.style.borderBottom = "none"; // 清除所有li的边框样式
    });
    clicked.style.borderBottom = "3px solid #1b9c35"; // 添加点击的li的边框样式
}
// 实现初始效果在第一个li上
document.addEventListener("DOMContentLoaded", function() {
    const thirdLi = document.querySelector(".navHeader li:nth-child(3)");
    clickShow(thirdLi); // 模拟点击第二个li元素
  });
//点击对应li实现显示边框
function clickLi(clicked){
    const li=document.querySelectorAll(".talentNav li");
    li.forEach(item =>{
        item.addEventListener("click", function(){
            // 移除所有li的背景颜色和字体图标加粗效果
            li.forEach(liItem => {
                liItem.style.backgroundColor = "";
                liItem.querySelector("i").style.fontWeight = "normal";
                liItem.style.fontWeight = "normal";
                 // 移除所有li的内容加粗效果
            });
            // 设置被点击的li的背景颜色和字体图标加粗效果
            this.style.backgroundColor = "#ededef";
            this.querySelector("i").style.fontWeight = "bold";
            this.style.fontWeight = "bold";
             // 设置被点击的li的内容加粗效果
        });
        // 添加hover效果
        item.addEventListener("mouseenter", function(){
            this.querySelector("i").style.fontWeight = "bold";
            this.style.fontWeight = "bold";
            // 鼠标移入时设置字体加粗
        });
        item.addEventListener("mouseleave", function(){
            // 如果当前li不是被点击的li，则移除加粗效果
            if (!this.style.backgroundColor) {
                this.style.fontWeight = "normal";
                this.querySelector("i").style.fontWeight = "normal";
            }
        });
    });
    // 初始时给第一个li设置效果
    li[0].style.backgroundColor = "#ededef";
    li[0].querySelector("i").style.fontWeight = "bold";
    li[0].style.fontWeight = "bold";
}

// 初始调用clickLi函数
clickLi();

// 达人模块侧边导航栏点击效果
function clickNav(){
    const li=document.querySelectorAll(".rightNav li");
    li.forEach(item =>{
        item.addEventListener("click", function(){
            // 移除所有li的背景颜色效果
            li.forEach(liItem => {
                liItem.style.backgroundColor = "";
            })
            // 设置被点击的li的背景颜色效果
            this.style.backgroundColor = "#b7b3b3";
        })
    })
}
clickNav();

//点击鲜花图标颜色改变
function clickColor() {
    // 初始化一个变量来跟踪当前被点击的图标
    let activeIcon = null;

    // 为每个图标添加事件监听器
    document.querySelectorAll('#icon').forEach(item => {
        item.addEventListener('click', function() {
            // 如果当前活跃的是这个图标，则移除活跃状态
            if (activeIcon === this) {
                activeIcon = null;
                this.style.color = 'rgb(246, 176, 201)'; // 恢复原始颜色
            } else {
                // 如果当前活跃的不是这个图标，则设置为活跃状态
                if (activeIcon) {
                    // 移除之前的活跃图标的活跃状态
                    activeIcon.style.color = 'rgb(246, 176, 201)';
                }
                activeIcon = this;
                this.style.color = 'rgb(217, 102, 140)'; // 设置颜色
            }
        });
    });
}
clickColor();