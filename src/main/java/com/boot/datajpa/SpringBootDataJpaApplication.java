package com.boot.datajpa;

import com.boot.datajpa.entities.Bike;
import com.boot.datajpa.service.ManagedBikeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.List;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"com.boot.datajpa.repositories"})
@EntityScan(basePackages = {"com.boot.datajpa.entities"}) // maaping-info-> JPA
public class SpringBootDataJpaApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBootDataJpaApplication.class,args);
        ManagedBikeService managedBikeService = context.getBean("managedBikeService", ManagedBikeService.class);
        //List<Bike> bikes = managedBikeService.getBikes();
        List<Bike> bikesByName = managedBikeService.getBikesByName("Honda");
       // bikes.forEach(System.out::println);
        bikesByName.forEach(System.out::println);

         Bike bikeNameModel = managedBikeService.getBikeNameAndBikeModel("Honda","B1");
        System.out.println(bikeNameModel);

        Bike bikeNameModelColor = managedBikeService.getBikeNameAndBikeModelAndColor("Honda","B1","Red");
        System.out.println(bikeNameModelColor);
    }

}
