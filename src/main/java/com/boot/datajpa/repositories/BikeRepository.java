package com.boot.datajpa.repositories;

import com.boot.datajpa.entities.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeRepository extends JpaRepository<Bike, Integer> {

    @Override
     List<Bike> findAll();

     public List<Bike> findByBikeName(String bikeName);

     @Query("from Bike b where b.bikeName=?1 and b.bikeModel=?2")
     public Bike getByBikeNameModel(String bikeName, String bikeModel);

     @Query("from Bike b where b.bikeName=:bikeName and b.bikeModel=:bikeModel and b.bikeColor=:bcolor")
     public Bike getByBikeNameModelColor(String bikeName, String bikeModel, @Param("bcolor") String bikeColor);
}
