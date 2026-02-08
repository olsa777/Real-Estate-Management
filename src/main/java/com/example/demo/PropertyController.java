package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    private PropertyDAO propertyDAO = new PropertyDAO();

    @GetMapping
    public List<Property> getAllProperties() {
        return propertyDAO.getAllProperties(); // Spring converts this list to JSON
    }


    @PostMapping
    public String addProperty(@RequestBody Property property, @RequestParam int agencyId) {
        propertyDAO.saveProperty(property, agencyId);
        return "Property added successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteProperty(@PathVariable int id) {
        propertyDAO.deletePropertyById(id); // Uses path variable to find the ID [cite: 41, 42]
        return "Property with ID " + id + " deleted.";
    }
    
    @PutMapping("/{id}")
    public String updateProperty(@PathVariable int id, @RequestBody Property property) {
        propertyDAO.updateProperty(id, property.getAddress(), property.getPrice());
        return "Property ID " + id + " updated.";
    }
}