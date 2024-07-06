let addbutton = document.querySelector('.addbutton')
let addbigbox = document.querySelector('.addbigbox')
let tianjia = document.querySelector('.tianjia')
let allchosebutton = document.getElementById('allchosebutton')
let chosebuttonarr = document.querySelectorAll('.chosebutton')
let xiugai = document.querySelector('.xiugai')

//过滤标签
function removeHTMLTag(str) {
    str = str.replace(/<\/?[^>]*>/g,''); //去除HTML tag
    str = str.replace(/[ | ]*\n/g,'\n'); //去除行尾空白
    str = str.replace(/\n[\s| | ]*\r/g,'\n'); //去除多余空行

    return str;
}
//查询功能
let seachUserarr = []
let a =1
let none = '暂无数据'
function searchUser() {
    let nickName= document.querySelector('.seach').value

    if(!nickName){
        prompt("请输入查询信息",'white','black','black');

    }else{
        let tbody = document.querySelector('.tbody')

        tbody.innerHTML=''
        let Userstrs=''
        $.ajax({
            url:'http://localhost:8080/forumManager/fuzzyQuery',
            type:'get',
            data:{
                nickName:nickName,
                pageNumber:1,
            },
            success:function (data){
                seachUserarr = data.list
                console.log(data.list)
                if(seachUserarr.length==0){
                    let cxbox = document.querySelector('.cxbox')
                    cxbox.innerHTML=''

                    let Userstrs = `<div class="InvNone">${none}</div>`
                    $('.add').append(Userstrs)

                }else{
                    let cxbox = document.querySelector('.cxbox')
                    cxbox.innerHTML=''

                    for(let i =0; i <seachUserarr.length;i ++){
                        a ++
                        Userstrs  +=`<tr  >
                    <td>
                        <div class="chosebox" id="${seachUserarr[i].id}">
                            <input type="checkbox" name="chosebutton" class="chosebutton"
                                   onclick="onchosebutton(this); onerestchose(this)">
                        </div>

                    </td>
                    <td >${seachUserarr[i].nickname}</td>
                    <td >${seachUserarr[i].gender}</td>
                    <td >${seachUserarr[i].isIllegal}</td>
                    <td >${seachUserarr[i].email}</td>
                    <td class="amendbox">
                        <div class="amend" onclick="openamend(this)" id="${seachUserarr[i].id}">
                            <div class="Icon">
                                <svg t="1720225052644" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="7627" width="200" height="200">
                                    <path d="M684.202667 117.248c15.893333-15.872 42.154667-15.36 58.922666 1.408l90.517334 90.517333c16.661333 16.661333 17.344 42.986667 1.429333 58.922667l-445.653333 445.653333c-7.936 7.914667-23.104 16.746667-34.218667 19.776l-143.701333 39.253334c-21.909333 5.994667-35.114667-7.104-29.568-28.949334l37.248-146.773333c2.773333-10.944 11.562667-26.346667 19.392-34.176l445.653333-445.653333zM268.736 593.066667c-2.901333 2.901333-8.106667 12.074667-9.130667 16.021333l-29.12 114.773333 111.957334-30.570666c4.437333-1.216 13.632-6.549333 16.810666-9.728l445.653334-445.653334-90.517334-90.496-445.653333 445.653334zM682.794667 178.986667l90.517333 90.517333-30.186667 30.186667-90.496-90.517334 30.165334-30.165333z m-362.026667 362.048l90.496 90.517333-30.165333 30.165333-90.517334-90.496 30.165334-30.186666zM170.666667 874.666667c0-11.776 9.429333-21.333333 21.461333-21.333334h661.077333a21.333333 21.333333 0 1 1 0 42.666667H192.128A21.333333 21.333333 0 0 1 170.666667 874.666667z" fill="#ffffff" p-id="7628">

                                    </path></svg>
                            </div>
                            <div class="FunText">
                                &nbsp;修改
                            </div>

                        </div>
                        <div class="delect" onclick="delonei(this)" id="${data.pageNum}">
                            <div class="Icon">
                                <svg t="1720225157689" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8657" width="200" height="200">
                                    <path d="M202.666667 256h-42.666667a32 32 0 0 1 0-64h704a32 32 0 0 1 0 64H266.666667v565.333333a53.333333 53.333333 0 0 0 53.333333 53.333334h384a53.333333 53.333333 0 0 0 53.333333-53.333334V352a32 32 0 0 1 64 0v469.333333c0 64.8-52.533333 117.333333-117.333333 117.333334H320c-64.8 0-117.333333-52.533333-117.333333-117.333334V256z m224-106.666667a32 32 0 0 1 0-64h170.666666a32 32 0 0 1 0 64H426.666667z m-32 288a32 32 0 0 1 64 0v256a32 32 0 0 1-64 0V437.333333z m170.666666 0a32 32 0 0 1 64 0v256a32 32 0 0 1-64 0V437.333333z" fill="#ffffff" p-id="8658">

                                    </path></svg>
                            </div>
                            <div class="FunText">
                               &nbsp; 删除
                            </div>
                        </div>

                    </td>
                </tr>`
                    }
                    $('.tbody').append(Userstrs)
                }


            },
            error:function (data){
                console.log(data)
            }
        })


    }


}

//查询返回
function returnsearchUser() {
   location.reload()
}



//按钮重置功能
function replacementUser() {
    var seach = document.querySelector('.seach')
    seach.value = " "

}







// 全选
function allchose() {
    if (allchosebutton.checked == true) {
        for (var i = 0; i < chosebuttonarr.length; i++) {
            chosebuttonarr[i].checked = true;
        }
    }
}

//全不选
function restallchose() {
    if (allchosebutton.checked == false) {
        for (var i = 0; i < chosebuttonarr.length; i++) {
            chosebuttonarr[i].checked = false;
        }
    }

}
// 反选
function onerestchose(event) {
    if (event.checked == false) {
        allchosebutton.checked = false;
    }
}
function onchosebutton(event) {
    let count = 0;
    while (count <= 5) {
        if (chosebuttonarr[count].checked == true) {
            count++
            if (count == 5) {
                count = 6
                allchosebutton.checked = true;
            }
        } else {
            allchosebutton.checked = false;
            break;
        }
    }
}



//打开修改页面
let amendid ;
function openamend(event) {
     amendid = event.id
    xiugai.style.transition = 'all 2s linear';
    xiugai.style.display = 'block'

    var tr = event.parentNode.parentNode
    // const eventid = event.id
    $("#amendcoursename").attr('value', tr.cells[1].innerText)
    var fss = document.getElementsByName('amendfs');
    switch (tr.cells[2].innerText) {
        case "女":
            fss[0].checked = true
            break;
        case "男":
            fss[1].checked = true
            break;
    }
    var hfqk = document.getElementsByName('hfqk');
    switch (tr.cells[3].innerText) {
        case "正常":
            hfqk[0].checked = true
            break;
        case "违规":
            hfqk[1].checked = true
            break;

    }


}
//关闭修改页面
let closeamend = () => {
    xiugai.style.display = 'none'
}
//删除一个人
function delonei(event) {
    confirm('确认删除吗？').then(() =>{
        let idonearr =[1];
        let p = event.parentNode.parentNode
        idonearr[0] =event.previousElementSibling.id
        let page = event.id
        $.ajax({
            url:'http://localhost:8080/forumManager/deleteUser',
            type:'POST',
            data:{
                id:idonearr,

            },
            success:function (data){
                console.log(idonearr)
                prompt('删除成功！',"#507a49", "#cfdcc3", "#e2efda");
                let timerInvitation=setTimeout(function (){
                    // console.log(11111)
                    location.href='http://localhost:8080/forumManager/selectAllUser?pageNumber=' + page
                    clearInterval(timerInvitation)

                },1500)
            },
            error:function (data){
                console.log(data)
            }
        })

    })
        .catch(function (){

        })

}
//批量删除
function getalldelUser(event) {
    confirm("确认删除吗？").then(() =>{
        let k =0;
        let arr =[]
        let arrcheckarr = document.getElementsByName('chosebutton')
        for(let i = 0; i < arrcheckarr.length; i ++){
            if(arrcheckarr[i].checked== true){
                let j =k;
                arr[j] = arrcheckarr[i].parentNode.id
                k ++

            }
        }
        let page =event.previousElementSibling.id
        console.log(page)

        $.ajax({
            url:'http://localhost:8080/forumManager/deleteUser',
            type:'POST',
            data:{
                id:arr,

            },
            success:function (data){
                console.log(arr)
                prompt('删除成功！',"#507a49", "#cfdcc3", "#e2efda");
                let timerInvitation=setTimeout(function (){
                    // console.log(11111)
                    location.href='http://localhost:8080/forumManager/selectAllUser?pageNumber=' +page;
                    clearInterval(timerInvitation)

                },1500)


            },
            error:function (data){
                console.log(data)
            }
        })

    })
        .catch(function (){})

}

// 修改操作
function amend(event) {
    var fss = document.getElementsByName('amendfs');
    for (var i = 0; i < fss.length; i++) {
        if (fss[i].checked)
            var fs = fss[i].value;
    }
    var hfqk = document.getElementsByName('hfqk');
    for (var i = 0; i < hfqk.length; i++) {
        if (hfqk[i].checked) {
            var hfqks = hfqk[i].value;
            if (hfqks == '正常') {
                hfqks = 0;

            } else if (hfqks == '违规') {
                hfqks = 1;

            }
        }
    }
    var coursename = document.getElementById('amendcoursename').value
    coursename = removeHTMLTag(coursename);
    console.log(amendid,hfqks,coursename,fs)
    $.ajax({
        url: "http://localhost:8080/forumManager/updateUserMessage",
        type: 'post',
        data: {
            id: amendid,
            isllegal: hfqks,
            nickname: coursename,
            sex:fs,

        },
        success: function (data) {
            let page = event.parentNode.id;
            xiugai.style.display = 'none'
            console.log(page)
            prompt("修改成功！","#507a49", "#cfdcc3", "#e2efda");

            let timerInvitation=setTimeout(function (){
                // console.log(11111)
                location.href='http://localhost:8080/forumManager/selectAllUser?pageNumber=' +page;
                clearInterval(timerInvitation)

            },1500)




        },
        error: function (data) {
            console.log(data)
        }

    })

}


