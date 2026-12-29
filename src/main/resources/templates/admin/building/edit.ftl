<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>楼栋管理-编辑楼栋</title>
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
            <input type="hidden" name="id" value="${building.id}"/>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属养老院
                </label>
                <div class="layui-input-block">
                    <select name="beadHouse.id">
                        <#if beadHoustList?? && beadHoustList?size gt 0>
                            <#list  beadHoustList as bead>
                                <option value="${bead.id}" <#if building.beadHouse.id==bead.id>selected</#if>>${bead.title}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">
                        <span class='x-red'>*</span>名称
                    </label>
                    <div class="layui-input-block">
                        <input type="text" name="name" autocomplete="off"
                               placeholder="请填写名称"
                               class="layui-input" value="${building.name!""}" lay-verify="name">
                    </div>
                </div>

            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>地址
                </label>
                <div class="layui-input-block">
                    <input type="text" name="address" autocomplete="off"
                           placeholder="请填写地址"
                           class="layui-input" value="${building.address!""}" lay-verify="address">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>房间数
                </label>
                <div class="layui-input-block">
                    <input type="number" name="roomNumber" autocomplete="off"
                           placeholder="请填写房间数"
                           class="layui-input"  value="${building.roomNumber!"0"}" lay-verify="roomNumber">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>楼层数
                </label>
                <div class="layui-input-block">
                    <input type="number" name="buildNumber" autocomplete="off"
                           placeholder="请填写楼层数"
                           class="layui-input" value="${building.buildNumber!"0"}">
                </div>
            </div>


            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>备注
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入备注"  class="layui-textarea" name="remark">${building.remark!""}</textarea>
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
                name: function (value) {
                    if (value.length <=0) {
                        return '名称不能为空';
                    }
                },
                address: function (value) {
                    if (value.length <= 0) {
                        return '楼栋地址不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(building-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑楼栋成功", function () {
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
