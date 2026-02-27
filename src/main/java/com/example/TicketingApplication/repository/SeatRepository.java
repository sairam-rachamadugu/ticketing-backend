package com.example.TicketingApplication.repository;

import com.example.TicketingApplication.model.Seat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends MongoRepository<Seat, String> {

    List<Seat> findAllByOrderBySeatNumberAsc();

    long countByBookedTrue();
}