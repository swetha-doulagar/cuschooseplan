package com.skylink.cuschooseplan.service;

import com.skylink.cuschooseplan.entity.Customer;
import  com.skylink.cuschooseplan.entity.Plan;
import com.skylink.cuschooseplan.exception.CustomerNotFoundException;
import com.skylink.cuschooseplan.exception.PlanNotFoundException ;
import com.skylink.cuschooseplan.repository.CustomerRepository;
import com.skylink.cuschooseplan.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerService {

    private final CustomerRepository customerRepo;
    private final PlanRepository planRepo;

    public CustomerService(CustomerRepository customerRepo, PlanRepository planRepo) {
        this.customerRepo = customerRepo;
        this.planRepo = planRepo;
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));
    }

    public Customer createCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public Customer assignPlanToCustomer(Long customerId, Long planId) {
        Customer customer = getCustomerById(customerId);
        Plan plan = planRepo.findById(planId)
                .orElseThrow(() -> new PlanNotFoundException("Plan not found with ID: " + planId));

        customer.setPlan(plan);
        return customerRepo.save(customer);
    }

    public void deleteCustomer(Long id) {
        if (!customerRepo.existsById(id)) {
            throw new CustomerNotFoundException("Customer not found with ID: " + id);
        }
        customerRepo.deleteById(id);
    }
}
