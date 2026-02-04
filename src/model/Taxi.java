package model;

import java.util.ArrayList;
import java.util.List;

import Service.Trip;
import enums.TaxiStatus;

public class Taxi {
	private static int taxicount = 0;
	private int taxiId = taxicount;
	public String taxiName = "Taxi " + taxiId;
	private String currentLocation = "A";
	private double TotalEarning;
	private String taxiStatus = TaxiStatus.FREE.getStatus();
	public String busyTime = "0 7";
	public List<Trip> trips = new ArrayList<>();
	
	
	public Taxi() {
		taxicount++;
	}
	public int addTrip(Trip trip) {
		trip.setTaxi(this);
		trip.setDropTime();
		trip.setEarning();
		busyTime = trip.getPickupTime() +" " +trip.getDropTime();
		trips.add(trip);
//		trip.getPickupTime()
		return trips.size()-1;
	}
	public int getTaxiId() {
		return taxiId;
	}
	public void setTaxiId(int taxiId) {
		this.taxiId = taxiId;
	}
	public String getCurrentLocation() {
		return currentLocation;
	}
	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}
	public double getTotalEarning() {
		return TotalEarning;
	}
	public void setTotalEarning(double totalEarning) {
		TotalEarning = totalEarning;
	}
	public String getTaxiStatus() {
		return taxiStatus;
	}
	public void setTaxiStatus(String taxiStatus) {
		this.taxiStatus = taxiStatus;
	}
	
}