package data;

import java.util.ArrayList;
import java.util.List;

import Service.Trip;
import model.Taxi;

public class DataManager {
	static List<Taxi> taxis = new ArrayList<>();
	static List<String> locations = List.of("A", "B", "C", "D", "E", "F");
	static List<Trip> trips = new ArrayList<>();
	
	
	public static void addTaxi(Taxi taxi) {
		taxis.add(taxi);
	}
	public static void addTrip(Trip trip) {
		trips.add(trip);
	}
	public static int getLocation(String location) {
		for(int i = 0;i<locations.size();i++) {
			if(locations.get(i).equals(location)) {
				return i;
			}
		}
		return -1;
	}
	
	public static String getLocationString(int location) {
		return locations.get(location);
	}
	
	public static Taxi getTaxiByLocation(String location,int pickupTime,int dropTime) {	
		for(int i = 0;i<taxis.size();i++) {
//			System.out.println(taxis.get(i).getCurrentLocation());
			if(taxis.get(i).getCurrentLocation().equals(location)) {
				if(((Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>dropTime))||   ((Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=dropTime)) ) {
					return taxis.get(i);
				}
				
			}
		}
		return getNearestTaxi(location,pickupTime,dropTime);
	}
	
	public static Taxi getNearestTaxi(String location,int pickupTime,int dropTime) {
		for(int j = 1;j<locations.size();j++) {
			if(j>0 && j<=getLocation(location)) {
				for(int i = 0;i<taxis.size();i++) {
					if(taxis.get(i).getCurrentLocation().equals(getLocationString(getLocation(location)-j))) {
						if(((Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>dropTime))||((Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=dropTime))) {
							return taxis.get(i);
						}
					}
				}
			}
			else if(j<0) {
				j = getLocation(location);
			}
			else {
				for(int i = 0;i<taxis.size();i++) {
					if(taxis.get(i).getCurrentLocation().equals(getLocationString(j))) {
//						System.out.println("..");
						if(!taxis.get(i).busyTime.equals(" ") && (((Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[0])>dropTime))||((Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=pickupTime)&&(Integer.parseInt (taxis.get(i).busyTime.split(" ")[1])<=dropTime))) ) {
							return taxis.get(i);
						}
						
					}
				}
				
			}
		}
		return null;
	}
	
	
	public static double calculateFair(String dropPoint, String pickupPoint) {
		int dist = (getLocation(dropPoint) - getLocation(pickupPoint))*15;
		if(dist < 0) {
			dist = dist*-1;
		}
		System.out.println("Distance :"+dist + "km");
		double Earning = 100 + 10*(dist-5);
		return Earning;
	}
	
	public static void showTrips() {
		for(int i = 0;i<taxis.size();i++) {
			System.out.println("Taxi Name : "+taxis.get(i).taxiName);
			for(int j =0;j<taxis.get(i).trips.size();j++) {
				System.out.println("Booking Id :"+taxis.get(i).trips.get(j).getTripId());
				System.out.println("Customer Name :"+taxis.get(i).trips.get(j).getCustomer().getName());
				System.out.println("From :"+ taxis.get(i).trips.get(j).getPickupPoint());
				System.out.println("To :"+taxis.get(i).trips.get(j).getDropPoint());
				System.out.println("Pickup Time :"+taxis.get(i).trips.get(j).getPickupTime());
				System.out.println("Drop Time :"+taxis.get(i).trips.get(j).getDropTime());
				System.out.println("Amount :"+ taxis.get(i).trips.get(j).getEarning());
				System.out.println("\n");
			}
			System.out.println("--------------------------------------------------");
		}
	}
	
}
