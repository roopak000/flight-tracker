package com.tka.flight_tracker.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.flight_tracker.dao.FlightDao;
import com.tka.flight_tracker.entity.Flight;

@Service
public class FlightService {
	
	@Autowired
	private FlightDao flightDao;

	public boolean saveFlightDetails(Flight flightDetails) {
		boolean ack = flightDao.saveFlightDetails(flightDetails);
		return ack;
	}

	public Flight getFlightDetails(Long flightId) {
		Flight obj = flightDao.getFlightDetails(flightId);
		return obj;
	}

	public boolean deleteFlight(Long id) {

		boolean ack = flightDao.deleteFlight(id);
		return ack;
	}

	public List<Flight> getAllFlights() {
		List<Flight> allFlights = flightDao.getAllFlights();
		return allFlights;
	}

	public boolean updateFlightDetails(Flight flightDetails) {
		
		return flightDao.updateFlightDetails(flightDetails);
	}

	
	public boolean patchFlightDetails(Flight flightDetails) {
		
		return flightDao.patchFlightDetails(flightDetails);
	}

	public String bookFlightBulk(List<Flight> flightDetailsList) {
		
		return flightDao.bookFlightBulk(flightDetailsList);
	}

	public List<Flight> getPuneFlights() {
		List<Flight> allFlights = flightDao.getAllFlights();
		List<Flight> allPuneFlights = allFlights.stream().filter(flight -> flight.getDestination().equalsIgnoreCase("Pune")).collect(Collectors.toList());
		return allPuneFlights;
	}
	
}
