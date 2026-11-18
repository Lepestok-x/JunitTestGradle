package com.example.links;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Broken extends BrokenParent {
    private final By linkValid = By.linkText(format("Valid Link"));
    private final By linkBroken = By.linkText(format("Broken Link"));
    private final By linkHere = By.partialLinkText("here");
    private final UrlStatus urlStatus = new UrlStatus();
    private final List<String> expected = new ArrayList<>();
    private static final String http = "https://the-internet.herokuapp.com/status_codes/";
    private final List<String> actual = List.of("200", "301", "404", "500");
    public Broken(WebDriver driver) {
        super(driver);
    }

    public void click(Link link) {
        switch (link) {
            case VALID: super.clickLink(linkValid);
            break;
            case BROKEN: super.clickLink(linkBroken);
            break;
            default: throw new IllegalArgumentException("Invalid Link");
        }
    }
    public void clickLinkHref() {
        super.clickLink(linkHere);
        for(String status : urlStatus.getUrlsStatus()) {
            super.clickLink(By.partialLinkText(status));
            String url = getStatus();
            if(actual.stream().anyMatch(url::contains)) {
                super.clickLink(linkHere);
                String urlExpected = url.replace(http, "");
                expected.add(urlExpected);
            }
        }
        returnToCurrentUrl();
    }
    public List<String> getExpected() {
        return Collections.unmodifiableList(expected);
    }
    public List<String> getActual() {
        return Collections.unmodifiableList(urlStatus.getUrlsStatus());
    }
    private String format(String linkText) {
        return String.format("Click Here for %s", linkText);
    }
}
