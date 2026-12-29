<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>房间管理-编辑房间</title>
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
            <input type="hidden" name="id" value="${room.id}"/>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属楼栋
                </label>
                <div class="layui-input-block">
                    <select name="building.id">
                        <#if buildList?? && buildList?size gt 0>
                            <#list  buildList as build>
                                <option value="${build.id}" <#if room.building.id==build.id>selected</#if>>${build.name}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>房间号
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="roomNumber" autocomplete="off"
                               placeholder="请填写房间号"
                               class="layui-input" value="${room.roomNumber!""}" lay-verify="roomNumber">
                    </div>
                </div>

            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>楼层
                </label>
                <div class="layui-input-block">
                    <input type="number" name="floor" autocomplete="off"
                           placeholder="请填写楼层"
                           class="layui-input" value="${room.floor!""}" lay-verify="floor">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>床位数
                </label>
                <div class="layui-input-block">
                    <input type="number" name="bedNumber" autocomplete="off"
                           placeholder="请填写床位数"
                           class="layui-input" value="${room.bedNumber!""}" lay-verify="bedNumber">
                </div>
            </div>


            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>备注
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入备注" class="layui-textarea" name="remark">${room.remark!""}</textarea>
                </div>
            </div>

            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="building-edit-submit">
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
                    roomNumber: function (value) {
                        if (value.length <= 0) {
                            return '房间号不能为空';
                        }
                    },
                    bedNumber: function (value) {
                        if (value.length <= 0) {
                            return '床位数不能为空';
                        }
                    },
                    floor: function (value) {
                        if (value.length <= 0) {
                            return '楼层数不能为空';
                        }
                    },
                });

            //监听提交
            form.on('submit(building-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑房间成功", function () {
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
