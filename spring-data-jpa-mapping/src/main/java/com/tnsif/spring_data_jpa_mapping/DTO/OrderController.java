package com.tnsif.spring_data_jpa_mapping.DTO;
import com.tnsif.spring_data_jpa_mapping.SpringDataJpaMappingApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.spring_data_jpa_mapping.Entity.Customer;
import com.tnsif.spring_data_jpa_mapping.Repository.CustomerRepository;
import com.tnsif.spring_data_jpa_mapping.Repository.ProductRepository;

import java.util.List;

@RestController
public class OrderController {

    private final SpringDataJpaMappingApplication springDataJpaMappingApplication;
	 @Autowired
	 
	    private CustomerRepository customerRepository;
	    @Autowired
	    private ProductRepository productRepository;

    OrderController(SpringDataJpaMappingApplication springDataJpaMappingApplication) {
        this.springDataJpaMappingApplication = springDataJpaMappingApplication;
    }

	    @PostMapping("/placeOrder")
	    public Customer placeOrder(@RequestBody OrderResponse request){
	       return customerRepository.save(request.getCustomer());
	    }

	    @GetMapping("/findAllOrders")
	    public List<Customer> findAllOrders(){
	        return CustomerRepository.findAll();
	    }

	    @GetMapping("/getInfo")
	    public List<OrderResponse> getJoinInformation(){
	        return customerRepository.getJoinInformation();
	    }
}