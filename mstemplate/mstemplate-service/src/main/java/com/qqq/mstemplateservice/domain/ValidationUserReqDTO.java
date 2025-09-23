package com.qqq.mstemplateservice.domain;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ValidationUserReqDTO {
    @NotNull(message = "昵称不能为空")
    private String name;
    @NotBlank(message = "⽤户账号不能为空")
    private String userAccount;
    @NotEmpty(message = "⽤户密码不能为空")
    @Size(min = 5, max = 10, message = "密码⻓度不能少于6位，不能⼤于10位")
    private String password;
    @Min(value = 0, message = "年龄不能⼩于0岁")
    @Max(value = 60, message = "年龄不能⼤于60岁")
    private int age;
    @Pattern(regexp = "^(13[0-9]|14[01456879]|15[0-35-9]|16[2567]|17[0-8]|18[0-9]|19[0-35-9])\\d{8}$", message = "⼿机号码格式不正确")
    private String phone;
    @Email(message = "必须符合邮箱格式")
    private String email;
    @Past(message = "开始⽇期必须是过去的⽇期")
    private LocalDate startDate;
    @Future(message = "结束⽇期必须是未来的⽇期")
    private LocalDate endDate;
}