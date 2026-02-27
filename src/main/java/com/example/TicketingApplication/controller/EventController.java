package com.example.TicketingApplication.controller;

import com.example.TicketingApplication.model.BookingRequest;
import com.example.TicketingApplication.model.Seat;
import com.example.TicketingApplication.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/initialize")
    public String initialize() {
        eventService.initializeEvent();
        return "Event initialized with 100 seats";
    }

    @GetMapping("/seats")
    public List<Seat> seats() {
        return eventService.getAllSeats();
    }

    @PostMapping("/book")
    public Map<String, Object> book(@RequestBody BookingRequest request) {

        int total = eventService.bookSeats(
                request.getUserName(),
                request.getSeatNumbers()
        );

        return Map.of(
                "user", request.getUserName(),
                "totalPrice", total
        );
    }
}