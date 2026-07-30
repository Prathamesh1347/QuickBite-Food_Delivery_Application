package com.sit.qb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sit.qb.entity.Customer;
import com.sit.qb.repository.CustomerRepository;

@Service
public class CustomerServiceImpl {

	@Autowired
	private CustomerRepository repository;

	public Customer register(Customer customer) {

		return repository.save(customer);
	}

	public List<Customer> mulitAddCustom(List<Customer> customers) {
		// TODO Auto-generated method stub
		return repository.saveAll(customers);
	}

	public Customer getCustomerByName(String name) {
		// TODO Auto-generated method stub
		return repository.getByName(name);
	}

	public Customer getCustomerById(Long id) {
		// TODO Auto-generated method stub
		Optional<Customer> customer = repository.findById(id);
		if (customer.isPresent()) {
			return customer.get();
		}
		return null;
	}

	public List<Customer> getAllcustomers() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	public void deleteCustomer(Long id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);

	}

	public void updateCustomer(Long id, Customer customer) {
		// TODO Auto-generated method stub

		repository.save(customer);

	}

	public Customer getCustomerByEmail_Phone(String email, String phone) {
		// TODO Auto-generated method stub

		Optional<Customer> customer = repository.findByEmailAndPhone(email, phone);
		if (customer.isPresent()) {
			return customer.get();
		}
		return null;
	}

}
