package vtech.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServicesImplementation implements CustomerServices{
	
	@Autowired
	private CustomerRepository customerRepo;

	@Override
	public List<Customer> getAllCustomer() {
	
		return customerRepo.findAll();
	}

	@Override
	public Customer getbyId(Long id) {
		
		return customerRepo.findById(id)
				.orElse(null);
			
	}

	@Override
	public Customer create(Customer customer) {
		return customerRepo.save(customer);
	}

	@Override
	public Customer update(Long id, Customer customer) {
		Customer existingcustomer = getbyId(id);
		existingcustomer.setCustId(customer.getCustId());
		existingcustomer.setCustName(customer.getCustName());
		existingcustomer.setCustAddress(customer.getCustAddress());
		existingcustomer.setCustContact(customer.getCustContact());
		existingcustomer.setCustImage(customer.getCustImage());
		customerRepo.save(existingcustomer);
		return existingcustomer;
	}

	@Override
	public void delete(Long id) {
		 customerRepo.deleteById(id);
	}

	
}
