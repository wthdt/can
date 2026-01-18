package com.spring.can.service.impl;

import com.spring.can.dao.GreetingDao;
import com.spring.can.service.GreetingService;
import org.springframework.stereotype.Service;

@Service
public class GreetingServiceImpl implements GreetingService {

    private final GreetingDao greetingDao;

    public GreetingServiceImpl(GreetingDao greetingDao) {
        this.greetingDao = greetingDao;
    }

    @Override
    public String greeting() {
        return greetingDao.greeting();
    }
}
