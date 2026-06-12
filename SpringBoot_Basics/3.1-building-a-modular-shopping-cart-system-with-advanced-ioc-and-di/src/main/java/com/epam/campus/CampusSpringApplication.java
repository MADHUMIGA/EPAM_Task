package com.epam.campus;


import com.epam.campus.service.cart.CartService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {

    private final CartService cartService;

    public CampusSpringApplication(CartService cartService) {
        this.cartService = cartService;
    }

    public static void main(String[] args) {
		SpringApplication.run(CampusSpringApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
       try{
           cartService.checkout(1000);
       }
       catch(Exception e){
           System.out.println(e.getMessage());
       }
    }
}
