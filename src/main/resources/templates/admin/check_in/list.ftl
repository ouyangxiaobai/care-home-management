<!DOCTYPE html>
<html class="x-admin-sm">
<head>
    <meta charset="UTF-8">
    <title>入住管理-${title}</title>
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
            <a href="/admin/check_in/list">入住管理</a>
            <a>
              <cite>入住列表</cite></a>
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
                            <input type="text" name="oldPeople.name" placeholder="请输入老人姓名"
                                   value="${name!""}" autocomplete="off"
                                   class="layui-input">
                        </div>
                        <div class="layui-inline layui-show-xs-block">
                            <button class="layui-btn" type="submit"><i class="layui-icon">&#xe615;</i></button>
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
                            <th>入住人</th>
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
                        <#if pageBean.content??>
                            <#if pageBean.content?size gt 0>
                                <#list pageBean.content as checkIn>
                                    <tr>
                                        <td>
                                            <input type="checkbox" name="id" data-status="${checkIn.status}" value="${checkIn.id}" lay-skin="primary">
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
                                                <span class="layui-btn layui-btn-normal ">入住</span>
                                            <#elseif checkIn.status==1>
                                                <span class="layui-btn layui-btn-danger ">已转房</span>
                                                <#else>
                                                <span class="layui-btn layui-btn-primary ">已退房</span>
                                            </#if>
                                        </td>
                                        <td class="td-manage">
                                            ${checkIn.createTime}
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td class="td-manage" colspan="20" style="text-align: center">暂无入住信息</td>
                                </tr>
                            </#if>
                        </#if>
                        </tbody>
                    </table>
                </div>
                <div class="layui-card-body ">
                    <div class="page">
                        <div>
                            <#if pageBean.total!=0>
                                <#if pageBean.currentPage==1>
                                    <a class="prev" disabled="">&lt;&lt;</a>
                                <#else>
                                <#--这里的list就相当于/admin/role/list-->
                                    <a class="prev" href="list?oldPeople.name=${name!""}&currentPage=1">&lt;&lt;</a>
                                </#if>
                            <#--比如 currentShowPage 里面放的是 1 2 3 4 5  currentPage 1  -->
                                <#list pageBean.currentShowPage as showPage>
                                    <#if showPage==pageBean.currentPage>
                                        <span class="current">${showPage}</span>
                                    <#else>
                                        <a class="num"
                                           href="list?oldPeople.name=${name!""}&currentPage=${showPage}">${showPage}</a>
                                    </#if>
                                </#list>
                                <#if pageBean.totalPage==pageBean.currentPage>
                                    <a class="next" disabled="">&gt;&gt;</a>
                                <#else>
                                    <a class="prev"
                                       href="list?oldPeople.name=${name!""}&currentPage=${pageBean.totalPage}">&gt;&gt;</a>
                                </#if>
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

    });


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
        xadmin.open('编辑入住', url + "?id=" + id, 600, 400);
    }

    //删除事件
    function del(url) {
        //入住删除
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            showWarningMsg("请选择一条数据进行删除");
            return;
        }
        layer.confirm('确认要删除吗？', function (index) {
            var id = checked.val();
            ajaxRequest(url, 'POST', {id: id}, function (result) {
                showSuccessMsg("入住删除成功", function () {
                    window.location.reload();
                });
            })
        });
    }


    //点击转房按钮触发事件
    function transfer(url) {
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条数据进行转房");
            return;
        }
        var status=$(checked).attr("data-status");
        if(status!=0){
            showWarningMsg("当前状态不可转房");
            return;
        }
        //意思就是获取复选框里的值
        var id = checked.val();
        xadmin.open('转房信息', url + "?cid=" + id, 600, 400);
    }


    //退房
    function checkOut(url){
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            showWarningMsg("请选择一条数据进行退房");
            return;
        }
        var status=$(checked).attr("data-status");
        if(status==2){
            showWarningMsg("你已经退过房了哦");
            return;
        }
        layer.confirm('确认要退房吗？', function (index) {
            var id = checked.val();
            ajaxRequest(url, 'POST', {id: id}, function (result) {
                showSuccessMsg("退房成功", function () {
                    window.location.reload();
                });
            })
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