//点击对应li实现显示边框
function clickShow(clicked){
    const li=document.querySelectorAll(".navHeader li");
    li.forEach(item => {
        item.style.borderBottom = "none"; // 清除所有li的边框样式
    });
    clicked.style.borderBottom = "3px solid #1b9c35"; // 添加点击的li的边框样式
}
// 实现初始效果在第三个li上
document.addEventListener("DOMContentLoaded", function() {
    const thirdLi = document.querySelector(".navHeader li:nth-child(3)");
    clickShow(thirdLi); // 模拟点击第三个li元素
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
    li[2].style.backgroundColor = "#ededef";
    li[2].querySelector("i").style.fontWeight = "bold";
    li[2].style.fontWeight = "bold";
}

// 初始调用clickLi函数
clickLi();

//输入框点击效果
function inputClick(){
// 获取输入框和按钮的元素
const searchInput = document.querySelector(".searchInput");
const searchButton = document.querySelector(".searchIcon");

// 给输入框添加点击事件处理函数
searchInput.addEventListener('click', function(){
    // 改变背景颜色为白色
  this.style.backgroundColor = "#ffffff";
  // 隐藏placeholder
  this.placeholder = "";
  searchButton.style.backgroundColor = "#ffffff";
});

// 监听整个文档的点击事件
document.addEventListener("click", function(event) {
  const targetElement = event.target;
  // 判断点击的元素是否是输入框或按钮
  const isInputOrButton = targetElement === searchInput || targetElement === searchButton;
  // 如果不是输入框或按钮，恢复原样
  if (!isInputOrButton) {
    searchInput.style.backgroundColor = "#e7e7e7";
    searchButton.style.backgroundColor = "#e7e7e7";
    searchInput.placeholder = "输入用户名称，查找关注的人";
  }
});
}
inputClick()