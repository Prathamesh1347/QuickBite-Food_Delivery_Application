package com.sit.qb.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sit.qb.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	Customer getByName(String name);

	Customer getCustomerByEmailAndPhone(String email, String phone);

	public Optional<Customer> findByName(String email, String phone);

	public Optional<Customer> findByEmailAndPhone(String email, String phone);

}
