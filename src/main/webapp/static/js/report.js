// 弹窗显示逻辑
function clickModal(){
    const lookButtons = document.querySelectorAll('.look');
    const modal = document.querySelector('.modal');
    const spanClose = document.querySelector('.close');

    lookButtons.forEach(function(lookBtn) {
        lookBtn.addEventListener('click', function() {
            modal.style.display = 'block';
        });
    });

    spanClose.addEventListener('click', function() {
        modal.style.display = 'none';
    });

    window.addEventListener('click', function(event) {
        if (event.target == modal) {
            modal.style.display = 'none';
        }
    });
}clickModal()
//处理弹窗
function clickHandle(){
    const handleButtons = document.querySelectorAll('.handOut');
    const modal = document.querySelector('.modalBox');
    const spanClose = document.querySelector('.closeHandle');

    handleButtons.forEach(function(handleBtn) {
        handleBtn.addEventListener('click', function() {
            modal.style.display = 'block';
        });
    });

    spanClose.addEventListener('click', function() {
        modal.style.display = 'none';
    });

    window.addEventListener('click', function(event) {
        if (event.target == modal) {
            modal.style.display = 'none';
        }
    });
}clickHandle()

//拒收举报处理
function rejectReport() {
    const rejectBtns = document.getElementsByClassName("reject");
    for(let i=0;i<=rejectBtns.length;i++){
        rejectBtns[i].onclick=function() {
            console.log(i);
            const messageId=rejectBtns[i].value;
            const pageNumber = document.querySelector('input[name="pageNumber"]').value;
            $.ajax({
                type: "DELETE",
                url: `http://localhost:8080/forumManager/refuseReportMessage?messageId=${messageId}&pageNumber=${pageNumber}`,
                data: {
                    messageId: messageId,
                    pageNumber: pageNumber
                },
                success: function (result) {
                    const listItem = rejectBtns[i].closest("li");
                    listItem.remove();
                },
                error: function (error) {

                }
            });
        }
    }
}

rejectReport();