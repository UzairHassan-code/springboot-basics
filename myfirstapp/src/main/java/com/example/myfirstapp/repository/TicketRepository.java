package com.example.myfirstapp.repository;

import com.example.myfirstapp.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// 1. @Repository puts this into the Spring Boot Dependency Injection warehouse
@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Notice how this file is completely empty!

}