package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.entities.Customer;
import com.example.services.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication
@ComponentScan(basePackages = {"com.example"})
@EntityScan("com.example.entities")
@EnableJpaRepositories(basePackages = {"com.example.dao"})
public class DemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner initDatabase(CustomerService customerService) {
		return args -> {
			if (customerService.findAll().isEmpty()) {
				Customer customer1 = new Customer();
				customer1.setFirstName("John");
				customer1.setLastName("Doe");
				customer1.setAddress("123 Main St");
				customer1.setPostalCode("90001");
				customer1.setPhone("123-456-7890");
				customerService.save(customer1);

				Customer customer2 = new Customer();
				customer2.setFirstName("Jane");
				customer2.setLastName("Smith");
				customer2.setAddress("456 Oak St");
				customer2.setPostalCode("60601");
				customer2.setPhone("234-567-8901");
				customerService.save(customer2);

				Customer customer3 = new Customer();
				customer3.setFirstName("Michael");
				customer3.setLastName("Johnson");
				customer3.setAddress("789 Pine St");
				customer3.setPostalCode("10001");
				customer3.setPhone("345-678-9012");
				customerService.save(customer3);

				Customer customer4 = new Customer();
				customer4.setFirstName("Emily");
				customer4.setLastName("Brown");
				customer4.setAddress("1357 Elm St");
				customer4.setPostalCode("94102");
				customer4.setPhone("456-789-0123");
				customerService.save(customer4);

				Customer customer5 = new Customer();
				customer5.setFirstName("William");
				customer5.setLastName("Davis");
				customer5.setAddress("2468 Maple St");
				customer5.setPostalCode("77001");
				customer5.setPhone("567-890-1234");
				customerService.save(customer5);
			}
		};
	}
}