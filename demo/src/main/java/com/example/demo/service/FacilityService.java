package com.example.demo.service;

import com.example.demo.model.Facility;
import com.example.demo.repository.FacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacilityService {

    @Autowired
    private FacilityRepository facilityRepository;

    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }

    public Optional<Facility> getFacilityById(Long id) {
        return facilityRepository.findById(id);
    }

    public Facility createFacility(Facility facility) {
        return facilityRepository.save(facility);
    }

    public Facility updateFacility(Long id, Facility updatedFacility) {
        return facilityRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedFacility.getName());
                    existing.setLocation(updatedFacility.getLocation());
                    existing.setSportType(updatedFacility.getSportType());
                    existing.setCapacity(updatedFacility.getCapacity());
                    existing.setHourlyRate(updatedFacility.getHourlyRate());
                    existing.setStatus(updatedFacility.getStatus());
                    return facilityRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Facility not found with ID: " + id));
    }

    public void deleteFacility(Long id) {
        facilityRepository.deleteById(id);
    }
}
