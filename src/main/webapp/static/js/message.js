//用户私信框的删除事件
// function deleteMessage(){
//     //获取用户私信框和删除按钮
//     const deleteBtn=document.querySelectorAll("messDelete");
//     deleteBtn.addEventListener('click',function(){
//
//     })
// }deleteMessage()

//点击查看每个用户发来的私信
function checkMessage(){
    const checkBtn=document.querySelectorAll("total");


}checkMessage()
function dataConfirm(){
    const box=document.querySelector(".box")
    const pageQuery=document.querySelector(".pageQuery")
    // 检查数据是否为空
    if (box.innerHTML.trim() === '') {
        box.innerHTML = '<span class="Letter" style="display: block; font-size: 30px; color: grey; font-weight: bold; text-align: center;">暂时没有私信</span>';
        pageQuery.style.display = 'none';
    }
}dataConfirm()