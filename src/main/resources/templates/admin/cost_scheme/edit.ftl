<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>费用方案管理-编辑费用方案</title>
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
                <input type="hidden" name="id" value="${costScheme.id}"/>
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>名称
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="name" autocomplete="off"
                               placeholder="请填写名称" value="${costScheme.name!""}"
                               class="layui-input" lay-verify="name">
                    </div>
                </div>

                <label class="layui-form-label">
                    <span class='x-red'>*</span>类型
                </label>
                <div class="layui-input-block">
                    <select name="type">
                        <option value="普通" <#if costScheme.type=="普通">selected</#if>>普通</option>
                        <option value="高级" <#if costScheme.type=="高级">selected</#if>>高级</option>
                        <option value="豪华" <#if costScheme.type=="豪华">selected</#if>>豪华</option>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>总价格
                </label>
                <div class="layui-input-block">
                    <input type="number" name="totalMoney" autocomplete="off"
                           placeholder="请填写总价格"
                           class="layui-input" value="${costScheme.totalMoney!"0"}" lay-verify="totalMoney">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>描述
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入描述"  lay-verify="detail" class="layui-textarea" name="detail">${costScheme.detail!""}</textarea>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" <#if costScheme.status==0>checked</#if> value="0" title="启用">
                    <div class="layui-unselect layui-form-radio layui-form-radioed">
                        <i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                        <div>启用</div>
                    </div>
                    <input type="radio" name="status" <#if costScheme.status==1>checked</#if> value="1" title="禁用">
                    <div class="layui-unselect layui-form-radio">
                        <i class="layui-anim layui-icon"></i>
                        <div>禁用</div>
                    </div>
                </div>
            </div>


            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="cost-edit-submit">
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
                    if (value.length <=0) {
                        return '名称不能为空';
                    }
                },
                detail: function (value) {
                    if (value.length <= 0) {
                        return '描述不能为空';
                    }
                },
                totalMoney: function (value) {
                    if (value.length <= 0) {
                        return '总价格不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(cost-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑费用方案成功", function () {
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
