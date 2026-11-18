package com.example.links;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrokenParent {
   private WebDriver driver;
   private WebDriverWait wait;
   private String currentUrl;
   private String status;
   private static final Duration timeout = Duration.ofSeconds(10);
   public BrokenParent(WebDriver driver) {
       this.driver = driver;
       this.driver.manage().window().maximize();
       this.wait = new WebDriverWait(driver, timeout);
       currentUrl = driver.getCurrentUrl();
   }
   protected void clickLink(By locator) {
       wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
       status = driver.getCurrentUrl();
   }
   protected void returnToCurrentUrl() {
       driver.navigate().to(currentUrl);
   }
   protected String getCurrentUrl() {
       return currentUrl;
   }
   protected String getStatus() {
       return status;
   }

}
