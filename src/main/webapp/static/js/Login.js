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
let waring = document.querySelector('.waring')
//注册页面返回登录
let newregsiter= document.querySelector('.newregsiter')
let biglogin= document.querySelector('.biglogin')
let NewuserBox= document.querySelector('.NewuserBox')
const newpassword = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[^]{6,10}$/


function ReturnLogin(){
    console.log(11);
    newregsiter.classList.add('hiddenbox')
    NewuserBox.classList.remove('absolute')
    biglogin.classList.remove('hiddenbox')
    coreloginbox.classList.add('absolute')


}
//验证码登录
let coretime =10;
let sendcore = document.querySelector('.sendcore')
console.log(sendcore);
let registercore;
function sendcode(){
    var requset = new XMLHttpRequest();
    requset.onreadystatechange = function(){
        if(requset.readyState == 4 && requset.status == 200){
            //请求成功后的操作

        }
    }
    var email = window.document.getElementById("email");
    var emailstr = email.value;
    /*这里的跳转时：url：192.168.85.37要跟Tomcat的自动登陆的网址一致，Tomcat默认时localhost*/
    requset.open("GET","http://10.102.203.251:8080/ForumSite_war_exploded/Login/sendConfirmCode?email=" + emailstr);
    requset.send();
    console.log(sendcore);
    clearInterval(registercore)
    sendcore.innerHTML= coretime+'s后重新发送'
    registercore=setInterval(function(){

        if(coretime >0){
            coretime --;
            sendcore.innerHTML= coretime+'s后重新发送'


        }else if(coretime ==0){
            coretime =10;
            clearInterval(registercore);
            sendcore.innerHTML = '发送验证码'
        }

    },1000)
}

//老用户密码登录
let passwordloginbotton =document.querySelector('.passwordloginbotton')
let passwordargee= document.querySelector('.passwordargee')
function PasswordLogin(){
    if(passwordargee.checked == false){
        waring.style.display= 'block'
        prompt('请先勾选服务协议',"white",'black','black')

    }


}
//新用户验证码登录
let coreargee = document.querySelector('.coreargee')
let coreloginbotton =document.querySelector('.coreloginbotton')
function Coreloign(){
    if(coreargee.checked == false){
        waring.style.display= 'block'
        prompt('请先勾选服务协议',"white",'black','black')

    } else {
        var logon = window.document.getElementById("coreloginbotton");
        logon.type="submit";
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
let NewUsernumber= document.querySelector('.NewUsernumber')
let NewUsercore= document.querySelector('.NewUsercore')
let NewUserrightemail= document.querySelector('.NewUserrightemail')

function NewUsernumberonblur(){
    let NewUsernumberValue = document.querySelector('.NewUsernumber').value
    if (NewUsernumberValue == null || NewUsernumberValue == '') {
        NewUsernumber.classList.add('ronblur')
        NewUserrightemail.innerHTML = '请输入邮箱'
    } else if (!regEmail.test(NewUsernumberValue)) {
        NewUserrightemail.innerHTML = '请输入正确的邮箱'
        NewUsernumber.classList.add('ronblur')
    }

}
function NewUsernumberonfocus(){
    NewUserrightemail.innerHTML = ''
    NewUsernumber.classList.remove('ronblur')

    NewUsernumber.classList.add('gonfocus')

}
let NewUserrightpassword = document.querySelector('.NewUserrightpassword')
function NewUsercoreonblur(){
    let NewUsercoreValue= document.querySelector('.NewUsercore').value

    if(NewUsercoreValue == null || NewUsercoreValue==''){
        NewUsercore.classList.remove('gonfocus')
        NewUsercore.classList.add('ronblur')
        NewUserrightpassword.innerHTML="请输入密码"


    }else if(!newpassword.test(NewUsercoreValue)){
        NewUserrightpassword.innerHTML="输入密码要求错误"


    }

}
function NewUsercoreonfocus(){
    NewUsercore.classList.add('gonfocus')
    NewUsercore.classList.remove('ronblur')
    NewUserrightpassword.innerHTML=""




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
    passwordcorerightemail.innerHTML =''

}
function passwordcoreonblur() {
    let passwordcoreValue = document.querySelector('.passwordcore').value

    if (passwordcoreValue == null || passwordcoreValue == '') {
        passwordcore.classList.add('ronblur')
        passwordcorerightemail.innerHTML ='请输入密码'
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
            let setcore;
            shuzi.innerHTML = time;

            clearInterval(setcore);
            setcore = setInterval(() => {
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


