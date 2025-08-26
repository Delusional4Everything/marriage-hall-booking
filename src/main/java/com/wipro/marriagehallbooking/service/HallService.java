package com.wipro.marriagehallbooking.service;

import com.wipro.marriagehallbooking.entity.Hall;
import com.wipro.marriagehallbooking.repository.HallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HallService {

    @Autowired
    private HallRepository hallRepository;

    // Create a new hall
    public Hall createHall(Hall hall) {
        return hallRepository.save(hall);
    }

    // Get all halls
    public List<Hall> getAllHalls() {
        return hallRepository.findAll();
    }

    // Get hall by ID
    public Hall getHallById(Long id) {
        return hallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hall not found with id: " + id));
    }

    // Update hall
    public Hall updateHall(Long id, Hall hallDetails) {
        Hall hall = hallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hall not found with id: " + id));

        hall.setName(hallDetails.getName());
        hall.setLocation(hallDetails.getLocation());
        hall.setCapacity(hallDetails.getCapacity());

        return hallRepository.save(hall);
    }

    // Delete hall
    public void deleteHall(Long id) {
        if (!hallRepository.existsById(id)) {
            throw new RuntimeException("Hall not found with id: " + id);
        }
        hallRepository.deleteById(id);
    }
}
