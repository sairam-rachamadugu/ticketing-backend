# Dynamic Event Ticketing System

This project is a **Spring Boot backend** for a dynamic event ticketing system with 100 seats. It allows users to view, select, and book seats with **dynamic pricing**, storing all data in MongoDB. It integrates easily with a frontend built using React + Redux Toolkit.

---

## Features

- Initialize an event with 100 seats  
- View seat status (available/booked)  
- Book seats with dynamic pricing based on **order of booking**:  
  - Tickets 1–50: $50  
  - Tickets 51–80: $75  
  - Tickets 81–100: $100  
- Custom error handling for already booked seats  
- MongoDB persistence  
- Optional transactions (requires MongoDB replica set or Atlas cluster)  

---

## Prerequisites

- Java 21  
- Maven  
- MongoDB running locally or on a replica set  
- Node.js + npm/yarn (for frontend integration, optional)

---

## Backend Setup

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd TicketingApplication
