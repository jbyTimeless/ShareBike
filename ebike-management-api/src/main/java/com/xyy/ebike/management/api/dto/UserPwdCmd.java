package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author wxd
 * @date 2022-12-22 14:09
 */
@Data
public class UserPwdCmd extends Command {

    /**
     * 手机号
     */
    @NotBlank(groups = {Forget.class, Reset.class})
    private String phone;

    /**
     * 验证码
     */
    @NotBlank(groups = {Forget.class})
    private String validCode;

    /**
     * 旧密码
     */
    @NotBlank(groups = {Update.class})
    private String oldPwd;

    /**
     * 新密码
     */
    @NotBlank(groups = {Forget.class, Update.class, Set.class})
    private String newPwd;

    public interface Forget {
    }

    public interface Update {
    }

    public interface Reset {
    }

    public interface Set {
    }

}
