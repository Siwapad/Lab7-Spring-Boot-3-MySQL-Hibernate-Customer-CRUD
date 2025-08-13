package com.customer.lab7.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.customer.lab7.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
