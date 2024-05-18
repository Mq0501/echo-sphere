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

function scrollHandler() {
    var scrollTop = window.pageYOffset || document.documentElement.scrollTop;
    var leftListHeight = document.querySelector('.leftList').offsetHeight;

    if (scrollTop > 300) {
        // 平滑滚动leftList
        var step = (scrollTop - 300) / 50; // 计算每次滚动的大小
        var currentPosition = document.querySelector('.leftList').style.transform;
        currentPosition = currentPosition ? parseFloat(currentPosition) : 0;

        // 累加当前位置
        document.querySelector('.leftList').style.transform = `translateY(${currentPosition + step}px)`;

        // 如果滚动的距离大于leftList的高度，则置顶
        if (scrollTop > leftListHeight) {
            document.querySelector('.leftList').style.transform = `translateY(0px)`;
        }
    } else {
        // 如果没有滚动到500px，则慢慢移回初始位置
        var step = (300 - scrollTop) / 50;
        document.querySelector('.leftList').style.transform = `translateY(-${step}px)`;
    }
}

//无限滚动渲染话题
let pageNumber=2
function scrollTopic(){
    window.addEventListener('scroll',function (){
        let wScrollY = window.scrollY;//当前滚动条的位置
        let wInnerH = window.innerHeight;//设备窗口的高度
        let bScrollY = document.body.scrollHeight;//滚动条总高度
        if (wScrollY + wInnerH >= (bScrollY-1)){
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
                    <div class="topicDetails">
                        <p class="topictitle"><i class="iconfont">&#xeb47;</i><span>${topicArr[i].title}</span></p>
                        <div class="letter">${topicArr[i].introduce}</div>
                        <div class="imgThree">
                            <a href=""><img src="${topicArr[i].imgs[0]}"></a>
                            <a href=""><img src="${topicArr[i].imgs[1]}" class="mid"></a>
                            <a href=""><img src="${topicArr[i].imgs[2]}"></a>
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
        }
    })

 } scrollTopic()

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
