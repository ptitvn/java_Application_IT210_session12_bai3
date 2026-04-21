package com.hospital.bai3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class Bai3Application implements CommandLineRunner {

    @Autowired
    private HospitalConfig hospitalConfig;

    public static void main(String[] args) {
        SpringApplication.run(Bai3Application.class, args);
    }

    @Override
    public void run(String... args) {
        hospitalConfig.printInfo();
    }
}
