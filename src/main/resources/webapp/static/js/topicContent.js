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