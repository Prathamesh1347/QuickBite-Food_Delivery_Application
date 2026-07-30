package com.sit.qb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sit.qb.entity.Customer;
import com.sit.qb.service.CustomerServiceImpl;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	@Autowired
	private CustomerServiceImpl service;

	@PostMapping
	public Customer register(@RequestBody Customer customer) {

		return service.register(customer);
	}

	@PostMapping("/bulk") // Successfully adding multiple customers at a time !
	public List<Customer> mulitAddCustom(@RequestBody List<Customer> customers) {
		return service.mulitAddCustom(customers);
	}

	@GetMapping("/{id}")
	public Customer getCustomerById(@PathVariable Long id) {
		return service.getCustomerById(id);
	}

	@GetMapping("/byname/{name}")
	public Customer getCustomerByName(@PathVariable String name) {
		return service.getCustomerByName(name);
	}

	@GetMapping
	public List<Customer> getAllcustomers() {

		return service.getAllcustomers();
	}

	@DeleteMapping("/{id}")
	public String deleteCustomer(@PathVariable Long id) {

		service.deleteCustomer(id);
		return "Deleted";

	}

	@PutMapping("/{id}")
	public String updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
		service.updateCustomer(id, customer);
		return "updated";
	}

	@GetMapping("/{email}/{phone}")
	public Customer getCustomerByEmailAndPhone(@PathVariable String email, @PathVariable String phone) {

		return service.getCustomerByEmail_Phone(email, phone);
	}

}
