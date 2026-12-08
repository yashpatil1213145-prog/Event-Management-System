package com.yash.EventManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yash.EventManagement.entity.Booking;
import com.yash.EventManagement.entity.Events;
import com.yash.EventManagement.entity.Users;
import com.yash.EventManagement.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {

	private final BookingRepository bookingRepository;
	private final EventService eventService;

	@Transactional
	public void bookEvent(Users user, Long eventId) {
		Events event = eventService.getEventById(eventId);

		if (bookingRepository.existsByUserIdAndEventId(user.getId(), eventId)) {
			throw new IllegalArgumentException("You have already booked this event.");
		}

		long currentBookings = bookingRepository.countByEventId(eventId);
		if (currentBookings >= event.getCapacity()) {
			throw new IllegalArgumentException("Sorry, this event is already full.");
		}

		Booking booking = new Booking();
		booking.setUser(user);
		booking.setEvent(event);

		bookingRepository.save(booking);
	}

	@Transactional(readOnly = true)
	public List<Booking> getBookingsForUser(Long userId) {
		return bookingRepository.findByUserIdOrderByEventEventDateAsc(userId);
	}

	@Transactional(readOnly = true)
	public List<Booking> getBookingsForEvent(Long eventId) {
		return bookingRepository.findByEventIdOrderByBookedAtDesc(eventId);
	}
}
