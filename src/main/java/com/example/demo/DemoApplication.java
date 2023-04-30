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
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import com.fasterxml.jackson.databind.MapperFeature;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.dao.CountryRepository;
import com.example.dao.DivisionRepository;
import com.example.entities.Country;
import com.example.entities.Division;


@SpringBootApplication(scanBasePackages = {"com.example"})
@EntityScan("com.example.entities")
@EnableJpaRepositories(basePackages = {"com.example.dao"})
public class DemoApplication {

	@Autowired
	private CountryRepository countryRepository;

	@Autowired
	private DivisionRepository divisionRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOrigins("*")
						.allowedMethods("GET", "POST", "PUT", "DELETE")
						.allowedHeaders("*")
						.maxAge(3600);
			}
		};
	}
	@Bean
	public CommandLineRunner initDatabase(CustomerService customerService) {
		return args -> {
			if (customerService.findAll().size() <= 4) {

				Country country1 = countryRepository.findById(1L).orElse(null);
				Division division1 = divisionRepository.findById(31L).orElse(null);

				Customer customer1 = new Customer();
				customer1.setFirstName("John");
				customer1.setLastName("Doe");
				customer1.setAddress("123 Main St");
				customer1.setPostalCode("90001");
				customer1.setPhone("1234567890");
				customerService.save(customer1);

				Country country2 = countryRepository.findById(1L).orElse(null);
				Division division2 = divisionRepository.findById(4L).orElse(null);

				Customer customer2 = new Customer();
				customer2.setFirstName("Jane");
				customer2.setLastName("Smith");
				customer2.setAddress("456 Oak St");
				customer2.setPostalCode("60601");
				customer2.setPhone("2345678901");
				customerService.save(customer2);

				Country country3 = countryRepository.findById(1L).orElse(null);
				Division division3 = divisionRepository.findById(9L).orElse(null);

				Customer customer3 = new Customer();
				customer3.setFirstName("Michael");
				customer3.setLastName("Johnson");
				customer3.setAddress("789 Pine St");
				customer3.setPostalCode("10001");
				customer3.setPhone("3456789012");
				customerService.save(customer3);

				Country country4 = countryRepository.findById(1L).orElse(null);
				Division division4 = divisionRepository.findById(42L).orElse(null);

				Customer customer4 = new Customer();
				customer4.setFirstName("Emily");
				customer4.setLastName("Brown");
				customer4.setAddress("1357 Elm St");
				customer4.setPostalCode("94102");
				customer4.setPhone("4567890123");
				customerService.save(customer4);

				Country country5 = countryRepository.findById(1L).orElse(null);
				Division division5 = divisionRepository.findById(37L).orElse(null);

				Customer customer5 = new Customer();
				customer5.setFirstName("William");
				customer5.setLastName("Davis");
				customer5.setAddress("2468 Maple St");
				customer5.setPostalCode("77001");
				customer5.setPhone("5678901234");
				customerService.save(customer5);
			}
		};
	}

	@Bean
	public Jackson2ObjectMapperBuilder objectMapperBuilder() {
		Jackson2ObjectMapperBuilder builder = new Jackson2ObjectMapperBuilder();
		builder.featuresToEnable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
		return builder;
	}
}