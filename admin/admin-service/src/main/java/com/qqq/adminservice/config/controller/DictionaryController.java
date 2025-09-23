package com.qqq.adminservice.config.controller;

import com.qqq.adminapi.config.domain.dto.*;
import com.qqq.adminapi.config.domain.vo.DictionaryDataVO;
import com.qqq.adminapi.config.domain.vo.DictionaryTypeVO;
import com.qqq.adminapi.config.feign.DictionaryFeignClient;
import com.qqq.adminservice.config.service.ISysDictionaryService;
import com.qqq.commondomain.domain.R;
import com.qqq.commondomain.domain.vo.BasePageVO;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 字典服务相关接口
 */
@RestController
public class DictionaryController implements DictionaryFeignClient {

    @Resource
    private ISysDictionaryService iSysDictionaryService;

    /**
     * 新增字典类型
     * @param dictionaryTypeWriteReqDTO 新增字典类型DTO
     * @return Long
     */
    @PostMapping("/dictionary_type/add")
    public R<Long> addType(@RequestBody @Validated DictionaryTypeWriteReqDTO
                                   dictionaryTypeWriteReqDTO) {
        return R.ok(iSysDictionaryService.addType(dictionaryTypeWriteReqDTO));
    }

    /**
     * 字典类型列表
     * @param dictionaryTypeListReqDTO 字典类型列表DTO
     * @return BasePageVO
     */
    @GetMapping("/dictionary_type/list")
    public R<BasePageVO<DictionaryTypeVO>> listType(DictionaryTypeListReqDTO
                                                            dictionaryTypeListReqDTO) {
        return R.ok(iSysDictionaryService.listType(dictionaryTypeListReqDTO));
    }

    /**
     * 编辑字典类型
     * @param dictionaryTypeWriteReqDTO 编辑字典类型DTO
     * @return Long
     */
    @PostMapping("/dictionary_type/edit")
    public R<Long> editType(@RequestBody @Validated DictionaryTypeWriteReqDTO
                                    dictionaryTypeWriteReqDTO) {
        return R.ok(iSysDictionaryService.editType(dictionaryTypeWriteReqDTO));
    }

    /**
     * 新增字典数据
     * @param dictionaryDataAddReqDTO 新增字典数据DTO
     * @return Long
     */
    @PostMapping("/dictionary_data/add")
    public R<Long> addData(@RequestBody @Validated DictionaryDataAddReqDTO
                                   dictionaryDataAddReqDTO) {
        return R.ok(iSysDictionaryService.addData(dictionaryDataAddReqDTO));
    }

    /**
     * 字典数据列表
     * @param dictionaryDataListReqDTO 字典数据列表DTO
     * @return BasePageVO
     */
    @GetMapping("/dictionary_data/list")
    public R<BasePageVO<DictionaryDataVO>> listData(DictionaryDataListReqDTO
                                                            dictionaryDataListReqDTO) {
        return R.ok(iSysDictionaryService.listData(dictionaryDataListReqDTO));
    }

    /**
     * 编辑字典数据
     * @param dictionaryDataEditReqDTO 编辑字典数据DTO
     * @return Long
     */
    @PostMapping("/dictionary_data/edit")
    public R<Long> editData(@RequestBody @Validated DictionaryDataEditReqDTO
                                    dictionaryDataEditReqDTO) {
        return R.ok(iSysDictionaryService.editData(dictionaryDataEditReqDTO));
    }

    /**
     * 查某⼀个字典类型下所有的字典数据
     * @param typeKey 字典类型键
     * @return List
     */
    @Override
    public List<DictionaryDataDTO> selectDictDataByType(String typeKey) {
        return iSysDictionaryService.selectDictDataByType(typeKey);
    }


    /**
     * 查多个字典类型下所有的字典数据
     * @param typeKeys 字典类型键
     * @return Map
     */
    @Override
    public Map<String, List<DictionaryDataDTO>> selectDictDataByTypes(List<String> typeKeys) {
        return iSysDictionaryService.selectDictDataByTypes(typeKeys);
    }

    /**
     * 根据⼀个字典数据键获取⼀个字典数据对象
     * @param dataKey 字典数据键
     * @return DictionaryDataDTO
     */
    @Override
    public DictionaryDataDTO getDicDataByKey(String dataKey) {
        return iSysDictionaryService.selectDictDataByDataKey(dataKey);
    }

    /**
     * 根据多个字典数据键获取多个字典数据对象
     * @param dataKeys 字典数据键
     * @return List<DictionaryDataDTO>
     */
    @Override
    public List<DictionaryDataDTO> getDicDataByKeys(List<String> dataKeys) {
        return iSysDictionaryService.selectDictDataByDataKeys(dataKeys);
    }


}