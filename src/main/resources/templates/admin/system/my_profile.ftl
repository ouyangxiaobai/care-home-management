<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>后台管理系统</title>
    <meta name="renderer" content="webkit|ie-comp|ie-stand">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport"
          content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi"/>
    <meta http-equiv="Cache-Control" content="no-siteapp"/>

    <#include "../common/header.ftl"/>
</head>
<body>
<div class="x-nav">
            <span class="layui-breadcrumb">
              <a><cite>首页</cite></a>
              <a><cite>个人信息</cite></a>
              <a><cite>修改信息</cite></a>
            </span>
    <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right"
       href="javascript:location.replace(location.href);" title="刷新"><i class="layui-icon"
                                                                        style="line-height:30px">ဂ</i></a>
</div>
<div class="x-body layui-card">
    <div class="layui-tab layui-tab-brief" lay-filter="docDemoTabBrief">
        <ul class="layui-tab-title">
            <li class="layui-this">个人信息</li>
            <li>修改密码</li>

        </ul>
        <div class="layui-tab-content">
            <div class="layui-tab-item layui-show">
                <form class="layui-form layui-form-pane" action="">
                    <input type="hidden" name="id" value="${user.id}"/>
                    <div class="layui-upload" style="margin-bottom: 10px;">
                        <#if user.headPic?? && user.headPic?length gt 0>
                            <img id="view-pic" style="width: 100px;height: 100px;"
                                 src="/photo/view?filename=${user.headPic}"/>
                        <#else>
                            <img id="view-pic" style="width: 100px;height: 100px;"
                                 src="/admin/images/default-head.jpg"/>
                        </#if>
                        <button type="button" class="layui-btn" id="edit-headPic">
                            <i class="layui-icon"></i>修改头像
                        </button>
                        <input type="hidden" name="headPic" value="${user.headPic!""}" id="edit-pic"/>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>用户名
                        </label>
                        <div class="layui-input-block">
                            <input type="text" name="name"
                                   autocomplete="off" placeholder="用户名"
                                   class="layui-input" readonly value="${user.name!""}">
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>手机号
                        </label>
                        <div class="layui-input-block">
                            <input type="tel" name="mobile"
                                   autocomplete="off" placeholder="手机号"
                                   class="layui-input" lay-verify="phone" value="${user.mobile!""}">
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>邮箱
                        </label>
                        <div class="layui-input-block">
                            <input type="email" name="email"
                                   autocomplete="off" placeholder="邮箱"
                                   class="layui-input" lay-verify="email" value="${user.email!""}">
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <label class="layui-form-label">性别</label>
                        <div class="layui-input-block">
                            <select name="sex">
                                <option value="0" <#if user.sex==0>selected</#if>>未知</option>
                                <option value="1" <#if user.sex==1>selected</#if>>男</option>
                                <option value="2" <#if user.sex==2>selected</#if>>女</option>
                            </select>
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <button class="layui-btn" lay-submit="" lay-filter="myProfile">
                            保存
                        </button>
                    </div>
                </form>
                <div style="height:100px;"></div>
            </div>
            <div class="layui-tab-item">
                <form class="layui-form layui-form-pane" action="">
                    <div class="layui-form-item layui-form-text">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>旧密码
                        </label>
                        <div class="layui-input-block">
                            <input type="password" name="oldPassword" id="oldPassword" placeholder="请填写旧密码" lay-verify="oldPassword" autocomplete="off"
                                   class="layui-input">
                        </div>
                    </div>
                    <div class="layui-form-item layui-form-text">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>新密码
                        </label>
                        <div class="layui-input-block">
                            <input type="password" name="newPassword" id="newPassword"  placeholder="请填写新密码"  lay-verify="newPassword" autocomplete="off"
                                   class="layui-input">
                        </div>
                    </div>
                    <div class="layui-form-item layui-form-text">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>确认密码
                        </label>
                        <div class="layui-input-block">
                            <input type="password" name="repPassword"  id="repPassword"  placeholder="请填写确认密码"  lay-verify="repPassword" autocomplete="off"
                                   class="layui-input">
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <button class="layui-btn" lay-submit="" lay-filter="updatePassword">
                            保存
                        </button>
                    </div>
                </form>
            </div>

        </div>
    </div>
</div>
<#include  "../common/footer.ftl"/>
<script>
    layui.use(['form', 'layer', 'element', 'upload'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
                upload = layui.upload,
                element = layui.element,
                layer = layui.layer;

            //指定允许上传的文件类型
            upload.render({
                elem: '#edit-headPic'
                , url: '/upload/upload_pic' //此处配置你自己的上传接口即可
                , accept: 'images'
                , exts: "jpg|png|gif|bmp|jpeg"//普通文件
                , before: function (obj) {
                    //预读本地文件示例，不支持ie8
                    obj.preview(function (index, file, result) {
                        $('#view-pic').attr('src', result); //图片链接（base64）
                    });
                    layer.msg('上传中', {time: 1000});
                }
                , done: function (res) {
                    if (res.code != 0) {
                        layer.msg(res.msg);
                    } else {
                        //上传成功
                        $("#edit-pic").val(res.data);
                        layer.msg('上传成功');
                    }
                }
            });

            //自定义验证规则
            form.verify({
                name: function (value) {
                    if (value.length < 3) {
                        return '用户名称至少得3个字符';
                    }
                },
                mobile: function (value) {
                    if (value.length <= 0) {
                        return '用户手机号不能为空';
                    }
                },
                email: function (value) {
                    if (value.length <= 0) {
                        return '用户邮箱不能为空';
                    }
                },
                oldPassword: function (value) {
                    if (value.length <= 0) {
                        return '旧密码不能为空';
                    }
                },
                newPassword: function (value) {
                    if (value.length <= 0) {
                        return '新密码不能为空';
                    }
                }
                , repPassword: function (value) {
                    var newPassword=$("#newPassword").val();
                    if (value!=newPassword) {
                        return '两次密码不一致';
                    }
                }
            });

            //监听提交
            form.on('submit(myProfile)',
                function (data) {
                    //当点击添加按钮时
                    ajaxRequest('/system/my_profile', 'POST', data.field, function (result) {
                        showSuccessMsg("修改用户信息成功", function () {
                            //关闭当前frame
                            xadmin.close();
                            // 可以对父窗口进行刷新
                            xadmin.father_reload();
                        })
                    });
                    return false;
                });
            //监听提交
            form.on('submit(updatePassword)',
                function (data) {
                    //当点击添加按钮时
                    ajaxRequest('/system/update_password', 'POST', data.field, function (result) {
                        showSuccessMsg("密码修改成功", function () {
                            //关闭当前frame
                            xadmin.close();
                            // 可以对父窗口进行刷新
                            xadmin.father_reload();
                        })
                    });
                    return false;
                });


        });</script>
</body>
</html>