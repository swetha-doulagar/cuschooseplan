package com.skylink.cuschooseplan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skylink.cuschooseplan.entity.Plan;

public interface PlanRepository extends JpaRepository<Plan, Long> {
}