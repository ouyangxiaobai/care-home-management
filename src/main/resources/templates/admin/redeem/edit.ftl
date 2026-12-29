<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>积分兑换管理-编辑积分兑换</title>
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
            <input type="hidden" name="id" value="${redeem.id}"/>
            <div class="layui-upload" style="margin-left: 25%;margin-bottom: 10px;">
                <#if redeem.photo?? &&  redeem.photo?length gt 0>
                        <img id="view-pic" style="width: 100px;height: 100px;" src="/photo/view?filename=${redeem.photo}"/>
                <#else>
                    <img id="view-pic" style="width: 100px;height: 100px;" src="/admin/images/default-head.jpg"/>
                </#if>
                <button type="button" class="layui-btn" id="edit-photo">
                    <i class="layui-icon"></i>上传文件</button>
                <input type="hidden" name="photo" value="${redeem.photo!""}"  id="edit-pic"/>
            </div>
                <div class="layui-form-item">
                    <label for="username" class="layui-form-label">
                        <span class="x-red">*</span>礼品名称
                    </label>
                    <div class="layui-input-inline">
                        <input type="text" id="edit-name" name="name" required="" lay-verify="name"
                               autocomplete="off" class="layui-input" value="${redeem.name!""}" placeholder="请输入礼品名称">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label for="phone" class="layui-form-label">
                        <span class="x-red">*</span>礼品类型
                    </label>
                    <div class="layui-input-inline">
                        <input type="text" id="edit-type" name="type"  placeholder="请输入礼品类型" required=""
                               lay-verify="type"
                               autocomplete="off" class="layui-input" value="${redeem.type!""}">
                    </div>
                </div>

                <div class="layui-form-item">
                    <label for="phone" class="layui-form-label">
                        <span class="x-red">*</span>所需积分
                    </label>
                    <div class="layui-input-inline">
                        <input type="number" id="edit-integral" name="integral"
                               placeholder="请输入所需积分" required=""
                               lay-verify="integral" value="${redeem.integral!"0"}"
                               autocomplete="off" class="layui-input">
                    </div>
                </div>

                <div class="layui-form-item">
                    <label for="phone" class="layui-form-label">
                        <span class="x-red">*</span>数量
                    </label>
                    <div class="layui-input-inline">
                        <input type="number" id="edit-number" name="number"  placeholder="请输入数量" required=""
                               lay-verify="number"
                               autocomplete="off"  value="${redeem.number!"0"}" class="layui-input">

                    </div>
                </div>


            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>简介
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入简介"  lay-verify="remark"  class="layui-textarea"
                              name="remark">${redeem.remark!""}</textarea>
                </div>
            </div>
            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="redeem-edit-submit">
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
                    elem: '#edit-photo'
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
                    if (value.length <=0) {
                        return '礼品名称不能为空';
                    }
                },
                type: function (value) {
                    if (value.length <= 0) {
                        return '礼品类型不能为空';
                    }
                },
                integral: function (value) {
                    if (value.length <= 0) {
                        return '所需积分不能为空';
                    }
                },
                number: function (value) {
                    if (value.length <= 0) {
                        return '数量不能为空';
                    }
                },
                remark:function (value) {
                    if (value.length <= 0) {
                        return '简介不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(redeem-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑积分兑换成功", function () {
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
