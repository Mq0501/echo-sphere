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
function search() {
    var seach = document.querySelector('.seach').value
    keywords = seach;
    $.ajax({
        url: "http://110.40.139.172:43120/course/getAllcourse",
        type: 'get',
        headers: {
            token
        },
        data: {
            offset: offset,
            size: size,
            keywords: keywords,
        },
        success: function (data) {
            if (data.userInfo.length != 0) {
                allcousersget(offset, size, keywords)
            } else {
                var body = $('body');

                $("tbody").remove();
                $(".cxbox").remove();
                var p = `<div id='nomessage'>暂无数据</div>`
                norepeatadd(p, body)
            }

        }
    })


}

//查询返回
function returnsearch() {
    keywords = ''
    var body = $('body');
    var cxbox = document.querySelector('.cxbox');
    console.log(cxbox, typeof (cxbox));
    $('#nomessage').remove()
    norepeatadd(cx, body)
    allcousersget(offset, size, keywords);
}



//按钮重置功能
function replacement() {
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
    if (event.checked == true) {
        for (var i = 0; i < chosebuttonarr.length; i++) {
            if (chosebuttonarr[i].checked == true) {
            }
            allchosebutton.checked = true;
        }
    }
}



//打开修改页面
function openamend(event) {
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
function del() {

}
//批量删除
function getalldel() {

}

// 修改操作
function amend(event) {
    var fss = document.getElementsByName('amendfs');
    for (var i = 0; i < fss.length; i++) {
        if (fss[i].checked)
            var fs = lbs[i].value;
    }
    var hfqk = document.getElementsByName('hfqk');
    for (var i = 0; i < hfqk.length; i++) {
        if (heqk[i].checked) {
            var hfqks = fss[i].value;
            if (hsqks == '正常') {
                hfqks = 0;

            } else if (hsqks == '违规') {
                hfqks = 1;

            }
        }
    }
    var coursename = document.getElementById('amendcoursename').value
    coursename = removeHTMLTag(coursename);
    let id = event.id

    $.ajax({
        url: "http://localhost:8080/forumManager/updateUserMessage",
        type: 'post',
        data: {
            id: id,
            isllegal: hfqks,
            nickname: coursename,
            sex:fs,

        },
        success: function (data) {
            let page = event.parentNode.id;

            prompt('修改成功','#6aab73','rgba(106, 171, 115,0.4)','#6aab73')
            location.herf='/forumManager/selectAllUser?pageNumber=' +page;


        },
        error: function (data) {
            console.log(data)
        }

    })

}


