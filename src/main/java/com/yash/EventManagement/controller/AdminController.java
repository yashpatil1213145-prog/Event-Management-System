package com.yash.EventManagement.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.yash.EventManagement.entity.Booking;
import com.yash.EventManagement.entity.Events;
import com.yash.EventManagement.service.BookingService;
import com.yash.EventManagement.service.EventService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

	private final EventService eventService;
	private final BookingService bookingService;

	@GetMapping("/dashboard")
	public String adminDashboard(Model model) {
		model.addAttribute("events", eventService.getAllEvents());
		model.addAttribute("newEvent", new Events());
		return "admin-dashboard";
	}

	@PostMapping("/events")
	public String createEvent(@ModelAttribute("newEvent") Events event) {
		eventService.createEvent(event);
		return "redirect:/admin/dashboard?created=true";
	}

	@GetMapping("/events/{id}/registrations")
	public String viewEventRegistrations(@PathVariable Long id, Model model) {
		Events event = eventService.getEventById(id);
		List<Booking> bookings = bookingService.getBookingsForEvent(id);

		model.addAttribute("event", event);
		model.addAttribute("bookings", bookings);
		return "event-registrations";
	}
}
