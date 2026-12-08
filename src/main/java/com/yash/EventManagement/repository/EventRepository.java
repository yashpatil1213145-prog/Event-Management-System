package com.yash.EventManagement.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yash.EventManagement.entity.Events;

public interface EventRepository extends JpaRepository<Events, Long> {

	List<Events> findAllByOrderByEventDateAsc();

	List<Events> findByEventDateAfterOrderByEventDateAsc(LocalDateTime now);
}
