package com.tka.flight_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.flight_tracker.entity.Flight;
import com.tka.flight_tracker.service.FlightService;

@RestController
@RequestMapping("/flight-tracker")
public class FlightController {
	
	@Autowired
	private FlightService flightService;	

	@PostMapping("/book-flight")
	public String bookFlight(@RequestBody Flight flightDetails) {
		
		boolean ack = flightService.saveFlightDetails(flightDetails);
		
		if(!ack) {
			return "Failed to book flight. Please try again.";
		} else {
			return "Flight booked successfully." + flightDetails;
		}					
				
	}
	
	@GetMapping("get-flight")
	 public Flight getFlightDetails(@RequestParam Long id) {
	     
		Flight obj = flightService.getFlightDetails(id);
		return obj;
	 }
	
	@DeleteMapping("/cancel-flight")
	public String cancelFlight(@RequestParam Long id) {
		
		boolean ack = flightService.deleteFlight(id);
		
		if(!ack) {
			return "Failed to cancel flight. Please try again.";
		} else {
			return "Flight cancelled successfully.";
			}
	}
	
	@GetMapping("/all-flights") 
	public List<Flight> getAllFlights() {
		List<Flight> allFlights = flightService.getAllFlights();
		return allFlights;
	}
	
	 @PutMapping("/update-flight")
	 public String updateFlight(@RequestBody Flight flightDetails) {
		 
		 boolean ack = flightService.updateFlightDetails(flightDetails);
		 
		 if(!ack) {
			 return "Failed to update flight. Please try again.";
		 } else {
			 return "Flight updated successfully." + flightDetails;
		 }					
	 }
	 
	 @PatchMapping("/patch-flight")
	 public String patchFlight(@RequestBody Flight flightDetails) {
		 
		 boolean ack = flightService.patchFlightDetails(flightDetails);
		 
		 if(!ack) {
			 return "Failed to update flight. Please try again.";
		 } else {
			 System.out.println(flightService.getFlightDetails(flightDetails.getId()));
			 return "Flight updated successfully.";
		 }					
	 }
	 
	 @PostMapping("/book-flight-bulk") 
	 public String bookFlightBulk(@RequestBody List<Flight> flightDetailsList) {
		 
		 return  flightService.bookFlightBulk(flightDetailsList);
	 }
	 
	 @GetMapping("/get-pune-flight")
	 public List<Flight> getPuneFlight() {
		 
		 List<Flight> allFlights = flightService.getPuneFlights();
		 
		 return allFlights;
	 }
}
