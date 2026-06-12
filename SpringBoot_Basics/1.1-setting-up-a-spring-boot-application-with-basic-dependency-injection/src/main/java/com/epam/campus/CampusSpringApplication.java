package com.epam.campus;


import com.epam.campus.service.CoffeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {
    @Autowired
    private CoffeeService coffeeService;

	public static void main(String[] args) {
          SpringApplication.run(CampusSpringApplication.class, args);

//        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        CoffeeService coffeeService = context.getBean("coffeeService",CoffeeService.class);
//        System.out.println("Available Coffee types : "+coffeeService.getCoffees());
	}


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Available Coffees:");
        try {
            coffeeService.getAvailableCoffees()
                    .forEach(System.out::println);
        } catch (IllegalStateException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        }
    }
}
