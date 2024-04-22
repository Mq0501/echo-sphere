let addbutton = document.querySelector('.addbutton')
let addbigbox = document.querySelector('.addbigbox')
let tianjia = document.querySelector('.tianjia')
let allchosebutton = document.getElementById('allchosebutton')
let chosebuttonarr = document.querySelectorAll('.chosebutton')
let xiugai = document.querySelector('.xiugai')







//批量删除
function getalldel() {
    let chosebuttonarr = document.querySelectorAll('.chosebutton')
    //   var messagearr=[];
    var checknutton = [];
    var rest = [];
    console.log(111);
    // confirmamends("确认删除所选的嘛？")
    for (var i = 0; i < chosebuttonarr.length; i++) {
        if (chosebuttonarr[i].checked == true) {
            checknutton.push(i);
        }
    }
    for (var i = 0; i < checknutton.length; i++) {
        rest.push(messagearr[checknutton[i]].id);
    }
    var a = rest.join(',')
    $.ajax({
        url: `http://110.40.139.172:43120/course/del?ids=${rest}`,
        type: 'delete',
        headers: { token },
        success: function (data) {
            console.log(data);
            keywords = ''
            allcousersget(offset, size, keywords)
        },
        error: function (data) {
            // console.log(data);
        }
    })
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
    console.log(cxbox,typeof(cxbox));
    $('#nomessage').remove()
    norepeatadd(cx, body)
    allcousersget(offset, size, keywords);
}



//按钮重置功能
function replacement() {
    var seach = document.querySelector('.seach')
    seach.value = " "

}

// 打开添加页面
function openadd() {
    tianjia.style.transition = 'all 2s linear';
    tianjia.style.display = 'block';
}
//关闭添加页面
function closeadd() {
    var tianjia = document.querySelector('.tianjia')
    tianjia.style.display = 'none'


}
//添加功能
let adds = () => {
    let LB = $('input:radio[name="lb"]:checked').get(0).nextSibling
    let lbtext = LB.nodeValue.trim() //漏点类型
    let FS = $('input:radio[name="fs"]:checked').get(0).nextSibling
    let fstext = FS.nodeValue.trim() //漏点类型
    var lbs = document.getElementsByName('lb');
    for (var i = 0; i < lbs.length; i++) {
        if (lbs[i].checked) var lba = lbs[i].value;

    }
    console.log(lba);

    var fss = document.getElementsByName('fs');
    for (var i = 0; i < fss.length; i++) {
        if (fss[i].checked) var fs = fss[i].value;
    }


    var fsarr = [0, 1]
    var lbarr = [1, 2, 3, 4]
    var coursename = document.getElementById('coursename').value
    coursename=removeHTMLTag(coursename);
    var coursetime = document.getElementById('coursetime').value
    coursetime=removeHTMLTag(coursetime);

    var classname = document.getElementById('classname').value
    classname=removeHTMLTag(classname);
    var des = document.getElementById('des').value
    des=removeHTMLTag(des);
    var classscore = document.getElementById('classscore').value
    classscore=removeHTMLTag(classscore);

    var adderror = document.querySelector('.adderror')
    if (fsarr.indexOf(Number(fs)) == -1 || lbarr.indexOf(Number(lba)) == -1 || coursename == null || coursetime == null || classname == null || des == null || classscore == null) {

        alertamend('请填写完整信息')
        console.log(fsarr.indexOf(Number(fs)) == -1, lbarr.indexOf(Number(lba)) == -1, coursename == null, coursetime == null, classname == null, des == null, classscore == null)
    } else {
        console.log(adderror)

        $.ajax({
            url: "http://110.40.139.172:43120/course/add",
            type: 'post',
            headers: { token },
            data: {
                courseName: coursename,
                category: lba,
                attentClassTime: coursetime,
                classRoom: classname,
                creditHour: classscore,
                assessmentMethod: fs,
                istructions: des,

            },
            success: function (data) {
                keywords =''
                allcousersget(offset, size, keywords);
            },
            error: function (data) {

            }
        })
    }
}
//添加后清空添加框
function emptyaddinput() {
    $("input").val("");
    var fss = document.getElementsByName('fs');
    for (var i = 0; i < fss.length; i++) {
        if (fss[i].checked == true) {
            fss[i].checked = false
        }
    }
    var lbs = document.getElementsByName('lb');
    for (var i = 0; i < lbs.length; i++) {
        if (lbs[i].checked == true) {
            lbs[i].checked = false
        }

    }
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

    // var tr = event.parentNode.parentNode
    // const eventid = event.id
    // $("#amendcoursename").attr('value', tr.cells[1].innerText)
    // var lbs = document.getElementsByName('amendlb');
    // switch (tr.cells[2].innerText) {
    //     case "公开课/任选课":
    //         lbs[0].checked = true
    //         break;
    //     case "公开课/必修课":
    //         lbs[1].checked = true
    //         break;
    //     case "专业课/必修课":
    //         lbs[2].checked = true
    //         break;
    //     case "实习":
    //         lbs[3].checked = true
    //         break;
    // }
    // var fss = document.getElementsByName('amendfs');
    // console.log(fss);
    // switch (tr.cells[6].innerText) {
    //     case "考查":
    //         fss[0].checked = true
    //         break;
    //     case "考试":
    //         fss[1].checked = true
    //         break;

    // }
    // $("#amendcoursetime").attr('value', tr.cells[3].innerText)
    // $("#amendclassname").attr('value', tr.cells[4].innerText)
    // $("#amendclassscore").attr('value', tr.cells[5].innerText)
    // $("#amenddes").attr('value', tr.cells[7].innerText)
    // const searchbuttonupdate = document.getElementById('searchbuttonupdate');
    // console.log(searchbutton);
    // searchbuttonupdate.onclick = function () {
    //     amend(eventid);
    // }
}
//关闭修改页面
let closeamend = () => {
    xiugai.style.display = 'none'
}
//删除一个人
function del(){

}
//批量删除
function getalldel() {
    let chosebuttonarr = document.querySelectorAll('.chosebutton')
    var checknutton = [];
    var rest = [];
    console.log(111);
    for (var i = 0; i < chosebuttonarr.length; i++) {
        if (chosebuttonarr[i].checked == true) {
            checknutton.push(i);
        }
    }
    for (var i = 0; i < checknutton.length; i++) {
        rest.push(messagearr[checknutton[i]].id);
    }
    var a = rest.join(',')
    $.ajax({
        url: `http://110.40.139.172:43120/course/del?ids=${rest}`,
        type: 'delete',
        headers: { token },
        success: function (data) {
            console.log(data);
            keywords = ''
            allcousersget(offset, size, keywords)

        },
        error: function (data) {
            // console.log(data)

        }
    })

}

// 修改操作
function amend(obj) {

    var lbs = document.getElementsByName('amendlb');
    for (var i = 0; i < lbs.length; i++) {
        if (lbs[i].checked)
            var lb = lbs[i].value;
    }
    var fss = document.getElementsByName('amendfs');
    for (var i = 0; i < fss.length; i++) {
        if (fss[i].checked)
            var fs = fss[i].value;
    }
    var coursename = document.getElementById('amendcoursename').value
    coursename=removeHTMLTag(coursename);
    var coursetime = document.getElementById('amendcoursetime').value
    coursetime=removeHTMLTag(coursetime);


    var classname = document.getElementById('amendclassname').value
    classname=removeHTMLTag(classname);

    var des = document.getElementById('amenddes').value
    des=removeHTMLTag(des);


    var classscore = document.getElementById('amendclassscore').value
    classscore=removeHTMLTag(classscore);

    $.ajax({
        url: "http://110.40.139.172:43120/course/changeInfo",
        type: 'post',
        headers: { token },
        data: {
            id: obj,
            courseName: coursename,
            category: lb,
            attentClassTime: coursetime,
            classRoom: classname,
            creditHour: classscore,
            assessmentMethod: fs,
            istructions: des,
        },
        success: function (data) {

            keywords=''
            allcousersget(offset, size, keywords);
            console.log(data);
            // $('#table1').remove(str)
            alertamend('修改成功')

            // searcher();
        },
        error: function (data) {
            console.log(data)
        }

    })

}


