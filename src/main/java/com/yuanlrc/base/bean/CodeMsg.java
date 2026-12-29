package com.yuanlrc.base.bean;
/**
 * 错误码统一处理类，所有的错误码统一定义在这里
 * @author Administrator
 *
 */
public class CodeMsg {

	private int code;//错误码
	
	private String msg;//错误信息
	
	/**
	 * 构造函数私有化即单例模式
	 * @param code
	 * @param msg
	 */
	private CodeMsg(int code,String msg){
		this.code = code;
		this.msg = msg;
	}
	
	public int getCode() {
		return code;
	}



	public void setCode(int code) {
		this.code = code;
	}



	public String getMsg() {
		return msg;
	}



	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	//通用错误码定义
	//处理成功消息码
	public static CodeMsg SUCCESS = new CodeMsg(0, "success");
	//非法数据错误码
	public static CodeMsg DATA_ERROR = new CodeMsg(-1, "非法数据！");
	public static CodeMsg CPACHA_EMPTY = new CodeMsg(-2, "验证码不能为空！");
	public static CodeMsg VALIDATE_ENTITY_ERROR = new CodeMsg(-3, "");
	public static CodeMsg SESSION_EXPIRED = new CodeMsg(-4, "会话已失效，请刷新页面重试！");
	public static CodeMsg CPACHA_ERROR = new CodeMsg(-5, "验证码错误！");
	public static CodeMsg USER_SESSION_EXPIRED = new CodeMsg(-6, "还未登录或会话失效，请重新登录！");
	public static CodeMsg UPLOAD_PHOTO_SUFFIX_ERROR = new CodeMsg(-7, "图片格式不正确！");
	public static CodeMsg UPLOAD_PHOTO_ERROR = new CodeMsg(-8, "图片上传错误！");
	public static CodeMsg ORDER_SN_ERROR = new CodeMsg(-12, "订单编号错误！");
	public static CodeMsg PHONE_ERROR = new CodeMsg(-13, "手机号错误！");
	public static CodeMsg ORDER_AUTH_ERROR = new CodeMsg(-14, "\u8ba2\u5355\u9a8c\u8bc1\u5931\u8d25\uff0c\u8ba2\u5355\u7f16\u53f7\u6216\u624b\u673a\u53f7\u8f93\u5165\u6709\u8bef\u6216\u8005\u53ef\u80fd\u4f60\u8d2d\u4e70\u7684\u662f\u76d7\u7248\uff0c\u8bf7\u8054\u7cfb\u3010\u733f\u6765\u5165\u6b64\u3011\u5ba2\u670d\uff01");
	
	//后台管理类错误码
	//用户管理类错误
	public static CodeMsg ADMIN_USERNAME_EMPTY = new CodeMsg(-2000, "用户名不能为空！");
	public static CodeMsg ADMIN_PASSWORD_EMPTY = new CodeMsg(-2001, "密码不能为空！");
	public static CodeMsg ADMIN_NO_RIGHT = new CodeMsg(-2002, "您所属的角色没有该权限！");
	public static CodeMsg ADMIN_SYSTEM_PROFILE_UPDATE_ERROR=new CodeMsg(-2003,"个人信息修改失败");
	public static CodeMsg USER_OLD_PASSWORD_NOT_EMPTY_ERROR=new CodeMsg(-2004,"旧密码不能为空");
	public static CodeMsg USER_NEW_PASSWORD_NOT_EMPTY_ERROR=new CodeMsg(-2005,"新密码不能为空");
	public static CodeMsg USER_UPDATE_PASSWORD_ERROR=new CodeMsg(-2006,"密码修改失败");
	
	//登录类错误码
	public static CodeMsg ADMIN_USERNAME_NO_EXIST = new CodeMsg(-3000, "该用户名不存在！");
	public static CodeMsg ADMIN_PASSWORD_ERROR = new CodeMsg(-3001, "密码错误！");
	public static CodeMsg ADMIN_USER_UNABLE = new CodeMsg(-3002, "该用户已被冻结，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_UNABLE = new CodeMsg(-3003, "该用户所属角色状态不可用，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_AUTHORITES_EMPTY = new CodeMsg(-3004, "该用户所属角色无可用权限，请联系管理员！");
	public static CodeMsg ADMIN_LOGIN_PASSWORD_NOT_EXIST_ERROR=new CodeMsg(-3005,"登录密码不能为空");
	public static CodeMsg ADMIN_LOGIN_CPACHA_NOT_EXIST_ERROR=new CodeMsg(-3006,"登录验证码不能为空");
	public static CodeMsg ADMIN_LOGIN_USER_NOT_EXIST_ERROR=new CodeMsg(-3007,"该用户名不存在,请联系管理员");
	public static CodeMsg ADMIN_LOGIN_CPACHA_ERROR=new CodeMsg(-3008,"登录验证码错误");


	//后台菜单管理类错误码
	public static CodeMsg ADMIN_MENU_ADD_ERROR = new CodeMsg(-4000, "菜单添加失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_EDIT_ERROR = new CodeMsg(-4001, "菜单编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_ID_EMPTY = new CodeMsg(-4002, "菜单ID不能为空！");
	public static CodeMsg ADMIN_MENU_ID_ERROR = new CodeMsg(-4003, "菜单ID错误！");
	public static CodeMsg ADMIN_MENU_DELETE_ERROR = new CodeMsg(-4004, "该菜单下有子菜单，不允许删除！");
	public static CodeMsg ADMIN_MENU_NAME_EXIST_ERROR=new CodeMsg(-4005,"菜单名称不能为空");
	//后台角色管理类错误码
	public static CodeMsg ADMIN_ROLE_ADD_ERROR = new CodeMsg(-5000, "角色添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_NO_EXIST = new CodeMsg(-5001, "该角色不存在！");
	public static CodeMsg ADMIN_ROLE_EDIT_ERROR = new CodeMsg(-5002, "角色编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_DELETE_ERROR = new CodeMsg(-5003, "该角色下存在用户信息，不可删除！");
	public static CodeMsg ADMIN_ROLE_NAME_EXIST_ERROR=new CodeMsg(-5004,"该角色名称已存在");

	//后台用户管理类错误码
	public static CodeMsg ADMIN_USER_ROLE_EMPTY = new CodeMsg(-6000, "请选择用户所属角色！");
	public static CodeMsg ADMIN_USERNAME_EXIST = new CodeMsg(-6001, "该用户名已存在，请换一个试试！");
	public static CodeMsg ADMIN_USE_ADD_ERROR = new CodeMsg(-6002, "用户添加失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_NO_EXIST = new CodeMsg(-6003, "用户不存在！");
	public static CodeMsg ADMIN_USE_EDIT_ERROR = new CodeMsg(-6004, "用户编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_DELETE_ERROR = new CodeMsg(-6005, "该用户存在关联数据，不允许删除！");
	
	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_USER_UPDATE_PWD_ERROR = new CodeMsg(-7000, "旧密码错误！");
	public static CodeMsg ADMIN_USER_UPDATE_PWD_EMPTY = new CodeMsg(-7001, "新密码不能为空！");
	
	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_DATABASE_BACKUP_NO_EXIST = new CodeMsg(-8000, "备份记录不存在！");

	//后台日志管理类错误码
	public static CodeMsg ADMIN_OPERATOR_LOG_DELETE_ERROR=new CodeMsg(-9000,"日志删除失败,请联系管理员");


	//后台网站设置错误码
    public static CodeMsg ADMIN_SET_UP_SITE_ADD_ERROR=new CodeMsg(-9100,"网站设置添加失败");
    public static CodeMsg ADMIN_SET_UP_SITE_EDIT_ERROR=new CodeMsg(-9101,"网站设置编辑失败");
	public static CodeMsg ADMIN_SET_UP_SAFE_ADD_ERROR=new CodeMsg(-9102,"安全设置添加失败");
	public static CodeMsg ADMIN_SET_UP_SAFE_EDIT_ERROR=new CodeMsg(-9103,"安全设置编辑失败");
	public static CodeMsg ADMIN_SET_UP_MAIL_ADD_ERROR=new CodeMsg(-9104,"邮件设置添加失败");
	public static CodeMsg ADMIN_SET_UP_MAIL_EDIT_ERROR=new CodeMsg(-9105,"邮件设置编辑失败");


	//公告错误码
	public static CodeMsg ADMIN_NOTICE_ADD_ERROR=new CodeMsg(-9200,"公告添加失败,请联系管理员");
	public static CodeMsg ADMIN_NOTICE_EDIT_ERROR=new CodeMsg(-9201,"公告编辑失败,请联系管理员");
	public static CodeMsg ADMIN_NOTICE_NOT_EXIST_ERROR=new CodeMsg(-9202,"公告不存在,请联系管理员");
	public static CodeMsg ADMIN_NOTICE_DELETE_ERROR=new CodeMsg(-9203,"公告删除失败,请联系管理员");



	//养老院错误码
	public static CodeMsg ADMIN_BEADHOUSE_ADD_ERROR=new CodeMsg(-9300,"养老院添加失败,请联系管理员");
	public static CodeMsg ADMIN_BEADHOUSE_EDIT_ERROR=new CodeMsg(-9301,"养老院编辑失败,请联系管理员");
	public static CodeMsg ADMIN_BEADHOUSE_NOT_EXIST_ERROR=new CodeMsg(-9302,"养老院不存在,请联系管理员");
	public static CodeMsg ADMIN_BEADHOUSE_DELETE_ERROR=new CodeMsg(-9303,"养老院删除失败,请联系管理员");
	public static CodeMsg ADMIN_BEADHOUSE_TITLE_ERROR=new CodeMsg(-9304,"养老院名称已存在");


	//老年人错误码
	public static CodeMsg ADMIN_OLD_PEOPLE_ADD_ERROR=new CodeMsg(-9400,"人员信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_OLD_PEOPLE_EDIT_ERROR=new CodeMsg(-9401,"人员信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_OLD_PEOPLE_NOT_EXIST_ERROR=new CodeMsg(-9402,"人员信息不存在,请联系管理员");
	public static CodeMsg ADMIN_OLD_PEOPLE_DELETE_ERROR=new CodeMsg(-9403,"人员信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_OLD_PEOPLE_NAME_ERROR=new CodeMsg(-9404,"人员信息名称已存在");


	//亲属错误码
	public static CodeMsg ADMIN_RELATIVES_ADD_ERROR=new CodeMsg(-9500,"亲属信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_RELATIVES_EDIT_ERROR=new CodeMsg(-9501,"亲属信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_RELATIVES_NOT_EXIST_ERROR=new CodeMsg(-9502,"亲属信息不存在,请联系管理员");
	public static CodeMsg ADMIN_RELATIVES_DELETE_ERROR=new CodeMsg(-9503,"亲属信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_RELATIVES_NAME_ERROR=new CodeMsg(-9504,"亲属信息名称已存在");



	//楼栋错误码
	public static CodeMsg ADMIN_BUILDING_ADD_ERROR=new CodeMsg(-9600,"楼栋信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_BUILDING_EDIT_ERROR=new CodeMsg(-9601,"楼栋信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_BUILDING_NOT_EXIST_ERROR=new CodeMsg(-9602,"楼栋信息不存在,请联系管理员");
	public static CodeMsg ADMIN_BUILDING_DELETE_ERROR=new CodeMsg(-9603,"楼栋信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_BUILDING_NAME_ERROR=new CodeMsg(-9604,"楼栋信息名称已存在");




	//房间错误码
	public static CodeMsg ADMIN_ROOM_ADD_ERROR=new CodeMsg(-9700,"房间信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_ROOM_EDIT_ERROR=new CodeMsg(-9701,"房间信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_ROOM_NOT_EXIST_ERROR=new CodeMsg(-9702,"房间信息不存在,请联系管理员");
	public static CodeMsg ADMIN_ROOM_DELETE_ERROR=new CodeMsg(-9703,"房间信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_ROOM_ROOM_NUMBER_EXIST_ERROR=new CodeMsg(-9704,"房间号已存在");


	//费用方案错误码
	public static CodeMsg ADMIN_COST_SCHEME_ADD_ERROR=new CodeMsg(-9800,"费用方案信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_COST_SCHEME_EDIT_ERROR=new CodeMsg(-9801,"费用方案信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_COST_SCHEME_NOT_EXIST_ERROR=new CodeMsg(-9802,"费用方案信息不存在,请联系管理员");
	public static CodeMsg ADMIN_COST_SCHEME_DELETE_ERROR=new CodeMsg(-9803,"费用方案信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_COST_SCHEME_NAME_EXIST_ERROR=new CodeMsg(-9804,"费用方案名称已存在");




	//护工错误码
	public static CodeMsg ADMIN_NURSE_WORK_ADD_ERROR=new CodeMsg(-9900,"护工信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_NURSE_WORK_EDIT_ERROR=new CodeMsg(-9901,"护工信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_NURSE_WORK_NOT_EXIST_ERROR=new CodeMsg(-9902,"护工信息不存在,请联系管理员");
	public static CodeMsg ADMIN_NURSE_WORK_DELETE_ERROR=new CodeMsg(-9903,"护工信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_NURSE_WORK_NAME_EXIST_ERROR=new CodeMsg(-9904,"护工名称已存在");




	//老人入住错误码
	public static CodeMsg ADMIN_CHECK_IN_ADD_ERROR=new CodeMsg(-10000,"入住信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_IN_EDIT_ERROR=new CodeMsg(-10001,"入住信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_IN_NOT_EXIST_ERROR=new CodeMsg(-10002,"入住信息不存在,请联系管理员");
	public static CodeMsg ADMIN_CHECK_IN_DELETE_ERROR=new CodeMsg(-10003,"入住信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_IN_NAME_EXIST_ERROR=new CodeMsg(-10004,"入住信息名称已存在");


	//老人转房错误码
	public static CodeMsg ADMIN_TRANSFER_ROOM_ADD_ERROR=new CodeMsg(-11000,"转房信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_TRANSFER_ROOM_EDIT_ERROR=new CodeMsg(-11001,"转房信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_TRANSFER_ROOM_NOT_EXIST_ERROR=new CodeMsg(-11002,"转房信息不存在,请联系管理员");
	public static CodeMsg ADMIN_TRANSFER_ROOM_DELETE_ERROR=new CodeMsg(-11003,"转房信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_TRANSFER_ROOM_NAME_EXIST_ERROR=new CodeMsg(-11004,"转房信息名称已存在");
	public static CodeMsg ADMIN_TRANSFER_ROOM_STATUS_ERROR=new CodeMsg(-11005,"当前状态不可转房");


	//老人退房错误码
	public static CodeMsg ADMIN_CHECK_OUT_ADD_ERROR=new CodeMsg(-12000,"退房信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_OUT_EDIT_ERROR=new CodeMsg(-12001,"退房信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_OUT_NOT_EXIST_ERROR=new CodeMsg(-12002,"退房信息不存在,请联系管理员");
	public static CodeMsg ADMIN_CHECK_OUT_DELETE_ERROR=new CodeMsg(-12003,"退房信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_CHECK_OUT_NAME_EXIST_ERROR=new CodeMsg(-12004,"退房信息名称已存在");
	public static CodeMsg ADMIN_CHECK_OUT_STATUS_ERROR=new CodeMsg(-12005,"你已经退过房了哦");


	//老人外出错误码
	public static CodeMsg ADMIN_GO_OUT_ADD_ERROR=new CodeMsg(-13000,"老人外出信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_GO_OUT_EDIT_ERROR=new CodeMsg(-13001,"老人外出编辑失败,请联系管理员");
	public static CodeMsg ADMIN_GO_OUT_NOT_EXIST_ERROR=new CodeMsg(-13002,"老人外出信息不存在,请联系管理员");
	public static CodeMsg ADMIN_GO_OUT_DELETE_ERROR=new CodeMsg(-13003,"老人外出信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_GO_OUT_NAME_EXIST_ERROR=new CodeMsg(-13004,"老人外出信息名称已存在");
	public static CodeMsg ADMIN_GO_OUT_DATE_ERROR=new CodeMsg(-13005,"开始日期不能大于结束日期");


	//来访记录错误码
	public static CodeMsg ADMIN_VISIT_ADD_ERROR=new CodeMsg(-14000,"来访记录信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_VISIT_EDIT_ERROR=new CodeMsg(-14001,"来访记录信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_VISIT_NOT_EXIST_ERROR=new CodeMsg(-14002,"来访记录信息不存在,请联系管理员");
	public static CodeMsg ADMIN_VISIT_DELETE_ERROR=new CodeMsg(-14003,"来访记录信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_VISIT_NAME_EXIST_ERROR=new CodeMsg(-14004,"来访记录信息名称已存在");
	public static CodeMsg ADMIN_VISIT_DATE_ERROR=new CodeMsg(-14005,"离开日期有误,请重新选择");



	//家庭代管错误码
	public static CodeMsg ADMIN_FAMILY_ES_ADD_ERROR=new CodeMsg(-15000,"家庭代管信息添加失败,请联系管理员");
	public static CodeMsg ADMIN_FAMILY_ES_EDIT_ERROR=new CodeMsg(-15001,"家庭代管信息编辑失败,请联系管理员");
	public static CodeMsg ADMIN_FAMILY_ES_NOT_EXIST_ERROR=new CodeMsg(-15002,"家庭代管信息不存在,请联系管理员");
	public static CodeMsg ADMIN_FAMILY_ES_DELETE_ERROR=new CodeMsg(-15003,"家庭代管信息删除失败,请联系管理员");
	public static CodeMsg ADMIN_FAMILY_ES_NAME_EXIST_ERROR=new CodeMsg(-15004,"家庭代管信息名称已存在");


	//志愿者派出错误码
	public static CodeMsg ADMIN_SEND_RECORD_ADD_ERROR=new CodeMsg(-16000,"志愿者派出添加失败,请联系管理员");
	public static CodeMsg ADMIN_SEND_RECORD_EDIT_ERROR=new CodeMsg(-16001,"志愿者派出编辑失败,请联系管理员");
	public static CodeMsg ADMIN_SEND_RECORD_NOT_EXIST_ERROR=new CodeMsg(-16002,"志愿者派出不存在,请联系管理员");
	public static CodeMsg ADMIN_SEND_RECORD_DELETE_ERROR=new CodeMsg(-16003,"志愿者派出删除失败,请联系管理员");
	public static CodeMsg ADMIN_SEND_RECORD_NAME_EXIST_ERROR=new CodeMsg(-16004,"志愿者派出名称已存在");
	public static CodeMsg ADMIN_SEND_RECORD_COMPLETE_ERROR=new CodeMsg(-16005,"完成更新失败,请联系管理员");

	//医生错误码
	public static CodeMsg ADMIN_DOCTOR_ADD_ERROR=new CodeMsg(-17000,"医生添加失败,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_EDIT_ERROR=new CodeMsg(-17001,"医生编辑失败,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_NOT_EXIST_ERROR=new CodeMsg(-17002,"医生不存在,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_DELETE_ERROR=new CodeMsg(-17003,"医生删除失败,请联系管理员");


	//医生派出错误码
	public static CodeMsg ADMIN_DOCTOR_SEND_RECORD_ADD_ERROR=new CodeMsg(-17000,"医生派出添加失败,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_SEND_RECORD_EDIT_ERROR=new CodeMsg(-17001,"医生派出编辑失败,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_SEND_RECORD_NOT_EXIST_ERROR=new CodeMsg(-17002,"医生派出不存在,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_SEND_RECORD_DELETE_ERROR=new CodeMsg(-17003,"医生派出删除失败,请联系管理员");
	public static CodeMsg ADMIN_DOCTOR_SEND_RECORD_NAME_EXIST_ERROR=new CodeMsg(-17004,"医生派出名称已存在");



	//积分兑换错误码
	public static CodeMsg ADMIN_REDEEM_ADD_ERROR=new CodeMsg(-18000,"礼品添加失败,请联系管理员");
	public static CodeMsg ADMIN_REDEEM_EDIT_ERROR=new CodeMsg(-18001,"礼品编辑失败,请联系管理员");
	public static CodeMsg ADMIN_REDEEM_NOT_EXIST_ERROR=new CodeMsg(-18002,"礼品不存在,请联系管理员");
	public static CodeMsg ADMIN_REDEEM_DELETE_ERROR=new CodeMsg(-18003,"礼品删除失败,请联系管理员");
	public static CodeMsg ADMIN_REDEEM_NAME_EXIST_ERROR=new CodeMsg(-18004,"礼品名称已存在");


	//积分兑换记录错误码
	public static CodeMsg ADMIN_GIFT_COLLECTION_ADD_ERROR=new CodeMsg(-19000,"礼品兑换记录添加失败,请联系管理员");
	public static CodeMsg ADMIN_GIFT_COLLECTION_EDIT_ERROR=new CodeMsg(-19001,"礼品兑换记录编辑失败,请联系管理员");
	public static CodeMsg ADMIN_GIFT_COLLECTION_NOT_EXIST_ERROR=new CodeMsg(-19002,"礼品兑换记录不存在,请联系管理员");
	public static CodeMsg ADMIN_GIFT_COLLECTION_DELETE_ERROR=new CodeMsg(-19003,"礼品兑换记录删除失败,请联系管理员");
	public static CodeMsg ADMIN_GIFT_COLLECTION_NAME_EXIST_ERROR=new CodeMsg(-19004,"礼品兑换记录已存在");
	public static CodeMsg ADMIN_GIFT_COLLECTION_USER_INTEGRAL_ERROR=new CodeMsg(-19005,"用户积分不够");
}
