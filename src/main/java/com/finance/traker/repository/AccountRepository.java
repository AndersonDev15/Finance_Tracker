package com.finance.traker.repository;

import com.finance.traker.entity.Account;
import com.finance.traker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByUser(User user);
    boolean existsByNameAndUserId(String name, Long userId);
}
