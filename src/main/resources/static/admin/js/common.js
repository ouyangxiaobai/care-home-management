//显示成功信息
function showSuccessMsg(msg,callback){
    //显示自动关闭倒计秒数
    layer.alert(msg, {
        time: 5*1000,
        success: function(layero, index){
            var timeNum = this.time/1000, setText = function(start){
                layer.title((start ? timeNum : --timeNum) + ' 秒后关闭', index);
            };
            setText(!0);
            this.timer = setInterval(setText, 1000);
            if(timeNum <= 0) clearInterval(this.timer);
        }
        ,end: function(){
           callback();
        }
    });
}
//显示错误信息
function showErrorMsg(msg){
    layer.msg(msg);
}
//显示警告信息
function showWarningMsg(msg){
    //询问框
    layer.confirm(msg, {
        btn: ['确定'] //按钮
    });
}
//表单验证公用方法，传表单form的id进来即可
function checkForm(formId){
	var flag = true;
	$("#"+formId).find(".required").each(function(i,e){
		if($(e).val() == ''){
			showWarningMsg($(e).attr('tips'));
			flag = false;
			return false;
		}
	});
	return flag;
}
//统一图片上传方法
function upload(showPictureImg,input){
	//formdata
	var formData = new FormData();
	formData.append('photo',document.getElementById('select-file').files[0]);
	$.ajax({
		url:'/upload/upload_photo',
		contentType:false,
		processData:false,
		data:formData,
		type:'POST',
		success:function(data){
				if(data.code == 0){
					showSuccessMsg('图片上传成功!',function(){
						$("#"+showPictureImg).attr('src','/photo/view?filename=' + data.data);
						$("#"+input).val(data.data);
					})
				}else{
					data = $.parseJSON(data);
					showErrorMsg(data.msg);
				}
			},
			error:function(data){
				alert('网络错误!');
			}
	});
}
//统一ajax请求
function ajaxRequest(url,requestType,data,callback){
	$.ajax({
		url:url,
		type:requestType,
		data:data,
		dataType:'json',
		success:function(rst){
			if(rst.code == 0){
				callback(rst);
			}else{
				showErrorMsg(rst.msg);
			}
		},
		error:function(data){
			alert('网络错误!');
		}
	});
}

$(document).ready(function(){
    $("#order-auth-btn").click(function(){
        //询问框
        layer.confirm( '' +
            '<form action="" class="formName">' +
            '<div class="form-group">' +
            '<input type="text" placeholder="请输入订单编号" class="orderSn layui-input" id="orderSn-auth" required maxlength="18" /><br/>' +
            '<input type="text" placeholder="请输入订单手机号" class="phone layui-input" id="phone-auth" maxlength="11" required />' +
            '</div>' +
            '</form>', {
            btn: ['确定','取消'] //按钮
        }, function(){
            var orderSn = $("#orderSn-auth").val();
            if(!orderSn){
                layer.alert('请您输入订单编号');
                return false;
            }
            var phone = $("#phone-auth").val();
            if(!phone){
                layer.alert('请您输入订单手机号');
                return false;
            }
            ajaxRequest('/system/auth_order','post',{orderSn:orderSn,phone:phone},function(){
                showSuccessMsg('验证成功！',function(){});
                window.location.reload();
            });
            return false;
        }, function(){
            layer.msg('不输入的话会一直提示的哦', {
                time: 20000, //20s后自动关闭
                btn: ['明白了', '知道了']
            });
        });
    });
});