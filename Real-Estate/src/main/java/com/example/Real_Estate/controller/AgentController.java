package com.example.Real_Estate.controller;

import com.example.Real_Estate.model.Property;
import com.example.Real_Estate.model.User;
import com.example.Real_Estate.service.PropertyService;
import com.example.Real_Estate.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agent")
@PreAuthorize("hasRole('AGENT')")
public class AgentController {

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private UserService userService;

    // GET /agent/properties
    @GetMapping("/properties")
    public ResponseEntity<List<Property>> getAllForAgent(Authentication auth) {
        User agent = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Agent not found"));
        List<Property> props = propertyService.findByAgent(agent);
        return ResponseEntity.ok(props);
    }

    // POST /agent/properties
    @PostMapping("/properties")
    public ResponseEntity<Property> create(@RequestBody Property prop, Authentication auth) {
        User agent = userService.findByUsername(auth.getName()).orElseThrow();
        prop.setAgent(agent);
        return ResponseEntity.ok(propertyService.save(prop));
    }

    // PUT /agent/properties/{id}
    @PutMapping("/properties/{id}")
    public ResponseEntity<Property> update(
            @PathVariable Long id,
            @RequestBody Property prop,
            Authentication auth) {
        User agent = userService.findByUsername(auth.getName()).orElseThrow();
        return propertyService.findById(id)
                .filter(p -> p.getAgent().getId().equals(agent.getId()))
                .map(existing -> {
                    existing.setLocation(prop.getLocation());
                    existing.setPrice(prop.getPrice());
                    existing.setBhk(prop.getBhk());
                    existing.setPhone(prop.getPhone());
                    existing.setImages(prop.getImages());
                    return ResponseEntity.ok(propertyService.save(existing));
                })
                .orElse(ResponseEntity.status(HttpStatus.FORBIDDEN).build());
    }

    // DELETE /agent/properties/{id}
    @DeleteMapping("/properties/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        User agent = userService.findByUsername(auth.getName()).orElseThrow();
        return propertyService.findById(id)
                .filter(p -> p.getAgent().getId().equals(agent.getId()))
                .map(existing -> {
                    propertyService.delete(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.status(HttpStatus.FORBIDDEN).build());
    }
}
