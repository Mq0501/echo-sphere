// 限制字数
// txt:输入框内容   residue:还剩residue个字   max:最大限度
function residualFigure(txt, residue, max) {
    txt.addEventListener('keyup', function () {
        let content = $(txt).val().replace(/\s/g, ''),//获取输入内容容器中的值
            chinese = $(txt).val().replace(/[^\u4e00-\u9fa5]/gi, ''),
            english = $(txt).val().replace(/[^0-9]/gi, ''),
            math = $(txt).val().replace(/[^a-z]+/gi, ''),
            len = chinese.length + english.length / 2 + math.length / 2,//获取输入容器中值的长度
            residual_number = max - len;//最大输入限制的数值-获取输入容器中值的长度，得到改变剩余数字的值
        if (residual_number < 0) {
            residual_number = 0;//防止剩余数字的值出现负数情况
        }
        //判断 若输入框里的内容长度大于给定限制的数值，则只保留给定限制的数值长度的内容
        if (len > max) {
            $(txt).val(content.substring(0, max));
        }
        //更改剩余数字数值
        $(residue).text(Math.round(residual_number));
    })
}
