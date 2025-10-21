package com.qqq.mstemplateservice.test;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.ResultCode;
import com.qqq.commondomain.exception.ServiceException;
import com.qqq.mstemplateservice.domain.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/test")
public class TestController {
    // /test/info
    @GetMapping("/info")
    public void info() {
        log.info("接⼝调用测试");
    }


    @GetMapping("/result")
    public R<User> result(int id){
        if(id < 0){
            return R.fail(ResultCode.TOKEN_CHECK_FAILED.getCode(), ResultCode.TOKEN_CHECK_FAILED.getMsg());
        }
        User user = new User();
        user.setName("test");
        user.setAge(20);
        return R.ok(user);
    }

    @GetMapping("/exception")
    public R<Void> exception(int id) {
        if (id < 0){
            throw new ServiceException(ResultCode.INVALID_CODE);
        }
        if(id == 1){
            throw new ServiceException("id不能为1");
        }
        if(id == 1000){
            throw new ServiceException("id不能为1000",ResultCode.TEST_CODE.getCode());
        }
        return R.ok();
    }
}