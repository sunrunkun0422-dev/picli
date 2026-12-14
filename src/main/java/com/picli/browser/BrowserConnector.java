package com.picli.browser;

public interface BrowserConnector {
    String status();

    String connectDefault();

    String disconnect();
}
