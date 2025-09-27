package PriorityTest;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class FlightBookingTest 
{
	@Test(priority = 1)
	public void signup()
	{
		System.out.println("User SignedUp");
	}
	@Test(priority = 2)
	public void Login()
	{
		System.out.println("User Logged in");
	}
	@Test(priority = 3)
	public void searchForFlight()
	{
		System.out.println("Search for Flight");
	}
	@Test(priority = 4)
	public void bookTheFlight()
	{
		System.out.println("Book the flight");
	}
	@Test(priority = 5)
	public void saveTheTicket()
	{
		System.out.println("Save the ticket");
	}
	@Test(priority = 6)
	public void logOut()
	{
		System.out.println("Logout");
	}
}
