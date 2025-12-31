package com.nexauk;

public class InvalidBrowserNameError extends Error {
public String browserName;
    
    public InvalidBrowserNameError(String browserName) {
    	this.browserName = browserName;

	}
	
    @Override
    public String getMessage() {
    	
    	return "Invalid browser name provided in testng.xml :"+browserName;
    }
}
