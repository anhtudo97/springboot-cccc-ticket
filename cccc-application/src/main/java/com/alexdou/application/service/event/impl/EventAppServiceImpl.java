package com.alexdou.application.service.event.impl;

import com.alexdou.application.service.event.EventAppService;
import org.springframework.stereotype.Service;

@Service
public class EventAppServiceImpl implements EventAppService {
    @Override
    public String sayHi(String name) {
        return "Hello " + name;
    }
}
