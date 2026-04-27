package tn.iteam.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.iteam.Exceptions.CustomerNotFoundException;
import tn.iteam.entities.Customer;
import tn.iteam.repositories.CustomerRepository;

import java.util.List;
import java.util.Optional;
@RestController
public class CustomerRestController {
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/customers")
    public List<Customer> retreaveAllCustomers()
            throws CustomerNotFoundException {
        List<Customer> customers= customerRepository.findAll();
        if(customers.isEmpty())
            throw new CustomerNotFoundException("Customers not found");
        return customers;
    }
    @GetMapping("/customers/{id}")
    public Customer getCustomer(@PathVariable(name="id") Long id  )
            throws CustomerNotFoundException {
        Customer customer =customerRepository.findById(id).orElse(null);
        if(customer==null)
            throw new CustomerNotFoundException("Customer not found");
        return customer;
    }
   /* @PostMapping("/customer/add")
    public void addCustomer(@RequestBody )*/
}
