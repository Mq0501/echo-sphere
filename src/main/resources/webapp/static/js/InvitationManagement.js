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
    let tbody = document.querySelector('.tbody')
    tbody.innerHTML=''
    let seachstrs =''
    let sta =0;
    let content=document.querySelector('.seach').value
    let pageNumber=event.id
    console.log(pageNumber,content)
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

                    <div class="delect" onclick="delone(this)"  id="${data.pageNum}"><svg t="1709451478771" class="tavpicture"
                                                             viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg"
                                                             p-id="15535" width="200" height="200">
                        <path
                                d="M89.42933333 268.17422222h37.43288889l78.73422223 716.23111111c2.27555555 20.93511111 20.02488889 36.864 41.07377777 36.864h529.63555556c21.04888889 0 38.79822222-15.92888889 41.07377777-36.864l78.73422223-716.23111111h37.43288889c22.86933333 0 41.41511111-18.54577778 41.41511111-41.41511111 0-22.86933333-18.54577778-41.41511111-41.41511111-41.41511111H726.58488889V44.71466667c0-22.86933333-18.54577778-41.41511111-41.41511111-41.41511112H337.69244445c-22.86933333 0-41.41511111 18.54577778-41.41511112 41.41511112V185.45777778H89.31555555c-22.86933333 0-41.41511111 18.54577778-41.4151111 41.41511111 0.11377778 22.75555555 18.65955555 41.30133333 41.52888888 41.30133333z m289.56444445-182.04444444h264.76088889V185.45777778H378.99377778v-99.328z m-41.30133333 182.04444444h475.24977777l-73.61422222 670.26488889H283.76177778l-73.61422223-670.26488889h127.5448889z m8.41955555 557.62488889l-33.10933333-422.00177778c-1.82044445-22.75555555 15.24622222-42.66666667 38.00177778-44.48711111 22.86933333-1.82044445 42.66666667 15.24622222 44.4871111 38.00177778l33.10933334 422.00177778c1.82044445 22.75555555-15.24622222 42.66666667-38.00177778 44.48711111-1.13777778 0.11377778-2.16177778 0.11377778-3.29955556 0.11377778-21.39022222 0.11377778-39.59466667-16.384-41.18755555-38.11555556z m132.20977778-3.18577778V400.61155555c0-22.86933333 18.54577778-41.41511111 41.41511111-41.4151111 22.86933333 0 41.41511111 18.54577778 41.41511111 41.4151111V822.61333333c0 22.86933333-18.54577778 41.41511111-41.41511111 41.41511112-22.86933333 0-41.41511111-18.54577778-41.41511111-41.41511112z m132.55111111-3.18577778l33.10933333-422.11555555c1.82044445-22.75555555 21.73155555-39.82222222 44.48711111-38.00177778 22.75555555 1.82044445 39.82222222 21.73155555 38.00177778 44.48711111l-33.10933333 422.00177778c-1.70666667 21.73155555-19.79733333 38.11555555-41.18755556 38.11555556-1.13777778 0-2.16177778 0-3.29955555-0.11377778-22.75555555-1.70666667-39.82222222-21.61777778-38.00177778-44.37333334z"
                                fill="#1890ff" p-id="15536"></path>
                    </svg>&nbsp;&nbsp;&nbsp;删除</div>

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




