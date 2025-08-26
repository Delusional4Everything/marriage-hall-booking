package com.wipro.marriagehallbooking.service;

import com.wipro.marriagehallbooking.dto.BookingRequest;
import com.wipro.marriagehallbooking.entity.Booking;
import com.wipro.marriagehallbooking.entity.Hall;
import com.wipro.marriagehallbooking.entity.User;
import com.wipro.marriagehallbooking.exception.BookingNotFoundException;
import com.wipro.marriagehallbooking.exception.HallNotFoundException;
import com.wipro.marriagehallbooking.exception.UserNotFoundException;
import com.wipro.marriagehallbooking.repository.BookingRepository;
import com.wipro.marriagehallbooking.repository.HallRepository;
import com.wipro.marriagehallbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HallRepository hallRepository;

    public Booking createBooking(Long userId, Long hallId, Booking booking) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        Hall hall = hallRepository.findById(hallId)
                .orElseThrow(() -> new RuntimeException("Hall not found with id: " + hallId));

        booking.setUser(user);
        booking.setHall(hall);

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}


