package cn.kgc.boot.vue.response;

import lombok.Data;

/**
 * @author 课工场
 * @date 2025/9/9
 * @description  自定义统一响应格式
 *  * 前后端分离项目时  要遵循一定的交互规则
 *  * code     状态码   200   110   500
 *  * message  提示信息
 *  * data     数据封装   查询
 *  * count    总条数    分页
 */
@Data
public class ResponseResult {

    // 状态码
    private Integer code;
    // 提示信息
    private String message;
    // 响应数据
    private Object data;
    // 数据总条数
    private Long count;

}