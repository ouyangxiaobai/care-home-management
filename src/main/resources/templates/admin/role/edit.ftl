<!DOCTYPE html>
<html class="x-admin-sm">
  
  <head>
    <meta charset="UTF-8">
    <title>角色管理-角色编辑</title>
    <meta name="renderer" content="webkit">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport" content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi" />
       <#include "../common/header.ftl"/>


  </head>
  
  <body>
    <div class="layui-fluid">
        <div class="layui-row">
            <form  id="edit-role-form" class="layui-form layui-form-pane">
                <input type="hidden" name="id" value="${role.id}"/>
                <div class="layui-form-item">
                    <label for="name" class="layui-form-label">
                        <span class="x-red">*</span>角色名称
                    </label>
                    <div class="layui-input-inline">
                        <input type="text" id="edit-name" name="name" value="${role.name}" placeholder="请填写角色名称" required="" lay-verify="name"
                        autocomplete="off" class="layui-input">
                    </div>
                </div>
                <div class="layui-form-item layui-form-text">
                    <label class="layui-form-label">
                        拥有权限
                    </label>
                    <table  class="layui-table layui-input-block">
                        <tbody>
                        <#if topMenus??>
                            <#list topMenus as top>
 <tr>
     <td>
         <input type="checkbox" name="authority" lay-skin="primary" value="${top.id}" lay-filter="father" title="${top.name}">
     </td>
     <td>
         <div class="layui-input-block">
             <#if secondMenus??>
             <#list secondMenus as second>
                    <#if second.parent.id==top.id>
                          <input name="authority" lay-skin="primary" type="checkbox" title="${second.name}" value="${second.id}">
                        <#if thirdMenu??>
                            <#list thirdMenu as third>
                                <#if third.parent.id==second.id>
                                             <input name="authority" lay-skin="primary" type="checkbox" value="${third.id}" title="${third.name}">
                                </#if>
                            </#list>
                        </#if>
                    </#if>

             </#list>
             </#if>
         </div>
     </td>
 </tr>

                            </#list>
                        </#if>

                        </tbody>
                    </table>
                </div>

                <div class="layui-form-item layui-form-text">
                    <label for="desc" class="layui-form-label">
                        备注
                    </label>
                    <div class="layui-input-block">
                        <textarea placeholder="请输入备注" id="edit-remark" name="remark" class="layui-textarea">${role.remark}</textarea>
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">状态</label>
                    <div class="layui-input-block">
                        <input type="radio" name="status" value="0" title="正常" <#if role.status==0>checked</#if>>
                        <div class="layui-unselect layui-form-radio layui-form-radioed"><i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                            <div>正常</div>
                        </div>
                        <input type="radio" name="status" value="1" title="冻结"  <#if role.status==1>checked</#if>>
                        <div class="layui-unselect layui-form-radio"><i class="layui-anim layui-icon"></i>
                            <div>冻结</div>
                        </div>
                    </div>
                </div>
                <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="edit">确定</button>
              </div>
            </form>
        </div>
    </div>

   <#include  "../common/footer.ftl"/>
    <script>
        layui.use(['form','layer'], function(){
            $ = layui.jquery;
          var form = layui.form
          ,layer = layui.layer;
        
          //自定义验证规则
          form.verify({
            name: function(value){
              if(value.length < 1){
                return '角色名称至少为1位';
              }
            }
          });

          //监听提交
          form.on('submit(edit)', function(data){
                var data= $("#edit-role-form").serialize();
              ajaxRequest('/admin/role/edit','POST',data,function(result){
                  showSuccessMsg("角色编辑成功",function(){
                      parent.location.reload();
                      // 获得frame索引
                      var index = parent.layer.getFrameIndex(window.name);
                      //关闭当前frame
                      parent.layer.close(index);
                  })
              })
            return false;
          });

          //选择一级菜单的时候 勾选下面的所有二级的
        form.on('checkbox(father)', function(data){
            if(data.elem.checked){
                $(data.elem).parent().siblings('td').find('input').prop("checked", true);
                form.render(); 
            }else{
               $(data.elem).parent().siblings('td').find('input').prop("checked", false);
                form.render();  
            }
        });

        });

        //页面加载完成 执行操作
        $(document).ready(function(){
            var authoritys=${authoritys!"[]"};
            $('input[type="checkbox"]').each(function(i,e){
                //循环遍历所有的checkbox 复选框
                for(var i=0;i<authoritys.length;i++){
                    var value=authoritys[i].id;
                    var id=$(e).val();
                   if(value==id){
                      $(e).prop("checked",true);
                   }
                }
            })

        })
    </script>
    <script>var _hmt = _hmt || []; (function() {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
      })();</script>
  </body>

</html>