package Service;

import data.DataManager;
import model.Customer;
import model.Taxi;

public class Trip {
	private static int count = 0;
	private int tripId = count;
	private String pickupPoint;
	private String dropPoint;
	private int pickupTime;
	private int dropTime;
	private double Earning;
	private Taxi taxi;
	private Customer customer;
	
	public Trip(Customer customer,Taxi taxi) {
		super();
		this.pickupPoint = customer.getPickupPoint();
		this.dropPoint = customer.getDropPoint();
		this.pickupTime = customer.getPickupTime();
		this.customer = customer;
		this.taxi = taxi;
	}
	
	
	public String getPickupPoint() {
		return pickupPoint;
	}
	public void setPickupPoint(String pickupPoint) {
		this.pickupPoint = pickupPoint;
	}
	public String getDropPoint() {
		return dropPoint;
	}
	public void setDropPoint(String dropPoint) {
		this.dropPoint = dropPoint;
	}
	public int getPickupTime() {
		return pickupTime;
	}
	public void setPickupTime(int pickupTime) {
		this.pickupTime = pickupTime;
	}
	public int getDropTime() {
		return dropTime;
	}
	public void setDropTime() {
		int dropT = DataManager.getLocation(this.dropPoint) - DataManager.getLocation(this.pickupPoint);
		if(dropT < 0) {
			this.dropTime = this.pickupTime+dropT*-1;
		}
		else {
			this.dropTime = this.pickupTime+dropT;
		}
	}
	public double getEarning() {
		return Earning;
	}
	public void setEarning() {
		int dist = (DataManager.getLocation(this.dropPoint) - DataManager.getLocation(this.pickupPoint))*15;
		if(dist < 0) {
			dist = dist*-1;
		}
		System.out.println("Distance :"+dist);
		Earning = 100 + 10*(dist-5);
		
	}


	public Taxi getTaxi() {
		return taxi;
	}


	public void setTaxi(Taxi taxi) {
		this.taxi = taxi;
	}


	public int getTripId() {
		return tripId;
	}


	public void setTripId(int tripId) {
		this.tripId = tripId;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

}
