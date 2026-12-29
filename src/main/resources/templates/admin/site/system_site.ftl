<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>系统设置-${title}</title>
        <meta name="renderer" content="webkit">
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
        <meta name="apple-mobile-web-app-status-bar-style" content="black">
        <meta name="apple-mobile-web-app-capable" content="yes">
        <meta name="format-detection" content="telephone=no">
            <#include "../common/header.ftl"/>
    </head>
    <body>
        <div class="x-nav">
            <span class="layui-breadcrumb">
              <a><cite>首页</cite></a>
              <a><cite>系统设置</cite></a>
              <a><cite>基本设置</cite></a>
            </span>
            <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right"  href="javascript:location.replace(location.href);" title="刷新"><i class="layui-icon" style="line-height:30px">ဂ</i></a>
        </div>
        <div class="x-body layui-card">
            <div class="layui-tab layui-tab-brief" lay-filter="docDemoTabBrief">
              <ul class="layui-tab-title">
                <li class="layui-this">网站设置</li>
                <li>安全设置</li>
                <li>邮件设置</li>
              </ul>
              <div class="layui-tab-content" >
                <div class="layui-tab-item layui-show">
                    <#if siteSettings??>
                        <form class="layui-form layui-form-pane">
                            <input type="hidden" name="id" value="${siteSettings.id}"/>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>网站名称
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="siteName" value="${siteSettings.siteName!""}"  autocomplete="off" placeholder="网站名称"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>关键词
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="keys"  value="${siteSettings.keys!""}"  autocomplete="off" placeholder="关键字"
                                           class="layui-input">
                                </div>
                            </div>

                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>网站logo
                                </label>
                                <div class="layui-input-block">
                                    <div class="layui-upload" style="margin-bottom: 10px;">
                                        <img id="view-pic" style="width: 100px;height: 100px;"  src="/photo/view?filename=${siteSettings.logo!""}"/>
                                        <button type="button" class="layui-btn" id="add-logo">
                                            <i class="layui-icon"></i>上传文件</button>
                                        <input type="hidden" name="logo" id="add-pic"  value="${siteSettings.logo!""}"/>
                                    </div>
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>上传目录路径
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="uploadUrl" value="${siteSettings.uploadUrl!""}" autocomplete="off" placeholder="上传目录路径"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>底部版权信息
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="copyright" value="${siteSettings.copyright!""}" autocomplete="off" placeholder="&copy; 2021 金库"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>备案号
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="bah" value="${siteSettings.bah!""}" autocomplete="off" placeholder="ICP备xxxxxxx号"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>描述
                                </label>
                                <div class="layui-input-block">
                                    <textarea placeholder="描述" name="describes" class="layui-textarea">${siteSettings.describes!""}</textarea>
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <button class="layui-btn" lay-submit="" lay-filter="site-submit">
                                    保存
                                </button>
                            </div>
                        </form>
                    <#else>
                    <form class="layui-form layui-form-pane" >
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>网站名称
                            </label>
                            <div class="layui-input-block">
                                <input type="text" name="siteName" autocomplete="off" placeholder="网站名称"
                                       class="layui-input">
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>关键词
                            </label>
                            <div class="layui-input-block">
                                <input type="text" name="keys" autocomplete="off" placeholder="关键字"
                                       class="layui-input">
                            </div>
                        </div>

                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>网站logo
                            </label>
                            <div class="layui-input-block">
                                <div class="layui-upload" style="margin-bottom: 10px;">
                                    <img id="view-pic" style="width: 100px;height: 100px;" src="/admin/images/default-head.jpg"/>
                                    <button type="button" class="layui-btn" id="add-logo">
                                        <i class="layui-icon"></i>上传文件</button>
                                    <input type="hidden" name="logo" id="add-pic"/>
                                </div>
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>上传目录路径
                            </label>
                            <div class="layui-input-block">
                                <input type="text" name="uploadUrl" autocomplete="off" placeholder="上传目录路径"
                                       class="layui-input">
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>底部版权信息
                            </label>
                            <div class="layui-input-block">
                                <input type="text" name="copyright" autocomplete="off" placeholder="&copy; 2021 金库"
                                       class="layui-input">
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>备案号
                            </label>
                            <div class="layui-input-block">
                                <input type="text" name="bah" autocomplete="off" placeholder="ICP备xxxxxxx号"
                                       class="layui-input">
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <label class="layui-form-label">
                                <span class='x-red'>*</span>描述
                            </label>
                            <div class="layui-input-block">
                                <textarea placeholder="描述" name="describes" class="layui-textarea"></textarea>
                            </div>
                        </div>
                        <div class="layui-form-item">
                            <button class="layui-btn" lay-submit="" lay-filter="site-submit">
                                保存
                            </button>
                        </div>
                    </form>
                    </#if>

                    <div style="height:100px;"></div>
                </div>


                <div class="layui-tab-item">

                       <#if safeSettings??>
                           <form class="layui-form layui-form-pane" >
                               <div class="layui-form-item layui-form-text">
                                   <label class="layui-form-label">
                                       <span class='x-red'>*</span>允许访问后台的IP列表
                                   </label>
                                   <div class="layui-input-block">
                                       <textarea placeholder="请输入IP地址" name="content" class="layui-textarea">${safeSettings.content!""}</textarea>
                                   </div>
                               </div>
                               <div class="layui-form-item">
                                   <label class="layui-form-label" >
                                       <span class='x-red'>*</span>最大次数
                                   </label>
                                   <div class="layui-input-inline" >
                                       <input type="number" name="num" value="${safeSettings.num!"0"}" lay-verify="number" autocomplete="off" class="layui-input">
                                   </div>
                               </div>
                               <div class="layui-form-item">
                                   <button class="layui-btn" lay-submit="" lay-filter="safe-submit">
                                       保存
                                   </button>
                               </div>
                           </form>
                       <#else>
  <form class="layui-form layui-form-pane" >
      <div class="layui-form-item layui-form-text">
          <label class="layui-form-label">
              <span class='x-red'>*</span>允许访问后台的IP列表
          </label>
          <div class="layui-input-block">
              <textarea placeholder="请输入内容" name="content" class="layui-textarea"></textarea>
          </div>
      </div>
      <div class="layui-form-item">
          <label class="layui-form-label" >
              <span class='x-red'>*</span>最大次数
          </label>
          <div class="layui-input-inline" >
              <input type="number"   name="num"  lay-verify="number" autocomplete="off" class="layui-input">
          </div>
      </div>
      <div class="layui-form-item">
          <button class="layui-btn" lay-submit="" lay-filter="safe-submit">
              保存
          </button>
      </div>
  </form>
                       </#if>
                </div>
                <div class="layui-tab-item">
                    <#if mailSettings ??>
                        <form class="layui-form layui-form-pane" >
                            <input type="hidden" name="id" value="${mailSettings.id}"/>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>邮件类型
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="type" value="${mailSettings.type!""}"  autocomplete="off" placeholder="163 qq 126"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>SMTP服务器
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="smtp" value="${mailSettings.smtp!""}" autocomplete="off" placeholder="smtp.qq.com"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>SMTP 端口
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="emailPort" value="${mailSettings.emailPort!""}" autocomplete="off" placeholder="25"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>邮箱帐号
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="email" value="${mailSettings.email!""}" autocomplete="off" placeholder="邮件服务商申请的帐号"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>授权码
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="authCode" value="${mailSettings.authCode!""}" autocomplete="off" placeholder="邮件服务商申请的密码"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <label class="layui-form-label">
                                    <span class='x-red'>*</span>收件邮箱地址
                                </label>
                                <div class="layui-input-block">
                                    <input type="text" name="addressee" value="${mailSettings.addressee!""}" autocomplete="off" placeholder="收件邮箱地址"
                                           class="layui-input">
                                </div>
                            </div>
                            <div class="layui-form-item">
                                <button class="layui-btn" lay-submit="" lay-filter="mail-submit">
                                    保存
                                </button>
                            </div>
                        </form>
                        <#else>
                         <form class="layui-form layui-form-pane" >
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>邮件类型
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="type"  autocomplete="off" placeholder="163 qq 126"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>SMTP服务器
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="smtp" autocomplete="off" placeholder="smtp.qq.com"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>SMTP 端口
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="emailPort" autocomplete="off" placeholder="25"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>邮箱帐号
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="email" autocomplete="off" placeholder="邮件服务商申请的帐号"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>授权码
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="authCode" autocomplete="off" placeholder="邮件服务商申请的密码"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <label class="layui-form-label">
                                     <span class='x-red'>*</span>收件邮箱地址
                                 </label>
                                 <div class="layui-input-block">
                                     <input type="text" name="addressee" autocomplete="off" placeholder="收件邮箱地址"
                                            class="layui-input">
                                 </div>
                             </div>
                             <div class="layui-form-item">
                                 <button class="layui-btn" lay-submit="" lay-filter="mail-submit">
                                     保存
                                 </button>
                             </div>
                         </form>

                    </#if>


                </div>

              </div>
            </div> 
        </div>
            <#include  "../common/footer.ftl"/>
        <script>
            layui.use(['element','layer','form','upload'], function(){
                $ = layui.jquery;//jquery
              layer = layui.layer;//弹出层
                upload = layui.upload;
               element = layui.element;
                var  form = layui.form;

                //指定允许上传的文件类型
                upload.render({
                    elem: '#add-logo'
                    ,url: '/upload/upload_pic' //此处配置你自己的上传接口即可
                    , accept: 'images'
                    , exts: "jpg|png|gif|bmp|jpeg"//普通文件
                    ,before: function (obj) {
                        //预读本地文件示例，不支持ie8
                        obj.preview(function (index, file, result) {
                            $('#view-pic').attr('src', result); //图片链接（base64）
                        });
                        layer.msg('上传中',{time:1000});
                    }
                    ,done: function(res){
                        if(res.code!=0){
                            layer.msg(res.msg);
                        }else{
                            //上传成功
                            $("#add-pic").val(res.data);
                            layer.msg('上传成功');
                        }
                    }
                });

             //网站设置监听提交
              form.on('submit(site-submit)', function(data){
                  ajaxRequest('/admin/site/site_add',"POST",data.field,function(result){
                    showSuccessMsg("网站设置成功",function(){
                        location.reload();
                    })
                  });
                return false;
              });


                //安全设置监听提交
                form.on('submit(safe-submit)', function(data){
                    ajaxRequest('/admin/site/safe_add',"POST",data.field,function(result){
                        showSuccessMsg("安全设置成功",function(){
                            location.reload();
                        })
                    });
                    return false;
                });

                //邮件设置监听提交
                form.on('submit(mail-submit)', function(data){
                    ajaxRequest('/admin/site/mail_add',"POST",data.field,function(result){
                        showSuccessMsg("邮件设置成功",function(){
                            location.reload();
                        })
                    });
                    return false;
                });
              })
            </script>
            
    </body>
</html>