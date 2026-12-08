package com.yash.EventManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yash.EventManagement.entity.Events;
import com.yash.EventManagement.repository.EventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {

	private final EventRepository eventRepository;

	@Transactional
	public Events createEvent(Events event) {
		return eventRepository.save(event);
	}

	@Transactional(readOnly = true)
	public List<Events> getAllEvents() {
		return eventRepository.findAllByOrderByEventDateAsc();
	}

	@Transactional(readOnly = true)
	public Events getEventById(Long id) {
		return eventRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Event not found"));
	}
}
