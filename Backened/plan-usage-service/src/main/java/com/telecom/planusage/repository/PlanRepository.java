package com.telecom.planusage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.telecom.planusage.entity.Plan;

public interface PlanRepository extends JpaRepository<Plan, Long> {
}