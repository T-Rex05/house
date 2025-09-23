package com.qqq.adminapi.config.feign;

import com.qqq.adminapi.config.domain.dto.DictionaryDataDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(contextId = "dictionaryFeignClient", value = "admin")
public interface DictionaryFeignClient {

    /**
     * 查某⼀个字典类型下所有的字典数据
     *
     * @param typeKey 字典类型键
     * @return List<DictionaryDataDTO>
     */

    @GetMapping("/dictionary_data/type")
    List<DictionaryDataDTO> selectDictDataByType(@RequestParam String typeKey);

    /**
     * 查多个字典类型下所有的字典数据
     *
     * @param typeKeys 字典类型键
     * @return Map<String, List<DictionaryDataDTO>>
     */
    @PostMapping("/dictionary_data/types")
    Map<String, List<DictionaryDataDTO>> selectDictDataByTypes(@RequestBody List<String> typeKeys);

    /**
     * 根据⼀个字典数据键获取⼀个字典数据对象
     *
     * @param dataKey 字典数据键
     * @return DictionaryDataDTO
     */
    @GetMapping("/dictionary_data/key")
    DictionaryDataDTO getDicDataByKey(@RequestParam String dataKey);

    /**
     * 根据多个字典数据键获取多个字典数据对象
     * @param dataKeys 字典数据键
     * @return List<DictionaryDataDTO>
     */
    @PostMapping("/dictionary_data/keys")
    List<DictionaryDataDTO> getDicDataByKeys(@RequestBody List<String> dataKeys);
}