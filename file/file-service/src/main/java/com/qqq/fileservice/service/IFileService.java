package com.qqq.fileservice.service;


import com.qqq.fileservice.domain.dto.FileDTO;
import com.qqq.fileservice.domain.dto.SignDTO;
import org.springframework.web.multipart.MultipartFile;


public interface IFileService {

    public FileDTO upload(MultipartFile file);

    public SignDTO getsign();
}
