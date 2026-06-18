package com.telecom.support.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telecom.support.entity.SupportTicket;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {
    List<SupportTicket> findByUserId(Long userId);
}