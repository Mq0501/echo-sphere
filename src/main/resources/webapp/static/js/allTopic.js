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


//无限滚动渲染话题
let pageNumber=2
let requestExecuted = false; // 标志来跟踪请求是否已经执行

function scrollTopic(){
    window.addEventListener('scroll',function (){
        let wScrollY = window.scrollY; // 当前滚动条的位置
        let wInnerH = window.innerHeight; // 设备窗口的高度
        let bScrollH = document.body.scrollHeight; // 滚动条总高度

        // 计算滚动条到底部的距离
        let distanceToBottom = bScrollH - (wScrollY + wInnerH);

        // 判断是否到达页面底部，这里使用一个阈值，例如10px
        if (distanceToBottom <= 10 && !requestExecuted) { // 确保请求未执行过
            $.ajax({
                type:"GET",
                url:'http://localhost:8080/UserTopic/selectAllTopicTwo',
                data:{
                    pageNumber:pageNumber
                },
                success:function(data){
                    const topicArr = data.list;
                    pageNumber++;
                    console.log(pageNumber)
                    for(let i=0;i<topicArr.length;i++){
                        let str = '';
                        str+=` <div class="everyTopic">
                    <a href="/topic/findOneTopic?topicId=${topicArr[i].id}">
                    <div class="topicDetails">
                        <p class="topictitle"><i class="iconfont">&#xeb47;</i><span>${topicArr[i].title}</span></p>
                        <div class="letter">${topicArr[i].introduce}</div>
                        <div class="imgThree">
                            <a href="/topic/findOneTopic?topicId=${topicArr[i].id}"><img src="${topicArr[i].imgs[0]}"></a>
                            <a href="/topic/findOneTopic?topicId=${topicArr[i].id}"><img src="${topicArr[i].imgs[1]}" class="mid"></a>
                            <a href="/topic/findOneTopic?topicId=${topicArr[i].id}"><img src="${topicArr[i].imgs[2]}"></a>
                        </div>
                    </div>
                    <div class="show">
                    <div class="createTime">${topicArr[i].createTime}</div>
                    <div class="datas">
                        <div class="join"><i class="iconfont icon-participant">&#xe620;</i><span class="joinNum">${topicArr[i].participate}</span>参与</div>
                        <div class="view"><i class="iconfont">&#xe68d;</i><span class="viewNum">${topicArr[i].viewVolume}</span>浏览</div>
                     </div>
                         <a href="/topic/findOneTopic?topicId=${topicArr[i].id}"><div class="look" value="${topicArr[i].id}">进入话题</div></a>
                    </div>
                    </a>
                </div>`
                        $('.Topic').append(str);
                    }
                    // 封装显示或隐藏超链接的逻辑
                    function toggleLinks(imgs, links) {
                        imgs.forEach((img, index) => {
                            if (img.getAttribute('src') === '' || img.getAttribute('src') === 'null') {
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
                    if(topicArr.length == 0){
                        prompt('暂时没有更多文章了~',"#a94442", "#ebccd1", "#f2dede");
                    }
                },
                error:function(){

                }
            })

            // 将请求标志设置为true，表示请求已经执行
            requestExecuted = true;

            // 增加页数
            pageNumber++;
        } else {
            // 如果请求已经执行过，不再执行请求
        }
    });
}

scrollTopic();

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


window.addEventListener('scroll', function () {
    let returnbtn = this.document.getElementsByClassName("return")[0];
    let h = window.pageYOffset
    if (h > 800) {
        returnbtn.style.opacity = "1"
    } else {
        returnbtn.style.opacity = "0"
    }
})