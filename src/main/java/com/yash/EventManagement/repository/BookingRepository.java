package com.yash.EventManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yash.EventManagement.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	boolean existsByUserIdAndEventId(Long userId, Long eventId);

	long countByEventId(Long eventId);

	List<Booking> findByEventIdOrderByBookedAtDesc(Long eventId);

	List<Booking> findByUserIdOrderByEventEventDateAsc(Long userId);

}
