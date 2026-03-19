package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_H_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can export All Test Plans successfully.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_H_0001");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public TP_H_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_H_0001", 1);
		//Select test plans to export
		try{
			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No TestPlan to delete");
		}
		
		/** Import Testplan.  */
		SuiteUtility.accessSuiteUtility().importTestPlan();
		ArrayList<String> testplanlist = new ArrayList<>();
		//adding test plans in list to select and export
		testplanlist.add("ALL");
		//clearing folder 
		
		
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
		Testplan.accessTestplan().exportTestPlan(testplanlist);
		// Check for the zip file with a loop
		String zipFileName = "";
		File dir = new File(dlocation);
		long startTime = System.currentTimeMillis(); // Record the start time
		long timeout = 60000; // Timeout set to 60 seconds (you can adjust as needed)

		boolean zipFound = false;

		while (System.currentTimeMillis() - startTime < timeout) {
		    // Iterate through files in the folder to check if the zip file exists
		    for (File f : dir.listFiles()) {
		        if (f.getName().endsWith(".zip")) {
		            System.out.println("Zip file found: " + f.getName());
		            zipFileName = f.getAbsolutePath();
		            zipFound = true;
		            break;
		        }
		    }

		    // If the zip file is found, exit the loop
		    if (zipFound) {
		        break;
		    }

		    // Wait for a short period before checking again
		    try {
		        Thread.sleep(1000); // Sleep for 1 second before checking again
		    } catch (InterruptedException e) {
		        e.printStackTrace();
		    }
		}

		if (!zipFound) {
		    System.out.println("Timeout: Zip file not found within the specified time.");
		    TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Timeout - Zip file not found in the download folder.", 1, "EQ", 0, 1);
		} else {
		    // Record the end time when the zip file is found
		    long endTime = System.currentTimeMillis();
		    long elapsedTime = endTime - startTime; // Calculate the elapsed time

		    double elapsedTimeInSeconds = elapsedTime / 1000.0; 
		    // Log the time it took to find the zip file
		    System.out.println("Zip file found in " + elapsedTimeInSeconds + " seconds.");

		    // You can also add this information to the report if needed
		    TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Zip file found in " + elapsedTime + " milliseconds.", 1, "EQ", 1, 1);

		    // Unzip the file
		    SuiteUtility.accessSuiteUtility().unzip(zipFileName, dir.getAbsolutePath());
		    Browser.getBrowserInstance().delay(15);
		    this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Unzipping done from:" + zipFileName + " to " + dir.getAbsolutePath(), 1);
		}
		Integer totaltestplans = 0;
		
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", elem)) {
		    if (ele.getAttribute("class") != null && ele.getAttribute("class").equals("dgrid-status")) {
		        flag = 1;
		        String temp = ele.getText().toString();
		        temp = temp.replaceAll("([1-9 a-z]*[o][f][ ])", "");
		        temp = temp.replaceAll("([ a-zA-Z])", "").trim();
		        totaltestplans = Integer.parseInt(temp);
		        break;
		    }
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The total no of test cases exported " + totaltestplans.toString(), 1, "EQ", flag, 1);

		// Verify number of files
		Integer totalxmlfiles = (new File(zipFileName.replace(".zip", ""))).listFiles().length;
		if (totalxmlfiles.equals(totaltestplans)) {
		    TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported test plans. Counted: " + totalxmlfiles, 1, "EQ", 1, 1);
		} else {
		    TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification failed for exported test plans. Files: " + totalxmlfiles + " Test plans: " + totaltestplans, 1, "EQ", 0, 1);
		}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_H_0001 ", 1);
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		}
	
	
	
}
