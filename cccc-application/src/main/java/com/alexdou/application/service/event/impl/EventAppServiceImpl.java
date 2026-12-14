package com.alexdou.application.service.event.impl;

import com.alexdou.application.service.event.EventAppService;
import com.alexdou.domain.service.HiDomainService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class EventAppServiceImpl implements EventAppService {
    // Call domain service

    @Resource
    private HiDomainService  hiDomainService;

    @Override
    public String sayHi(String name) {
        return hiDomainService.sayHi(name);
    }
}
