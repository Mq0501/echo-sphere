function clickShow(clicked){
    const li=document.querySelectorAll(".navHeader li");
    li.forEach(item => {
        item.style.borderBottom = "none"; // 清除所有li的边框样式
    });
    clicked.style.borderBottom = "3px solid #1b9c35"; // 添加点击的li的边框样式
}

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

// 绑定事件
window.addEventListener('scroll', scrollTopic);

//无限滚动渲染话题
function scrollTopic(){
    window.addEventListener('scroll',function (){
        let pageNumber=2
        let wScrollY = window.scrollY;//当前滚动条的位置
        let wInnerH = window.innerHeight;//设备窗口的高度
        let bScrollY = document.body.scrollHeight;//滚动条总高度
        if (wScrollY + wInnerH >= bScrollY){
            console.log(222)
            $.ajax({
                type:"GET",
                url:'http://localhost:8080/UserTopic/selectAllTopicOne',
                data:{
                    pageNumber:pageNumber
                },
                success:function(data){
                    const topicArr = data.list;
                    console.log(topicArr)
                },
                error:function(){

                }
            })
        }
    })

 } scrollTopic()
