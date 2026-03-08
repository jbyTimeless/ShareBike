package com.xyy.ebike.management.common.constant;

import com.xyy.exception.MsgCode;

/**
 * @Description code 值规则：ebike-management 服务 从 20000 开始
 * @Author HU WEI
 * Date 2021/9/22 3:16 下午
 */
public enum ManagementMsgCode implements MsgCode {

    MESSAGE_CODE_VERIFY_FAILED("11001", "C20001", "短信验证码验证失败"),
    COMPONENT_VERIFY_TICKET_NOT_EXIST("11002", "C20002", "验证票据不存在，请检查微信票据推送服务"),

    USERNAME_NOT_FOUND("11003", "C20003", "username not found"),

    INVALID_GRANT("11004", "C120004", "invalid grant"),
    INVALID_TOKEN("11005", "C20005", "invalid token"),
    INVALID_USER("11006", "C20006", "invalid user"),
    USER_NOT_FOUND("11007", "USER_NOT_FOUND", "user not found"),
    USER_LOGIN_SUCCESS("11008", "USER_LOGIN_SUCCESS", "登录成功"),
    USER_LOGIN_FAIL("11009", "USER_LOGIN_FAIL", "登录失败"),
    LOGIN_DEVICE_NOT_AUTH("11010", "LOGIN_DEVICE_NOT_AUTH", "请联系管理员授权设备后登录"),
    DICT_TYPE_ALREADY_EXISTS("11012", "managementApi.dictionary.type.already.exists", "该字典类型已存在"),
    DICT_DATA_ALREADY_EXISTS("11013", "managementApi.dictionary.data.already.exists", "该字典数据已存在"),
    AGENT_REPEAT_TO_CREATE("11014", "managementApi.agent.repeat.to.create", "该代理商已存在，请勿重复创建"),
    REPEAT_PHONE_NUMBER("11015", "managementApi.repeat.phone.number", "新号码与其他用户的号码重复"),
    IMEI_CAR_NOT_BIND("11016", "IMEI_CAR_NOT_BIND", "该设备未绑定车辆"),
    BATTERY_TYPE_NOT_EXISTS("11017", "BATTERY_TYPE_NOT_EXISTS", "该电池类型不存在"),
    FILE_NOT_EMPTY("11018", "managementApi.batteryType.file", "文件不能为空"),
    FILE_FORMAT_NOT_SUPPORT("11071", "FILE_FORMAT_NOT_SUPPORT", "文件格式不支持"),
    FILE_PARSE_ERROR("11019", "managementApi.batteryType.file.parse", "文件解析失败"),
    NO_CAR_INFO_AT_PRESENT("11020", "NO_CAR_INFO_AT_PRESENT", "今日未产生车辆信息"),
    FILE_EXPORT_ERROR("11021", "managementApi.file.export.error", "导出任务创建失败"),
    USER_DEVICE_RECORD_NOT_EXIST("11022", "managementApi.user.device.record.not.exist", "用户登录设备记录不存在"),
    ROLE_NAME_NOT_UNIQUE("11023", "ROLE_NAME_NOT_UNIQUE", "角色名称已存在"),
    ROLE_KEY_NOT_UNIQUE("11024", "ROLE_KEY_NOT_UNIQUE", "角色字符串已存在"),
    USER_PHONE_NOT_UNIQUE("11025", "USER_PHONE_NOT_UNIQUE", "用户手机号已存在"),
    AGENT_STATUS_TURE("11026", "AGENT_STATUS_TURE", "代理商未禁用，无法删除"),
    CAR_ID_ERROR("11027", "CAR_ID_ERROR", "车辆编号有误"),
    DEVICE_IMEI_ERROR("11028", "DEVICE_IMEI_ERROR", "该设备编号不存在"),
    CAR_HAS_BIND_DEVICE("11029", "CAR_HAS_BIND_DEVICE", "设备已被绑定"),
    VOLTAGE_PLAN_ID_ERROR("11030", "VOLTAGE_PLAN_ID_ERROR", "电池方案编号有误"),
    SMS_TEMPLATE_ID_ERROR("11031", "managementApi.sms.template.id.error", "模板不存在"),
    SMS_TEMPLATE_PARAM_ERROR("11032", "managementApi.sms.template.param.error", "短信模板参数错误"),
    SMS_SEND_ERROR("11033", "managementApi.sms.send.error", "短信发送异常"),
    CAR_BIND_IMEI_ERROR("11034", "CAR_BIND_IMEI_ERROR", "车辆和设备绑定关系不存在"),
    BATTERY_NAME_NOT_UNIQUE("11035", "BATTERY_NAME_NOT_UNIQUE", "电池类型名称重复"),
    SMS_CODE_TEMPLATE_NOT_EXIST("11036", "SMS_CODE_TEMPLATE_NOT_EXIST", "短信验证码模板未配置"),
    APP_PUSH_ERROR("11037", "managementApi.app.push.error", "app推送异常"),
    MSG_TEMPLATE_TYPE_EXIST("11038", "MSG_TEMPLATE_TYPE_EXIST", "消息模板类型已存在"),
    UNSUPPORTED_UPGRADE_MODE("11039", "UNSUPPORTED_UPGRADE_MODE", "不支持的升级mode"),
    IMEI_NOT_BE_NULL("11040", "IMEI_NOT_BE_NULL", "imei不能为空"),
    TASK_NOT_EXISTS("11041", "TASK_NOT_EXISTS", "任务不存在"),
    INVALID_ID_OR_SWITCH_CLOSE("11042", "INVALID_ID_OR_SWITCH_CLOSE", "无效id或升级开关关闭"),
    CAR_DETAILS_IS_NULL("11043", "CAR_DETAILS_IS_NULL", "未查询到车辆"),
    NOT_BIND_VOLTAGE_PLAN("11044", "NOT_BIND_VOLTAGE_PLAN", "未绑定电压方案"),
    TARGET_VERSION_ERROR("11045", "TARGET_VERSION_ERROR", "目标版本错误"),
    SLS_SEARCH_ERROR("11046", "SLS_SEARCH_ERROR", "SLS查询异常"),
    SERVICE_NOT_EXIST("11047", "SERVICE_NOT_EXIST", "服务区不存在"),
    CAR_NOT_BIND_IMEI("11048", "CAR_NOT_BIND_IMEI", "车辆未绑定设备"),
    CAR_NOT_BIND_VOLTAGE("11049", "CAR_NOT_BIND_VOLTAGE", "车辆未绑定电压方案"),
    CAR_NOT_BIND_SERVICE("11050", "CAR_NOT_BIND_SERVICE", "车辆未绑定服务区"),
    DEFAULT_AGENT("11051", "DEFAULT_AGENT", "默认代理商，禁止操作"),
    DEVICE_HAS_BIND_CAR("11051", "managementApi.car.bind.device", "车辆已被绑定"),
    HELMET_MAC_ERROR("11052", "managementApi.helmet.id.error", "头盔MAC地址有误"),
    HELMET_HAS_BIND_CAR("11053", "managementApi.car.bind.device", "车辆已被绑定"),
    CAR_HAS_BIND_HELMET("11054", "managementApi.car.bind.device", "车辆已被绑定"),
    PARAM_MISS("11055", "PARAM_MISS", "参数不全"),
    HelMET_NOT_BIND_CAR("11056", "HelMET_NOT_BIND_CAR", "头盔未绑定车辆"),
    CAR_MIS_MATCH_HElMET("11057", "CAR_NOT_BIND_HelMET", "车辆头盔不匹配"),
    HELMET_REPEAT_TO_CREATE("11058", "HELMET_REPEAT_TO_CREATE", "头盔已存在，请勿重复录入"),
    ROOT_USER_NOT_UPDATE("11060", "ROOT_USER_NOT_UPDATE", "ROOT用户禁止修改或删除"),
    CAR_STATE_ERROR("11061", "CAR_STATE_ERROR", "车辆状态异常"),
    BIND_ERROR("11062", "BIND_ERROR", "绑定失败"),
    LOGIN_PHONE_ERROR("11063", "LOGIN_PHONE_ERROR", "手机号格式错误"),
    COUNTRY_CODE_NOT_SUPPORT_SEND_SMS("11064", "COUNTRY_CODE_NOT_SUPPORT_SEND_SMS", "国家码短信发送方未配置"),
    CAR_HAS_ONLINE("11065", "CAR_HAS_ONLINE", "车辆已上架"),
    CAR_HAS_OFFLINE("11066", "CAR_HAS_OFFLINE", "车辆已下架"),
    ROLE_NOT_EXISTS("11067", "ROLE_NOT_EXISTS", "该角色不存在"),
    BEYOND_THE_PACKAGE("11068", "BEYOND_THE_PACKAGE", "上架车辆数超出套餐，请联系客服升级"),
    PARAM_ERROR("11069", "PARAM_ERROR", "参数错误"),
    TENANT_ID_EXIST("11070", "TENANT_ID_EXIST", "租户ID已存在"),
    FILE_TO_BIG("11071", "FILE_TO_BIG", "文件过大"),
    MULTI_SERVER_CONFIG_MISSING("11072", "MULTI_SERVER_CONFIG_MISSING", "中台配置缺失"),
    REPEAT_REPAIR_CONFIG("11073", "REPEAT_REPAIR_CONFIG", "重复的报修类型"),
    DEFAULT_VOLTAGE_PLAN_IS_NULL("11074", "DEFAULT_VOLTAGE_PLAN_IS_NULL", "默认电压方案不存在"),
    CODE_CANNOT_EDIT("11075", "CODE_CANNOT_EDIT", "编码不支持编辑"),
    COMPONENT_CANNOT_DELETE("11076", "COMPONENT_CANNOT_DELETE", "该配件已录入数据，无法删除"),
    COMPONENT_EXISTS("11077", "COMPONENT_EXISTS", "电池编号已存在，请换一个编号进行更改"),
    NUMBER_ABOVE_STORAGE_QUANTITY("11078", "NUMBER_ABOVE_STORAGE_QUANTITY", "领用数量已超出库存数量"),
    NUMBER_ABOVE_RECEIVED_QUANTITY("11079", "NUMBER_ABOVE_RECEIVED_QUANTITY", "归还数量已超出领用数量"),
    COMPONENT_NAME_EXISTS("11080", "COMPONENT_NAME_EXISTS", "该配件名称已存在，请换一个配件名称"),
    CHOOSE_CODE_ERROR("11081", "CHOOSE_CODE_ERROR", "请选择有编码的配件名称进行导入"),
    CHOOSE_NO_CODE_ERROR("11082", "CHOOSE_NO_CODE_ERROR", "请选择无编码的配件名称进行导入"),
    COMPONENT_NOT_EXISTS("11083", "COMPONENT_NOT_EXISTS", "配件编号不存在"),
    COMPONENT_ALREADY_OUT("11084", "COMPONENT_ALREADY_OUT", "存在已经离库的配件不能再出库"),
    COMPONENT_ALREADY_IN("11085", "COMPONENT_ALREADY_IN", "存在已经在库的配件不能再入库"),
    ABOVE_MAX_SIZE("11086", "ABOVE_MAX_SIZE", "超出了最大导入量2000，请减少导入配件数"),
    NUM_CANNOT_BELOW_ZERO("11087", "NUM_CANNOT_BELOW_ZERO", "建议维修阈值和建议报废阈值请填正整数"),
    EXCEL_NUM_CANNOT_NULL("11088", "EXCEL_NUM_CANNOT_NULL", "在excel中请至少填入一个配件编号"),
    COMPONENT_NAME_NOT_EXISTS("11081", "COMPONENT_NAME_NOT_EXISTS", "配件名称不存在，不能出入库"),
    NO_SERVICE_PERMISSION("11082", "NO_SERVICE_PERMISSION", "无操作服务区权限"),
    NO_PERMISSION("11083", "NO_PERMISSION", "权限不足"),
    SUB_ACCOUNT_EXIST("11084", "SUB_ACCOUNT_EXIST", "账户已存在"),
    CAR_TAG_EXIST("11092", "CAR_TAG_EXIST", "该车辆标签已存在"),
    CAR_RECORD_HAVE_TASK("11093", "CAR_RECORD_HAVE_TASK", "标签记录已生成任务"),
    CAR_NOT_IN_SERVICE("11094", "CAR_NOT_IN_SERVICE", "存在车辆不在当前服务区"),
    CAR_TAG_TYPE_NOT_DEL_RECORD_HAVE("11095", "CAR_TAG_TYPE_NOT_DEL_RECORD_HAVE", "标签已被使用，不可删除"),
    CAR_TAG_NUM_EXCEED("11096", "CAR_TAG_NUM_EXCEED", "已达到配置上限"),
    CAR_EXPORT_EXIST("11083", "CAR_EXPORT_EXIST", "车辆列表正在导出中..."),
    VOLTAGE_PLAN_USED("11084", "VOLTAGE_PLAN_USED", "该电压方案正在被使用，请先跟车辆解绑"),
    COMPONENT_CLASSIFY_NOT_EXISTS("11085", "COMPONENT_CLASSIFY_NOT_EXISTS", "配件类型不存在"),
    COMPONENT_RFID_EXISTS("11089", "COMPONENT_RFID_EXISTS", "RFID编号已存在，请换一个编号进行更改"),


    ZT_BATTERY_NOT_FIND_TENANT_ID("11100", "ZT_BATTERY_NOT_FIND_TENANT_ID", "中天电池未找到对应租户"),
    ZT_BATTERY_HAVE_BIND("11101", "ZT_BATTERY_HAVE_BIND", "电池已绑定其他车辆"),
    ZT_BATTERY_SN_NOT_NULL("11102", "ZT_BATTERY_SN_NOT_NULL", "电池编号不能为空"),


    CAR_NOT_BELONG_AREA("11103", "CAR_NOT_BELONG_AREA", "操作人无该服务区权限"),
    AGENT_HAS_ROLE("11104", "AGENT_HAS_ROLE", "请先删除代理商绑定角色"),
    CAR_TAG_TYPE_NOT_EXISTS("11105", "CAR_TAG_TYPE_NOT_EXISTS", "标签类型不存在"),
    CAR_TAG_TYPE_DIS_ENABLE("11106", "CAR_TAG_TYPE_DIS_ENABLE", "标签类型被禁用"),
    CAR_TAG_TYPE_DIS_ENABLE_LIST("11106", "CAR_TAG_TYPE_DIS_ENABLE_LIST", "无启用的标签类型"),
    CAR_TAG_TYPE_DIS_ENABLE_DEL("11107", "CAR_TAG_TYPE_DIS_ENABLE_DEL", "请先禁用标签再删除"),


    ABOVE_RFID_MAX_SIZE("11108", "ABOVE_RFID_MAX_SIZE", "超出了最大导入量1000，请减少导入配件数"),
    FENCE_ID_NOT_NULL("11109", "FENCE_ID_NOT_NULL", "站点ID不能为空"),
    FENCE_ID_NOT_EXITS("11110", "FENCE_ID_NOT_NULL", "站点ID不存在"),

    NOT_ROOT_TENANT("11111", "NOT_ROOT_TENANT", "仅限总部操作"),
    NOT_ROOT_OPERATION("11112", "NOT_ROOT_OPERATION", "分部不能创建总部角色"),

    ;

    private String code;
    private String type;
    private String msg;

    ManagementMsgCode(String code, String type, String msg) {
        this.code = code;
        this.type = type;
        this.msg = msg;
    }

    @Override
    public String getCode() {
        return this.code;
    }

    @Override
    public String getMsg() {
        return this.msg;
    }

    @Override
    public String getType() {
        return this.type;
    }
}
