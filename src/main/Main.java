package main;

import UserInput.UserInput;
import data.DataManager;
import model.Customer;
import model.Taxi;

public class Main {
	public static void main(String[] args) {
		
		
		DataManager.addTaxi(new Taxi());
		DataManager.addTaxi(new Taxi());
		DataManager.addTaxi(new Taxi());
		DataManager.addTaxi(new Taxi());
		
		while(true) {
			
			System.out.println("=============== Call Taxi Booking ============");
			System.out.println("1.Book a Cab\n2.Taxi Reports");
			
			int option = UserInput.getUserIntInput("Enter your choice :");
			
			if(option == 1) {
				String customerName = UserInput.getUserTextInput("Customer Name : ");
				String pickupPoint = UserInput.getUserTextInput("Pickup Point :").toUpperCase();
				String dropPoint = UserInput.getUserTextInput("Drop Point :").toUpperCase();
				int pickupTime = UserInput.getUserIntInput("Pick up time :");
				
				Customer customer = new Customer(customerName,pickupPoint,dropPoint,pickupTime);
				
				double taxifee = DataManager.calculateFair(dropPoint, pickupPoint);
				System.out.println("Taxi Fee :"+ taxifee);
				
				String choice = UserInput.getUserTextInput("Type 'Yes' to confirm your booking / 'No' to cancel your booking :").toLowerCase();
				if(choice.equals("yes")) {
					customer.bookTaxi();
				}
				else {
					System.out.println("Booking cancelled");
				}
				
			}
			
			else if(option == 2) {
				DataManager.showTrips();
			}
			
		}
		
		
	}

}
