package fr.kevin.cap_enterprise.tests;

import fr.kevin.cap_enterprise.pages.SearchResultPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchResultTest extends BaseTest{
    @Test
    public void testSearchSuccess() {
        SearchResultPage SearchResultPage = new SearchResultPage(driver);
        SearchResultPage.searchItem("Cyberpunk");

        assertTrue(SearchResultPage.getCurrentUrl().contains("/search?term=Cyberpunk"));
    }
}
