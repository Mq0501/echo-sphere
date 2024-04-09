let passwordloginbox = document.querySelector('.passwordloginbox')
let coreloginbox = document.querySelector('.coreloginbox')
let passwordradiusbox = document.querySelector('.passwordradiusbox')
let coreradiusbox = document.querySelector('.coreradiusbox')
let centerbox = document.querySelector('.centerbox')
let findpassword = document.querySelector('.findpassword')
let coreloginRegister = document.querySelector('.coreloginRegister')
let passwordloginRegister = document.querySelector('.passwordloginRegister')
function passwordlogin() {
    console.log(666);
    centerbox.style.height = "68%";
    findpassword.style.display = 'block'
    coreradiusbox.style.display = 'none'
    coreloginRegister.classList.add('fontcolorgray')
    passwordloginRegister.classList.add('fontcolorblack')
    passwordradiusbox.style.display = 'block'
    passwordloginbox.classList.add('absolute')
    coreloginbox.classList.remove('absolute')
    coreradiusbox.classList.add('disabled')
}passwordnumberonblur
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

let emailnumber = document.querySelector('.emailnumber')
let corerightemail = document.querySelector('.corerightemail');
let emailcore = document.querySelector('.emailcore')
const regEmail = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(\.[a-zA-Z0-9_-])+/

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
    emailcore.classList.add('gonfocus')
}
function emailcoreonblur() {
    emailcore.classList.remove('gonfocus')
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
function passwordcoreonfocus() {
    passwordcore.classList.add('gonfocus')
}
function passwordcoreonblur() {
    passwordcore.classList.remove('gonfocus')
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
const newpassword = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[^]{6,10}$/
function restnextbotton() {
    toprest.style.display = 'none'
    topset.style.display = 'block'
    restpasswordbox.style.display = 'none'
    setpasswordbox.style.display = 'block'
}
let setemail = document.querySelector('.setemail')

function setnewpassword(){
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
            shuzi.innerHTML = time;


            let set = setInterval(() => {
                if(time>0){
                    time --;
                    shuzi.innerHTML = time;



                }else{
                    location.href = 'Login.html';
                }

            }, 1000);




        }

    } else {
        setbotton.style.background = '#dcdcdc';
    }


}



