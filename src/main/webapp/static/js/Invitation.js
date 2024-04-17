let Unfold = document.querySelector('.Unfold');
let Fewer = document.querySelector('.Fewer')
let InvitationBox = document.querySelector('.InvitationBox')
let MainText = document.querySelector('.MainText')
let WriteText = document.querySelector('.WriteText')
let CollectInvitation = document.querySelector('.CollectInvitation')
let UpvoteInvitation = document.getElementById('UpvoteInvitation')
let InvitationText = document.querySelector('.InvitationText')
let RemarkBox = document.querySelector('.RemarkBox')
let Remark = document.querySelector('.Remark')

//帖子展开按钮
function Spread() {
    InvitationBox.style.height = "1000px";//+500
    InvitationText.style.height = '1000px'
    MainText.style.height = "900px";//+500
    WriteText.style.height = '840px'//+480
    Unfold.classList.add('none');
    Fewer.classList.remove('none');
}
//帖子收起按钮
function PutAway() {
    InvitationBox.style.height = "500px";
    InvitationText.style.height = '500px'
    MainText.style.height = "450px";
    WriteText.style.height = '360px'//+480
    Unfold.classList.remove('none');
    Fewer.classList.add('none');

}
//收藏
function Hoarding() {
    if (CollectInvitation.style.color == 'yellow') {
        CollectInvitation.style.color = 'black'
    } else {
        CollectInvitation.style.color = 'yellow'
    }
}
//点赞
function Like() {
    if (UpvoteInvitation.style.color == 'red') {
        UpvoteInvitation.style.color = 'black'
    } else {
        UpvoteInvitation.style.color = 'red'
    }
}
//打开评论页
function OpenRemark() {
    setTimeout(function () {

        RemarkBox.classList.remove('none');
        RemarkBox.classList.add('block');
    }, 100)




    setTimeout(function () {

        RemarkBox.style.height='600px'

    }, 200)




}
//查看更多评论
function MoreRemark() {
    let a= document.querySelector('.OtherRemarkBox')
    let OtherBig = document.querySelector('.OtherBig')
    let NewBoxHeight = RemarkBox.clientHeight;
    let NewRemarkHeight = Remark.clientHeight;
    RemarkBox.style.height = NewBoxHeight + 200 + 'px'
    Remark.style.height = NewRemarkHeight + 200 + 'px'
    OtherBig.appendChild(a)
}