package com.qqq.fileservice.controller;

import com.qqq.commoncore.utils.BeanCopyUtil;
import com.qqq.commondomain.domain.R;
import com.qqq.fileservice.domain.dto.FileDTO;
import com.qqq.fileservice.domain.dto.SignDTO;
import com.qqq.fileservice.domain.vo.FileVO;
import com.qqq.fileservice.domain.vo.SignVO;
import com.qqq.fileservice.service.impl.OSSFileServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
public class FileController {

    @Autowired
    private OSSFileServiceImpl fileService;

    @PostMapping("/upload")
    public R<FileVO> upload(MultipartFile file) {
        FileDTO fileDTO = fileService.upload(file);
        FileVO fileVO = new FileVO();
        BeanCopyUtil.copyProperties(fileDTO,fileVO);
        return R.ok(fileVO);
    }

    @GetMapping("/sign")
    public R<SignVO> getsign() {
        SignDTO signDTO = fileService.getsign();
        SignVO signVO = new SignVO();
        BeanCopyUtil.copyProperties(signDTO,signVO);
        return R.ok(signVO);
    }
}
