<!DOCTYPE html>
<html class="x-admin-sm">
<head>
    <meta charset="UTF-8">
    <title>派出志愿者记录管理-${title!""}</title>
    <meta name="renderer" content="webkit">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport"
          content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi"/>
    <#include "../common/header.ftl"/>

</head>
<body>
<div class="x-nav">
          <span class="layui-breadcrumb">
            <a href="/system/index">首页</a>
            <a href="/admin/send_record/list">派出志愿者记录</a>
            <a>
              <cite>派出志愿者记录列表</cite></a>
          </span>
    <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right"
       onclick="location.reload()" title="刷新">
        <i class="layui-icon layui-icon-refresh" style="line-height:30px"></i></a>
</div>
<div class="layui-fluid">
    <div class="layui-row layui-col-space15">
        <div class="layui-col-md12">
            <div class="layui-card">
                <div class="layui-card-body ">
                    <form class="layui-form layui-col-space5" action="list" method="get">
                        <div class="layui-inline layui-show-xs-block">
                            <input type="text" name="user.name" value="${name!""}" placeholder="请输入志愿者名称"
                                   autocomplete="off" class="layui-input">
                        </div>
                        <div class="layui-inline layui-show-xs-block">
                            <button class="layui-btn" lay-submit=""><i class="layui-icon">&#xe615;</i></button>
                        </div>
                    </form>
                </div>
                <#include "../common/header-menu.ftl"/>
                <div class="layui-card-body ">
                    <table class="layui-table layui-form">
                        <thead>
                        <tr>
                            <th>
                                <input type="checkbox" name="" lay-skin="primary">
                            </th>
                            <th>代管老人</th>
                            <th>老人居住地</th>
                            <th>派出志愿者</th>
                            <th>手机号</th>
                            <th>派出时间</th>
                            <th>完成时间</th>
                            <th>理由</th>
                            <th>派出积分</th>
                            <th>状态</th>
                            <th>创建时间</th>
                        </thead>
                        <tbody>
                        <#if pageBean.content??>
                            <#if pageBean.content?size gt 0>
                                <#list pageBean.content as sendRecord>
                                    <tr>
                                        <td>
                                            <input type="checkbox" name="id" data-status="${sendRecord.status}" value="${sendRecord.id}" lay-skin="primary">
                                        </td>

                                        <td>${sendRecord.oldPeople.name}</td>
                                        <td>${sendRecord.oldPeople.address!""}</td>
                                        <td>${sendRecord.user.name}</td>
                                        <td>${sendRecord.user.mobile!""}</td>
                                        <td>${sendRecord.sendDate?string("yyyy-MM-dd")!""}</td>

                                        <td>
                                            <#if sendRecord.completeDate??>
                                                ${sendRecord.completeDate?string("yyyy-MM-dd")!""}
                                                <#else>

                                            </#if>
                                        </td>
                                        <td>${sendRecord.reason!""}</td>
                                        <td>${sendRecord.integral!""}</td>

                                        <td class="td-status">
                                            <#if sendRecord.status==0>
                                                <span class="layui-btn layui-btn-normal layui-btn-mini">未完成</span>
                                            <#else>
                                                <span class="layui-btn layui-btn-danger layui-btn-mini">已完成</span>
                                            </#if>
                                        </td>
                                        <td>${sendRecord.createTime}</td>
                                    </tr>

                                </#list>
                            <#else>
                                <tr>
                                    <td style="text-align: center" colspan="20">暂无派出志愿者记录信息</td>
                                </tr>
                            </#if>
                        </#if>

                        </tbody>
                    </table>
                </div>
                <div class="layui-card-body ">
                    <div class="page">
                        <div>
                            <#if pageBean.currentPage==1>
                                <a class="prev" disabled="">&lt;&lt;</a>
                            <#else>
                            <#--相当于/admin/user/list-->
                                <a class="prev" href="list?user.name=${name!""}&currentPage=1">&lt;&lt;</a>
                            </#if>
                            <#--比如 currentShowPage 里面放的是 1 2 3 4 5  currentPage 1  -->
                            <#list pageBean.currentShowPage as showPage>
                                <#if showPage==pageBean.currentPage>
                                    <span class="current">${showPage}</span>
                                <#else>
                                    <a class="num" href="list?user.name=${name!""}&currentPage=${showPage}">${showPage}</a>
                                </#if>
                            </#list>
                            <#if pageBean.totalPage==pageBean.currentPage>
                                <a class="next" disabled="">&gt;&gt;</a>
                            <#else>
                                <a class="prev"
                                   href="list?user.name=${name!""}&currentPage=${pageBean.totalPage}">&gt;&gt;</a>
                            </#if>

                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
<#include  "../common/footer.ftl"/>

<script>
    layui.use(['laydate', 'form'], function () {
        var laydate = layui.laydate;
        var form = layui.form;

        //执行一个laydate实例
        laydate.render({trigger: 'click',
            elem: '#start' //指定元素
        });

        //执行一个laydate实例
        laydate.render({trigger: 'click',
            elem: '#end' //指定元素
        });
    });


    //点击删除按钮执行操作
    function del(url) {
        //角色删除 不能多删除  因为有外键关联
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            showWarningMsg("请选择一条数据进行删除");
            return;
        }
        layer.confirm('确认要删除吗？', function (index) {
            var id = checked.val();
            ajaxRequest(url, 'POST', {id: id}, function (result) {
                showSuccessMsg("派出志愿者记录删除成功", function () {
                    window.location.reload();
                });
            })
        });

    }


    //点击编辑按钮触发事件
    function edit(url) {
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条数据进行编辑");
            return;
        }
        //意思就是获取复选框里的值
        var id = checked.val();
        xadmin.open('编辑派出志愿者记录', url + "?id=" + id, 600, 400);
    }

    //完成操作
    function complete(url){
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条数据进行完成任务");
            return;
        }
        //意思就是获取复选框里的值
        var id = checked.val();
        var status=checked.attr("data-status");
        if(status!=0){
            showWarningMsg("当前任务已经完成");
            return;
        }
        ajaxRequest(url, 'post',{id:id}, function (result) {
            showSuccessMsg("完成任务成功", function () {
                xadmin.close();
                // 可以对父窗口进行刷新
                xadmin.father_reload();
            });
        });
    }

</script>
<script>var _hmt = _hmt || [];
    (function () {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
    })();</script>
</html>