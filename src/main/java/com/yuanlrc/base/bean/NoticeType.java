package com.yuanlrc.base.bean;

/**
 * 公告类型枚举
 */
public enum NoticeType {

    NOTICE(1,"通知"),
    NEWS(2,"新闻"),
    IT(3,"IT");
    private int code;

    private String value;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    NoticeType(int code, String value) {
        this.code = code;
        this.value = value;
    }
}
