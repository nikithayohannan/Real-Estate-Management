package com.example.Real_Estate.repository;

import com.example.Real_Estate.model.Property;
import com.example.Real_Estate.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

//public interface PropertyRepository extends JpaRepository<Property, Long> {
//    // Search with pagination support
//    Page<Property> findByLocationContainingIgnoreCaseAndBhkAndPriceBetween(
//            String location,
//            int bhk,
//            BigDecimal minPrice,
//            BigDecimal maxPrice,
//            Pageable pageable
//    );
public interface PropertyRepository extends JpaRepository<Property, Long> {
    Page<Property> findByLocationContainingIgnoreCaseAndBhkAndPriceBetween(
            String location,
            int bhk,
            BigDecimal min,
            BigDecimal max,
            Pageable pageable
    );


    List<Property> findAllByAgent(User agent);
}
