package cn.kgc.boot.vue.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User implements Serializable {

    @TableId(type = IdType.AUTO)   //  标识数据库中的id字段是自增字段 不需要通过雪花算法生成id的值
    private Integer id;

    private String username;

    private String password;

    private String nickname;

    private Integer age;

    private String email;

    private static final long serialVersionUID = 1L;
}
