/**
 * @created : May 2016
 * 
 * @purpose : Run Single Testcase
 */

package com.interra.baton.controller;

public class SingleRun {
	
	 public static String url = "http://192.168.4.14:8080";
	
	public static void main(String args[]) {
		final String browser      = "chrome";
		final String versionIP    = "IPv4";
        final String feature      = "License";
        final String testcase     = "License_174";
        final String suiteName    = "testcaseSuite";
        final Boolean updateWamp  = true;
        final String language     = "English";
        final String upgradedFrom = "";
        master.UI_REST = "REST";
        
        try {
        	TRM batonRunner = new TRM(browser.trim(), url, versionIP, feature.trim(), testcase.trim(), suiteName.trim(),updateWamp, language, upgradedFrom);
        	batonRunner.runTestcase();
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
    }
}