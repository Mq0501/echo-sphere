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

//暂无发布帖子
function noPost(){
    const timeElement = document.getElementsByClassName('time');
    const reConElement = document.getElementsByClassName('reCon');
    for(let i=0;i<reConElement.length;i++){
        const value = reConElement[i].getAttribute('value');

        if (value === '') {
            reConElement[i].textContent = '暂无贴子发布';
        }
    }

}noPost()

//取消关注
function cancleFocus(){
    const followedUser=document.getElementsByClassName('cancle')
    for(let i=0;i<followedUser.length;i++){
        followedUser[i].onclick = function (){
            confirm("确定取消关注吗?").then(() => {
                const followedUserId=followedUser[i].getAttribute('value');
                console.log(followedUserId)
                $.ajax({
                    type:"GET",
                    url:'http://localhost:8080/follow/deleteFollow',
                    data:{
                        followedUserId:followedUserId
                    },
                    success:function (){
                        prompt("已取消关注！！", "#507a49", "#cfdcc3", "#e2efda");
                        time()
                    },
                    error:function(){

                    }
                })
            })
                .catch(function () {})

        }
    }

}cancleFocus()

//模糊查询我关注的人
function searchPeople(){
    //获取输入框的内容和搜索按钮
    const searchInput = document.querySelector('.searchInput');
    const searchButton=document.querySelector('.searchIcon')
    let peopleArr=[]
    searchButton.onclick = function (){
        const showUser=document.querySelector('.showUser')
        if (searchInput.value.trim() === '') {
            // 如果输入为空，显示错误信息
            showUser.style.display = 'block';
            showUser.textContent = '用户昵称不能为空，请重新输入';
            showUser.style.border = '0'; // 设置边框为0
            // showUser.style.padding = '10px'; // 添加内边距以增加可读性
            showUser.textContent = '用户昵称不能为空，请重新输入';
            showUser.style.fontSize = '14px'; // 设置字体大小
            showUser.style.color = 'red'; // 设置字体颜色
        } else {
            // 如果输入不为空，执行其他逻辑
            // 这里可以是AJAX请求或其他操作
            showUser.style.display = 'block';
            const content = searchInput.value.trim();
            console.log(content)
            $.ajax({
                type:"POST",
                url:'http://localhost:8080/follow/queryFuzzyMyFollowUser',
                data:{
                    content:content
                },
                success:function (data){
                    peopleArr=data
                    console.log(peopleArr)
                    for(let i=0;i<peopleArr.length;i++){
                        let str=''
                        str+=` <div class="user">
                           <a href="/personalCenter/getSpecialUserMessage?userId=${peopleArr[i].id}"><img src="${peopleArr[i].vatar}" alt="" /></a>
                           <div class="nickName">${peopleArr[i].nickname}</div>
                           <div class="cancleFocus"><i class="iconfont" title="取消关注">&#xe626;</i></div>
                       </div>`
                        $('.showUser').append(str);
                    }
                    function cancleFocus(){
                        const followedUser=document.getElementsByClassName('cancleFocus')
                        for(let i=0;i<followedUser.length;i++){
                            followedUser[i].onclick = function (){
                                confirm("确定取消关注吗?").then(() => {
                                    const followedUserId=followedUser[i].getAttribute('value');
                                    console.log(followedUserId)
                                    $.ajax({
                                        type:"GET",
                                        url:'http://localhost:8080/follow/deleteFollow',
                                        data:{
                                            followedUserId:followedUserId
                                        },
                                        success:function (){
                                            prompt("已取消关注！！", "#507a49", "#cfdcc3", "#e2efda");
                                            time()
                                        },
                                        error:function(){

                                        }
                                    })
                                })
                                    .catch(function () {})

                            }
                        }

                    }cancleFocus()
                    if (showUser.textContent.trim() === '') {
                        showUser.textContent = '未搜索到该关注用户';
                        showUser.style.border = '0'; // 设置边框为0
                        showUser.style.fontSize = '14px';
                        showUser.style.color = 'red';
                    }
                },
                error:function (){

                }
            })
            // 清空输入框内容
            searchInput.value = '';
            showUser.textContent =''
            showUser.style.border ='0.5px solid #b0afaf'
        }

    }

}searchPeople()

function time(){
    setTimeout(function (){
        window.location.reload();
    },1000)
}
function prompt(part, color, borColor, bacColor) {
    let waring = document.getElementsByClassName("waring")[0];
    let alert = document.getElementsByClassName("alert")[0];
    waring.style.display='block';
    let timer;
    let time = 50;
    timer = setInterval(function () {
        time--;
        let waring = document.getElementsByClassName("waring")[0];
        let alert = document.getElementsByClassName("alert")[0];
        alert.innerHTML = part;
        alert.style.color = color;
        alert.style.borderColor = borColor;
        alert.style.backgroundColor = bacColor;
        waring.style.opacity = "1";
        waring.style.top = "5%";
        if (time == 0) {
            clearInterval(timer);
            waring.style.opacity = "0";
            waring.style.top = "0";
        }
    }, 20)
}
function confirm(part) {
    let pickOut = document.getElementsByClassName("pickOut")[0];
    let pickCen = document.getElementsByClassName("pickCen")[0];
    pickOut.style.display = "flex";
    let pickText = document.getElementsByClassName("pickText")[0];
    pickText.innerHTML = part;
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