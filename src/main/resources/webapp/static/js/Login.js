

//变量声明 UTF-8 测试
let emailnumber = document.querySelector('.emailnumber')
const newpassword = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[^]{6,10}$/
const regEmail = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(\.[a-zA-Z0-9_-])+/
let waring = document.querySelector('.waring')
let newregsiter = document.querySelector('.newregsiter')
let biglogin = document.querySelector('.biglogin')
let NewuserBox = document.querySelector('.NewuserBox')
let coretime = 60;
let sendcore = document.querySelector('.sendcore')
let registercore;
let coreform = document.querySelector('.core')
let passwordloginbotton = document.querySelector('.passwordloginbotton')
let passwordargee = document.querySelector('.passwordargee')
let restcode;
let getrestcore = document.querySelector('.getrestcore');
let corerightemail = document.querySelector('.corerightemail');
let emailcore = document.querySelector('.emailcore')
let coreloginbotton = document.querySelector('.coreloginbotton')
let passwordloginbox = document.querySelector('.passwordloginbox')
let coreloginbox = document.querySelector('.coreloginbox')
let passwordradiusbox = document.querySelector('.passwordradiusbox')
let coreradiusbox = document.querySelector('.coreradiusbox')
let centerbox = document.querySelector('.centerbox')
let findpassword = document.querySelector('.findpassword')
let coreloginRegister = document.querySelector('.coreloginRegister')
let passwordloginRegister = document.querySelector('.passwordloginRegister')
let NewUsernumber = document.querySelector('.NewUsernumber')
let NewUsercore = document.querySelector('.NewUsercore')
let NewUserrightemail = document.querySelector('.NewUserrightemail')
let NewUserrightpassword = document.querySelector('.NewUserrightpassword')
let passwordcore = document.querySelector('.passwordcore')
let passwordnumber = document.querySelector('.passwordnumber')
let passwordrightemail = document.querySelector('.passwordrightemail')
let passwordcorerightemail = document.querySelector('.passwordcorerightemail')
let toprest = document.querySelector('.toprest')
let topset = document.querySelector('.topset')
let restpasswordbox = document.querySelector('.restpasswordbox')
let setpasswordbox = document.querySelector('.setpasswordbox')
let restbotton = document.querySelector('.restbotton')
let setemail = document.querySelector('.setemail')
let restemail = document.querySelector('.restemail')
let restrightemail = document.querySelector('.restrightemail')
let restcore = document.querySelector('.restcore')





// 提示框

function prompt(part, color, borColor, bacColor) {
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


//注册页面返回登录



function ReturnLogin() {
    console.log(11);
    newregsiter.classList.add('hiddenbox')
    NewuserBox.classList.remove('absolute')
    biglogin.classList.remove('hiddenbox')
    coreloginbox.classList.add('absolute')


}
//验证码发送


function sendcode() {
    let sendcoreValue = document.querySelector('.sendcore').innerHTML
    let emailnumberValue = document.querySelector('.emailnumber').value
    if (emailnumberValue == null || emailnumberValue == '') {
        emailnumber.classList.add('ronblur')
        corerightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(emailnumberValue)) {
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
    } else if(sendcore.innerHTML != '获取验证码'){
        prompt("请勿重复发送验证码",'white','black','black');

    } else {
        $.ajax({
            url:"http://localhost:8080/Login/sendConfirmCode",
            type:'get',
            data:{
                email:emailnumberValue,
            },
            success:function(data){
                prompt("已发送验证码",'white','black','black');

                clearInterval(registercore);
                sendcore.innerHTML = coretime + 's后重新发送'
                registercore = setInterval(function () {
                    if (coretime > 0) {
                        coretime--;
                        sendcore.innerHTML = coretime + 's后重新发送'
                    } else if (coretime == 0) {
                        clearInterval(registercore);
                        sendcore.innerHTML = '获取验证码'
                        coretime = 60;
                    }
                }, 1000)

            },
            error:function(data){
                console.log(data)
            }
        })
    }



}

//老用户密码登录

function PasswordLoginUser() {
    console.log(passwordnumber);
    let passwordnumberValue = document.querySelector('.passwordnumber').value
    let passwordcoreValue = document.querySelector('.passwordcore').value
    if (passwordargee.checked == false) {
        waring.style.display = 'block'
        prompt('请先勾选服务协议', "white", 'black', 'black')

    }else if (!passwordnumberValue&& !passwordcoreValue){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入密码"

    } else if(!passwordnumberValue&&passwordcoreValue ){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入邮箱"


    } else if(!regEmail.test(passwordnumberValue) && !passwordcoreValue){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入正确的邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入密码"
    } else if(!regEmail.test(passwordnumberValue) && passwordcoreValue ){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入正确的邮箱"

    }else{
        var b = window.document.getElementsByClassName("password")
        b[0].submit();
        // $.ajax({
        //     url:"http://localhost:8080/Login/loginByEmailAndPassword",
        //     type:'get',
        //     data:{
        //         email:passwordnumberValue,
        //         password:passwordcoreValue,
        //     },
        //     success:function(data){
        //         if(data.check == 1){  //账号密码都正确
        //             //location.href = 'html/homePage.html';
        //         } else if (data.check == 0){  //账号错误
        //             console.log("账号错误")
        //         } else if (data.check == -1) {  //密码错误
        //             console.log("密码错误")
        //         }
        //     },
        //     error:function(data){
        //         console.log(data)
        //     }
        // })
    }
}


//重置密码

function sendrestcode() {
    let restpasswordcore;
    let getrestcore=document.querySelector('.getrestcore')
    let getrestcoreIn= document.querySelector('.getrestcore').innerHTML
    let restemailValue = document.querySelector('.restemail').value
    if(!restemailValue){
        restrightemail.innerHTML='请输入邮箱'
        restemail.classList.add('ronblur')

    }else if(!regEmail.test(restemailValue)) {
        restrightemail.innerHTML = '请输入正确的邮箱'
        restemail.classList.add('ronblur')

    }else if(getrestcoreIn != '获取验证码'){

    }

    else{
        $.ajax({
            url:"http://localhost:8080/Login/sendConfirmCode",
            type:'get',
            data:{
                email:restemailValue,
            },
            success:function(data){
                prompt("已发送验证码",'white','black','black');
                clearInterval(restpasswordcore);
                getrestcore.innerHTML = coretime + 's后重新发送'
                restpasswordcore= setInterval(function () {
                    if (coretime > 0) {
                        coretime--;
                        getrestcore.innerHTML = coretime + 's后重新发送'
                    } else if (coretime == 0) {
                        clearInterval(restpasswordcore);
                        getrestcore.innerHTML = '获取验证码'
                        coretime = 60;
                    }
                }, 1000)
            },
            error:function(data){
                console.log(data)
            }
        })


    }


}

//验证码登录


function Corelogin() {
    let coreargee = document.querySelector('.coreargee');

    let emailnumberValue = document.querySelector('.emailnumber').value;
    let coreValue = document.querySelector('.emailcore').value;
    if (coreargee.checked == false) {
        waring.style.display = 'block'
        prompt('请先勾选服务协议', "white", 'black', 'black')
    } else if (!emailnumberValue && !coreValue) {
        emailnumber.classList.add('ronblur')
        corerightemail.innerHTML = '请输入邮箱'
        emailcore.classList.remove('gonfocus')

        emailcore.classList.add('ronblur')
        emailcore.style.boxShadow='0px 0px 3px 1px pink'
        emailcore.style.border='solid 1px red'
        emailcore.style.color = '#ff6c93'

        emailcore.value = '请输入验证码'
    } else if (!emailnumberValue && coreValue) {
        corerightemail.innerHTML = '请输入邮箱'
        emailnumber.classList.add('ronblur')
    }else if (emailnumberValue && !coreValue) {
        emailcore.classList.remove('gonfocus')
        emailcore.style.boxShadow='0px 0px 3px 1px pink'
        emailcore.style.border='solid 1px red'
        emailcore.classList.add('ronblur')
        emailcore.style.color = '#ff6c93'
        emailcore.value = '请输入验证码'
    } else if (!regEmail.test(emailnumberValue) && !coreValue) {
        emailcore.classList.remove('gonfocus')

        emailcore.classList.add('ronblur')
        emailcore.style.color = '#ff6c93'
        emailcore.value = '请输入验证码'
        emailcore.style.boxShadow='0px 0px 3px 1px pink'
        emailcore.style.border='solid 1px red'
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
    }
    else if (!regEmail.test(emailnumberValue) && coreValue) {
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
    } else if(coreValue=='请输入验证码'){
        emailcore.classList.remove('gonfocus')
        emailcore.style.boxShadow='0px 0px 3px 1px pink'
        emailcore.style.border='solid 1px red'
        emailcore.classList.add('ronblur')
        emailcore.style.color = '#ff6c93'
        emailcore.value = '请输入验证码'

    }
    else {
        var a = window.document.getElementsByClassName("core")
        a[0].submit();
    }
}

function passwordlogin() {
    centerbox.style.height = "68%";//
    findpassword.style.display = 'block'//
    coreradiusbox.style.display = 'none'//
    coreloginRegister.style.color='#dadada'//
    passwordloginRegister.style.color='black'//
    passwordradiusbox.style.display = 'block'//
    passwordloginbox.style.display='block'//
    coreloginbox.style.display='none'
    // coreradiusbox.style.display='none'
}
function corelogin() {
    centerbox.style.height = "60%";
    findpassword.style.display = 'none'
    coreradiusbox.style.display = 'block'
    coreloginRegister.style.color='black'
    passwordloginRegister.style.color='#dadada'
    passwordradiusbox.style.display = 'none'
    passwordloginbox.style.display='none'
    coreloginbox.style.display='block'
    // coreradiusbox.style.display='block'
}


function emailnumberonblur() {
    let emailnumberValue = document.querySelector('.emailnumber').value
    console.log(emailnumberValue == null || emailnumberValue == '');
    if (emailnumberValue == null || emailnumberValue == '') {
        emailnumber.classList.add('ronblur')
        corerightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(emailnumberValue)) {
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
    }
}
function emailnumberonfocus() {
    emailnumber.classList.remove('ronblur')
    emailnumber.classList.add('gonfocus')
    corerightemail.innerHTML = '';
}
function emailcoreonfocus() {
    emailcore.classList.remove('ronblur')
    emailcore.classList.add('gonfocus')
    emailcore.style.boxShadow = '0px 0px 3px 1px #16dad1';
    emailcore.style.border = 'solid 1px #14c4bc';
    emailcore.style.color = 'black'
    emailcore.value = ''
}
// 验证码登录验证码框
// function emailcoreonblur() {
//     let emailcoreValue = document.querySelector('.emailcore').value
//     if(!emailcoreValue){
//         // emailcore.classList.add('ronblur')
//         // emailcore.classList.remove('gonfocus')
//         emailcore.style.boxShadow='0px 0px 3px 1px pink'
//         emailcore.style.border='solid 1px red'
//         emailcore.style.color = '#ff6c93'
//         emailcore.value = '请输入验证码'
//
//     }
// }

function NewUsernumberonblur() {
    let NewUsernumberValue = document.querySelector('.NewUsernumber').value
    if (NewUsernumberValue == null || NewUsernumberValue == '') {
        NewUsernumber.classList.add('ronblur')
        NewUserrightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(NewUsernumberValue)) {
        NewUserrightemail.innerHTML = '请输入正确的邮箱'
        NewUsernumber.classList.add('ronblur')
    }

}
function NewUsernumberonfocus() {
    NewUserrightemail.innerHTML = ''
    NewUsernumber.classList.remove('ronblur')

    NewUsernumber.classList.add('gonfocus')

}
function NewUsercoreonblur() {
    let NewUsercoreValue = document.querySelector('.NewUsercore').value

    if (NewUsercoreValue == null || NewUsercoreValue == '') {
        NewUsercore.classList.remove('gonfocus')
        NewUsercore.classList.add('ronblur')
        NewUsercore.style.boxShadow='0px 0px 3px 1px pink'
        NewUsercore.style.border='solid 1px #ff6cae'
        NewUserrightpassword.innerHTML = "请输入密码"


    }

}
function NewUsercoreonfocus() {
    NewUsercore.classList.add('gonfocus')
    NewUsercore.classList.remove('ronblur')
    NewUsercore.style.boxShadow='0px 0px 3px 1px #16dad1'
    NewUsercore.style.border='solid 1px #14c4bc'
    NewUserrightpassword.innerHTML = ""





}
// 用户注册
function NewUserRegister(){
    let NewUsernumberValue = document.querySelector('.NewUsernumber').value
    let NewUsercoreValue = document.querySelector('.NewUsercore').value
    if(!NewUsernumberValue &&!NewUsercoreValue){
        NewUsernumber.classlist.remove('gonfocus')
        NewUsernumber.classlist.add('ronblur')
        NewUserrightemail.innerHTML='请输入邮箱'

        NewUsercore.style.boxShadow='0px 0px 3px 1px pink'
        NewUsercore.style.border='solid 1px #ff6cae'
        NewUserrightpassword.innerHTML='请输入密码'

    }else if(NewUsernumberValue &&!NewUsercoreValue){
        NewUsercore.style.boxShadow='0px 0px 3px 1px pink'
        NewUsercore.style.border='solid 1px #ff6cae'
        NewUserrightpassword.innerHTML='请输入密码'

    }else if(!NewUsernumberValue &&NewUsercoreValue){
        NewUsernumber.classlist.remove('gonfocus')
        NewUsernumber.classlist.add('ronblur')
        NewUserrightemail.innerHTML='请输入邮箱'

    }else if(!regEmail.test(NewUsernumberValue)  &&!NewUsercoreValue){
        NewUsernumber.classlist.remove('gonfocus')
        NewUsernumber.classlist.add('ronblur')
        NewUserrightemail.innerHTML='邮箱格式输入错误'

        NewUsercore.style.boxShadow='0px 0px 3px 1px pink'
        NewUsercore.style.border='solid 1px #ff6cae'
        NewUserrightpassword.innerHTML='请输入密码'

    }else if(!regEmail.test(NewUsernumberValue)  &&NewUsercoreValue){
        NewUsernumber.classlist.remove('gonfocus')
        NewUsernumber.classlist.add('ronblur')
        NewUserrightemail.innerHTML='邮箱格式输入错误'
    }else{
        let Newuser = document.querySelector('.Newuser');
        Newuser.submit();
    }





























}

//密码登录框样式

function passwordnumberonblur() {
    let passwordnumberValue = document.querySelector('.passwordnumber').value
    console.log(passwordnumberValue == null || passwordnumberValue == '');
    if (passwordnumberValue == null || passwordnumberValue == '') {
        // 变成红色
        passwordnumber.style.boxShadow=' 0px 0px 3px 1px pink';
        passwordnumber.style.border=' solid 1px #ff6cae';


        passwordrightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(passwordnumberValue)) {
        passwordrightemail.innerHTML = '请输入正确的邮箱'
        // 变成红色
        passwordnumber.style.boxShadow=' 0px 0px 3px 1px pink';
        passwordnumber.style.border=' solid 1px #ff6cae';

    }

}
function passwordnumberonfocus() {
    passwordnumber.classList.remove('ronblur')
    passwordnumber.classList.add('gonfocus')
    //变成绿色
    passwordnumber.style.boxShadow = '0px 0px 3px 1px #16dad1';
    passwordnumber.style.border = 'solid 1px #14c4bc';
    passwordnumber.style.color = 'black'
    passwordrightemail.innerHTML = '';
}
function passwordcoreonfocus() {
    passwordcore.classList.add('gonfocus')
    passwordcore.classList.remove('ronblur')
    //变成绿色
    passwordcore.style.boxShadow = '0px 0px 3px 1px #16dad1';
    passwordcore.style.border = 'solid 1px #14c4bc';
    passwordcore.style.color = 'black'
    passwordcorerightemail.innerHTML = ''

}
function passwordcoreonblur() {
    let passwordcoreValue = document.querySelector('.passwordcore').value

    if (passwordcoreValue == null || passwordcoreValue == '') {
        passwordcore.style.boxShadow=' 0px 0px 3px 1px pink';
        passwordcore.style.border=' solid 1px #ff6cae';
        passwordcorerightemail.innerHTML = '请输入密码'
    }
}

//找回密码页

function corebotton() {
    location.href = 'html/FindPassword.html';

}


//重置密码页

function restemailonblur() {
    let restemailvalue = document.querySelector('.restemail').value

    if (restemailvalue == null || restemailvalue == '') {
        restemail.classList.add('ronblur')
        restrightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(restemailvalue)) {
        restrightemail.innerHTML = '请输入正确的邮箱'
        restemail.classList.add('ronblur')
    }

}
function restemailonfocus() {
    restemail.classList.remove('ronblur')
    restemail.classList.add('gonfocus')
    restrightemail.innerHTML = '';
}
function restcoreonfocus() {
    restcore.classList.remove('ronblur')
    restcore.classList.remove('red')
    restcore.classList.add('gonfocus')
    restcore.style.boxShadow='0px 0px 3px 1px #16dad1'
    restcore.style.color='black'
    restcore.value=''
}
function restcoreonblur() {
    restcore.classList.remove('gonfocus')
}

function restnextbotton() {
    let restemailValue = document.querySelector('.restemail').value;
    let restcoreValue = document.querySelector('.restcore').value;
   if (!restemailValue && !restcoreValue) {
       restemail.classList.add('ronblur')
        restrightemail.innerHTML = '请输入邮箱'
       restemail.classList.remove('gonfocus')
       restcore.classList.add('ronblur')
        // emailcore.style.boxShadow='0px 0px 3px 1px pink'
        // emailcore.style.border='solid 1px red'
       restcore.style.color = '#ff6c93'
       restcore.value = '请输入验证码'
    } else if (!restemailValue && restcoreValue) {
       restemail.classList.add('ronblur')
       restrightemail.innerHTML = '请输入邮箱'
       restemail.classList.remove('gonfocus')

   }else if (restemailValue && !restcoreValue) {
       restcore.classList.remove('gonfocus')
        // emailcore.style.boxShadow='0px 0px 3px 1px pink'
        // emailcore.style.border='solid 1px red'
       restcore.classList.add('ronblur')
       // emailcore.style.boxShadow='0px 0px 3px 1px pink'
       // emailcore.style.border='solid 1px red'
       restcore.style.color = '#ff6c93'
       restcore.value = '请输入验证码'
    } else if (!regEmail.test(restemailValue) && !restcoreValue) {
       restcore.classList.add('ronblur')
       // emailcore.style.boxShadow='0px 0px 3px 1px pink'
       // emailcore.style.border='solid 1px red'
       restcore.style.color = '#ff6c93'
       restcore.value = '请输入验证码'
        // emailcore.style.boxShadow='0px 0px 3px 1px pink'
        // emailcore.style.border='solid 1px red'
       restemail.classList.add('ronblur')
       restrightemail.innerHTML = '请输入正确的邮箱'
       restemail.classList.remove('gonfocus')
    }
    else if (!regEmail.test(restemailValue) && restcoreValue) {
       restemail.classList.add('ronblur')
       restrightemail.innerHTML = '请输入正确的邮箱'
       restemail.classList.remove('gonfocus')
    } else if(restcoreValue=='请输入验证码'){
       restcore.classList.add('ronblur')
       // emailcore.style.boxShadow='0px 0px 3px 1px pink'
       // emailcore.style.border='solid 1px red'
       restcore.style.color = '#ff6c93'
       restcore.value = '请输入验证码'
    }
    else {
       console.log(11111)
       let rest = document.querySelector('.rest')
       rest.submit();
    }
    // toprest.style.display = 'none'
    // topset.style.display = 'block'
    // restpasswordbox.style.display = 'none'
    // setpasswordbox.style.display = 'block'

}

function setnewpassword() {
    setemail.classList.add('gonfocus')


}


//监听input框

let shuzi = document.querySelector('.shuzi')
let ResetSuccessful = document.querySelector('.ResetSuccessful')
let setbotton = document.querySelector('.setbotton')
setemail.oninput = function () {
    let setemailvalue = document.querySelector('.setemail').value
    if (newpassword.test(setemailvalue)) {
        setbotton.style.background = '#16dad1';
        //倒计时返回页面

        setbotton.onclick = function () {
    let set= document.querySelector(('.set'))
            setTimeout(function (){
                set.submit();
            },3000)

            restpasswordbox.style.display = 'none'
            ResetSuccessful.style.display = 'block'
            let time = 3;
            let setcore;
            shuzi.innerHTML = time;
            clearInterval(setcore);
            setcore = setInterval(() => {
                if (time > 0) {
                    time--;
                    shuzi.innerHTML = time;
                } else {
                    location.href = 'Login.html';
                }

            }, 1000);
        }

    } else {
        setbotton.style.background = '#dcdcdc';
    }

}
//修改密码确定按钮


//点击切换图片
function ChangePicture(){

}