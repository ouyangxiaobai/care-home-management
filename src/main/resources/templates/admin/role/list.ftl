<!DOCTYPE html>
<html class="x-admin-sm">
    <head>
        <meta charset="UTF-8">
        <title>角色管理-${title}</title>
        <meta name="renderer" content="webkit">
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <meta name="viewport" content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi" />
         <#include "../common/header.ftl"/>


    </head>
    <body>
        <div class="x-nav">
          <span class="layui-breadcrumb">
            <a href="/system/index">首页</a>
            <a href="/admin/role/list">角色管理</a>
            <a>
              <cite>角色列表</cite></a>
          </span>
          <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right" onclick="location.reload()" title="刷新">
            <i class="layui-icon layui-icon-refresh" style="line-height:30px"></i></a>
        </div>
        <div class="layui-fluid">
            <div class="layui-row layui-col-space15">
                <div class="layui-col-md12">
                    <div class="layui-card">
                        <div class="layui-card-body ">
                            <form class="layui-form layui-col-space5" action="list" method="get">
                                <div class="layui-inline layui-show-xs-block">
                                    <input type="text" name="name"  placeholder="请输入角色名称" value="${name!""}" autocomplete="off" class="layui-input">
                                </div>
                                <div class="layui-inline layui-show-xs-block">
                                    <button class="layui-btn" type="submit" ><i class="layui-icon">&#xe615;</i></button>
                                </div>
                            </form>
                        </div>
                       <#include "../common/header-menu.ftl"/>
                        <#--<div class="layui-card-header">
                            <button class="layui-btn" onclick="xadmin.open('添加角色','/admin/role/add',600,400)">
                                <i class="iconfont icon-add-select"></i>添加
                            </button>
 <button class="layui-btn" onclick="edit('/admin/role/edit')">
                            <i class="layui-icon">&#xe642;</i>编辑
                        </button>
                            <button class="layui-btn layui-btn-danger" onclick="del('/admin/role/delete')">
                                <i class="layui-icon"></i>删除
                            </button>
                        </div>-->

                        <div class="layui-card-body ">
                            <table class="layui-table layui-form">
                              <thead>
                                <tr>
                                  <th>
                                    <input type="checkbox" name=""  lay-skin="primary">
                                  </th>
                                  <th>角色名称</th>
                                    <th>状态</th>
                                  <th>备注</th>

                              </thead>
                              <tbody>
                              <#if pageBean.content??>
                              <#if pageBean.content?size gt 0>
                                  <#list pageBean.content as role>
                             <tr>
                                 <td>
                                     <input type="checkbox" name="id" value="${role.id}"  lay-skin="primary">
                                 </td>
                                 <td>${role.name}</td>
                                 <td class="td-status">
                                    <#if role.status==0>
                                        <font style="color: green">正常</font>
                                    <#else>
                                        <font style="color: red">冻结</font>
                                    </#if>
                                 </td>
                                 <td class="td-manage">
                                     ${role.remark!""}
                                 </td>
                             </tr>
                                  </#list>
                              <#else>
                              <tr >
                                  <td class="td-manage" colspan="5" style="text-align: center">暂无角色信息</td>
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
                                          <a class="prev" disabled="" >&lt;&lt;</a>
                                    <#else>
                                    <#--这里的list就相当于/admin/role/list-->
                                         <a class="prev" href="list?name=${name!""}&currentPage=1">&lt;&lt;</a>
                                    </#if>
                                    <#--比如 currentShowPage 里面放的是 1 2 3 4 5  currentPage 1  -->
                                    <#list pageBean.currentShowPage as showPage>
                                        <#if showPage==pageBean.currentPage>
                                            <span class="current">${showPage}</span>
                                        <#else>
                                            <a class="num" href="list?name=${name!""}&currentPage=${showPage}">${showPage}</a>
                                        </#if>
                                    </#list>
                                    <#if pageBean.totalPage==pageBean.currentPage>
                                          <a class="next" disabled="">&gt;&gt;</a>
                                    <#else>
                                      <a class="prev" href="list?name=${name!""}&currentPage=${pageBean.totalPage}">&gt;&gt;</a>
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
      layui.use(['laydate','form'], function(){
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

       /*用户-停用*/
      function member_stop(obj,id){
          layer.confirm('确认要停用吗？',function(index){

              if($(obj).attr('title')=='启用'){

                //发异步把用户状态进行更改
                $(obj).attr('title','停用')
                $(obj).find('i').html('&#xe62f;');

                $(obj).parents("tr").find(".td-status").find('span').addClass('layui-btn-disabled').html('已停用');
                layer.msg('已停用!',{icon: 5,time:1000});

              }else{
                $(obj).attr('title','启用')
                $(obj).find('i').html('&#xe601;');

                $(obj).parents("tr").find(".td-status").find('span').removeClass('layui-btn-disabled').html('已启用');
                layer.msg('已启用!',{icon: 5,time:1000});
              }
              
          });
      }

      /*用户-删除*/
      function member_del(obj,id){
          layer.confirm('确认要删除吗？',function(index){
              //发异步删除数据
              $(obj).parents("tr").remove();
              layer.msg('已删除!',{icon:1,time:1000});
          });
      }

      //删除事件
      function del(url){
          //角色删除 不能多删除  因为有外键关联
          var checked=$('input[type="checkbox"]:checked');
          var length=checked.length;
          if(length!=1){
              showWarningMsg("请选择一条数据进行删除");
              return;
          }
          layer.confirm('确认要删除吗？', function (index) {
              var id=checked.val();
              ajaxRequest(url,'POST',{id:id},function(result){
                  showSuccessMsg("角色删除成功",function(){
                      window.location.reload();
                  });
              })
          });
      }

      function  edit(url) {
          var checked=$('input[type="checkbox"]:checked');
          var length=checked.length;
          if(length!=1){
              //因为编辑只能编辑一个 不能多编辑
              showWarningMsg("请选择一条数据进行编辑");
              return;
          }
          //意思就是获取复选框里的值
          var id=checked.val();
          xadmin.open('编辑角色',url+"?id="+id,600,400);
      }
    </script>
    <script>var _hmt = _hmt || []; (function() {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
      })();</script>
</html>