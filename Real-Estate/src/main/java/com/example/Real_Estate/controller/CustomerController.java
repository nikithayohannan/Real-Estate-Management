package com.example.Real_Estate.controller;

import com.example.Real_Estate.model.Property;
import com.example.Real_Estate.service.PropertyService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/customer")
@PreAuthorize("hasRole('CUSTOMER')")
@Validated
public class CustomerController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping("/properties")
    public Page<Property> search(
            @RequestParam String location,
            @RequestParam int bhk,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return propertyService.search(location, bhk, min, max, pageable);
    }

    @GetMapping("/properties/{id}")
    public ResponseEntity<Property> detail(@PathVariable Long id) {
        return propertyService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
