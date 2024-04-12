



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
const newpassword = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[^]{6,10}$/
const regEmail = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(\.[a-zA-Z0-9_-])+/

let waring = document.querySelector('.waring')
//注册页面返回登录
let newregsiter = document.querySelector('.newregsiter')
let biglogin = document.querySelector('.biglogin')
let NewuserBox = document.querySelector('.NewuserBox')


function ReturnLogin() {
    console.log(11);
    newregsiter.classList.add('hiddenbox')
    NewuserBox.classList.remove('absolute')
    biglogin.classList.remove('hiddenbox')
    coreloginbox.classList.add('absolute')


}
//验证码登录
let coretime = 60;
let sendcore = document.querySelector('.sendcore')
let registercore;
let coreform = document.querySelector('.core')
function sendcode() {
    // coreform.submit();
    clearInterval(registercore);
    sendcore.innerHTML = coretime + 's后重新发送'


    registercore = setInterval(function () {
        if (coretime > 0) {
            coretime--;
            sendcore.innerHTML = coretime + 's后重新发送'


        } else if (coretime == 0) {
            clearInterval(registercore);
            sendcore.innerHTML = '发送验证码'
            coretime = 60;


        }

    }, 1000)



}

//老用户密码登录
let passwordloginbotton = document.querySelector('.passwordloginbotton')
let passwordargee = document.querySelector('.passwordargee')
function PasswordLogin() {
    console.log(passwordnumber);
    let passwordnumberValue = document.querySelector('.passwordnumber').value
    let passwordcoreValue = document.querySelector('.passwordcore').value
    if (passwordargee.checked == false) {
        waring.style.display = 'block'
        prompt('请先勾选服务协议', "white", 'black', 'black')

    }else if (passwordnumberValue==null && passwordcoreValue ==null){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入密码"

    } else if(passwordnumberValue==null&&passwordcoreValue !=2){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入正确的密码"

    } else if(!newpassword.test(passwordnumberValue) && passwordcoreValue ==null){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入正确的邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入密码"
    } else if(!newpassword.test(passwordnumberValue) && passwordcoreValue !=2){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入正确的邮箱"
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入正确的密码"

    }else if(newpassword.test(passwordnumberValue) && passwordcoreValue == null){
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入密码"

    }else if(newpassword.test(passwordnumberValue) && passwordcoreValue != 2){
        passwordcore.classList.remove('gonfocus')
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = "请输入正确的密码"
    }else if(passwordcoreValue == 2 && passwordnumberValue == null){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入邮箱"
    }else if (passwordcoreValue == 2 && !newpassword.test(passwordnumberValue) ){
        passwordnumber.classList.remove('gonfocus')
        passwordnumber .classList.add('ronblur')
        passwordrightemail.innerHTML = "请输入正确的邮箱"
    }


}
//重置密码
let restcode;
let getrestcore = document.querySelector('.getrestcore');
function sendrestcode() {
    clearInterval(restcode);
    getrestcore.innerHTML = coretime + 's后重新发送'


    restcode = setInterval(function () {
        if (coretime > 0) {
            coretime--;
            getrestcore.innerHTML = coretime + 's后重新发送'


        } else if (coretime == 0) {
            clearInterval(registercore);
            getrestcore.innerHTML = '发送验证码'
            coretime = 60;


        }

    }, 1000)



}

//验证码登录
let emailnumber = document.querySelector('.emailnumber')
let corerightemail = document.querySelector('.corerightemail');
let emailcore = document.querySelector('.emailcore')

let coreargee = document.querySelector('.coreargee')
let coreloginbotton = document.querySelector('.coreloginbotton')
function Corelogin() {
    let emailnumberValue = document.querySelector('.emailnumber').value

    if (coreargee.checked == false) {
        console.log(document.querySelector('.emailnumber').value);
        waring.style.display = 'block'
        prompt('请先勾选服务协议', "white", 'black', 'black')
    } else if (document.querySelector('.emailnumber').value == null && document.querySelector('.emailcore').value==null) {
        emailnumber.classList.add('ronblur')
        corerightemail.innerHTML = '请输入邮箱'
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入验证码'

    } else if(document.querySelector('.emailcore').value==null && !regEmail.test(emailnumberValue)){
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入验证码'
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')


    }else if (document.querySelector('.emailnumber').value == null&&document.querySelector('.emailcore').value != 1){
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入正确的验证码'
        corerightemail.innerHTML = '请输入邮箱'
        emailnumber.classList.add('ronblur')
    }
    else if(!regEmail.test(emailnumberValue) && document.querySelector('.emailcore').value != 1){
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入正确的验证码'

    }else if(regEmail.test(emailnumberValue)&&document.querySelector('.emailcore').value==null){
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入验证码'
    }else if(regEmail.test(emailnumberValue)&&document.querySelector('.emailcore').value!=1){
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入正确的验证码'
    } else if (document.querySelector('.emailcore').value ==1&&document.querySelector('.emailnumber').value == null){
        corerightemail.innerHTML = '请输入邮箱'
        emailnumber.classList.add('ronblur')
    }else if (document.querySelector('.emailcore').value ==1&&!regEmail.test(emailnumberValue)){
        corerightemail.innerHTML = '请输入正确的邮箱'
        emailnumber.classList.add('ronblur')
    }
    else if (document.querySelector('.emailnumber').value == null) {
        emailnumber.classList.add('ronblur')
        corerightemail.innerHTML = '请输入正确的邮箱'
    } else  if (document.querySelector('.emailcore').value==null){
        emailcore.classList.add('ronblur')
        emailcore.style.color ='#ff6cae'
        emailcore.value = '请输入验证码'
    }


}



let passwordloginbox = document.querySelector('.passwordloginbox')
let coreloginbox = document.querySelector('.coreloginbox')
let passwordradiusbox = document.querySelector('.passwordradiusbox')
let coreradiusbox = document.querySelector('.coreradiusbox')
let centerbox = document.querySelector('.centerbox')
let findpassword = document.querySelector('.findpassword')
let coreloginRegister = document.querySelector('.coreloginRegister')
let passwordloginRegister = document.querySelector('.passwordloginRegister')
function passwordlogin() {
    centerbox.style.height = "68%";
    findpassword.style.display = 'block'
    coreradiusbox.style.display = 'none'
    coreloginRegister.classList.add('fontcolorgray')
    passwordloginRegister.classList.add('fontcolorblack')
    passwordradiusbox.style.display = 'block'
    passwordloginbox.classList.add('absolute')
    coreloginbox.classList.remove('absolute')
    coreradiusbox.classList.add('disabled')
}
function corelogin() {
    centerbox.style.height = "60%";
    findpassword.style.display = 'none'
    coreloginRegister.classList.remove('fontcolorgray')
    passwordloginRegister.classList.remove('fontcolorblack')
    passwordradiusbox.style.display = 'none'
    coreradiusbox.style.display = 'block'
    passwordloginbox.classList.remove('absolute')
    coreloginbox.classList.add('absolute')
    coreradiusbox.classList.remove('disabled');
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
    console.log(111);
    emailcore.classList.remove('ronblur')
    emailcore.classList.add('gonfocus')
    emailcore.style.color ='black'
    emailcore.value = ''
}
// function emailcoreonblur() {
//     // emailcore.classList.remove('gonfocus')
//     if(document.querySelector('.emailcore') == null){
//         emailcore.classList.remove('ronblur')
//         emailcore.classList.add('gonfocus')
//         emailcore.style.color ='black'
//         emailcore.value ='
//     }
// }
let NewUsernumber = document.querySelector('.NewUsernumber')
let NewUsercore = document.querySelector('.NewUsercore')
let NewUserrightemail = document.querySelector('.NewUserrightemail')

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
let NewUserrightpassword = document.querySelector('.NewUserrightpassword')
function NewUsercoreonblur() {
    let NewUsercoreValue = document.querySelector('.NewUsercore').value

    if (NewUsercoreValue == null || NewUsercoreValue == '') {
        NewUsercore.classList.remove('gonfocus')
        NewUsercore.classList.add('ronblur')
        NewUserrightpassword.innerHTML = "请输入密码"


    } else if (!newpassword.test(NewUsercoreValue)) {
        NewUserrightpassword.innerHTML = "输入密码要求错误"


    }

}
function NewUsercoreonfocus() {
    NewUsercore.classList.add('gonfocus')
    NewUsercore.classList.remove('ronblur')
    NewUserrightpassword.innerHTML = ""




}

//密码登录框样式
let passwordcore = document.querySelector('.passwordcore')
let passwordnumber = document.querySelector('.passwordnumber')
let passwordrightemail = document.querySelector('.passwordrightemail')
function passwordnumberonblur() {
    let passwordnumberValue = document.querySelector('.passwordnumber').value
    console.log(passwordnumberValue == null || passwordnumberValue == '');
    if (passwordnumberValue == null || passwordnumberValue == '') {
        passwordnumber.classList.add('ronblur')
        passwordrightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(passwordnumberValue)) {
        passwordrightemail.innerHTML = '请输入正确的邮箱'
        passwordnumber.classList.add('ronblur')
    }

}
function passwordnumberonfocus() {
    passwordnumber.classList.remove('ronblur')
    passwordnumber.classList.add('gonfocus')
    passwordrightemail.innerHTML = '';
}
let passwordcorerightemail = document.querySelector('.passwordcorerightemail')
function passwordcoreonfocus() {
    passwordcore.classList.add('gonfocus')
    passwordcore.classList.remove('ronblur')
    passwordcorerightemail.innerHTML = ''

}
function passwordcoreonblur() {
    let passwordcoreValue = document.querySelector('.passwordcore').value

    if (passwordcoreValue == null || passwordcoreValue == '') {
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML = '请输入密码'
    } else if (!newpassword.test(passwordcoreValue)) {
        passwordcorerightemail.innerHTML = '请输入正确的密码'
        passwordcore.classList.add('ronblur')
    }
}

//找回密码页

function corebotton() {
    location.href = 'findpassword.html';

}


//重置密码页
let restemail = document.querySelector('.restemail')
let restrightemail = document.querySelector('.restrightemail')
let restcore = document.querySelector('.restcore')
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
    restcore.classList.add('gonfocus')
}
function restcoreonblur() {
    restcore.classList.remove('gonfocus')
}
let toprest = document.querySelector('.toprest')
let topset = document.querySelector('.topset')
let restpasswordbox = document.querySelector('.restpasswordbox')
let setpasswordbox = document.querySelector('.setpasswordbox')
let restbotton = document.querySelector('.restbotton')
function restnextbotton() {
    toprest.style.display = 'none'
    topset.style.display = 'block'
    restpasswordbox.style.display = 'none'
    setpasswordbox.style.display = 'block'
}
let setemail = document.querySelector('.setemail')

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
        console.log(111);
        setbotton.style.background = '#16dad1';
        //倒计时返回页面

        setbotton.onclick = function () {
            setpasswordbox.style.display = 'none'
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


