package com.boot.datajpa.service;

import com.boot.datajpa.entities.Bike;
import com.boot.datajpa.repositories.BikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ManagedBikeService {
    @Autowired
    private BikeRepository bikeRepository;

    @Transactional
    public List<Bike> getBikes()
    {
        return bikeRepository.findAll();
    }
    @Transactional
    public List<Bike> getBikesByName(String bikeName)
    {
        return bikeRepository.findByBikeName(bikeName);
    }

    public Bike getBikeNameAndBikeModel(String bikeName,String bikeModel)
    {
        return bikeRepository.getByBikeNameModel(bikeName,bikeModel);
    }

    public Bike getBikeNameAndBikeModelAndColor(String bikeName, String bikeModel, String bikeColor)
    {
        return bikeRepository.getByBikeNameModelColor(bikeName,bikeModel,bikeColor);
    }
}
