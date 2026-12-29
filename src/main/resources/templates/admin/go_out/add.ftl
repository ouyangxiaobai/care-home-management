<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>外出管理-添加外出</title>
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
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属老年人
                </label>
                <div class="layui-input-block">
                    <select name="oldPeople.id" lay-filter="selectRela">
                        <option value="-1">--请选择--</option>
                        <#if oldPeopleList?? && oldPeopleList?size gt 0>
                            <#list  oldPeopleList as old>
                                <option value="${old.id}">${old.name}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属亲属
                </label>
                <div class="layui-input-block">
                    <select name="relatives.id" id="add-relatives" lay-verify="relatives">

                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">开始日期</label>
                <div class="layui-input-block">
                    <input type="text" name="startDate" lay-verify="startDate" id="add-startDate" placeholder="请填写开始日期" autocomplete="off"
                           class="layui-input">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">结束日期</label>
                <div class="layui-input-block">
                    <input type="text" name="endDate" lay-verify="endDate" id="add-endDate" placeholder="请填写结束日期" autocomplete="off"
                           class="layui-input">
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>原因
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入原因"  lay-verify="cause" class="layui-textarea" name="cause"></textarea>
                </div>
            </div>


            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="go-out-add-submit">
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
                elem: '#add-startDate'
                //或 range: '~' 来自定义分割字符
            });
            laydate.render({trigger: 'click',
                elem: '#add-endDate'
                //或 range: '~' 来自定义分割字符
            });
            //自定义验证规则
            form.verify({
                relatives: function (value) {
                    if (value==-1) {
                        return '请选择亲属';
                    }
                },
                startDate: function (value) {
                    if (value.length<=0) {
                        return '开始日期不能为空';
                    }
                },
                endDate: function (value) {
                    if (value.length<=0) {
                        return '结束日期不能为空';
                    }
                },
                cause:function(value) {
                if(value.length<=0){
                    return "外出原因不能为空";
                }
            }

            });

            //选择老人时筛选亲属
            form.on('select(selectRela)', function (data) {
                var value = data.value;
                if(value!=-1){
                    ajaxRequest('get_relatives', 'post', {oid: value}, function (result) {
                        var data = result.data;
                        var option = '';
                        for (var i = 0; i < data.length; i++) {
                            option += '<option value="' + data[i].id + '">' + data[i].name + '</option>';
                        }
                        $("#add-relatives").empty();
                        $("#add-relatives").append(option);
                        form.render();
                    });
                }else{
                    $("#add-relatives").empty();
                    form.render();
                }

            });

            //监听提交
            form.on('submit(go-out-add-submit)',
                function (data) {
                    ajaxRequest('add', 'post', data.field, function (result) {
                        showSuccessMsg("添加外出成功", function () {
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
