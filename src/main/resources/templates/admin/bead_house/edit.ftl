<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>养老院管理-编辑养老院</title>
    <meta name="renderer" content="webkit">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport"
          content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi"/>
    <#include "../common/header.ftl"/>
    <style>
        .iconfont {
            font-size: 30px;
        !important;
            cursor: pointer;
            margin-right: 2px;
        }

        .selected-icon {
            border: 1px green solid;
        }
    </style>
</head>
<body>
<div class="layui-fluid">
    <div class="layui-row">
        <form class="layui-form layui-form-pane" action="">
            <div class="layui-form-item">
                <input type="hidden" name="id" value="${beadHouse.id}"/>
                <div class="layui-upload" style="margin-bottom: 10px;">
                    <#if beadHouse.photo?? && beadHouse.photo?length gt 0>
                            <img id="view-pic" style="width: 100px;height: 100px;" src="/photo/view?filename=${beadHouse.photo!""}"/>
                    <#else>
                        <img id="view-pic" style="width: 100px;height: 100px;" src="/admin/images/default-head.jpg"/>
                    </#if>
                    <button type="button" class="layui-btn" id="edit-headPic">
                        <i class="layui-icon"></i>上传封面图</button>
                    <input type="hidden" name="photo" value="${beadHouse.photo!""}"  id="edit-pic"/>
                </div>

                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>名称
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="title" autocomplete="off"
                               placeholder="请填写名称"
                               class="layui-input" value="${beadHouse.title!""}" lay-verify="title">
                    </div>
                </div>

                <label class="layui-form-label">
                    <span class='x-red'>*</span>类型
                </label>
                <div class="layui-input-block">
                    <select name="type">
                        <option value="普通" <#if beadHouse.type=="普通">selected</#if>>普通</option>
                        <option value="高级" <#if beadHouse.type=="高级">selected</#if>>高级</option>
                        <option value="豪华" <#if beadHouse.type=="豪华">selected</#if>>豪华</option>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>地址
                </label>
                <div class="layui-input-block">
                    <input type="text" name="address" autocomplete="off"
                           placeholder="请填写地址"
                           class="layui-input" value="${beadHouse.address!""}" lay-verify="address">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>联系方式
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="mobile" autocomplete="off"
                           placeholder="请填写联系方式"
                           class="layui-input" value="${beadHouse.mobile!""}" lay-verify="mobile">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>目前人数规模
                </label>
                <div class="layui-input-block">
                    <input type="number" name="personalNum" autocomplete="off"
                           placeholder="请填写目前人数规模"
                           class="layui-input" value="${beadHouse.personalNum!"0"}">
                </div>
            </div>


            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>简介
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入简介" class="layui-textarea" name="remark">${beadHouse.remark!""}</textarea>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" <#if beadHouse.status==0>checked</#if> value="0" title="正常">
                    <div class="layui-unselect layui-form-radio layui-form-radioed">
                        <i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                        <div>正常</div>
                    </div>
                    <input type="radio" name="status"  <#if beadHouse.status==1>checked</#if> value="1" title="停业">
                    <div class="layui-unselect layui-form-radio">
                        <i class="layui-anim layui-icon"></i>
                        <div>停业</div>
                    </div>
                </div>
            </div>


            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="bead-edit-submit">
                    保存
                </button>
            </div>
        </form>
    </div>
</div>
<#include  "../common/footer.ftl"/>
<script>
    layui.use(['form', 'layer', 'element', 'upload'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
                layer = layui.layer;
            upload = layui.upload,
                element = layui.element,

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
                title: function (value) {
                    if (value.length < 5) {
                        return '标题至少得5个字符啊';
                    }
                },
                address: function (value) {
                    if (value.length <= 0) {
                        return '养老院地址不能为空';
                    }
                },
                mobile: function (value) {
                    if (value.length <= 0) {
                        return '养老院联系方式不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(bead-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑养老院成功", function () {
                            xadmin.close();
                            // 可以对父窗口进行刷新
                            xadmin.father_reload();
                        });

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
