<!DOCTYPE html>
<html class="x-admin-sm">
<head>
    <meta charset="UTF-8">
    <title>查看原入住记录管理</title>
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
            <a>
              <cite>查看原入住记录列表</cite></a>
          </span>
    <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right"
       onclick="location.reload()" title="刷新">
        <i class="layui-icon layui-icon-refresh" style="line-height:30px"></i></a>
</div>
<div class="layui-fluid">
    <div class="layui-row layui-col-space15">
        <div class="layui-col-md12">
            <div class="layui-card">
                <#include "../common/header-menu.ftl"/>
                <div class="layui-card-body ">
                    <table class="layui-table layui-form">
                        <thead>
                        <tr>
                            <th>
                                <input type="checkbox" name="" lay-skin="primary">
                            </th>
                            <th>所属老人</th>
                            <th>所属养老院</th>
                            <th>选择的方案</th>
                            <th>开始日期</th>
                            <th>结束日期</th>
                            <th>所属护工</th>
                            <th>所属楼房</th>
                            <th>所属房间</th>
                            <th>天数</th>
                            <th>总费用</th>
                            <th>备注</th>
                            <th>状态</th>
                            <th>创建时间</th>
                        </thead>
                        <tbody>

                                    <tr>
                                        <td>
                                            <input type="checkbox" name="id" value="${checkIn.id}" lay-skin="primary">
                                        </td>
                                        <td>${checkIn.oldPeople.name!""}</td>
                                        <td>${checkIn.beadHouse.title!""}</td>
                                        <td class="td-manage">
                                            ${checkIn.costScheme.name!""}
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.startDate?string("yyyy-MM-dd")!""}
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.endDate?string("yyyy-MM-dd")!""}
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.nurseWork.name!""}
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.building.name!""}
                                        </td>

                                        <td class="td-manage">
                                            ${checkIn.room.roomNumber!""}
                                        </td>

                                        <td class="td-manage">
                                            ${checkIn.days!""}
                                        </td>

                                        <td class="td-manage">
                                            ${checkIn.totalCost!""}
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.remark!""}
                                        </td>

                                        <td class="td-manage">
                                            <#if checkIn.status==0>
                                                <span class="layui-btn layui-btn-normal ">查看原入住记录</span>
                                            <#elseif checkIn.status==1>
                                                <span class="layui-btn layui-btn-danger ">已转房</span>
                                            </#if>
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.createTime}
                                        </td>
                                    </tr>

                        </tbody>
                    </table>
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

    });

</script>
<script>var _hmt = _hmt || [];
    (function () {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
    })();</script>
</html>