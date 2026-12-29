<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>老年人管理-编辑老年人</title>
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
            <input type="hidden" name="id" value="${oldPeople.id}"/>
            <div class="layui-form-item">
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>姓名
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="name" autocomplete="off"
                               placeholder="请填写姓名"
                               class="layui-input" lay-verify="name" value="${oldPeople.name!""}">
                    </div>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>年龄
                </label>
                <div class="layui-input-block">
                    <input type="text" name="age" autocomplete="off"
                           placeholder="请填写年龄"
                           class="layui-input" value="${oldPeople.age!"50"}" >
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>性别
                </label>
                <div class="layui-input-block">
                    <select name="gender">
                        <option value="0" <#if oldPeople.gender==0>selected</#if>>男</option>
                        <option value="1"  <#if oldPeople.gender==1>selected</#if>>女</option>
                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>籍贯
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="nativePlace" autocomplete="off"
                           placeholder="请填写籍贯"
                           class="layui-input" value="${oldPeople.nativePlace!""}" lay-verify="nativePlace">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>身份证号
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="cardId" autocomplete="off"
                           placeholder="请填写身份证号"
                           class="layui-input" value="${oldPeople.cardId!""}" lay-verify="cardId">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>爱好
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="hobby" autocomplete="off"
                           placeholder="请填写爱好"
                           class="layui-input" value="${oldPeople.hobby!""}" lay-verify="hobby">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>生日
                </label>
                <div class="layui-input-block">
                    <input type="date" name="birthday" autocomplete="off"
                           placeholder="请填写生日"
                           class="layui-input" value="${oldPeople.birthday?string("yyyy-MM-dd")!""}" lay-verify="birthday">
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>居住地
                </label>
                <div class="layui-input-block">
                    <input type="text" name="address" autocomplete="off"
                           placeholder="请填写居住地"
                           class="layui-input" value="${oldPeople.address!""}" lay-verify="address">
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>联系方式
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="mobile" autocomplete="off"
                           placeholder="请填写联系方式"
                           class="layui-input" value="${oldPeople.mobile!""}" lay-verify="mobile">
                </div>
            </div>


            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>简介
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入简介" class="layui-textarea" name="info">${oldPeople.info!""}</textarea>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">健康状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" <#if oldPeople.status==0>checked</#if> value="0" title="健康">
                    <div class="layui-unselect layui-form-radio layui-form-radioed">
                        <i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                        <div>健康</div>
                    </div>
                    <input type="radio" name="status"  <#if oldPeople.status==1>checked</#if> value="1" title="特殊">
                    <div class="layui-unselect layui-form-radio">
                        <i class="layui-anim layui-icon"></i>
                        <div>特殊</div>
                    </div>
                </div>
            </div>


            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="old-edit-submit">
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
                    nativePlace: function (value) {
                        if (value.length <= 0) {
                            return '居住地不能为空';
                        }
                    },
                    cardId: function (value) {
                        if (value.length <= 0) {
                            return '身份证号不能为空';
                        }
                    },
                    hobby: function (value) {
                        if (value.length <= 0) {
                            return '爱好不能为空';
                        }
                    },
                    birthday: function (value) {
                        if (value.length <= 0) {
                            return '生日不能为空';
                        }
                    },
                    address: function (value) {
                        if (value.length <= 0) {
                            return '地址0不能为空';
                        }
                    },

                });

            //监听提交
            form.on('submit(old-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑老年人成功", function () {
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
