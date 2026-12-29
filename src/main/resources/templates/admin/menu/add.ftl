<!DOCTYPE html>
<html class="x-admin-sm">
    
    <head>
        <meta charset="UTF-8">
        <title>菜单管理-添加菜单</title>
        <meta name="renderer" content="webkit">
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <meta name="viewport" content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi" />
             <#include "../common/header.ftl"/>
        <style>
            .iconfont{
                font-size: 30px;!important;
                cursor: pointer;
                margin-right: 2px;
            }
            .selected-icon{
                border: 1px green solid;
            }
        </style>
    </head>
    <body>
        <div class="layui-fluid">
            <div class="layui-row">
                <form class="layui-form">
                  <div class="layui-form-item">
                      <label for="username" class="layui-form-label">
                          <span class="x-red">*</span>菜单名称
                      </label>
                      <div class="layui-input-inline">
                          <input type="text" id="add-name" name="name" placeholder="请填写菜单名称"
                          autocomplete="off" class="layui-input">
                      </div>
                  </div>

                    <div class="layui-form-item">
                        <div class="layui-inline">
                            <label class="layui-form-label">上级分类</label>
                            <div class="layui-input-inline">
                                <select name="parent.id" >
                                    <option value="">--请选择上级分类--</option>
                                     <#if topMenus??>
                                         <#list topMenus as top>
                                           <option value="${top.id}">${top.name}</option>
                                             <#if secondMenus??>
                                                 <#list secondMenus as second>
                                                     <#if top.id==second.parent.id>
                                                       <optgroup label="${top.name}">
                                                           <option value="${second.id}">${second.name}</option>
                                                       </optgroup>
                                                     </#if>
                                                 </#list>
                                             </#if>
                                         </#list>
                                     </#if>
                                </select>
                            </div>
                        </div>
                    <div class="layui-form-item">
                        <label for="username" class="layui-form-label">
                            <span class="x-red"></span>菜单URL
                        </label>
                        <div class="layui-input-inline">
                            <input type="text" id="add-url" name="url" placeholder="请填写菜单URL"
                                   autocomplete="off" class="layui-input">
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label for="username" class="layui-form-label">
                            <span class="x-red">*</span>菜单ICON
                        </label>
                        <div class="layui-input-inline">
                            <input type="text" id="add-icon" name="icon" placeholder="请填写菜单ICON"
                                   autocomplete="off" class="layui-input">
                            <button style="margin-top: 5px;" type="button" class="layui-btn layui-btn-sm" id="icon-add-btn"><i class="layui-icon"></i></button>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label for="username" class="layui-form-label">
                            <span class="x-red"></span>菜单排序
                        </label>
                        <div class="layui-input-inline">
                            <input type="number" id="add-sort" name="sort" placeholder="请填写菜单排序" required="" lay-verify="required"
                                   autocomplete="off" class="layui-input">
                        </div>
                    </div>

                    <div class="layui-form-item">
                        <label class="layui-form-label">是否按钮</label>
                        <div class="layui-input-block">
                            <input type="radio" name="button" value="true" title="是">
                            <div class="layui-unselect layui-form-radio layui-form-radioed"><i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                                <div>是</div>
                            </div>
                            <input type="radio" name="button" value="false" title="否" checked  >
                            <div class="layui-unselect layui-form-radio"><i class="layui-anim layui-icon"></i>
                                <div>否</div>
                            </div>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label">是否显示</label>
                        <div class="layui-input-block">
                            <input type="radio" name="show" value="true" title="是" checked>
                            <div class="layui-unselect layui-form-radio layui-form-radioed"><i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                                <div>是</div>
                            </div>
                            <input type="radio" name="show" value="false" title="否" >
                            <div class="layui-unselect layui-form-radio"><i class="layui-anim layui-icon"></i>
                                <div>否</div>
                            </div>
                        </div>
                    </div>
                  <div class="layui-form-item">
                      <label for="L_repass" class="layui-form-label">
                      </label>
                      <button  class="layui-btn" lay-filter="add" lay-submit="">
                          添加
                      </button>
                  </div>
              </form>
            </div>
        </div>
          <#include  "../common/footer.ftl"/>
        <script>layui.use(['form', 'layer'],
            function() {
                $ = layui.jquery;
                var form = layui.form,
                layer = layui.layer;

                //自定义验证规则
                form.verify({
                    nikename: function(value) {
                        if (value.length < 5) {
                            return '昵称至少得5个字符啊';
                        }
                    }
                });

                //监听提交
                form.on('submit(add)',
                function(data) {
                   ajaxRequest('add','post',data.field,function(result){
                       showSuccessMsg("添加成功",function () {
                           xadmin.close();
                           // 可以对父窗口进行刷新
                           xadmin.father_reload();
                       });

                   });
                    return false;
                });
                var iconIndex;
                //添加icon按钮点击事件
                $("#icon-add-btn").click(function(){
                    var html = '';
                    for(var i = 0; i < all_system_icons.length; i++){
                        var td = '';
                        if(i == 0){
                            td += '<tr align="center">';
                        }
                            td += '<td><i class="iconfont   '+all_system_icons[i]+' select-icon" val="'+all_system_icons[i]+'" style="font-size:30px;"></i></td>';
                        if((i+1) %14 == 0){
                            td += '</tr><br><tr align="center">'
                        }
                        html += td;
                    }
                   //页面层
                    iconIndex=layer.open({
                        type: 1,
                        skin: 'layui-layer-rim', //加上边框
                        area: ['520px', '240px'], //宽高
                        content: html
                    });

                })
                $(document).on('dblclick','.select-icon',function() {
                    getSelectedIcon();
                });
                function getSelectedIcon(){
                    $("#add-icon").val($(".selected-icon").attr('val'));
                    layer.close(iconIndex);
                }
            });</script>
        <script>var _hmt = _hmt || []; (function() {
                var hm = document.createElement("script");
                hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
                var s = document.getElementsByTagName("script")[0];
                s.parentNode.insertBefore(hm, s);
            })();</script>
    </body>

</html>
