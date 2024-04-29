let addbutton = document.querySelector('.addbutton')
let addbigbox = document.querySelector('.addbigbox')
let tianjia = document.querySelector('.tianjia')
let allchosebutton = document.getElementById('allchosebutton')
let chosebuttonarr = document.querySelectorAll('.chosebutton')
let xiugai = document.querySelector('.xiugai')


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




//删除一个人
function delone(event){
    let idonearr =[1];
    let p = event.parentNode.parentNode
    idonearr[0] =event.parentNode.previousElementSibling.previousElementSibling.previousElementSibling.previousElementSibling.id
    let page = event.id
    $.ajax({
        url:'http://localhost:8080/forumManager/deleteForum',
        type:'delete',
        data:{
           id:idonearr,

        },
        success:function (data){
            prompt('删除成功！',"#507a49", "#cfdcc3", "#e2efda");

            // p.remove()
            location.herf='/forumManager/queryAllowForum?pageNumber=' + page
        },
        error:function (data){
            console.log(data)
        }
    })

}
//批量删除
function getalldel(event) {
    let arr =[]
    let arrcheckarr = document.getElementsByName('chosebutton')
    for(let i = 0; i < arrcheckarr.length; i ++){
        if(arrcheckarr[i].checked== true){
            for(let j = 0; j <10; j ++){
                arr[j] = arrcheckarr[i].parentNode.parentNode.nextElementSibling.id
            }
        }
    }
    let page =event.previousElementSibling.id
    $.ajax({
        url:'http://localhost:8080/forumManager/deleteForum',
        type:'delete',
        data:{
            id:arr,

        },
        success:function (data){

            prompt('删除成功！',"#507a49", "#cfdcc3", "#e2efda");
            for(let i = 0; i < arrcheckarr.length; i ++){
                if(arrcheckarr[i].checked== true){
                   let p = arrcheckarr[i].parentNode.parentNode.parentNode
                    // p.remove()

                }
            }
            location.herf='/forumManager/queryAllowForum?pageNumber=' + page



        },
        error:function (data){
            console.log(data)
        }
    })

}



