<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>菜单管理-${title}</title>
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
                <a href="/admin/menu/list">菜单管理</a>
                <a>
                    <cite>菜单列表</cite></a>
            </span>
    <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right"
       onclick="location.reload()" title="刷新">
        <i class="layui-icon layui-icon-refresh" style="line-height:30px"></i>
    </a>
</div>
<div class="layui-fluid">
    <div class="layui-row layui-col-space15">
        <div class="layui-col-md12">
            <div class="layui-card">
               <#-- <div class="layui-card-body ">
                    <form class="layui-form layui-col-space5" action="list" method="get">
                        <div class="layui-input-inline layui-show-xs-block">
                            <input class="layui-input" placeholder="请输入菜单名称" name="name"></div>
                        <div class="layui-inline layui-show-xs-block">
                            <button class="layui-btn"  type="submit"><i class="layui-icon">&#xe615;</i></button>
                        </div>
                    </form>
                </div>-->
               <#-- <div class="layui-card-header">
                    <button class="layui-btn" onclick="xadmin.open('添加菜单','/admin/menu/add',600,400)">
                        <i class="iconfont icon-add-select"></i>添加
                    </button>
                    <button class="layui-btn" onclick="edit('/admin/menu/edit')">
                        <i class="layui-icon">&#xe642;</i>编辑
                    </button>
                    <button class="layui-btn layui-btn-danger" onclick="del('/admin/menu/delete')">
                        <i class="layui-icon"></i>删除
                    </button>
                </div>-->
                    <#include "../common/header-menu.ftl"/>
                <div class="layui-card-body ">
                    <table class="layui-table layui-form">
                        <thead>
                        <tr>
                            <th width="20">
                                <input type="checkbox" name="menuId" lay-skin="primary">
                            </th>
                            <th width="100">菜单名称</th>
                            <th>菜单url</th>
                            <th width="100">菜单icon</th>
                            <th width="80">排序</th>
                            <th width="80">是否按钮</th>
                            <th width="80">是否显示</th>
                            <td>添加时间</td>
                        </thead>
                        <tbody class="x-cate">
                              <#if topMenus??>
                                  <#list topMenus as top>
            <tr cate-id='${top.id}' fid='0'>
                <td>
                    <input type="checkbox" value="${top.id}" name="" lay-skin="primary">
                </td>
                <td>
                    <i class="layui-icon x-show" status='true'>&#xe623;</i>
                    ${top.name}
                </td>
                <td>${top.url}</td>
                <td>${top.icon}</td>
                <td>${top.sort}</td>
                <td>
                    <#if top.button==false>
                        <font style="color: red;">否</font>
                    <#else>
                         <font style="color: green;">是</font>
                    </#if>

                </td>
                <td>
                    <#if top.show==false>
                        <font style="color: red;">否</font>
                    <#else>
                        <font style="color: green;">是</font>
                    </#if>
                </td>
                <td>${top.createTime}</td>
            </tr>  <#--这里不放结尾标签-->
                                  <#--在这里循环二级的-->
                                      <#if secondMenus??>
                                          <#list secondMenus as second>
                                              <#if top.id==second.parent.id>
                                           <tr cate-id='${second.id}' fid='${second.parent.id}'>
                                               <td>
                                                   <input type="checkbox" value="${second.id}" name="menuId" lay-skin="primary">
                                               </td>
                                               <td>
                                                   &nbsp;&nbsp;&nbsp;&nbsp;
                                                   <i class="layui-icon x-show" status='true'>&#xe623;</i>
                                                   ${second.name}
                                               </td>
                                               <td>${second.url}</td>
                                               <td>${second.icon}</td>
                                               <td>${second.sort}</td>
                                               <td>
                                                <#if second.button==false>
                                                    <font style="color: red;">否</font>
                                                <#else>
                                                     <font style="color: green;">是</font>
                                                </#if>
                                               </td>
                                               <td>
                                                <#if second.show==false>
                                                    <font style="color: red;">否</font>
                                                <#else>
                                                  <font style="color: green;">是</font>
                                                </#if>
                                               </td>
                                               <td>${second.createTime}</td>
                                           </tr>
                                              <#--放三级菜单的list-->
                                                  <#if thirdMenu ??>
                                                      <#list thirdMenu as third>
                                                          <#if second.id==third.parent.id>
 <tr cate-id='${third.id}' fid='${third.parent.id}'>
     <td>
         <input type="checkbox" name="menuId" value="${third.id}" lay-skin="primary">
     </td>
     <td>
         &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
         ├${third.name}
     </td>
     <td>${third.url}</td>
     <td>${third.icon}</td>
     <td>${third.sort}</td>
     <td>
        <#if third.button==false>
            <font style="color: red;">否</font>
        <#else>
              <font style="color: green;">是</font>
        </#if>
     </td>
     <td>
         <#if third.show==false>
             <font style="color: red;">否</font>
         <#else>
               <font style="color: green;">是</font>
         </#if>
     </td>
     <td>${third.createTime}</td>
 </tr>
                                                          </#if>
                                                      </#list>
                                                  </#if>
                                              </#if>
                                          </#list>
                                      </#if>
                                  </#list>
                              </#if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
          <#include  "../common/footer.ftl"/>
<script>
    layui.use(['form'], function () {
        form = layui.form;

    });

    /*用户-删除*/
    function member_del(obj, id) {
        layer.confirm('确认要删除吗？', function (index) {
            //发异步删除数据
            $(obj).parents("tr").remove();
            layer.msg('已删除!', {icon: 1, time: 1000});
        });
    }

    // 分类展开收起的分类的逻辑
    //
    $(function () {
        $("tbody.x-cate tr[fid!='0']").hide();
        // 栏目多级显示效果
        $('.x-show').click(function () {
            if ($(this).attr('status') == 'true') {
                $(this).html('&#xe625;');
                $(this).attr('status', 'false');
                cateId = $(this).parents('tr').attr('cate-id');
                $("tbody tr[fid=" + cateId + "]").show();
            } else {
                cateIds = [];
                $(this).html('&#xe623;');
                $(this).attr('status', 'true');
                cateId = $(this).parents('tr').attr('cate-id');
                getCateId(cateId);
                for (var i in cateIds) {
                    $("tbody tr[cate-id=" + cateIds[i] + "]").hide().find('.x-show').html('&#xe623;').attr('status', 'true');
                }
            }
        })
    })

    var cateIds = [];

    function getCateId(cateId) {
        $("tbody tr[fid=" + cateId + "]").each(function (index, el) {
            id = $(el).attr('cate-id');
            cateIds.push(id);
            getCateId(id);
        });
    }

    //菜单编辑按钮
    function edit(url) {
        var checked=$('input[type="checkbox"]:checked');
        var length=checked.length;
        if(length!=1){
            //因为编辑只能编辑一个 不能多编辑
            showWarningMsg("请选择一条数据进行编辑");
            return;
        }
        //意思就是获取复选框里的值
        var id=checked.val();
        xadmin.open('编辑菜单','/admin/menu/edit?id='+id,600,400);
    }

    //删除事件
    function del(url){
        var checked=$('input[type="checkbox"]:checked');
        var length=checked.length;
        if(length==0){
            showWarningMsg("请至少选择一条数据进行删除");
            return;
        }
        layer.confirm('确认要删除吗？', function (index) {
            var ids="";
            $('input[type="checkbox"]:checked').each(function (i,e) {
                ids+=$(e).val()+",";
            })
            ajaxRequest('/admin/menu/delete','POST',{ids:ids},function(result){
                showSuccessMsg("菜单删除成功",function(){
                    window.location.reload();
                });
            })
        });
    }
</script>
</body>
</html>
