package Service;

import data.DataManager;
import model.Customer;
import model.Taxi;

public class Booking {
	public Taxi allocateTaxi(Customer customer) {
		Taxi availableTaxi = DataManager.getTaxiByLocation(customer.getPickupPoint(),customer.getPickupTime(),customer.getDroptime());
		if(availableTaxi == null) {
			return null;
		}
		return availableTaxi;
	}
}