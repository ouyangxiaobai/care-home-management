<!doctype html>
<html class="x-admin-sm">
    <head>
        <meta charset="UTF-8">
        <title>后台管理系统</title>
        <meta name="renderer" content="webkit|ie-comp|ie-stand">
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <meta name="viewport" content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi" />
        <meta http-equiv="Cache-Control" content="no-siteapp" />

        <#include "../common/header.ftl"/>
    </head>
    <body class="index">

        <!-- 顶部开始 -->
        <div class="container">
            <div class="logo">
                <a href="/system/index">后台管理系统</a></div>
            <div class="left_open">
                <a><i title="展开左侧栏" class="iconfont">&#xe699;</i></a>
            </div>

            <ul class="layui-nav right" lay-filter="">
                <#--<li class="new-nav" id="gonggao">-->
                    <#--<i></i>-->
                    <#--<a href="#"><i class="iconfont">&#xe6bc;</i><span class="layui-badge">4</span></a>-->
                    <#--<!--<dl class="layui-nav-child">&ndash;&gt;-->
                    <#--<ul class="news" id="gonggaos" style="display: none;">-->
                        <#--<li class="dropdown-header"><i class="iconfont">&#xe6bc;</i>4条公告</li>-->
                        <#--<li> <a href="javascript:;" onclick="xadmin.add_tab('统计页面','notice-list.ftl')">-->
                            <#--<div class="clearfix">-->
                                <#--<span class="pull-left"> <i class="btn btn-pink iconfont">&#xe6bc;</i> 系统公告 </span>-->
                                <#--<span class="pull-right badge badge-info">+12</span>-->
                            <#--</div> </a> </li>-->
                        <#--&lt;#&ndash;<li> <a href="javascript:;" onclick="xadmin.add_tab('统计页面','notice-list.ftl')"> <i class="btn btn-primary iconfont">&#xe6bc;</i> 商城公告 </a> </li>&ndash;&gt;-->

                        <#--&lt;#&ndash;<li> <a href="javascript:;" onclick="xadmin.add_tab('统计页面','notice-list.ftl')">查看所有公告 <i class="iconfont">&#xe69b;</i> </a> </li>&ndash;&gt;-->
                    <#--&lt;#&ndash;</ul>&ndash;&gt;-->
                    <#--<!--</dl>&ndash;&gt;-->

                <#--</li>-->
                <#--<li class="new-nav" id="new-nav">-->
                    <#--<i></i>-->
                    <#--<a href="#"><i class="iconfont">&#xe713;</i><span class="layui-badge">9</span></a>-->
                    <#--<!--<dl class="layui-nav-child">&ndash;&gt;-->
                    <#--<ul class="news" id="news" style="display: none;">-->
                        <#--<li class="dropdown-header"><i class="iconfont">&#xe6bc;</i>8条通知</li>-->
                        <#--<li> <a href="#">-->
                            <#--<div class="clearfix">-->
                                <#--<span class="pull-left"> <i class="btn btn-pink iconfont">&#xe69b;</i> 新闻评论 </span>-->
                                <#--<span class="pull-right badge badge-info">+12</span>-->
                            <#--</div> </a> </li>-->
                        <#--<li> <a href="#"> <i class="btn btn-primary iconfont">&#xe696;</i> 切换为编辑登录.. </a> </li>-->
                        <#--<li> <a href="#">-->
                            <#--<div class="clearfix">-->
                                <#--<span class="pull-left"> <i class="iconfont btn btn-success">&#xe723;</i> 新订单 </span>-->
                                <#--<span class="pull-right badge badge-success">+8</span>-->
                            <#--</div> </a> </li>-->
                        <#--<li> <a href="#">-->
                            <#--<div class="clearfix">-->
                                <#--<span class="pull-left"> <i class="iconfont btn btn-info">&#xe6ba;</i> 粉丝 </span>-->
                                <#--<span class="pull-right badge badge-info">+11</span>-->
                            <#--</div> </a> </li>-->
                        <#--<li> <a href="javascript:;" onclick="xadmin.add_tab('统计页面','')"> 查看所有消息 <i class="iconfont">&#xe69b;</i> </a> </li>-->
                    <#--</ul>-->
                    <#--<!--</dl>&ndash;&gt;-->

                <#--</li>-->
                <li class="layui-nav-item">
                    <a href="javascript:;">${ylrc_user.name}</a>
                    <dl class="layui-nav-child">
                        <!-- 二级菜单 -->
                        <dd>
                            <a onclick="xadmin.open('个人信息','/system/my_profile')">个人信息</a></dd>
                        <dd>
                            <a href="/system/logout">切换帐号</a></dd>
                        <dd>
                            <a href="/system/logout">退出</a></dd>
                    </dl>
                </li>
                <li class="layui-nav-item to-index">
                    <a href="/system/index">前台首页</a></li>
            </ul>



        </div>
        <!-- 顶部结束 -->
        <!-- 中部开始 -->
        <!-- 左侧菜单开始 -->
        <div class="left-nav">
            <div id="side-nav">
                <ul id="nav">
                    <li>
                        <a href="javascript:;" onclick="xadmin.add_tab('我的桌面','/system/welcome')">
                            <i class="layui-icon left-nav-li" lay-tips="首页">&#xe68e;</i>
                            <cite>首页</cite>
                            <i class="iconfont nav_right">&#xe697;</i></a>

                    </li>
                    <#--要动态显示菜单信息了 就是 该用户所属什么角色 这个角色里有什么权限（功能）-->
                    <#--先循环一级菜单-->
                    <#if userTopMenus??>
                        <#list userTopMenus as top>
 <li>
     <a href="javascript:;">
         <i class="iconfont left-nav-li ${top.icon}" lay-tips="${top.name}"></i>
         <cite>${top.name}</cite>
         <i class="iconfont nav_right">&#xe60d;</i></a>
     <ul class="sub-menu">
                     <#--再循环二级菜单-->
                        <#if userSecondMenus??>
                            <#list userSecondMenus as second>
                            <#if second.parent.id==top.id>
   <li>
       <a onclick="xadmin.add_tab('${second.name}','${second.url}')">
           <i class="iconfont ${second.icon!""}"></i>
           <cite>${second.name}</cite></a>
   </li>
                                </#if>
                            </#list>
                        </#if>
     </ul>
 </li>
                        </#list>
                    </#if>
                </ul>
            </div>
        </div>
        <!-- <div class="x-slide_left"></div> -->
        <!-- 左侧菜单结束 -->
        <!-- 右侧主体开始 -->
        <div class="page-content">
            <div class="layui-tab tab" lay-filter="xbs_tab" lay-allowclose="false">
                <ul class="layui-tab-title">
                    <li class="home">
                        <i class="layui-icon">&#xe68e;</i>我的桌面</li></ul>
                <div class="layui-unselect layui-form-select layui-form-selected" id="tab_right">
                    <dl>
                        <dd data-type="this">关闭当前</dd>
                        <dd data-type="other">关闭其它</dd>
                        <dd data-type="all">关闭全部</dd></dl>
                </div>
                <div class="layui-tab-content">
                    <div class="layui-tab-item layui-show">
                        <iframe src='/system/welcome' frameborder="0" scrolling="yes" class="x-iframe"></iframe>
                    </div>
                </div>
                <div id="tab_show"></div>
            </div>
        </div>
        <div class="page-content-bg"></div>
        <style id="theme_style"></style>
        <!-- 右侧主体结束 -->
        <!-- 中部结束 -->
        <#--<#if ylrc_auth??>
                <#if ylrc_auth != 1>
                             <div class="layui-col-md12" id="show-copyright">
                                 <div class="layui-card">
                                     <div class="layui-card-body ">
                                         <blockquote class="layui-elem-quote">${showTipsText}
                                             <span class="x-red" style="margin-left: 3px;" >${showTipsUrlText}</span>
                                             <a href="${showTipsUtl}" style="color:red;margin-right:20px;">#</a>
                                             <a href="javascript:void(0)" class="layui-btn layui-btn-xs layui-btn-normal" id="order-auth-btn">
                                                 ${showTipsBtnText}</a>
                                         </blockquote>
                                     </div>
                                 </div>
                             </div>
                </#if>
            </#if>-->
    </body>
   <#include  "../common/footer.ftl"/>
</html>

<script>
    window.onload=function () {
        var click=document.getElementById('new-nav');
        var news=document.getElementById('news');
        click.addEventListener('mousemove',function () {
            news.style.display='block';
        });
        click.addEventListener('mouseout',function () {
            news.style.display='none';
        });

        var gonggao=document.getElementById('gonggao');
        var gonggaos=document.getElementById('gonggaos');
        gonggao.addEventListener('mousemove',function () {
            gonggaos.style.display='block';
        });
        gonggao.addEventListener('mouseout',function () {
            gonggaos.style.display='none';
        });
    }




</script>

