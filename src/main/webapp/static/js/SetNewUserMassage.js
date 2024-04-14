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
    console.log(UserNameSetValue == null);
    if(Grils.checked == false && Boy.checked ==false  && UserNameSetValue == null){
        EmptyGangerWaring.innerHTML = '请选择性别'
        UserNameSet.classList.remove('g')
        UserNameSet.classList.add('r')

        EmptyGangerWaring.innerHTML = '请输入昵称'


    }else if (Grils.checked == true && Boy.checked ==true&&UserNameSetValue == null){
        UserNameSet.classList.remove('g')
        UserNameSet.classList.add('r')

        EmptyGangerWaring.innerHTML = '请输入昵称'




    }
    else if (UserNameSetValue != null&&Grils.checked == false && Boy.checked ==false){
        EmptyGangerWaring.innerHTML = '请选择性别'

    }


}
function ClearText(){
    EmptyGangerWaring.innerHTML = ''

}