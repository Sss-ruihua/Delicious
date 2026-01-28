$(function(){

//	订单页面  修改地址
/*	$(".edit").click(function(){
		$(".mask").show();
		$(".adddz").show();
	});*/
	$("#address_show").delegate(".edit","click",function () {
		$(".mask").show();
		$(".adddz").show();
	})
	$("#address_show").delegate(".addre","click",function () {
		$(".addre").each(function () {
			$(this).removeClass("on");
		});
		$(this).addClass("on");
	})
	$("#address_show").delegate(".setDefault","click",function () {
		var id = $(this).parent(".fr").attr("id");
		$.post("/setdefaultServlet",{"id":id},function (data) {
			if(data.flag){
				alert("修改默认地址成功")
				location.href="order.html";
			}else {
				alert(data.errorMsg);
			}
		})
		return false;
	})

	$("#address_show").delegate(".de","click",function () {
		var id = $(this).parent(".fr").attr("id");
		$.post("/deAddressServlet",{"id":id},function (data) {
			if (data.flag){
				location.href="order.html";
			}else {
				alert(data.errorMsg);
			}
		})
	})

	
	$(".bc>input").click(function(){
		if($(this).val()=="保存"){
			$(".mask").hide();
			$(".adddz").hide();
			$(".bj").hide();
			$(".xg").hide();
			$(".remima").hide();
			$(".pj").hide();
			$(".chak").hide();
		}else{
			$(".mask").hide();
			$(".adddz").hide();
			$(".bj").hide();
			$(".xg").hide();
			$(".remima").hide();
			$(".pj").hide();
			$(".chak").hide();
		}
	});
	
	
	
//	我的订单tab切换
	$("#wa li").click(function(){
		$(this).addClass("on").siblings().removeClass("on");
		var txt1=$(this).find("a").text();
		$(".dkuang").find("p.one").each(function(){
			var txt2=$(this).text();
				if(txt1==txt2){
					$(this).parent(".dkuang").show().siblings(".dkuang").hide();
				}
				$("#wa li").eq(0).click(function(){
					$(".dkuang").show();
				})
		});
	});
	
//	评价 tab切换
		
	$(".sx div:gt(0)").hide();
	$(".sx div").each(function(i){
		if($(this).html()==''){
			var str = $("#pro li").eq(i).find("a").text();
			var txt ='';
			txt = '<div class="noz">当前没有'+str+'。</div>';
			$(this).html(txt);
		}
	});
	$("#pro li").click(function(){
		$(this).addClass("on").siblings().removeClass("on");
		var index=$(this).index();
		$(".sx > div").eq(index).show().siblings().hide();
	});
	

//		评价打心
		$(".sx dl dd").find("a").click(function(){
			if($(this).text()=="评价"){
				$(".mask").show();
				$(".pj").show();
			}else if($(this).text()=="查看评价"){
				$(".mask").show();
				$(".chak").show();
			}else{
				$(".mask").hide();
				$(".pj").hide();
				$(".chak").hide();
			}
			
		});
// 回复
	$(".eva").delegate(".hf_a","click",function(){
		$(".mask").show();
		$(".pj").show();
	})
//	评价打心
	$("#xin").each(function(i){
		$("#xin").eq(i).children("a").click(function(){
			var xin_index = $(this).index();
			$("#score_number").val(xin_index+1);
			for(var j = 0; j<5;j++){
				if(j<=xin_index){
					$("#xin").eq(i).find("a").eq(j).find("img").attr("src","img/hxin.png");
				}
				else{
					$("#xin").eq(i).find("a").eq(j).find("img").attr("src","img/xin.png");
				}

			}
		})
	})
//评价提交
	$("#submit").click(function () {
		//给被评商品id赋值,伪值1
/*		$("#product_id").val(1);*/
		$.post("/scoreServlet",$("#scoreFrom").serialize(),function (data) {
//需要提交的数据1.评价心数 2.评论内容 3.评论的用户名 4.被评商品id
			if (data.flag){
				location.href="myprod.html";
			}else{
				alert(data.setErrorMsg);
				location.href="myprod.html";
			}
		});
		return false;
	});

//	个人信息 编辑
	$("#edit1").click(function(){
		$(".mask").show();
		$(".bj").show();
	});
	$("#edit2").click(function(){
		$(".mask").show();
		$(".xg").show();
	});
	
//修改头像
	$("#avatar").click(function(){
		$(".mask").show();
		$(".avatar").show();
	});

//	弹框关闭按钮
	$(".gb").click(function(){
		$(".mask").hide();
		$(".bj").hide();
		$(".xg").hide();
		$(".remima").hide();
		$(".avatar").hide();
		$(".pj").hide();
		$(".chak").hide();
	});
//	address
	$("#addxad").click(function(){
		$(".mask").show();
		$(".adddz").show();
		$("#name").val("");
		$("#phone_number").val("");
		$("#postal_code").val("");
		$("#more_address").val("");
		$("#choose").val("0");
	});
	//修改按钮悬浮显匿效果
	$("#get_address").delegate(".dizhi","mouseenter",function(){
		var txt="";
		txt='<p class="addp"><a href="#" id="readd">修改</a><a href="#" id="deladd">删除</a></p>'
		$(this).append(txt);
		var v = $("#readd").closest(".dizhi")[0].id;
		$("#readd").click(function(){
			$(".mask").show();
			$(".adddz").show();
			$("#choose").val("1");
			$("#aid").val(v);
			//信息回显

			$.post("/findUserServlet",{},function (data) {
				$.post("/findAddressServlet",{"id":data.id},function (data) {
					if (data==null)return;
					//地址回显
					$("#name").val(data[v].name);
					$("#phone_number").val(data[v].phone_number);
					$("#postal_code").val(data[v].postal_code);
					$("#more_address").val(data[v].more_address);
				})
			})
		});
		//删除地址
		$("#deladd").click(function(){
			$(this).parents(".dizhi").remove();
			$.post("/findUserServlet",{},function (data1) {
				$.post("/deAddressServlet",{"id":v},function (data2) {
					if (data2.flag){
						location.href="address.html";
					}else {
						alert(data2.errorMsg);
					}
				})
			})
		});
	});
	//鼠标离开
	$("#get_address").delegate(".dizhi","mouseleave",function(){
		$(".bc>input").click(function(){
			if($(this).val()=="保存"){
				$(".mask").hide();
				$(".readd").hide();
			}else{
				$(".mask").hide();
				$(".readd").hide();
			}
		});
		setTimeout(function () {
			$(".addp").remove()
		},10);
	});
	/*$(".dizhi").hover(function(){
		var txt="";
			txt='<p class="addp"><a href="#"  id="readd">修改</a><a href="#" id="deladd">删除</a></p>'
		$(this).append(txt);
		$("#readd").click(function(){
			$(".mask").show();
			$(".adddz").show();
			$("#choose").val("1");
			//信息回显
			$.post("/findAddressServlet",{},function (data) {
				if (data==null)return;
				//地址回显
				$("#name").val(data.name);
				$("#phone_number").val(data.phone_number);
				$("#postal_code").val(data.postal_code);
				$("#more_address").val(data.more_address);
			})
		});
		$("#deladd").click(function(){
			$(this).parents(".dizhi").remove();

		});
	}
	,function(){
		$(".bc>input").click(function(){
			if($(this).val()=="保存"){
				$(".mask").hide();
				$(".readd").hide();
			}else{
				$(".mask").hide();
				$(".readd").hide();
			}
		});
		$(".addp").remove();
	});*/
	
//	查看物流
	$(".vewwl").hover(function(){
		$(this).children(".wuliu").fadeIn(100);
	},function(){
		$(this).children(".wuliu").fadeOut(100);
	});
	
})
