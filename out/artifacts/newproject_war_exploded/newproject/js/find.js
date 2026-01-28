//分页展示商品
function f(currentPage) {
    $.get("/pageQueryServlet",{currentPage:currentPage,pageSize:"4"},function (data) {
        //更新商品展示
        $("#proList").empty();
        var pageSize = 4; //每页显示4条数据
        for(var i=0;i<data.length;i++){
            var text = data[i].text;
            var product_name = data[i].product_name;
            var product_value = data[i].product_value;
            $("#proList").append(
                "<li>\n" +
                "\t\t\t\t<a href=\""+ text +"\">\n" +
                "\t\t\t\t\t<dl>\n" +
                "\t\t\t\t\t\t<dt><img src=\"img/temp/pro01.jpg\"></dt>\n" +
                "\t\t\t\t\t\t<dd>"+ product_name +"</dd>\n" +
                "\t\t\t\t\t\t<dd>￥"+ product_value +"</dd>\n" +
                "\t\t\t\t\t</dl>\n" +
                "\t\t\t\t</a>\n" +
                "\t\t\t</li>"
            )
        }
    })
    if (currentPage===1){
        $("#hear_li").addClass("disabled");
    }else {
        $("#hear_li").removeClass("disabled");
    }
}
function flip(choose,pageSize){
    //翻页方法
    $.get("/flipServlet",{"choose":choose,"pageSize":pageSize},function (data) {
        f(data);
    })

}
function berfore() {
    $.get("/pageQueryServlet",{currentPage:currentPage,pageSize:"4",flag:"0"},function (data) {
        //更新商品展示
        $("#proList").empty();
        var pageSize = 4; //每页显示4条数据
        for(var i=0;i<data.length;i++){
            var text = data[i].text;
            var product_name = data[i].product_name;
            var product_value = data[i].product_value;
            $("#proList").append(
                "<li>\n" +
                "\t\t\t\t<a href=\""+ text +"\">\n" +
                "\t\t\t\t\t<dl>\n" +
                "\t\t\t\t\t\t<dt><img src=\"img/temp/pro01.jpg\"></dt>\n" +
                "\t\t\t\t\t\t<dd>"+ product_name +"</dd>\n" +
                "\t\t\t\t\t\t<dd>￥"+ product_value +"</dd>\n" +
                "\t\t\t\t\t</dl>\n" +
                "\t\t\t\t</a>\n" +
                "\t\t\t</li>"
            )
        }
    })
}
$(function () {
    $.get("/findproductServlet",$("#find_from").serialize(),function (data) {
        $("#proList").empty();
        for(var i=0;i<data.length;i++){
            var text = data[i].text;
            var product_name = data[i].product_name;
            var product_value = data[i].product_value;
            $("#proList").append(
                "<li>\n" +
                "\t\t\t\t<a href=\""+ text +"\">\n" +
                "\t\t\t\t\t<dl>\n" +
                "\t\t\t\t\t\t<dt><img src=\"img/temp/pro01.jpg\"></dt>\n" +
                "\t\t\t\t\t\t<dd>"+ product_name +"</dd>\n" +
                "\t\t\t\t\t\t<dd>￥"+ product_value +"</dd>\n" +
                "\t\t\t\t\t</dl>\n" +
                "\t\t\t\t</a>\n" +
                "\t\t\t</li>"
            )
        }

        //更新分页小工具数据
        var currentPage = 4; //每页显示4条数据
        var totalPage = data.length%currentPage===0 ? data.length/currentPage:Math.floor(data.length/currentPage)+1;
        $("#totalPage").html(totalPage);
        $("#totalCount").html(data.length);
        $(".remove").remove();
        for (let i= 0; i <totalPage ; i++) {
            $("#hear_li").after('<li class="remove"><a href="###" onclick= "f('+(totalPage-i)+')">'+(totalPage-i)+'</a></li>');
        }
        f(1);
    })
    $("#but_find").click(function () {
        $.get("/findproductServlet",$("#find_from").serialize(),function (data) {
            f(1);
            //更新分页小工具数据
            var currentPage = 4; //每页显示4条数据
            var totalPage = data.length%currentPage===0 ? data.length/currentPage:Math.floor(data.length/currentPage)+1;
            $("#totalPage").html(totalPage);
            $("#totalCount").html(data.length);
            $(".remove").remove();
            for (var i= 0; i <totalPage ; i++) {
                $("#hear_li").after('<li class="remove"><a href="###" onclick= "f('+(totalPage-i)+')">'+(totalPage-i)+'</a></li>');
            }
        })
        var msg = $("#find").val();
        if (msg===""){
            msg = "全部";
            $(".find1").html("搜索");
        }
        $(".find").html("\""+msg+"\"");
        $(".find1").html("搜索"+"\""+msg+"\"");
    })

})