package com.qqq.mstemplateservice.test;


import com.github.benmanes.caffeine.cache.Cache;
import com.qqq.commondomain.domain.R;
import com.qqq.commonredis.service.RedisService;
import com.qqq.mstemplateservice.service.IClothService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Slf4j
@RequestMapping("/test/cache")
public class TestCacheController {

    @Autowired
    public RedisService redisService;

    @Autowired
    private Cache<String, Object> caffeinecCache;

    @Autowired
    private IClothService clothService;

    @GetMapping("/cloth/get")
    public R<Integer> clothGet(Long proId) {
        return R.ok(clothService.clothPriceGet(proId));
    }
}
