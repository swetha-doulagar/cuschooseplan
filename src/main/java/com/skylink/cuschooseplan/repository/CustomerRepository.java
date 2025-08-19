package com.skylink.cuschooseplan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skylink.cuschooseplan.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
