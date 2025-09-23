package com.qqq.adminservice.config.service;

import com.qqq.adminapi.config.domain.dto.*;
import com.qqq.adminapi.config.domain.vo.DictionaryDataVO;
import com.qqq.adminapi.config.domain.vo.DictionaryTypeVO;
import com.qqq.commondomain.domain.vo.BasePageVO;

import java.util.List;
import java.util.Map;

/**
 * 字典服务 接口
 */
public interface ISysDictionaryService {

    /**
     * 新增字典类型
     * @param dictionaryTypeWriteReqDTO 新增字典类型DTO
     * @return Long
     */
    Long addType(DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO);

    /**
     * 字典类型列表
     * @param dictionaryTypeListReqDTO 字典类型DTO
     * @return BasePageVO
     */
    BasePageVO<DictionaryTypeVO> listType(DictionaryTypeListReqDTO dictionaryTypeListReqDTO);

    /**
     * 编辑字典类型
     * @param dictionaryTypeWriteReqDTO 编辑字典类型DTO
     * @return Long
     */
    Long editType(DictionaryTypeWriteReqDTO dictionaryTypeWriteReqDTO);

    /**
     * 添加字典数据
     * @param dictionaryDataAddReqDTO 添加字典数据DTO
     * @return Long
     */
    Long addData(DictionaryDataAddReqDTO dictionaryDataAddReqDTO);

    /**
     * 查看字典数据
     * @param dictionaryDataListReqDTO 字典数据DTO
     * @return BasePageVO
     */
    BasePageVO<DictionaryDataVO> listData(DictionaryDataListReqDTO dictionaryDataListReqDTO);

    /**
     * 编辑字典数据
     * @param dictionaryDataEditReqDTO 编辑字典数据DTO
     * @return Long
     */
    Long editData(DictionaryDataEditReqDTO dictionaryDataEditReqDTO);


    /**
     * 查某⼀个字典类型下所有的字典数据
     * @param typeKey 字典类型键
     * @return List
     */
    List<DictionaryDataDTO> selectDictDataByType(String typeKey);

    /**
     * 查多个字典类型下所有的字典数据
     * @param typeKeys 字典类型键
     * @return Map
     */
    Map<String, List<DictionaryDataDTO>> selectDictDataByTypes(List<String> typeKeys);

    /**
     * 根据⼀个字典数据键获取⼀个字典数据对象
     * @param dataKey 字典数据键
     * @return DictionaryDataDTO
     */
    DictionaryDataDTO selectDictDataByDataKey(String dataKey);

    /**
     * 根据多个字典数据键获取多个字典数据对象
     * @param dataKeys 字典数据键
     * @return List<DictionaryDataDTO>
     */
    List<DictionaryDataDTO> selectDictDataByDataKeys(List<String> dataKeys);
}