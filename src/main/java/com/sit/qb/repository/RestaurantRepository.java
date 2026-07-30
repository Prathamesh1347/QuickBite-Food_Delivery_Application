package com.sit.qb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sit.qb.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

}
