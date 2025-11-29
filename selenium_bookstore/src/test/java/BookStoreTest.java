import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class BookStoreTest extends BaseTest {

    @Test
    public void search_and_validate_book(){
        BookStorePage bookStorePage = new BookStorePage(driver);
        bookStorePage.open("https://demoqa.com/books");
        bookStorePage.searchBook("Git Pocket Guide");
        Assert.assertTrue(bookStorePage.isSearchResultVisible(), "Book Not Found!");
        bookStorePage.clickGitBook();
        BookDetailsPage bookDetailsPage = new BookDetailsPage(driver);
        Assert.assertTrue(
                bookDetailsPage.getBookTitle().contains("Git Pocket Guide"),
                "Wrong book details displayed");
    }
}