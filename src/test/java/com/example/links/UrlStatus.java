package com.example.links;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UrlStatus {
    private final List<String> urls_status = new ArrayList<>();

    public UrlStatus() {
        urls_status.add("200");
        urls_status.add("301");
        urls_status.add("404");
        urls_status.add("500");
    }

    public List<String> getUrlsStatus() {
        return Collections.unmodifiableList(urls_status);
    }
}
