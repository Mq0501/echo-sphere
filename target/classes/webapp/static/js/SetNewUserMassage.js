
// 提示框

function prompt(part, color, borColor, bacColor) {
    let waring = document.getElementsByClassName("waring")[0];
    let alert = document.getElementsByClassName("alert")[0];
    waring.style.display='block';
    let timer;
    let time = 50;
    timer = setInterval(function () {
        time--;
        let waring = document.getElementsByClassName("waring")[0];
        let alert = document.getElementsByClassName("alert")[0];
        alert.innerHTML = part;
        alert.style.color = color;
        alert.style.borderColor = borColor;
        alert.style.backgroundColor = bacColor;
        waring.style.opacity = "1";
        waring.style.top = "5%";
        if (time == 0) {
            clearInterval(timer);
            waring.style.opacity = "0";
            waring.style.top = "0";
        }
    }, 20)
}
//提示框





let UserNameSet= document.querySelector('.UserNameSet')
function UserNameSetfocus(){
    UserNameSet.classList.add('g')
    UserNameSet.classList.remove('r')
    EmptyNameWaring.innerHTML = ''



}
let EmptyNameWaring = document.querySelector('.EmptyNameWaring')

function UserNameSetblur(){
    let UserNameSetValue = document.querySelector('.UserNameSet').value
    console.log(UserNameSetValue, UserNameSetValue==' ');

    if (UserNameSetValue == null || UserNameSetValue==''){
        EmptyNameWaring.innerHTML = '请输入昵称'
        UserNameSet.classList.remove('g')
        UserNameSet.classList.add('r')




    }

}
let EmptyGangerWaring = document.querySelector('.EmptyGangerWaring')
let Grils= document.getElementById('Grils')
let Boy =document.getElementById('Boy')
let Next = document.querySelector('.Next')
function SetUser(){
    let UserNameSetValue = document.querySelector('.UserNameSet').value
    if((Grils.checked == false && Boy.checked ==false)  && !UserNameSetValue ){
        EmptyGangerWaring.innerHTML = '请选择性别'
        UserNameSet.classList.remove('g')
        UserNameSet.classList.add('r')
        console.log(2222)
        EmptyNameWaring.innerHTML = '请输入昵称'


    }else if ((Grils.checked == true || Boy.checked ==true) && !UserNameSetValue ){
        UserNameSet.classList.remove('g')
        UserNameSet.classList.add('r')
        console.log(333)
        EmptyNameWaring.innerHTML = '请输入昵称'




    }
    else if (UserNameSetValue != null&& (Grils.checked == false  && Boy.checked ==false)){
        EmptyGangerWaring.innerHTML = '请选择性别'
        console.log(44444)
    }else{
        let Ccenterbox = document.getElementById('Ccenterbox')
        Ccenterbox.submit();
    }



}
function ClearText(){
    EmptyGangerWaring.innerHTML = ''

}