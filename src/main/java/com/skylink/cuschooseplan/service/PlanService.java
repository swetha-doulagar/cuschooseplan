package com.skylink.cuschooseplan.service;

import com.skylink.cuschooseplan.entity.Plan;
import com.skylink.cuschooseplan.exception.PlanNotFoundException;
import com.skylink.cuschooseplan.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    private final PlanRepository planRepo;

    public PlanService(PlanRepository planRepo) {
        this.planRepo = planRepo;
    }

    public List<Plan> getAllPlans() {
        return planRepo.findAll();
    }

    public Plan getPlanById(Long id) {
        return planRepo.findById(id)
                .orElseThrow(() -> new PlanNotFoundException("Plan not found with ID: " + id));
    }

    public Plan createPlan(Plan plan) {
        return planRepo.save(plan);
    }

    public void deletePlan(Long id) {
        if (!planRepo.existsById(id)) {
            throw new PlanNotFoundException("Plan not found with ID: " + id);
        }
        planRepo.deleteById(id);
    }
}