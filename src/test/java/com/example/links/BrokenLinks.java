package com.example.links;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

@Tag("BrokenLink")
@DisplayName("Broken test")
public class BrokenLinks {
    private WebDriver driver;

    @BeforeEach
    void initDriver() {
        this.driver = new ChromeDriver();
        this.driver.get("https://demoqa.com/broken");
    }

    @Test
    void testBroken() {
       Broken expectedData = new Broken(driver);
       expectedData.click(Link.VALID);
       expectedData.returnToCurrentUrl();
       expectedData.click(Link.BROKEN);
       expectedData.clickLinkHref();

       String expected = expectedData.getCurrentUrl();
       boolean isValidUrl = expected.contains("broken");
       assertTrue(isValidUrl, "Error url is not valid");

       assertEquals(expectedData.getExpected().size(), expectedData.getActual().size(), "Error size is not equal");
       assertLinesMatch(expectedData.getExpected(), expectedData.getActual(), "Error, data not equal");

    }

    @AfterEach
    void closeDriver() {
        if (driver != null) driver.quit();
    }
}
