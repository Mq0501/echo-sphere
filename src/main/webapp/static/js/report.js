// 查看弹窗显示逻辑
function clickModal() {
    const lookButtons = document.getElementsByClassName('look');
    const modals = document.getElementsByClassName('modal');
    const spanClose = document.querySelectorAll('.close');

    for (let i = 0; i < lookButtons.length; i++) {
        lookButtons[i].onclick = function () {
            modals[i].style.display = 'block';
        };

        spanClose[i].addEventListener('click', function() {
            modals[i].style.display = 'none';
        });

        window.addEventListener('click', function(event) {
            if (event.target == modals[i]) {
                modals[i].style.display = 'none';
            }
        });
    }
}clickModal()
//处理弹窗
function clickHandle(){
    const handleButtons = document.getElementsByClassName('handOut');
    const modal = document.getElementsByClassName('modalBox');
    const spanClose = document.querySelectorAll('.closeHandle');
    for (let i = 0; i < handleButtons.length; i++){
        handleButtons[i].onclick = function () {
            modal[i].style.display = 'block';
        };

        spanClose[i].addEventListener('click', function() {
            modal[i].style.display = 'none';
        });

        window.addEventListener('click', function(event) {
            if (event.target == modal[i]) {
                modal[i].style.display = 'none';
            }
        });
    }
}clickHandle()

//拒收举报处理
function rejectReport() {
    const rejectBtns = document.getElementsByClassName("reject");
    for(let i=0;i<rejectBtns.length;i++){
        rejectBtns[i].onclick = function() {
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
                    console.log(111)
                    window.location.reload();
                    console.log(222)
                },
                error: function (error) {

                }
            })
        }
    }
}
rejectReport();