package vtech.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/all")
//@CrossOrigin(origins="http://localhost:3000/")
@CrossOrigin(origins="http://localhost:4200/")
public class CustomerController {

	@Autowired
	private CustomerServices customerServices;
	
	@GetMapping
    public List<Customer> getAll() {
        return customerServices.getAllCustomer();
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
    	Customer Customer = customerServices.getbyId(id);
        if (Customer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(Customer);
    }
    @CrossOrigin(origins="http://localhost:3000/")
    @PostMapping("/add")
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
    	Customer created = customerServices.create(customer);
        return new ResponseEntity("Created", HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Customer customer) {
    	Customer update = customerServices.update(id, customer);
        return ResponseEntity.ok("updated");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Customer> delete(@PathVariable Long id) {
    	customerServices.delete(id);
       	            return new ResponseEntity("Customer not found", HttpStatus.NOT_FOUND);
    
    }
}


