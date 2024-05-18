//过滤标签，空格
function setText(val) {
    if (val != null && val != "") {
        let re1 = new RegExp("<.+?>|&.+?;", "g"); //匹配html标签的正则表达式，"g"是搜索匹配多个符合的内容
        let msg = val.replace(re1, ""); //执行替换成空字符
        msg = msg.replace(/\s/g, ""); //去掉所有的空格（中文空格、英文空格都会被替换）
        msg = msg.replace(/[\r\n]/g, ""); //去掉所有的换行符
        return msg //获文本文字内容的前100个字符
    }
}

// 防抖
function dosubmit(btn){
    //将表单提交按钮设置为不可用，这样就可以避免用户再次点击提交按钮
    btn.disabled = true;
}

// 添加话题
const add = document.getElementById("add")
const  addCenterOut = document.getElementsByClassName("addCenterOut")[0]
add.onclick = function (){
    addCenterOut.style.display = "block"
}
const cancel = document.getElementsByClassName("cancel")[0]
const addCancel = document.getElementsByClassName("addCancel")[0]
hide(cancel)
hide(addCancel)
function hide(btn){
    btn.onclick = function (){
        confirm("确定退出吗?","退出后数据将清空").then(() => {
        addCenterOut.style.display = "none"
        document.getElementById("addTitle").value = ""
        document.getElementById("addBriefly").value = ""
        })
            .catch(function () {})
    }
}
// 确认添加
const addTrue = document.getElementById("addTrue")
addTrue.onclick = function (){
    let addTitle = setText(document.getElementById("addTitle").value)
    let addBriefly = setText(document.getElementById("addBriefly").value)
    if(addTitle == "" || addTitle == undefined){
        prompt("请输入话题标题！！", "#084298", "#b6d4fe", "#cfe2ff");
    }else if(addBriefly == "" || addBriefly == undefined){
        prompt("请输入话题简介！！", "#084298", "#b6d4fe", "#cfe2ff");
    }else{
        $.ajax({
            url: "http://localhost:8080/topic/addTopic",
            type: "POST",
            data: {
                title: addTitle,
                introduce: addBriefly,
            },
            success: function (result) {

                prompt("添加话题成功！！", "#507a49", "#cfdcc3", "#e2efda");
                addCenterOut.style.display = "none"
                time()
            },
            error: function (error) {
                console.log(error);
            },
        })
    }
}

// 添加话题字数限制
const addBriefly = document.getElementById("addBriefly")
const wordsNum = document.getElementById("wordsNum")
const addTitle = document.getElementById("addTitle")
const titleNum = document.getElementById("titleNum")
const reviseBriefly = document.getElementsByClassName("reviseBriefly")
const wordsNumber = document.getElementsByClassName("wordsNumber")
residualFigure(addBriefly, wordsNum, 100)
residualFigure(addTitle, titleNum, 10)
function allbtn(){
// 删除话题
// 单个删除
    const deleteBtn = document.getElementsByClassName("delete")
    for(let i = 0;i < deleteBtn.length; i++){
        del(deleteBtn[i])
    }
    function del(btn){
        btn.onclick = function (){
            let idonearr =[];
            idonearr[0] = btn.value
            confirm("确定删除该话题吗?","删除后话题内所有帖子将会被删除").then(() => {
                console.log(idonearr)
                $.ajax({
                    url: `http://localhost:8080/topic/deleteTopic`,
                    type: "POST",
                    data: {
                        topicId: idonearr,
                    },
                    success: function (result) {
                        prompt("已删除该话题！！", "#507a49", "#cfdcc3", "#e2efda");
                        time()
                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
            })
                .catch(function () {})
        }
    }

// 话题批量删除
    const erase = document.getElementById("erase")
    const delChoose = document.getElementsByClassName("delChoose")
    erase.onclick = function (){
        let k = 0
        let arr =[]
        let dx = document.getElementsByName('dx')
        for(let i = 0; i < dx.length; i ++){
            if(dx[i].checked == true){
                let j =k;
                arr[j] = delChoose[i].value
                k ++
            }
        }
        if(k == 0){
            prompt("请选择要删除的话题！！", "#084298", "#b6d4fe", "#cfe2ff");
        }else{
            confirm("确定删除该话题吗?","删除后话题内所有帖子将会被删除").then(() => {
                $.ajax({
                    url: `http://localhost:8080/topic/deleteTopic`,
                    type: "POST",
                    data: {
                        topicId: arr,
                    },
                    success: function (result) {
                        prompt("已删除该话题！！", "#507a49", "#cfdcc3", "#e2efda");
                        time()
                    },
                    error: function (error) {
                        console.log(error);
                    },
                })
            })
                .catch(function () {})
        }
    }

// 多选
//全选
    function select() {
        let pickbtn = document.querySelector("#pickbtn");
        //获取所有多选按钮
        let tbody = document.querySelector('tbody');
        let trs = tbody.querySelectorAll('input');
        pickbtn.onclick = function () {
            //遍历tbody中的每个多选框并把checked（默认选中属性）赋值为true
            for (let i = 0; i < trs.length; i++) {
                trs[i].checked = this.checked;
            }
        }
        for (let i = 0; i < trs.length; i++) {
            trs[i].onclick = function () {
                let count = 0;
                for (let j = 0; j < trs.length; j++) {
                    if (trs[j].checked) {
                        count++;
                    }
                }
                if (count == trs.length) {
                    pickbtn.checked = true;
                } else {
                    pickbtn.checked = false;
                }
            }
        }
    }
    select()
}
allbtn()

// 修改
// 弹窗
const revise = document.getElementsByClassName("revise")
const reviseBox = document.getElementsByClassName("reviseBox")
const reviseCancelBtn = document.getElementsByClassName("reviseCancelBtn")
const reviseCancel = document.getElementsByClassName("reviseCancel")
for(let i = 0; i < revise.length; i++){
    revise[i].onclick = function (){
        reviseBox[i].style.display = "block"
    }
    reviseCancelBtn[i].onclick = function (){
        reviseBox[i].style.display = "none"
    }
    reviseCancel[i].onclick = function (){
        reviseBox[i].style.display = "none"
    }
    residualFigure(reviseBriefly[i], wordsNumber[i], 100)

}

// 搜索
const searchBtn = document.getElementById("search")
searchBtn.onkeyup = function (event) {
    let e = event || window.event;
    if (e && e.keyCode == 13) { //回车键的键值为13
        let content = setText(searchBtn.value)
        if(content == "" || content == undefined){
            prompt("请输入要搜索的话题！！", "#084298", "#b6d4fe", "#cfe2ff");
        }else{
            $.ajax({
                url: `http://localhost:8080/topic/fuzzySelectTopic`,
                type: "POST",
                data: {
                    content: content,
                },
                success: function (date) {
                    let topic = date
                    console.log(topic)
                    const topic_Head = document.getElementsByClassName("topic_Head")[0]
                    if(topic.length == 0){
                        prompt("暂无查找话题！！", "#084298", "#b6d4fe", "#cfe2ff");
                    }else{
                        const cxbox = document.getElementsByClassName("cxbox")[0]
                        cxbox.style.display = "none"
                        topic_Head.innerHTML = ""
                        for(let i = 0; i < topic.length; i++) {
                            topic_Head.innerHTML = topic_Head.innerHTML + `<tr class="audit_Head"">
                        <td class="choose">
                            <input type="checkbox" name="dx">
                        </td>
                        <td class="courseName">${topic[i].title}</td>
                        <td class="content"><p>${topic[i].introduce}</p></td>
                        <td class="userParticipation">${topic[i].participate}</td>
                        <td class="userBrowse">${topic[i].viewVolume}</td>
                        <td class="operate">
                            <button type="button" value="${topic[i].id}" class="delete"><i class="iconfont">&#xe659;</i></button>
                        </td>
                    </tr>`
                        }
                        allbtn()
                    }

                },
                error: function (error) {
                    console.log(error);
                },
            })
        }
    }
}

// 浮窗
const contentBox = document.getElementsByClassName("content")
const topicPopOut = document.getElementsByClassName("topicPopOut")
for(let i = 1; i < contentBox.length; i++){
    contentBox[i].onmouseover = function (){
        topicPopOut[i-1].style.display = "block"
        setTimeout(function (){
            topicPopOut[i-1].style.opacity = "1"
        },1)
    }
    contentBox[i].onmouseout = function (){
        topicPopOut[i-1].style.display = "none"
            topicPopOut[i-1].style.opacity = "0"
    }
}

function time(){
    setTimeout(function (){
        window.location.reload();
    },2000)
}

// 提交修改
function modify(btn,contentBox,btnCancel){
    btn.onclick = function (){
        const topicId = btn.value
        let content = setText(contentBox.value)
        if(content == "" || content == undefined){
            prompt("话题简介不得为空！！", "#084298", "#b6d4fe", "#cfe2ff");
        }else{
            $.ajax({
                url: "http://localhost:8080/topic/updateTopic",
                type: "POST",
                data: {
                    newIntroduce: content,
                    topicId: topicId,
                },
                success: function (result) {
                    prompt("修改话题成功！！", "#507a49", "#cfdcc3", "#e2efda");
                    btnCancel.onclick()
                    time()
                },
                error: function (error) {
                    console.log(error);
                },
            })
        }
    }
}
const reviseTrue = document.getElementsByClassName("reviseTrue")
for(let i = 0; i < reviseTrue.length; i++){
    modify(reviseTrue[i],reviseBriefly[i],reviseCancelBtn[i])
}


