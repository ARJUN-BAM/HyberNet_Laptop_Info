package com.example.laptop_database;

import com.example.laptop_database.dao.imp.LaptopDaoImp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LaptopDatabaseApplication {
    @Bean
    public CommandLineRunner cmdR(LaptopDaoImp lp)
    {
        return src->{
            lp.save();
        };

    }
	public static void main(String[] args) {
		SpringApplication.run(LaptopDatabaseApplication.class, args);
	}

}
