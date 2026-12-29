<!DOCTYPE html>
<html class="x-admin-sm">

<head>
    <meta charset="UTF-8">
    <title>入住管理-添加入住</title>
    <meta name="renderer" content="webkit">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="viewport"
          content="width=device-width,user-scalable=yes, minimum-scale=0.4, initial-scale=0.8,target-densitydpi=low-dpi"/>
    <#include "../common/header.ftl"/>
    <style>
        .iconfont {
            font-size: 30px;
        !important;
            cursor: pointer;
            margin-right: 2px;
        }

        .selected-icon {
            border: 1px green solid;
        }
    </style>
</head>
<body>
<div class="layui-fluid">
    <div class="layui-row">
        <form class="layui-form layui-form-pane" action="">

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>入住日期
                </label>
                <div class="layui-input-block">
                    <input type="text" name="checkDate" lay-verify="checkDate" placeholder="入住日期" class="layui-input" id="checkDate">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属老年人
                </label>
                <div class="layui-input-block">
                    <select name="oldPeople.id">
                        <#if oldPeopleList?? && oldPeopleList?size gt 0>
                            <#list  oldPeopleList as old>
                                <option value="${old.id}">${old.name}</option>
                            </#list>
                        </#if>

                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属养老院
                </label>
                <div class="layui-input-block">
                    <select name="beadHouse.id" id="add-beadhouse" lay-verify="beadHouse" lay-filter="selectBu">
                        <option value="-1">请选择养老院</option>
                        <#if beadHouseList?? && beadHouseList?size gt 0>
                            <#list  beadHouseList as bead>
                                <option value="${bead.id}">${bead.title}</option>
                            </#list>
                        </#if>
                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属楼房
                </label>
                <div class="layui-input-block">
                    <select name="building.id" lay-verify="building" id="add-building" lay-filter="selectRoom">


                    </select>
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属房间
                </label>
                <div class="layui-input-block">
                    <select name="room.id" lay-verify="room" id="add-room">


                    </select>
                </div>
            </div>


            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属方案
                </label>
                <div class="layui-input-block">
                    <select name="costScheme.id" id="add-costScheme">
                        <#list costSchemeList as cost>
                            <option value="${cost.id}">${cost.name} 总价格:${cost.totalMoney}</option>
                        </#list>
                    </select>
                </div>
            </div>

            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>所属护工
                </label>
                <div class="layui-input-block">
                    <select name="nurseWork.id" id="add-nurseWork">
                        <#list nurseWorkList as nurse>
                            <option value="${nurse.id}">${nurse.name} 价格:${nurse.price}</option>
                        </#list>
                    </select>
                </div>
            </div>



            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class='x-red'>*</span>备注
                </label>
                <div class="layui-input-block">
                    <textarea placeholder="请输入备注"  class="layui-textarea" name="remark"></textarea>
                </div>
            </div>


            <div class="layui-form-item">
                <button class="layui-btn" lay-submit="" lay-filter="check-in-add-submit">
                    保存
                </button>
            </div>
        </form>
    </div>
</div>
<#include  "../common/footer.ftl"/>
<script>


    layui.use(['form', 'layer', 'element', 'upload','laydate'],
        function () {
            $ = layui.jquery;
            var form = layui.form,
                layer = layui.layer;
                element = layui.element;
            var laydate = layui.laydate;
            //执行一个laydate实例
            //日期范围选择
            laydate.render({trigger: 'click',
                elem: '#checkDate'
                ,range: true //或 range: '~' 来自定义分割字符
            });
            //自定义验证规则
            form.verify({
                beadHouse:function(value){
                    if(value=="-1"){
                        return '请选择养老院';
                    }
                },
                building:function(value){
                    if(value=="-1"){
                        return '请选择楼房';
                    }
                },
                room:function(value){
                    if(value=="-1"){
                        return '请选择房间';
                    }
                },
                checkDate:function(value){
                    if(value.length<=0){
                        return '入住日期不能为空';
                    }
                }
            });

            //监听提交
            form.on('submit(check-in-add-submit)',
                function (data) {
                    ajaxRequest('add', 'post', data.field, function (result) {
                        showSuccessMsg("添加入住成功", function () {
                            xadmin.close();
                            // 可以对父窗口进行刷新
                            xadmin.father_reload();
                        });

                    });
                    return false;
                });

            form.on('select(selectBu)',function(data){
               var value=data.value;
               if(value!="-1"){
                   ajaxRequest('get_building', 'post', {hid:value}, function (result) {
                       var data=result.data;
                       var option='<option value="-1">请选择楼房</option>';
                       for(i=0;i<data.length;i++){
                           option+='<option value="'+data[i].id+'">'+data[i].name+'</option>';
                       }
                       $("#add-building").empty();
                       $("#add-building").append(option);
                       form.render();
                   });
               }else{
                   $("#add-building").empty();
                   form.render();
               }

            });

            //选择楼房的时候触发
            form.on('select(selectRoom)',function(data){
                var value=data.value;
                if(value!=-1){
                    ajaxRequest('get_room', 'post', {bid:value}, function (result) {
                        var data=result.data;
                        var option='';
                        for(i=0;i<data.length;i++){
                            option+='<option value="'+data[i].id+'">'+data[i].roomNumber+' 楼层:'+data[i].floor+'   剩余床位:'+data[i].defaultNumber+' </option>';
                        }
                        $("#add-room").empty();
                        $("#add-room").append(option);
                        form.render();
                    });
                }else{
                    $("#add-room").empty();
                    form.render();
                }
            })




        });



</script>
<script>var _hmt = _hmt || [];
    (function () {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?b393d153aeb26b46e9431fabaf0f6190";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
    })();</script>
</body>

</html>
