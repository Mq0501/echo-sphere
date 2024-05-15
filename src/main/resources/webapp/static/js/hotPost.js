// 盒子合理摆放
function fWaterFall(){
    let center = document.getElementsByClassName("center")[0]
    // 获取可视区域的宽
    let clientWidth = document.documentElement.clientWidth
    let allItem = document.getElementsByClassName("itemOut")
    // 一个item的宽
    let itemWidth = allItem[0].offsetWidth
    // 一行的个数
    let num = Math.floor(clientWidth/itemWidth)
    // 设置center的宽
    center.style.width = num * itemWidth + 'px'

    // 承载盒子高度的数组
    let hrr = []

    for(let i = 0; i < allItem.length; i++){
        if(i < num){
            //第一排
            hrr.push(allItem[i].offsetHeight)
        }else{
            //第一排之后
            // 得到高度最小值
            let minHeigth = Math.min(...hrr)
            // 得到最小值的索引
            let index = fInArray(minHeigth,hrr)
            // 设置定位样式
            allItem[i].style.position = 'absolute'
            allItem[i].style.top = minHeigth + 'px'
            allItem[i].style.left = index*itemWidth + 'px'
            // 改变数组最小值
            hrr[index] += allItem[i].offsetHeight
        }
    }
}

// 计算数组最小值的位置
function fInArray(min,hrr){
    for(let i= 0; i < hrr.length; i++){
        if(hrr[i] == min){
            return i;
        }
    }
}

fWaterFall()

// 加载页面
window.onscroll = function (){
    function load(){
        if(fscrollTop()){
            console.log(111)


        }
        fWaterFall()
    }
    load()
}

// 判断什么时候加载图片
function fscrollTop(){
    let allItem = document.getElementsByClassName("itemOut")
    let lastItem = allItem[allItem.length-1]
    let clientHeight = document.documentElement.clientHeight
    let scrollTop = document.documentElement.scrollTop
    if(lastItem.offsetTop < (clientHeight + scrollTop)){
        // 执行加载
        return true
    }else{
        return false
    }
}