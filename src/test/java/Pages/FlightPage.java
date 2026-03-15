package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import Utils.WaitUtils;

public class FlightPage {

    WebDriver driver;
    WaitUtils wait;
    By flightHeader = By.xpath("//h3"); 
    By priceList = By.xpath("//table[@class='table']//td[6]");
    By chooseButtons = By.xpath("//input[@value='Choose This Flight']");

    public FlightPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }
    public boolean isFlightsDisplayed() {
        return wait.waitForElementVisible(flightHeader).isDisplayed();
    }

    public void chooseCheapestFlight() {
        List<WebElement> prices = driver.findElements(priceList);
        double minPrice = Double.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < prices.size(); i++) {
            String priceText = prices.get(i).getText().replace("$", "").trim();
            double currentPrice = Double.parseDouble(priceText);
            
            if (currentPrice < minPrice) {
                minPrice = currentPrice;
                index = i;
            }
        }
        // this will click on the minimum index value
        driver.findElements(chooseButtons).get(index).click();
    }
}