<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>护工管理-编辑护工</title>
    <meta name="renderer" content="webkit">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport"
          content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi"/>
        <#include "../common/header.ftl"/>
    <!-- 让IE8/9支持媒体查询，从而兼容栅格 -->

</head>
<body>
<div class="layui-fluid">
    <div class="layui-row">
        <form class="layui-form">
            <input type="hidden" name="id" value="${nurseWork.id}"/>
            <div class="layui-upload" style="margin-left: 20%;margin-bottom: 10px;">
                <#if nurseWork.photo?? && nurseWork.photo?length gt 0>
                        <img id="view-pic" style="width: 100px;height: 100px;" src="/photo/view?filename=${nurseWork.photo}"/>
                <#else>
                    <img id="view-pic" style="width: 100px;height: 100px;" src="/admin/images/default-head.jpg"/>
                </#if>
                <button type="button" class="layui-btn" id="edit-headPic">
                    <i class="layui-icon"></i>上传图片</button>
                <input type="hidden" name="photo" value="${nurseWork.photo!""}"  id="edit-pic"/>
            </div>
            <div class="layui-form-item">
                <label for="username" class="layui-form-label">
                    <span class="x-red">*</span>护工名称
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="edit-name" name="name" required="" lay-verify="name"
                           autocomplete="off" class="layui-input" value="${nurseWork.name!""}" placeholder="请输入护工名称">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">性别</label>
                <div class="layui-input-block">
                    <input type="radio" name="gender" <#if nurseWork.gender==0>checked</#if> value="0" title="男">
                    <input type="radio" name="gender" <#if nurseWork.gender==1>checked</#if> value="1" title="女">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>年龄
                </label>
                <div class="layui-input-block">
                    <input type="number" name="age" autocomplete="off"
                           placeholder="请填写年龄"
                           class="layui-input" value="${nurseWork.age!"0"}">
                </div>
            </div>
            <div class="layui-form-item">
                <label for="phone" class="layui-form-label">
                    <span class="x-red">*</span>手机号
                </label>
                <div class="layui-input-inline">
                    <input type="tel" id="edit-mobile" name="mobile"  placeholder="请输入手机号" required="" lay-verify="mobile"
                           autocomplete="off" class="layui-input" value="${nurseWork.mobile!""}">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>将会成为您唯一的手机号
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">类型</label>
                <div class="layui-input-block">
                    <select name="type">
                        <option value="0" <#if nurseWork.type==0>selected</#if>>普通</option>
                        <option value="1" <#if nurseWork.type==1>selected</#if>>高级</option>
                        <option value="2" <#if nurseWork.type==2>selected</#if>>特级</option>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">教育</label>
                <div class="layui-input-block">
                    <select name="education">
                        <option value="0" <#if nurseWork.education==0>selected</#if>>专科</option>
                        <option value="1" <#if nurseWork.education==1>selected</#if>>本科</option>
                        <option value="2" <#if nurseWork.education==2>selected</#if>>研究生</option>
                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>价格
                </label>
                <div class="layui-input-block">
                    <input type="number" name="price" autocomplete="off"
                           placeholder="请填写价格"
                           class="layui-input" value="${nurseWork.price!"0"}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>身份证号
                </label>
                <div class="layui-input-block">
                    <input type="text" name="cardId" autocomplete="off"
                           placeholder="请填写身份证号"
                           class="layui-input" lay-verify="cardId" value="${nurseWork.cardId!""}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>居住地
                </label>
                <div class="layui-input-block">
                    <input type="text" name="address" autocomplete="off"
                           placeholder="请填写居住地"
                           class="layui-input" lay-verify="address" value="${nurseWork.address!""}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" <#if nurseWork.status==0>checked</#if> value="0" title="正常" >
                    <input type="radio" name="status" <#if nurseWork.status==1>checked</#if> value="1" title="辞职">
                </div>
            </div>

            <div class="layui-form-item">
                <label for="L_repass" class="layui-form-label">
                </label>
                <button class="layui-btn" lay-filter="edit" lay-submit="">
                    编辑
                </button>
            </div>
        </form>
    </div>
</div>
           <#include  "../common/footer.ftl"/>

<script>
    layui.use(['form', 'layer','element','upload'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
            upload = layui.upload,
            element = layui.element,
            layer = layui.layer;

            //指定允许上传的文件类型
            upload.render({
                elem: '#edit-headPic'
                ,url: '/upload/upload_pic' //此处配置你自己的上传接口即可
                , accept: 'images'
                , exts: "jpg|png|gif|bmp|jpeg"//普通文件
                ,before: function (obj) {
                    //预读本地文件示例，不支持ie8
                    obj.preview(function (index, file, result) {
                        $('#view-pic').attr('src', result); //图片链接（base64）
                    });
                    layer.msg('上传中',{time:1000});
                }
                ,done: function(res){
                    if(res.code!=0){
                        layer.msg(res.msg);
                    }else{
                        //上传成功
                        $("#edit-pic").val(res.data);
                        layer.msg('上传成功');
                    }
                }
            });

            //自定义验证规则
            form.verify({
                name: function (value) {
                    if (value.length<=0) {
                        return '护工名称不能为空';
                    }
                },
                mobile:function(value){
                    if (value.length<=0) {
                        return '联系方式不能为空';
                    }
                },
                cardId:function(value){
                    if (value.length<=0) {
                        return '身份证号不能为空';
                    }
                },
                address:function(value){
                    if (value.length<=0) {
                        return '居住地址不能为空';
                    }
                }

            });

            //监听提交
            form.on('submit(edit)',
                    function (data) {
                        //当点击编辑按钮时
                        ajaxRequest('edit','POST',data.field,function(result){
                            showSuccessMsg("编辑护工成功",function(){
                                //关闭当前frame
                                xadmin.close();
                                // 可以对父窗口进行刷新
                                xadmin.father_reload();
                            })
                        });
                        return false;
                    });

        });</script>
<script>var _hmt = _hmt || [];
(function () {
    var hm = document.createElement("script");
    hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
    var s = document.getElementsByTagName("script")[0];
    s.parentNode.insertBefore(hm, s);
})();</script>
</body>

</html>
