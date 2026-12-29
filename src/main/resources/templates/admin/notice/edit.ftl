<!DOCTYPE html>
<html class="x-admin-sm">
    
    <head>
        <meta charset="UTF-8">
        <title>公告管理-编辑公告</title>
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
                <form class="layui-form layui-form-pane" >
                    <input  type="hidden" name="id" value="${notice.id}"/>
                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>公告类型
                        </label>
                        <div class="layui-input-block">
                            <select name="type">
                                <#list noticeType as type>
                                    <option value="${type.code}" <#if type.code==notice.type>selected</#if>>${type.value}</option>
                                </#list>
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>公告标题
                        </label>
                        <div class="layui-input-block">
                            <input type="text" name="title"  value="${notice.title}" autocomplete="off" placeholder="5个左右,8汉字以内,用英文,隔开"
                                   class="layui-input" lay-verify="title">
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>排序
                        </label>
                        <div class="layui-input-block">
                            <input type="number" name="sort" value="${notice.sort}" autocomplete="off" placeholder="请输入数字"
                                   class="layui-input" lay-verify="number">
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label">状态</label>
                        <div class="layui-input-block">
                            <input type="radio" name="status" <#if notice.status==0>checked</#if>  value="0" title="启用" >
                            <div class="layui-unselect layui-form-radio layui-form-radioed">
                                <i class="layui-anim layui-icon layui-anim-scaleSpring"></i>
                                <div>启用</div>
                            </div>
                            <input type="radio" name="status" <#if notice.status==1>checked</#if>  value="1" title="禁用" >
                            <div class="layui-unselect layui-form-radio">
                                <i class="layui-anim layui-icon"></i>
                                <div>禁用</div>
                            </div>
                        </div>
                    </div>

                    <div class="layui-form-item layui-form-text">
                        <label class="layui-form-label">
                            <span class='x-red'>*</span>内容
                        </label>
                        <div class="layui-input-block">
                            <textarea placeholder="请输入内容" lay-verify="content" class="layui-textarea" name="content">${notice.content}</textarea>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <button class="layui-btn" lay-submit="" lay-filter="notice-edit-submit">
                            保存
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
                    title: function(value) {
                        if (value.length < 5) {
                            return '标题至少得5个字符啊';
                        }
                    },
                    content:function(value){
                        if(value.length<=0){
                            return '公告内容不能为空';
                        }
                    }
                });

                //监听提交
                form.on('submit(notice-edit-submit)',
                function(data) {
                   ajaxRequest('edit','post',data.field,function(result){
                       showSuccessMsg("编辑公告成功",function () {
                           xadmin.close();
                           // 可以对父窗口进行刷新
                           xadmin.father_reload();
                       });

                   });
                    return false;
                });
            });</script>
        <script>var _hmt = _hmt || []; (function() {
                var hm = document.createElement("script");
                hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
                var s = document.getElementsByTagName("script")[0];
                s.parentNode.insertBefore(hm, s);
            })();</script>
    </body>

</html>
