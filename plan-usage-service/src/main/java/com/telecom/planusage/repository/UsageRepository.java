package com.telecom.planusage.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telecom.planusage.entity.Usage;

public interface UsageRepository extends JpaRepository<Usage, Long> {

    List<Usage> findByUserId(Long userId);
}