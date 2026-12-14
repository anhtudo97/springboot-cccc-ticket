package com.alexdou.infrastructure.persistence.repository;

import com.alexdou.domain.repository.HiDomainRepository;
import org.springframework.stereotype.Repository;

@Repository
public class HiInfrasRepositoryImpl implements HiDomainRepository {
    @Override
    public String sayHi(String name) {
        return "Hi Infrastructure " + name;
    }
}
