package vtech.customer;

import java.util.List;

public interface CustomerServices {
	
	List<Customer> getAllCustomer();
	Customer getbyId(Long id);
	Customer create(Customer customer);
	Customer update(Long id, Customer customer);
	void delete(Long id);
	

}
