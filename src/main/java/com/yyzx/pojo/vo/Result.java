package com.yyzx.pojo.vo;

import com.yyzx.utils.BizCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 统一返回结果类
 * 
 * 功能说明：
 * 封装所有API接口的返回结果，确保前后端交互的数据格式一致性
 * 
 * 泛型说明：
 * T - 返回数据的类型，可以是任意对象、集合或基本类型
 * 
 * 注解说明：
 * @Data - Lombok注解，自动生成getter、setter、toString等方法
 * @NoArgsConstructor - 生成无参构造函数
 * @AllArgsConstructor - 生成全参构造函数
 * @Schema - Swagger文档注解，用于API文档生成
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Result" , description = "统一结果集对象")
public class Result<T> implements Serializable {
    /** 序列化版本号 */
    private static final long serialVersionUID = 1L;

    /** 状态码，对应BizCode中定义的状态码 */
    @Schema(name = "code" , description = "项目中统一的状态码")
    private Integer code;
    
    /** 响应消息，描述操作结果 */
    @Schema(name = "message" , description = "响应的说明内容")
    private String message;
    
    /** 响应数据，可以是任意类型 */
    @Schema(name = "data" , description = "响应的数据")
    private T data;

    // ==================== 成功返回方法 ====================
    
    /**
     * 返回成功结果（无数据）
     * 
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(){
        return success(BizCode.SUCCESS,null);
    }
    
    /**
     * 返回成功结果（无数据，使用指定业务状态码）
     * 
     * @param bizCode 业务状态码
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(BizCode bizCode){
        return new Result<>(bizCode.getCode(),bizCode.getMsg(),null);
    }
    
    /**
     * 返回成功结果（有数据，使用指定业务状态码）
     * 
     * @param bizCode 业务状态码
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(BizCode bizCode , Q data){
        return new Result<>(bizCode.getCode(),bizCode.getMsg(),data);
    }
    
    /**
     * 返回成功结果（有数据，使用自定义状态码）
     * 
     * @param code 自定义状态码
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(Integer code , Q data){
        return new Result<>(code,"成功",data);
    }
    
    /**
     * 返回成功结果（无数据，使用自定义状态码和消息）
     * 
     * @param code 自定义状态码
     * @param message 自定义消息
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(Integer code , String message){
        return new Result<>(code,message,null);
    }
    
    /**
     * 返回成功结果（有数据，使用自定义状态码和消息）
     * 
     * @param code 自定义状态码
     * @param message 自定义消息
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 成功结果对象
     */
    public static <Q> Result<Q> success(Integer code , String message , Q data){
        return new Result<>(code,message,data);
    }

    // ==================== 失败返回方法 ====================
    
    /**
     * 返回失败结果（无数据，使用默认失败状态码）
     * 
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(){
        return new Result<>(5000,"失败",null);
    }
    
    /**
     * 返回失败结果（有数据，使用默认失败状态码）
     * 
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(Q data){
        return new Result<>(5000,"失败",data);
    }
    
    /**
     * 返回失败结果（有数据，使用自定义状态码）
     * 
     * @param code 自定义状态码
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(Integer code , Q data){
        return new Result<>(code,"失败",data);
    }
    
    /**
     * 返回失败结果（无数据，使用自定义状态码和消息）
     * 
     * @param code 自定义状态码
     * @param message 自定义消息
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(Integer code , String message){
        return new Result<>(code,message,null);
    }
    
    /**
     * 返回失败结果（有数据，使用自定义状态码和消息）
     * 
     * @param code 自定义状态码
     * @param message 自定义消息
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(Integer code , String message , Q data){
        return new Result<>(code,message,data);
    }

    /**
     * 返回失败结果（无数据，使用指定业务状态码）
     * 
     * @param bizCode 业务状态码
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q> fail(BizCode bizCode) {
        return new Result<>(bizCode.getCode(), bizCode.getMsg(), null);
    }
    
    /**
     * 返回失败结果（有数据，使用指定业务状态码）
     * 
     * @param bizCode 业务状态码
     * @param data 返回数据
     * @param <Q> 数据类型
     * @return 失败结果对象
     */
    public static <Q> Result<Q>  fail(BizCode bizCode , Q data) {
        return new Result<>(bizCode.getCode(), bizCode.getMsg(), data);
    }
}
