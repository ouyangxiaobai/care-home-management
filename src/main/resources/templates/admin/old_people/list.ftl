<!DOCTYPE html>
<html class="x-admin-sm">
<head>
    <meta charset="UTF-8">
    <title>老年人管理-${title}</title>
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
            <a href="/admin/old_people/list">老年人管理</a>
            <a>
              <cite>老年人列表</cite></a>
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
                            <input type="text" name="name" placeholder="请输入老年人名称" value="${name!""}" autocomplete="off"
                                   class="layui-input">
                        </div>
                        <div class="layui-inline layui-show-xs-block">
                            <button class="layui-btn" type="submit"><i class="layui-icon">&#xe615;</i></button>
                        </div>
                    </form>
                </div>
                       <#include "../common/header-menu.ftl"/>
                <button class="layui-btn" onclick="addRelatives('/admin/relatives/add')">
                    <i class="iconfont icon-nav-list"></i>添加亲属信息
                </button>
                <div class="layui-card-body ">
                    <table class="layui-table layui-form">
                        <thead>
                        <tr>
                            <th>
                                <input type="checkbox" name="" lay-skin="primary">
                            </th>
                            <th>编号</th>
                            <th>姓名</th>
                            <th>性别</th>
                            <th>年龄</th>
                            <th>籍贯</th>
                            <th>联系方式</th>
                            <th>身份证号</th>
                            <th>生日</th>
                            <th>爱好</th>
                            <th>地址</th>
                            <th>健康状态</th>
                            <th>状态</th>
                            <th>创建时间</th>
                            <th>操作</th>
                        </thead>
                        <tbody>
                              <#if pageBean.content??>
                              <#if pageBean.content?size gt 0>
                                  <#list pageBean.content as oldPeople>
                             <tr>
                                 <td>
                                     <input type="checkbox" name="id" value="${oldPeople.id}" lay-skin="primary">
                                 </td>
                                 <td>${oldPeople.no!""}</td>
                                 <td class="td-manage">
                                     ${oldPeople.name!""}
                                 </td>
                                 <td class="td-manage">
                                   <#if oldPeople.gender==0>
                                       男
                                       <#else>
                                       女
                                   </#if>
                                 </td>
                                 <td class="td-manage">
                                   ${oldPeople.age!"0"}
                                 </td>

                                 <td class="td-manage">
                                     ${oldPeople.nativePlace!""}
                                 </td>

                                 <td class="td-manage">
                                     ${oldPeople.mobile!""}
                                 </td>

                                 <td class="td-manage">
                                     ${oldPeople.cardId!""}
                                 </td>

                                 <td class="td-manage">
                                     ${oldPeople.birthday?string("yyyy-MM-dd")!""}
                                 </td>

                                 <td class="td-manage">
                                     ${oldPeople.hobby!""}
                                 </td>
                                 <td class="td-manage">
                                     ${oldPeople.address!""}
                                 </td>
                                 <td class="td-manage">
                                     <#if oldPeople.healthStatus==0>
                                         <span class="layui-btn layui-btn-normal ">健康 </span>
                                     <#else>
                                         <span class="layui-btn layui-btn-danger "> 特殊 </span>
                                     </#if>
                                 </td>

                                 <td class="td-manage">
                                     <#if oldPeople.status==0>
                                         <span class="layui-btn layui-btn-normal ">未入住 </span>
                                     <#elseif oldPeople.status==1>
                                     <span class="layui-btn layui-btn-danger "> 已入住 </span>
                                         <#else>
                                         <span class="layui-btn layui-btn-primary ">居家服务</span>
                                     </#if>
                                 </td>
                                 <td class="td-manage">
                                     ${oldPeople.createTime}
                                 </td>
                                 <td class="td-manage">
                                     <button class="layui-btn view-info-btn" data-info="${oldPeople.info!""}">查看简介</button>
                                     <button class="layui-btn relatives-list-btn" style="margin-left: 0px;margin-top: 5px;" data-id="${oldPeople.id!""}">亲属列表</button>
                                 </td>
                             </tr>
                                  </#list>
                              <#else>
                              <tr>
                                  <td class="td-manage" colspan="20" style="text-align: center">暂无老年人信息</td>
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
                                    <a class="prev" href="list?name=${name!""}&currentPage=1">&lt;&lt;</a>
                                </#if>
                            <#--比如 currentShowPage 里面放的是 1 2 3 4 5  currentPage 1  -->
                                <#list pageBean.currentShowPage as showPage>
                                    <#if showPage==pageBean.currentPage>
                                        <span class="current">${showPage}</span>
                                    <#else>
                                        <a class="num"
                                           href="list?name=${name!""}&currentPage=${showPage}">${showPage}</a>
                                    </#if>
                                </#list>
                                <#if pageBean.totalPage==pageBean.currentPage>
                                    <a class="next" disabled="">&gt;&gt;</a>
                                <#else>
                                    <a class="prev" href="list?name=${name!""}&currentPage=${pageBean.totalPage}">&gt;&gt;</a>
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
        xadmin.open('编辑老年人',url+"?id="+id,600,400);
    }
    //删除事件
    function del(url) {
        //老年人删除
        var checked = $('input[type="checkbox"]:checked');
        var length = checked.length;
        if (length != 1) {
            showWarningMsg("请选择一条数据进行删除");
            return;
        }
        layer.confirm('确认要删除吗？', function (index) {
            var id = checked.val();
            ajaxRequest(url, 'POST', {id: id}, function (result) {
                showSuccessMsg("老年人删除成功", function () {
                    window.location.reload();
                });
            })
        });
    }

    //查看简介信息
    $(".view-info-btn").click(function(){
        var info=$(this).attr("data-info");
        //页面层
        layer.open({
            type: 1,
            title:"老人信息",
            skin: 'layui-layer-rim', //加上边框
            area: ['420px', '240px'], //宽高
            content: ' <div class="layui-form-item layui-form-text">'+info+'</div>'
        });
    });

    //点击添加亲属按钮触发事件
    function addRelatives(url){
        var checked=$('input[type="checkbox"]:checked');
        var length=checked.length;
        if(length!=1){
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条老人资料添加亲属信息");
            return;
        }
        //意思就是获取复选框里的值
        var id=checked.val();
        xadmin.open('添加老人亲属信息',url+"?oid="+id,600,400);
    }

    //查看亲属列表
    $(".relatives-list-btn").click(function () {
        var id=$(this).attr("data-id");
        xadmin.open('添加老人亲属信息',"/admin/relatives/list?oldPeople.id="+id,1500,800);
    })
</script>
<script>var _hmt = _hmt || [];
(function () {
    var hm = document.createElement("script");
    hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
    var s = document.getElementsByTagName("script")[0];
    s.parentNode.insertBefore(hm, s);
})();</script>
</html>