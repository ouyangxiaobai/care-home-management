<div class="layui-card-header">
                            <#if userThirdMenus??>
                              <#list userThirdMenus as third>
                                <#if third.button==false>
                                      <button class="layui-btn" onclick="xadmin.open('添加${third.name}','${third.url}',600,400)">
                                          <i class="iconfont ${third.icon}"></i>${third.name}
                                      </button>
                                <#else>
                                 <button class="layui-btn" onclick="${third.url}">
                                     <i class="iconfont ${third.icon}"></i>${third.name}
                                 </button>
                                </#if>
                              </#list>
                            </#if>

<#--    <button class="layui-btn" onclick="xadmin.open('添加用户','/admin/user/add',600,400)"><i class="layui-icon"></i>添加</button>

    <button class="layui-btn layui-btn-danger" onclick="del('/admin/user/delete')">
        <i class="layui-icon"></i>删除</button>-->

</div>