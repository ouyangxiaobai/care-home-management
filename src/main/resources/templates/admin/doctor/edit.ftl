<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>医生管理-编辑医生</title>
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
                <input type="hidden" name="id" value="${doctor.id}"/>
            <div class="layui-form-item">
                <label for="username" class="layui-form-label">
                    <span class="x-red">*</span>医生名称
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="edit-name" name="name" required="" lay-verify="name"
                           autocomplete="off" class="layui-input" value="${doctor.name!""}" placeholder="请输入医生名称">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">性别</label>
                <div class="layui-input-block">
                    <input type="radio" name="gender"  value="0" title="男" <#if doctor.gender==0>checked</#if>>
                    <input type="radio" name="gender" value="1" title="女" <#if doctor.gender==1>checked</#if>>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>年龄
                </label>
                <div class="layui-input-block">
                    <input type="number" name="age" autocomplete="off"
                           placeholder="请填写年龄"
                           class="layui-input" value="${doctor.age!"0"}">
                </div>
            </div>
            <div class="layui-form-item">
                <label for="phone" class="layui-form-label">
                    <span class="x-red">*</span>手机号
                </label>
                <div class="layui-input-inline">
                    <input type="tel" id="edit-mobile" name="mobile"  placeholder="请输入手机号" required="" lay-verify="mobile"
                           autocomplete="off" class="layui-input" value="${doctor.mobile!""}">
                </div>
                <div class="layui-form-mid layui-word-aux">
                    <span class="x-red">*</span>将会成为您唯一的手机号
                </div>
            </div>

            <div class="layui-form-item">
                <label for="username" class="layui-form-label">
                    <span class="x-red">*</span>邮箱
                </label>
                <div class="layui-input-inline">
                    <input type="email" id="edit-email" name="email" required="" lay-verify="email"
                           autocomplete="off" class="layui-input" value="${doctor.email!""}" placeholder="请输入邮箱">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">教育</label>
                <div class="layui-input-block">
                    <select name="education">
                        <option value="0" <#if doctor.education==0>selected</#if>>专科</option>
                        <option value="1" <#if doctor.education==1>selected</#if>>本科</option>
                        <option value="2" <#if doctor.education==2>selected</#if>>研究生</option>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label for="username" class="layui-form-label">
                    <span class="x-red">*</span>科室
                </label>
                <div class="layui-input-inline">
                    <input type="text" id="edit-department" name="department" required="" lay-verify="department"
                           autocomplete="off" class="layui-input" value="${doctor.department!""}" placeholder="请输入科室">
                </div>
            </div>

            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>简介
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入简介" lay-verify="remark" class="layui-textarea" name="remark">${doctor.remark!""}</textarea>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" value="0" title="出勤" <#if doctor.status==0>checked</#if>>
                    <input type="radio" name="status" value="1" title="休假" <#if doctor.status==1>checked</#if>>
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
            element = layui.element,
            layer = layui.layer;

            //自定义验证规则
            form.verify({
                name: function (value) {
                    if (value.length<=0) {
                        return '医生名称不能为空';
                    }
                },
                mobile:function(value){
                    if (value.length<=0) {
                        return '联系方式不能为空';
                    }
                },
                email:function(value){
                    if (value.length<=0) {
                        return '邮箱不能为空';
                    }
                },
                department:function(value){
                    if (value.length<=0) {
                        return '科室不能为空';
                    }
                },
                remark:function(value){
                    if (value.length<=0) {
                        return '简介不能为空';
                    }
                }

            });

            //监听提交
            form.on('submit(edit)',
                    function (data) {
                        //当点击编辑按钮时
                        ajaxRequest('edit','POST',data.field,function(result){
                            showSuccessMsg("编辑医生成功",function(){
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
