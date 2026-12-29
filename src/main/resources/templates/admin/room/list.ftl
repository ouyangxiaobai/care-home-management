<!DOCTYPE html>
<html class="x-admin-sm">
<head>
    <meta charset="UTF-8">
    <title>房间管理-${title}</title>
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
            <a href="/admin/room/list">房间管理</a>
            <a>
              <cite>房间列表</cite></a>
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
                            <input type="text" name="roomNumber" placeholder="请输入房间号" value="${roomNumber!""}" autocomplete="off"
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
                            <th>房间号</th>
                            <th>所属楼栋</th>
                            <th>楼层</th>
                            <th>床位数</th>
                            <th>剩余床位数</th>
                            <th>状态</th>
                            <th>备注</th>
                            <th>创建时间</th>
                        </thead>
                        <tbody>
                              <#if pageBean.content??>
                              <#if pageBean.content?size gt 0>
                                  <#list pageBean.content as room>
                             <tr>
                                 <td>
                                     <input type="checkbox" name="id" value="${room.id}" lay-skin="primary">
                                 </td>
                                 <td>${room.roomNumber!""}</td>
                                 <td>${room.building.name!""}</td>
                                 <td class="td-manage">
                                   ${room.floor!"0"}
                                 </td>
                                 <td class="td-manage">
                                     ${room.bedNumber!"0"}
                                 </td>
                                 <td class="td-manage">
                                     ${room.defaultNumber!"0"}
                                 </td>

                                 <td class="td-manage">
                                    <#if room.status==0>
                                       正常
                                        <#else>
                                        <span class="layui-badge">已住满</span>
                                    </#if>
                                 </td>
                                 <td class="td-manage">
                                     ${room.remark!""}
                                 </td>

                                 <td class="td-manage">
                                     ${room.createTime}
                                 </td>
                             </tr>
                                  </#list>
                              <#else>
                              <tr>
                                  <td class="td-manage" colspan="15" style="text-align: center">暂无房间信息</td>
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
                                    <#--这里的list就相当于/admin/role/list-->
                                         <a class="prev" href="list?roomNumber=${roomNumber!""}&currentPage=1">&lt;&lt;</a>
                                    </#if>
                        <#--比如 currentShowPage 里面放的是 1 2 3 4 5  currentPage 1  -->
                                    <#list pageBean.currentShowPage as showPage>
                                        <#if showPage==pageBean.currentPage>
                                            <span class="current">${showPage}</span>
                                        <#else>
                                            <a class="num"
                                               href="list?roomNumber=${roomNumber!""}&currentPage=${showPage}">${showPage}</a>
                                        </#if>
                                    </#list>
                                    <#if pageBean.totalPage==pageBean.currentPage>
                                          <a class="next" disabled="">&gt;&gt;</a>
                                    <#else>
                                      <a class="prev" href="list?roomNumber=${roomNumber!""}&currentPage=${pageBean.totalPage}">&gt;&gt;</a>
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
    function edit(url){
        var checked=$('input[type="checkbox"]:checked');
        var length=checked.length;
        if(length!=1){
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条数据进行编辑");
            return;
        }
        //意思就是获取复选框里的值
        var id=checked.val();
        xadmin.open('编辑房间',url+"?id="+id,600,400);
    }
    //删除事件
    function del(url) {
        //房间删除
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            showWarningMsg("请选择一条数据进行删除");
            return;
        }
        layer.confirm('确认要删除吗？', function (index) {
            var id = checked.val();
            ajaxRequest(url, 'POST', {id: id}, function (result) {
                showSuccessMsg("房间删除成功", function () {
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