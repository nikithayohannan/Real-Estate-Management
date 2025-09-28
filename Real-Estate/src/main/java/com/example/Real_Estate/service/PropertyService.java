package com.example.Real_Estate.service;



import com.example.Real_Estate.model.Property;
import com.example.Real_Estate.model.User;
import com.example.Real_Estate.repository.PropertyRepository;
//import org.hibernate.query.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {
    private final PropertyRepository propertyRepo;

    public PropertyService(PropertyRepository propertyRepo) {
        this.propertyRepo = propertyRepo;
    }

    public Property save(Property property) {
        return propertyRepo.save(property);
    }

    public Optional<Property> findById(Long id) {
        return propertyRepo.findById(id);
    }

    public void delete(Long id) {
        propertyRepo.deleteById(id);
    }

//    public List<Property> search(String loc, int bhk, BigDecimal min, BigDecimal max) {
//        return propertyRepo.findByLocationContainingIgnoreCaseAndBhkAndPriceBetween(
//                loc, bhk, min, max
//        );
//    }

    // In PropertyService
//    public List<Property> findByAgent(User agent) {
//        return propertyRepo.findAllByAgent(agent);
//    }
//    public Page<Property> search(String loc, int bhk, BigDecimal min, BigDecimal max, Pageable pageable) {
//        return propertyRepo.findByLocationContainingIgnoreCaseAndBhkAndPriceBetween(loc, bhk, min, max, pageable);
//    }
//}
    public Page<Property> search(String loc, int bhk, BigDecimal min, BigDecimal max, Pageable pageable) {
        return propertyRepo.findByLocationContainingIgnoreCaseAndBhkAndPriceBetween(
                loc, bhk, min, max, pageable);
    }

    public List<Property> findByAgent(User agent) {
        return propertyRepo.findAllByAgent(agent);
    }
}

