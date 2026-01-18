package com.spring.can.dao.impl;

import com.spring.can.dao.GreetingDao;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryGreetingDao implements GreetingDao {

    @Override
    public String greeting() {
        return "Hello from DAO";
    }
}
