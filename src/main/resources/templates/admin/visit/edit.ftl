<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>来访管理-编辑来访</title>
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
            <input type="hidden" name="id" value="${visit.id}"/>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>姓名
                </label>
                <div class="layui-input-block">
                    <input type="text" name="name" autocomplete="off"
                           placeholder="请填写姓名"
                           class="layui-input" lay-verify="name" value="${visit.name!""}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>性别
                </label>
                <div class="layui-input-block">
                    <select name="beadHouse.id">
                        <option value="0" <#if visit.gender==0>selected</#if>>男</option>
                        <option value="1"  <#if visit.gender==1>selected</#if>>女</option>
                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>年龄
                </label>
                <div class="layui-input-block">
                    <input type="number" name="age" autocomplete="off"
                           placeholder="请填写年龄"
                           class="layui-input" lay-verify="age" value="${visit.age!"0"}">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>手机号
                </label>
                <div class="layui-input-block">
                    <input type="tel" name="mobile" autocomplete="off"
                           placeholder="请填写手机号"
                           class="layui-input" lay-verify="mobile" value="${visit.mobile!""}">
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属老年人
                </label>
                <div class="layui-input-block">
                    <select name="oldPeople.id">
                        <#if oldPeopleList?? && oldPeopleList?size gt 0>
                            <#list  oldPeopleList as old>
                                <option value="${old.id}" <#if visit.oldPeople.id==old.id>selected</#if>>${old.name}</option>
                            </#list>
                        </#if>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>来访人数
                </label>
                <div class="layui-input-block">
                    <input type="number" name="personalNumber" autocomplete="off"
                           placeholder="请填写来访人数"
                           class="layui-input" lay-verify="personalNumber" value="${visit.personalNumber!"0"}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">来访日期</label>
                <div class="layui-input-block">
                    <input type="text" name="visitDate" lay-verify="visitDate" id="edit-visitDate" placeholder="请填写来访日期"
                           autocomplete="off"
                           class="layui-input" value="${visit.visitDate?string("yyyy-MM-dd")}">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">离开日期</label>
                <div class="layui-input-block">
                    <input type="text" name="leaveDate" lay-verify="leaveDate" id="edit-leaveDate" placeholder="请填写离开日期"
                           autocomplete="off"
                           class="layui-input" >
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>事由
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入事由" lay-verify="remark" class="layui-textarea" name="remark">${visit.remark!""}</textarea>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">状态</label>
                <div class="layui-input-block">
                    <input type="radio" name="status" value="0" title="探访中"  <#if visit.status==0>checked</#if>>
                    <input type="radio" name="status" value="1" title="探访结束" <#if visit.status==1>checked</#if>>
                </div>
            </div>
            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="visit-edit-submit">
                    保存
                </button>
            </div>
        </form>
    </div>
</div>
<#include  "../common/footer.ftl"/>
<script>


    layui.use(['form', 'layer', 'element', 'upload', 'laydate'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
                layer = layui.layer;
            element = layui.element;
            var laydate = layui.laydate;
            //执行一个laydate实例
            //日期范围选择
            laydate.render({trigger: 'click',
                elem: '#edit-visitDate'
            });
            laydate.render({trigger: 'click',
                elem: '#edit-leaveDate'
            });
            //自定义验证规则
            form.verify({
                name: function (value) {
                    if (value.length <= 0) {
                        return '姓名不能为空';
                    }
                },
                age: function (value) {
                    if (value.length <= 0) {
                        return '年龄不能为空';
                    }
                },
                mobile: function (value) {
                    if (value.length <= 0) {
                        return '手机号不能为空';
                    }
                },
                personalNumber: function (value) {
                    if (value.length <= 0) {
                        return "来访人数不能为空";
                    }
                },
                visitDate: function (value) {
                    if (value.length <= 0) {
                        return "探访日期不能为空";
                    }
                },
                leaveDate: function (value) {
                    if (value.length <= 0) {
                        return "离开日期不能为空";
                    }
                },
                remark: function (value) {
                    if (value.length <= 0) {
                        return "事由不能为空";
                    }
                }

            });

            //监听提交
            form.on('submit(visit-edit-submit)',
                function (data) {
                    ajaxRequest('edit', 'post', data.field, function (result) {
                        showSuccessMsg("编辑来访成功", function () {
                            xadmin.close();
                            // 可以对父窗口进行刷新
                            xadmin.father_reload();
                        });

                    });
                    return false;
                });

        });
</script>
<script>var _hmt = _hmt || [];
    (function () {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
    })();</script>
</body>

</html>
