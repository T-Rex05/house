package com.qqq.mstemplateservice.test;


import com.qqq.mstemplateservice.domain.ValidationUserReqDTO;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/test/validated")
public class TestValidatedController {
    @PostMapping("/a1")//put
    public int a1(@RequestBody @Validated ValidationUserReqDTO userDto) {
        System.out.println(userDto);
        return 0;
    }

    @GetMapping("/a2")//delete
    public int a2(@Validated ValidationUserReqDTO userDto) {
        System.out.println(userDto);
        return 0;
    }


    @GetMapping("/a3")
    public int a3(@NotNull(message = "name 不可为空") String name, @Min(value
            = 1, message = "最⼩不能⼩于1") int id) {
        System.out.println(name);
        System.out.println(id);
        return 0;
    }

    @GetMapping("/a4/{id}/{name}")
    public int a4(@Min(value = 1, message = "最⼩不能⼩于1") @PathVariable("id") Integer id,
                  @Size(min = 5, max = 10, message = "name⻓度不能少于5位，不能⼤于10位")
                          @PathVariable("name") String name) {
        System.out.println(name);
        System.out.println(id);
        return 0;
    }

}