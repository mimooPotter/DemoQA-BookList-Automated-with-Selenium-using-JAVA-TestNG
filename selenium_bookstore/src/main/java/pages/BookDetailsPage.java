package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookDetailsPage extends BasePage {

    private final By title = By.id("title-wrapper");

    public BookDetailsPage(WebDriver driver){ super(driver); }

    public String getBookTitle(){
        return driver.findElement(title).getText();
    }
}