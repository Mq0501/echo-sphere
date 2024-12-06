function clickMove() {
    const flexBlock = document.querySelector('.flex');
    const navLeft = document.querySelector('.navLeft');
    let isExpanded = false; // 标记.navLeft是否已扩展
    flexBlock.addEventListener('click', function () {
        // 判断是否已经展开过，如果是第一次点击，则应用样式并增加宽度
        if (!isExpanded) {
            applyStyles(); // 应用样式
            navLeft.style.width = '200px'; // 增加宽度
        } else {
            // 切换.navLeft的宽度
            if (navLeft.style.width === '200px') {
                navLeft.style.width = '100px';
                clearStyles(); // 清除样式
            } else {
                navLeft.style.width = '200px';
                applyStyles(); // 应用样式
            }
        }
        isExpanded = !isExpanded; // 更新展开状态
    });

    function applyStyles() {
        const liElements = document.querySelectorAll('.navLeft ul li');
        liElements.forEach(li => {
            li.style.flexDirection = 'row';
            li.style.justifyContent = 'flex-start';
        });

        const iconElements = document.querySelectorAll('.navLeft ul li i');
        iconElements.forEach(icon => {
            icon.style.fontSize = '18px';
            icon.style.margin = '0 25px 0 30px';
        });

        const spanElements = document.querySelectorAll('.navLeft ul li span');
        spanElements.forEach(span => {
            span.style.fontSize = '14px';
        });

        const firstChildLi = document.querySelector('.navLeft ul li:first-child');
        firstChildLi.style.justifyContent = 'flex-start';

        const firstChildSpan = document.querySelector('.navLeft ul li:first-child span');
        firstChildSpan.style.display = 'block';
        const navA = document.getElementsByClassName('navA')
        for(let i = 0; i < navA.length; i++){
            navA[i].style.flexDirection = "row"
        }
    }

    function clearStyles() {
        const liElements = document.querySelectorAll('.navLeft ul li');
        liElements.forEach(li => {
            li.style.flexDirection = '';
            li.style.justifyContent = '';
        });

        const iconElements = document.querySelectorAll('.navLeft ul li i');
        iconElements.forEach(icon => {
            icon.style.fontSize = '';
            icon.style.margin = '';
        });

        const spanElements = document.querySelectorAll('.navLeft ul li span');
        spanElements.forEach(span => {
            span.style.fontSize = '';
        });

        const firstChildLi = document.querySelector('.navLeft ul li:first-child');
        firstChildLi.style.justifyContent = '';

        const firstChildSpan = document.querySelector('.navLeft ul li:first-child span');
        firstChildSpan.style.display = '';
        const navA = document.getElementsByClassName('navA')
        for(let i = 0; i < navA.length; i++){
            navA[i].style.flexDirection = "column"
        }
    }
}
clickMove();

function logOut(){
    // 退出登录
    const logOut = document.getElementsByClassName("logOut")[0]
    logOut.onclick = function (){
        confirm("确定退出登录吗？").then(() => {
            window.location.replace("/Login/LoginOut");
            $.ajax({
                url: `http://localhost:8080/Login/LoginOut`,
                type: "GET",
            })
        })
            .catch(function () {})
    }
}logOut()
