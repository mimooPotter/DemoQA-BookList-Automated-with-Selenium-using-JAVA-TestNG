package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookStorePage extends BasePage {
    private final By searchBox = By.id("searchBox");
    private final By gitBookTitle = By.xpath("//span[contains(text(),'Git Pocket Guide')]");

    public BookStorePage(WebDriver driver){ super(driver); }

    public void searchBook(String bookName){
        driver.findElement(searchBox).sendKeys(bookName);
    }

    public boolean isSearchResultVisible(){
        return driver.findElement(gitBookTitle).isDisplayed();
    }

    public void clickGitBook(){
        driver.findElement(gitBookTitle).click();
    }
}