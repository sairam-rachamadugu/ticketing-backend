package com.example.TicketingApplication.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookingRequest {

    private String userName;
    private List<Integer> seatNumbers;


}