package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;
import Pages.HomePage;
import Pages.FlightPage;
import Pages.PurchasePage;
import Pages.ConfirmationPage;
import Utils.WaitUtils;

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightTest() {
        // This part is for to reach FlightsPage
        HomePage home = new HomePage(driver);
        home.selectDeparture("Paris");
        home.selectDestination("Rome");
        home.clickFindFlights();

        // Flights Page Logic
        FlightPage flights = new FlightPage(driver);
        Assert.assertTrue(flights.isFlightsDisplayed(), "Flights list is not displayed");
        flights.chooseCheapestFlight(); 

        // Purchase Page Logic
        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails();
        purchase.purchaseFlight();

        //Confirmation Page Logic
        ConfirmationPage confirm = new ConfirmationPage(driver);
        String message = confirm.getConfirmationMessage();
        
        System.out.println("Actual confirmation message: " + message);
        Assert.assertTrue(message.contains("Thank you for your purchase"), 
            "Booking confirmation message not displayed");

        // Take Screenshot on success
        WaitUtils utils = new WaitUtils(driver);
        utils.takeScreenshot("Booking_Success");
    }
}