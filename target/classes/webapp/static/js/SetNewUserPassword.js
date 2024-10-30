//监听input框
let restpasswordboxh = document.querySelector('.restpasswordbox')
const newpasswordh = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[^]{6,10}$/
let setemailh = document.querySelector('.setemail')
let shuzih = document.querySelector('.shuzi')
let ResetSuccessfulh = document.querySelector('.ResetSuccessful')
let setbottonh = document.querySelector('.setbotton')
setemailh.oninput = function () {
    let setemailvalue = document.querySelector('.setemail').value
    if (newpasswordh.test(setemailvalue)) {
        setbottonh.style.background = '#16dad1';
        //倒计时返回页面

        setbottonh.onclick = function () {
            let set= document.querySelector(('.set'))
            setTimeout(function (){
                set.submit();
            },3000)

            restpasswordboxh.style.display = 'none'
            ResetSuccessfulh.style.display = 'block'
            let time = 3;
            let setcore;
            shuzih.innerHTML = time;
            clearInterval(setcore);
            setcore = setInterval(() => {
                if (time > 0) {
                    time--;
                    shuzih.innerHTML = time;
                } else {
                    location.href = 'Login.html';
                }

            }, 1000);
        }

    } else {
        setbottonh.style.background = '#dcdcdc';
    }

}