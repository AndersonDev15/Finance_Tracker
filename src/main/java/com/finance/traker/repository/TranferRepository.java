package com.finance.traker.repository;

import com.finance.traker.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranferRepository extends JpaRepository<Transfer, Long> {
}
