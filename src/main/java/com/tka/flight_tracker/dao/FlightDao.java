package com.tka.flight_tracker.dao;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.flight_tracker.entity.Flight;

@Repository
public class FlightDao {

	@Autowired
	private SessionFactory sessionFactory;

	public boolean saveFlightDetails(Flight flightDetails) {

		try {
			Session opensession = sessionFactory.openSession();
			Transaction tx = opensession.beginTransaction();
			opensession.save(flightDetails);
			tx.commit();
			opensession.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public Flight getFlightDetails(Long flightId) {

		Flight flight = null;

		try {
			Session opensession = sessionFactory.openSession();
			flight = opensession.get(Flight.class, flightId);
			opensession.close();
			return flight;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean deleteFlight(Long id) {

		try {
			Session opensession = sessionFactory.openSession();
			Transaction tx = opensession.beginTransaction();
			Flight flight = opensession.get(Flight.class, id);
			if (flight != null) {
				opensession.delete(flight);
				tx.commit();
				opensession.close();
				return true;
			} else {
				opensession.close();
				return false; // Flight not found
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public List<Flight> getAllFlights() {
		Session opensession = sessionFactory.openSession();
		Transaction tx = opensession.beginTransaction();
		Criteria criteria = opensession.createCriteria(Flight.class);
		List<Flight> allFlights = criteria.list();
		return allFlights;
	}

	public boolean updateFlightDetails(Flight flightDetails) {
		// TODO Auto-generated method stub
		try {
			Session opensession = sessionFactory.openSession();
			Transaction tx = opensession.beginTransaction();
			opensession.update(flightDetails);
			tx.commit();
			opensession.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean patchFlightDetails(Flight flightDetails) {
		try {
			Session opensession = sessionFactory.openSession();
			Transaction tx = opensession.beginTransaction();
			Flight existingFlight = opensession.get(Flight.class, flightDetails.getId());
			if (existingFlight != null) {
				if (flightDetails.getFlightNumber() != null) {
					existingFlight.setFlightNumber(flightDetails.getFlightNumber());
				}
				if (flightDetails.getAirline() != null) {
					existingFlight.setAirline(flightDetails.getAirline());
				}
				if (flightDetails.getSource() != null) {
					existingFlight.setSource(flightDetails.getSource());
				}
				if (flightDetails.getDestination() != null) {
					existingFlight.setDestination(flightDetails.getDestination());
				}
				if (flightDetails.getDepartureTime() != null) {
					existingFlight.setDepartureTime(flightDetails.getDepartureTime());
				}
				opensession.update(existingFlight);
				tx.commit();
				opensession.close();
				return true;
			} else {
				opensession.close();
				return false; // Flight not found
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public String bookFlightBulk(List<Flight> flightDetailsList) {
		int unsavedCount = 0;
		int savedCount = 0;

		try {
			Session opensession = sessionFactory.openSession();
			Transaction tx = opensession.beginTransaction();
			Criteria criteria = opensession.createCriteria(Flight.class);
			List<Flight> allExistFlights = criteria.list();
			for (Flight existFlight : allExistFlights) {
				for (Flight newFlight : flightDetailsList) {
					if (existFlight.getFlightNumber().equals(newFlight.getFlightNumber())) {

						unsavedCount++;
					} else {
						opensession.save(newFlight);
						savedCount++;
					}
				}
			}
			tx.commit();
			opensession.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Total Flights: " + flightDetailsList.size() + ", Saved: " + savedCount
				+ ", Not Saved (Duplicate Flight Numbers): " + unsavedCount;
	}

}
