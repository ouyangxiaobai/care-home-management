<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>亲属管理-添加亲属</title>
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
            <input type="hidden" name="oldPeople.id" value="${oldPeople.id}"/>
            <div class="layui-form-item">
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>老人姓名
                    </label>
                    <div class="layui-input-block">
                        <input type="text" autocomplete="off"
                               class="layui-input" readonly value="${oldPeople.name!""}">
                    </div>
                </div>
            </div>


            <div class="layui-form-item">
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>姓名
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="name" autocomplete="off"
                               placeholder="请填写姓名"
                               class="layui-input" lay-verify="name">
                    </div>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>年龄
                </label>
                <div class="layui-input-block">
                    <input type="number" name="age" autocomplete="off"
                           placeholder="请填写年龄"
                           class="layui-input" value="20">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>性别
                </label>
                <div class="layui-input-block">
                    <select name="gender">
                        <option value="0">男</option>
                        <option value="1">女</option>
                    </select>
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>身份证号
                </label>
                <div class="layui-input-block">
                    <input type="text" name="cardId" autocomplete="off"
                           placeholder="请填写身份证号"
                           class="layui-input" lay-verify="cardId">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>关系
                </label>
                <div class="layui-input-block">
                        <input type="text" name="relation" autocomplete="off"
                               placeholder="请填写关系"
                               class="layui-input" value="" lay-verify="relation">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>居住地
                </label>
                <div class="layui-input-block">
                    <input type="text" name="address" autocomplete="off"
                           placeholder="请填写居住地"
                           class="layui-input" lay-verify="address">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>联系方式
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="mobile" autocomplete="off"
                           placeholder="请填写联系方式"
                           class="layui-input" lay-verify="mobile">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>公司名称
                </label>
                <div class="layui-input-block">
                    <input type="text" name="companyName" autocomplete="off"
                           placeholder="请填写公司名称"
                           class="layui-input" lay-verify="companyName">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>公司电话
                </label>
                <div class="layui-input-block">
                    <input type="text" name="companyPhone" autocomplete="off"
                           placeholder="请填写公司电话"
                           class="layui-input" lay-verify="companyPhone">
                </div>
            </div>
            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="relatives-add-submit">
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
            element = layui.element,

                //自定义验证规则
                form.verify({
                    name: function (value) {
                        if (value.length <= 0) {
                            return '姓名不能为空';
                        }
                    },
                    address: function (value) {
                        if (value.length <= 0) {
                            return '地址不能为空';
                        }
                    },
                    mobile: function (value) {
                        if (value.length <= 0) {
                            return '联系方式不能为空';
                        }
                    },
                    relation: function (value) {
                        if (value.length <= 0) {
                            return '关系不能为空';
                        }
                    },
                    cardId: function (value) {
                        if (value.length <= 0) {
                            return '身份证号不能为空';
                        }
                    },
                    companyName: function (value) {
                        if (value.length <= 0) {
                            return '公司名称不能为空';
                        }
                    },
                    companyPhone: function (value) {
                        if (value.length <= 0) {
                            return '公司电话不能为空';
                        }
                    },
                });

            //监听提交
            form.on('submit(relatives-add-submit)',
                function (data) {
                    ajaxRequest('add', 'post', data.field, function (result) {
                        showSuccessMsg("添加亲属成功", function () {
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
