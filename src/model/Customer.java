package model;

import Service.Booking;
import Service.Trip;
import data.DataManager;

public class Customer {
	private static int count = 0;
	private int customer_id;
	private String pickupPoint;
	private String name;
	private String dropPoint;
	public String getDropPoint() {
		return dropPoint;
	}


	public void setDropPoint(String dropPoint) {
		this.dropPoint = dropPoint;
	}

	private int pickuptime;
	private int droptime;
	private Taxi AllocatedTaxi;
	Booking booking;
	
	
	public Customer(String customer_name, String pickupPoint, String dropPoint, int pickuptime) {
		super();
		this.setName(customer_name);
		this.setPickupPoint(pickupPoint);
		this.dropPoint = dropPoint;
		this.pickuptime = pickuptime;
		count++;

	}


	public int getDroptime() {
		return droptime;
	}

	
	public void setDroptime() {
		int dropT = DataManager.getLocation(this.dropPoint) - DataManager.getLocation(this.pickupPoint);
		if(dropT < 0) {
			this.droptime = this.pickuptime+dropT*-1;
		}
		else {
			this.droptime = this.pickuptime +dropT;
		}
	}
	
	public void bookTaxi() {
		Booking booking = new Booking();
		this.setDroptime();
		this.AllocatedTaxi = booking.allocateTaxi(this);
		if(this.AllocatedTaxi == null) {
			System.out.println("No Taxi's");
		}
		int tripid = AllocatedTaxi.addTrip(new Trip(this, AllocatedTaxi));
		AllocatedTaxi.setCurrentLocation(dropPoint);
		System.out.println(AllocatedTaxi.taxiName + " is alloted");
		System.out.println("Taxi fee : "+AllocatedTaxi.trips.get(tripid).getEarning());
	}


	public String getPickupPoint() {
		return pickupPoint;
	}


	public void setPickupPoint(String pickupPoint) {
		this.pickupPoint = pickupPoint;
	}
	
	public int getPickupTime() {
		return this.pickuptime;
	}


	public int getCustomer_id() {
		return customer_id;
	}


	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
}
