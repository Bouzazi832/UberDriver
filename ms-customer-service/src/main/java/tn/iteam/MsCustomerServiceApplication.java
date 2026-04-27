package tn.iteam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
//import tn.iteam.config.GlobalConfig;
import tn.iteam.entities.Customer;
import tn.iteam.repositories.CustomerRepository;

import java.util.List;

@SpringBootApplication
//@EnableConfigurationProperties(GlobalConfig.class)
public class MsCustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsCustomerServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner begin(CustomerRepository customerRepository){
        return args -> {
            List<Customer> customerList = List.of(
                    Customer.builder().firstName("ahmed").lastName("bo").email("qsd@sqd.com").build(),
                    Customer.builder().firstName("souad").lastName("djebbi").email("souad@sqd.com").build(),
                    Customer.builder().firstName("med salah").lastName("nafti").email("souad@sqd.com").build()
            );
            customerRepository.saveAll(customerList);
        };
    }
}
