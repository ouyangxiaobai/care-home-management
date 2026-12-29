<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>用户管理-添加用户</title>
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
            <div class="layui-upload" style="margin-left: 25%;margin-bottom: 10px;">
                <img id="view-pic" style="width: 100px;height: 100px;" src="/admin/images/default-head.jpg"/>
                <button type="button" class="layui-btn" id="add-headPic">
                    <i class="layui-icon"></i>上传文件</button>
                <input type="hidden" name="headPic" id="add-pic"/>
            </div>
            <div class="layui-form-item">
                <label for="username" class="layui-form-label">
                    <span class="x-red">*</span>用户名称
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="add-name" name="name" required="" lay-verify="username"
                           autocomplete="off" class="layui-input" placeholder="请输入用户名称">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>将会成为您唯一的用户名称
                </div>
            </div>
            <div class="layui-form-item">
                <label for="phone" class="layui-form-label">
                    <span class="x-red">*</span>密码
                </label>
                <div class="layui-input-inline">
                    <input type="password" id="add-password" name="password" placeholder="请输入密码" required="" lay-verify="pass"
                           autocomplete="off" class="layui-input">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>将会成为您唯一的密码
                </div>
            </div>
            <div class="layui-form-item">
                <label for="phone" class="layui-form-label">
                    <span class="x-red">*</span>手机号
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="add-mobile" name="mobile"  placeholder="请输入手机号" required=""
                           lay-verify="phone"
                           autocomplete="off" class="layui-input">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>将会成为您唯一的手机号
                </div>
            </div>
            <div class="layui-form-item">
                <label for="L_email" class="layui-form-label">
                    <span class="x-red">*</span>邮箱
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="add-email" name="email" placeholder="请输入邮箱" required="" lay-verify="email"
                           autocomplete="off" class="layui-input">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">所属角色</label>
                <div class="layui-input-block">
                    <select name="role.id" lay-filter="">
                        <#list roleList as role>
                             <option value="${role.id}">${role.name}</option>
                        </#list>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">性别</label>
                <div class="layui-input-block">
                    <input type="radio" name="sex" value="1" title="男">
                    <input type="radio" name="sex" value="2" title="女">
                    <input type="radio" name="sex" value="0" title="未知" checked="">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" value="0" title="正常" checked="">
                    <input type="radio" name="status" value="1" title="冻结">
                </div>
            </div>

            <div class="layui-form-item">
                <label for="L_repass" class="layui-form-label">
                </label>
                <button class="layui-btn" lay-filter="add" lay-submit="">
                    添加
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
                elem: '#add-headPic'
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
                        $("#add-pic").val(res.data);
                        layer.msg('上传成功');
                    }
                }
            });

            //自定义验证规则
            form.verify({
                username: function (value) {
                    if (value.length < 3) {
                        return '用户名称至少得3个字符';
                    }
                },
                pass: [/(.+){6,12}$/, '密码必须6到12位'],
            });

            //监听提交
            form.on('submit(add)',
                    function (data) {
                        //当点击添加按钮时
                        ajaxRequest('/admin/user/add','POST',data.field,function(result){
                            showSuccessMsg("添加用户成功",function(){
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
