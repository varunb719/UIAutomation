package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0634 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that last modification date is displayed on the 'Test Plans' homepage against all the installed test plans");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0634");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0634 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0634.",1);
		int flag=0;		
		Navigator.navigateTo("Test Plans");	
//		CommonUtility.getElement("USER_ACCOUNT_IMAGE").click();
		
		WebElement columnheader = TestplanOR.getElement("TABLE_COLUMN_LAST_ADDED");
		WebUtilityNew.accessWebUtilityNew().clickElement(columnheader);
		columnheader = TestplanOR.getElement("TABLE_COLUMN_LAST_ADDED");
		String content = columnheader.getText();
//		WebUtilityNew.accessWebUtilityNew().clickElement(columnheader);
//		Browser.getBrowserInstance().delay(3);
		List<String> listOfStrings = new ArrayList<String>();
		ArrayList<WebElement> lastmodifiedelements = TestplanOR.getListOfElements("LAST_UPDATED_VALUES");

		for(WebElement elem : lastmodifiedelements)
		{	//System.out.println(elem.getText());
			listOfStrings.add(elem.getText());
		}
		if(isSorted(listOfStrings))
			flag++;
		
		
		TLM.accessTLM().addReport("VERIFICATION OF LAST EDITED VALUES NOT BEING EMPTY. ", 1, "EQ", flag, 1);
		
		
	}
	public static boolean isSorted(List<String> listOfStrings) {
//	    if (listOfStrings.size() <= 1) {
//	        return true;
//	    }
//	    Iterator<String> iter = listOfStrings.iterator();
//	    String current, previous = iter.next();
//	    while (iter.hasNext()) {
//	        current = iter.next();
//	        if (previous.compareTo(current) > 0) {
//	            return false;
//	        }
//	        previous = current;
//	    }
//	    return true;
		
//		 if (listOfStrings.size() <= 1) {
//	            return true;  // List with one or no elements is sorted by default
//	        }
//
//	        // Define the date format for parsing the timestamp strings using DateTimeFormatter
//	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy, hh:mm:ss a");
//
//	        Iterator<String> iter = listOfStrings.iterator();
//	        String current, previous = iter.next();
//	        
//	        // Parse the first timestamp to a LocalDateTime object
//	        LocalDateTime previousDate = LocalDateTime.parse(previous, formatter);
//	        System.out.println("Previous Date: " + previousDate); // Debugging output
//
//	        while (iter.hasNext()) {
//	            current = iter.next();
//	            // Parse the current timestamp to a LocalDateTime object
//	            LocalDateTime currentDate = LocalDateTime.parse(current, formatter);
//	            System.out.println("Current Date: " + currentDate); // Debugging output
//
//	            // Compare the dates (chronologically)
//	            if (previousDate.isAfter(currentDate)) {
//	                System.out.println("The list is not sorted.");
//	                return false;  // If previous date is after current date, the list is not sorted
//	            }
//	            // Update the previousDate for the next iteration
//	            previousDate = currentDate;
//	        }
//
//	        System.out.println("The list is sorted.");
//	        return true;  // If all elements are in sorted order
		
		    if (listOfStrings.size() <= 1) {
	            return true;  // List with one or no elements is sorted by default
	        }

	        // Define two date formats: one with AM/PM and one without
	        DateTimeFormatter formatterWithAMPM = DateTimeFormatter.ofPattern("dd MMM yy, hh:mm:ss a");
	        DateTimeFormatter formatterWithoutAMPM = DateTimeFormatter.ofPattern("dd MMM yy, HH:mm:ss");

	        Iterator<String> iter = listOfStrings.iterator();
	        String current, previous = iter.next();

	        // Try parsing the first timestamp with both formats
	        LocalDateTime previousDate = tryParseDate(previous, formatterWithAMPM, formatterWithoutAMPM);
	        if (previousDate == null) {
	            System.out.println("Invalid date format for previous date.");
	            return false;
	        }

	        System.out.println("Previous Date: " + previousDate); // Debugging output

	        while (iter.hasNext()) {
	            current = iter.next();
	            // Try parsing the current timestamp with both formats
	            LocalDateTime currentDate = tryParseDate(current, formatterWithAMPM, formatterWithoutAMPM);
	            if (currentDate == null) {
	                System.out.println("Invalid date format for current date.");
	                return false;
	            }

	            System.out.println("Current Date: " + currentDate); // Debugging output

	            // Compare the dates (chronologically)
	            if (previousDate.isAfter(currentDate)) {
	                System.out.println("The list is not sorted.");
	                return false;  // If previous date is after current date, the list is not sorted
	            }

	            // Update the previousDate for the next iteration
	            previousDate = currentDate;
	        }

	        System.out.println("The list is sorted.");
	        return true;  // If all elements are in sorted order
	}

	    // Helper method to try parsing the date with both formats
	    private static LocalDateTime tryParseDate(String dateStr, DateTimeFormatter formatterWithAMPM, DateTimeFormatter formatterWithoutAMPM) {
	        try {
	            // First try parsing with AM/PM format
	            return LocalDateTime.parse(dateStr, formatterWithAMPM);
	        } catch (Exception e) {
	            try {
	                // If it fails, try parsing with the 24-hour format
	                return LocalDateTime.parse(dateStr, formatterWithoutAMPM);
	            } catch (Exception ex) {
	                // If both fail, return null (invalid format)
	                return null;
	            }
	        }
	    }
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
