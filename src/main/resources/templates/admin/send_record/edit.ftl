<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>派出志愿者记录管理-编辑派出志愿者记录</title>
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
            <input type="hidden" name="id" value="${sendRecord.id}"/>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属老年人
                </label>
                <div class="layui-input-block">
                    <select name="oldPeople.id">
                        <#if oldPeopleList?? && oldPeopleList?size gt 0>
                            <#list  oldPeopleList as old>
                                <option value="${old.id}" <#if sendRecord.oldPeople.id==old.id>selected</#if>>${old.name}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>派出志愿者
                </label>
                <div class="layui-input-block">
                    <select name="user.id">
                        <#if volunteerList?? && volunteerList?size gt 0>
                            <#list  volunteerList as vl>
                                <option value="${vl.id}" <#if sendRecord.user.id==vl.id>selected</#if>>${vl.name}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">派出时间</label>
                <div class="layui-input-block">
                    <input type="text" name="sendDate" lay-verify="sendDate" id="edit-sendDate"
                           placeholder="请填写派出时间" autocomplete="off" value="${sendRecord.sendDate?string("yyyy-MM-dd")}"
                           class="layui-input">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">派出积分</label>
                <div class="layui-input-block">
                    <input type="number" name="integral" lay-verify="integral" id="edit-integral"
                           placeholder="请填写派出积分" value="${sendRecord.integral!"0"}" autocomplete="off"
                           class="layui-input">
                </div>
            </div>

            <div class="layui-form-item layui-form-text">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>事件
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入事件"   class="layui-textarea"  lay-verify="reason" name="reason">${sendRecord.reason!""}</textarea>
                </div>
            </div>
           
            
            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="send-record-edit-submit">
                    保存
                </button>
            </div>
        </form>
    </div>
</div>
<#include  "../common/footer.ftl"/>
<script>
    layui.use(['form', 'layer', 'element', 'upload','laydate'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
                layer = layui.layer;
                element = layui.element;
            var laydate = layui.laydate;
            //执行一个laydate实例
            //日期范围选择
            laydate.render({trigger: 'click',
                elem: '#edit-sendDate'
            });
            //自定义验证规则
            form.verify({
                integral: function (value) {
                    if (value.length <=0) {
                        return '派出积分不能为空';
                    }
                },
                sendDate: function (value) {
                    if (value.length <= 0) {
                        return '派出日期不能为空';
                    }
                },
                reason:function(value){
                    if (value.length <= 0) {
                        return '派出事件不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(send-record-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑派出志愿者记录成功", function () {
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
