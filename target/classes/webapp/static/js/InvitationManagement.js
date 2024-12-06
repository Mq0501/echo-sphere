let addbutton = document.querySelector('.addbutton')
let addbigbox = document.querySelector('.addbigbox')
let tianjia = document.querySelector('.tianjia')
let allchosebutton = document.getElementById('allchosebutton')
let chosebuttonarr = document.querySelectorAll('.chosebutton')
let xiugai = document.querySelector('.xiugai')


//查询功能
let seacgArr = []
let none = '暂无数据'
function search(event) {
    let content=document.querySelector('.seach').value

    if(!content){
        prompt("请输入查询信息",'white','black','black');

    }else{
        let tbody = document.querySelector('.tbody')
        let seachstrs =''
        let sta =0;
        let pageNumber=event.id
        tbody.innerHTML=''

        $.ajax({
            url:"http://localhost:8080/forumManager/fuzzySelectForum",
            type:'post',
            data:{
                content:content,
                pageNumber:1,
            },
            success:function (data){


                seacgArr= data.list
                if(seacgArr.length==0){
                    let cxbox =document.querySelector('.cxbox')
                    cxbox.innerHTML=''
                    let strsa = `<div class="InvNone">${none}</div>`
                    $('.add').append(strsa)

                }else{
                    let cxbox =document.querySelector('.cxbox')
                    cxbox.innerHTML=''
                    console.log(seacgArr)
                    for(let i =0; i <seacgArr.length;i ++){
                        sta++
                        seachstrs +=`  <tr  >
                <td >
                    <div class="chosebox">
                        <input type="checkbox" name="chosebutton" class="chosebutton"
                               onclick="onchosebutton(this); onerestchose(this)">
                    </div>

                </td>
                <td id = "${seacgArr[i].id}" >${sta}</td>
                <td >${seacgArr[i].kindOfForumText}</td>
                <td >${seacgArr[i].textTitle}</td>
                <td >${seacgArr[i].putTime}</td>
                <td class="amendbox">

                    <div class="delect" onclick="delone(this)"  th:id="${data.pageNum}"> <div class="Icon">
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
                    $('.tbody').append(seachstrs)



                }


            },
            error:function (data){
                console.log(data)
            }
        })

    }


}

//查询返回
function returnsearch() {
  location.reload()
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




//删除一个人
function delone(event){

    confirm('确认删除吗？')
        .then(() =>{
            let idonearr =[1];
            let p = event.parentNode.parentNode
            idonearr[0] =event.parentNode.previousElementSibling.previousElementSibling.previousElementSibling.previousElementSibling.id
            let page = event.id
            $.ajax({
                url:'http://localhost:8080/forumManager/deleteForum',
                type:'POST',
                data:{
                    id:idonearr,

                },
                success:function (data){

                    console.log(idonearr)
                    console.log(page)
                    prompt('删除成功！',"#507a49", "#cfdcc3", "#e2efda");
                    let timerInvitation=setTimeout(function (){
                        location.href='http://localhost:8080/forumManager/queryAllowForum?pageNumber=' + page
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
//批量删除
function getalldel(event) {
    confirm("确认删除吗？").then(() => {
        let k = 0;
        let arr = []
        let arrcheckarr = document.getElementsByName('chosebutton')
        for (let i = 0; i < arrcheckarr.length; i++) {
            if (arrcheckarr[i].checked == true) {
                let j = k;
                arr[j] = arrcheckarr[i].parentNode.parentNode.nextElementSibling.id
                k++

            }
        }
        let page = event.previousElementSibling.id
        $.ajax({
            url: 'http://localhost:8080/forumManager/deleteForum',
            type: 'POST',
            data: {
                id: arr,

            },
            success: function (data) {

                console.log(arr)

                prompt('删除成功！', "#507a49", "#cfdcc3", "#e2efda");
                let timerInvitation = setTimeout(function () {
                    location.href = 'http://localhost:8080/forumManager/queryAllowForum?pageNumber=' + page
                    clearInterval(timerInvitation)

                }, 1500)


            },
            error: function (data) {
                console.log(data)
            }
        })

    })
        .catch(function () {
        })


}




