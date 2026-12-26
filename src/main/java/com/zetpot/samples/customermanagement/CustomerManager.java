package com.zetpot.samples.customermanagement;

import java.util.Scanner;

public class CustomerManager {


    private final CustomerService customerService;
    private final Scanner scanner;

    public CustomerManager(CustomerService customerService, Scanner scanner) {
        this.scanner = scanner;
        this.customerService = customerService;
    }

    public void start(){
        boolean running = true;

        while (running){
            
        }
    }

}
