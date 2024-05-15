function checkUserParticipation() {
    // 获取noUserParticipation盒子
    const noUserParticipationBox = document.querySelector('.noUserParticipation');

    // 获取ul盒子
    const ulBox = document.querySelector('.joinCon');

    // 获取ul盒子中的所有li元素
    const liElements = ulBox.getElementsByTagName('li');

    // 检查li元素的数量
    if (liElements.length === 0) {
        // 如果li元素为空，显示noUserParticipation盒子
        noUserParticipationBox.style.display = 'block';
    } else {
        // 否则，隐藏noUserParticipation盒子
        noUserParticipationBox.style.display = 'none';
    }
}

checkUserParticipation();

function toggleTopic() {
    var topicBox = document.querySelector('.postTopic');
    if (topicBox.style.display === 'none') {
        topicBox.style.display = 'block';
        slideDown(topicBox);
    } else {
        slideUp(topicBox, function() {
            topicBox.style.display = 'none';
        });
    }
}
function slideDown(element) {
    var height = 120; // 始终伸展到120px
    var duration = 300;
    var interval = 10;
    var step = height / (duration / interval);
    var currentHeight = 0;
    var timer = setInterval(function() {
        currentHeight += step;
        if (currentHeight >= height) {
            clearInterval(timer);
            element.style.height = height + 'px';
        } else {
            element.style.height = currentHeight + 'px';
        }
    }, interval);
}
function slideUp(element, callback) {
    var height = element.scrollHeight; // 获取当前实际高度
    var duration = 300;
    var interval = 10;
    var step = height / (duration / interval);
    var currentHeight = height;
    var timer = setInterval(function() {
        currentHeight -= step;
        if (currentHeight <= 0) {
            clearInterval(timer);
            element.style.height = '0';
            if (callback) callback();
        } else {
            element.style.height = currentHeight + 'px';
        }
    }, interval);
}