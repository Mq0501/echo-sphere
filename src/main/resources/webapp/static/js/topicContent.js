// 检查用户是否参与话题
document.addEventListener('DOMContentLoaded', function() {
    const userList = document.getElementById('userList');

    if (userList.children.length === 0) {
        // 如果列表为空，添加文本节点
        const noUsersText = document.createElement('div');
        const textNode = document.createTextNode('暂无用户参与');
        noUsersText.appendChild(textNode);
        // 添加样式
        noUsersText.style.fontSize = '20px';
        noUsersText.style.fontWeight = 'bold';
        noUsersText.style.textAlign = 'center';
        userList.appendChild(noUsersText);
    }
});
// 切换话题展开/收起状态
function toggleTopic() {
    const topicBox = document.querySelector('.postTopic');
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