package com.example.TicketingApplication.service;

import com.example.TicketingApplication.model.Seat;
import com.example.TicketingApplication.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {

    private final SeatRepository seatRepository;

    public EventService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public void initializeEvent() {

        seatRepository.deleteAll();

        for (int i = 1; i <= 100; i++) {
            seatRepository.save(new Seat(i));
        }
    }

    public List<Seat> getAllSeats() {
        return seatRepository.findAllByOrderBySeatNumberAsc();
    }

    public synchronized int bookSeats(String userName, List<Integer> seatNumbers) {

        List<Seat> seats = seatRepository.findAll();

        long alreadySold = seatRepository.countByBookedTrue();
        int totalPrice = 0;
        int bookingCounter = (int) alreadySold;

        for (Integer seatNumber : seatNumbers) {

            Seat seat = seats.stream()
                    .filter(s -> s.getSeatNumber() == seatNumber)
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Seat not found"));

            if (seat.isBooked()) {
                throw new RuntimeException("Seat " + seatNumber + " already booked");
            }

            bookingCounter++;
            int price = calculatePrice(bookingCounter);
            totalPrice += price;

            seat.setBooked(true);
            seat.setBookedBy(userName);
            seat.setBookingOrder(bookingCounter);

            seatRepository.save(seat);
        }

        return totalPrice;
    }

    private int calculatePrice(int bookingNumber) {
        if (bookingNumber <= 50) return 50;
        if (bookingNumber <= 80) return 75;
        return 100;
    }
}