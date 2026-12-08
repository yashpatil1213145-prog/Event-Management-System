package com.yash.EventManagement.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.yash.EventManagement.entity.Booking;
import com.yash.EventManagement.entity.Users;
import com.yash.EventManagement.service.BookingService;
import com.yash.EventManagement.service.EventService;
import com.yash.EventManagement.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

	private final EventService eventService;
	private final BookingService bookingService;
	private final UserService userService;

	@GetMapping("/events")
	public String showEvents(Principal principal, Model model) {

		String email = principal.getName();
		Users currentUser = userService.findByEmail(email);

		List<Booking> myBookings = bookingService.getBookingsForUser(currentUser.getId());

		List<Long> bookedEventIds = new ArrayList<>();
		for (Booking booking : myBookings) {
			bookedEventIds.add(booking.getEvent().getId());
		}

		model.addAttribute("user", currentUser);
		model.addAttribute("events", eventService.getAllEvents());
		model.addAttribute("myBookings", myBookings);
		model.addAttribute("bookedEventIds", bookedEventIds);

		return "user-events";
	}

	@PostMapping("/events/{id}/book")
	public String bookEvent(@PathVariable Long id, Principal principal, RedirectAttributes redirectAttributes) {
		try {
			String email = principal.getName();
			Users currentUser = userService.findByEmail(email);

			bookingService.bookEvent(currentUser, id);
			redirectAttributes.addFlashAttribute("success", "Event booked successfully!");
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("error", e.getMessage());
		}
		return "redirect:/user/events";
	}
}
