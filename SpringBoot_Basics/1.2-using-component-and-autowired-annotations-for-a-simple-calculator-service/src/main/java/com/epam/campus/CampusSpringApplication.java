package com.epam.campus;

import com.epam.campus.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {

    @Autowired
    private CalculatorService calculatorService;
	public static void main(String[] args) {
		SpringApplication.run(CampusSpringApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Simple Calculator...");
        long a=4,b=5,c=2;
        System.out.println("Addition of "+a+" "+b+" is: ");
        System.out.println(calculatorService.addition(a,b));
        System.out.println("Subtraction of "+a+" "+b+" is: ");
        System.out.println(calculatorService.subtraction(a,b));
        System.out.println("Multiplication of "+a+" "+b+" is: ");
        System.out.println(calculatorService.multiplication(a,b));
        System.out.println("Division of "+a+" "+c+" is: ");
        try {
            System.out.println(calculatorService.division(a, c));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}
