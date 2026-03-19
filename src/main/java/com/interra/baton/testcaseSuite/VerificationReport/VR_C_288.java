package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;
import java.util.*;

import org.apache.axis.wsdl.toJava.JavaSkelWriter;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.BrowserType;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_288 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check with partial verification");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_288");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_288 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 * @throws InterruptedException 
	 ************************/
	
	public final void executeTestcase() throws XmlRpcException, InterruptedException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_288.",1);
		try {
			ArrayList<String> ext = new ArrayList<>();
			ext.add("xml");
			Folders.accessFolders().deleteIgnoredFileExtension(ext);
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Delete Ignored list not working ", 1);
		}
		//Go to Planner -> test Plan -> MXF test plan -> Test Plan Settings -> Conformance Checks settings, enable check for "Conformance Checks", select radio button Custom.
       SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        TestplanNew.accessTestplanNew().copyTestplan("Material eXchange Format (MXF) Test Plan", "MXFs","OK");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().openTestplan("MXFs");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
		 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
	     Browser.getBrowserInstance().delay(3);
	     TestplanNew.accessTestplanNew().overrideConformanceChecksMode("Custom");
	     Browser.getBrowserInstance().delay(2);
	     
	    // Select MXF from drodown and check ID 5028 from other dropdown and enable the checkbox, if it already is not selected. Click on Save Changes.
	     WebElement ele=SuiteUtility.accessSuiteUtility().getSpanElement("Override Conformance Checks");
	     ele.findElement(By.xpath(".//following::select[@name='format'][1]")).click();
	    ele.findElement(By.xpath(".//following::select[1]//option[@value='MXF']")).click();
	    ele.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][1]")).click();
	    Browser.getBrowserInstance().delay(3);
	    SuiteUtility.accessSuiteUtility().clickOnDivWithText("5028: Metadata mismatch between Package and MXF container.");
//	    if(!TestplanOR.getElement("CRITERIA_BITRATE").isSelected()){
//	    	TestplanOR.getElement("CRITERIA_BITRATE").click();
//	    }
	    WebElement temp=SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Override Conformance Checks");
	    SuiteUtility.accessSuiteUtility().setCheckBox(temp, 1);
	    SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
//				  //VR_C_288 Starts here
		    TestplanNew.accessTestplanNew().openTestplan("MXFs");
		    SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		    WebElement t=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@name='Selective Analysis']//following::input[1]"));
		    SuiteUtility.accessSuiteUtility().setCheckBox(t, 1);
		    Browser.getBrowserInstance().delay(2);
		    WebElement w=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//label[text()='Partial Verification']"));
		    if(!w.isSelected()) {
		    	w.click();
		    }
		  WebElement c=SuiteUtility.accessSuiteUtility().getSpanElement("Selective Analysis");
		   Browser.getBrowserInstance().delay(2);
		   c.findElement(By.xpath(".//following::tr[@class='even'][1]//span[text()='hh:mm:ss:msec']//preceding::input[1]")).sendKeys("00:00:30:000");
		   Browser.getBrowserInstance().delay(2);
		   Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[contains(normalize-space(text()),'End Time')]//following::input[2]")).sendKeys("00:01:00:000");
		   Browser.getBrowserInstance().delay(2);
		   SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		   SuiteUtility.accessSuiteUtility().waitForPageLoading();
		   Folders.accessFolders().gotoFoldersPage();
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 FolderOR.getElement("BatonNavigationBar").click();
			 Browser.getBrowserInstance().delay(3);
			 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\tc4\\BSP-1210\\IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523\\PKL_7f228e22-b1d8-4d87-9183-b51bd9d92734.xml");
			 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER); 
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			WebElement a=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
			 Browser.getBrowserInstance().delay(4);
			 a.click();
			 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Asset");
			 Browser.getBrowserInstance().delay(4);
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239']//preceding::input[1]")).click();
			 Browser.getBrowserInstance().delay(2);
			 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523']//preceding::input[1]")).click();
			 Browser.getBrowserInstance().delay(2);
			 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev2-0524']//preceding::input[1]")).click();
			 Browser.getBrowserInstance().delay(2);
			 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 SuiteUtility.accessSuiteUtility().clickOnDivWithText("MXFs");
			 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
			// MonitorTask.accessMonitorTask().waitForTaskFinished();
			
			 checkAndWaitForTask();
//			 Object AllTask = null;
//			 Object TaskInProgress = null;
//			 Object TaskInQueue = null;
//			 int alltask = 0;
//			 int taskinprogress = 0;
//			 int taskinqueue = 0;
//			 int counter = 0;
//			 int secondCounter = 0;
//			 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//
//			 do {
//			     try {
//			         AllTask = AdminBaton.execute("Tasks.allTasks", new Vector());
//			         ArrayList array = new ArrayList((Vector<String>) AllTask);
//			         alltask = array.size();
//			     } catch (Exception error) {
//			         System.out.println("Error getting all tasks: " + error.toString());
//			     }
//
//			     try {
//			         TaskInProgress = AdminBaton.execute("Tasks.tasksInProgress", new Vector());
//			         ArrayList array = new ArrayList((Vector<String>) TaskInProgress);
//			         taskinprogress = array.size();
//			     } catch (Exception error) {
//			         System.out.println("Error getting tasks in progress: " + error.toString());
//			     }
//
//			     try {
//			         TaskInQueue = AdminBaton.execute("Tasks.tasksInQueue", new Vector());
//			         ArrayList array = new ArrayList((Vector<String>) TaskInQueue);
//			         taskinqueue = array.size();
//			     } catch (Exception error) {
//			         System.out.println("Error getting tasks in queue: " + error.toString());
//			     }
//
//			     // Log task statuses for debugging
//			     System.out.println("All tasks: " + alltask);
//			     System.out.println("Tasks in progress: " + taskinprogress);
//			     System.out.println("Tasks in queue: " + taskinqueue);
//
//			     // Sleep based on task status
//			     if (taskinprogress > 0 || taskinqueue > 0) {
//			         Thread.sleep(3000);  // Longer sleep if tasks are in progress or in queue
//			     } else {
//			         Thread.sleep(1000);  // Default sleep time if there are no tasks in progress or queue
//			     }
//
//			     counter += 1;
//
//			     // Break condition after 3600 iterations (1 hour)
//			     if (counter >= 3600) {
//			         break;
//			     }
//
//			     // Handle case when there are no tasks in progress or queue, and break after 30 seconds of inactivity
//			     if (taskinqueue == 0 && taskinprogress == 0 && alltask == 0) {
//			         secondCounter += 1;
//			         if (secondCounter >= 30) {
//			             this.objBrowser.objTLM.addReport("No file comes for scheduling.", 1);
//			             break;
//			         }
//			         Thread.sleep(5000);  // Wait for 5 seconds before rechecking
//			     }
//
//			 } while (taskinprogress > 0 || taskinqueue > 0);  // Loop continues until all tasks are finished (both in progress and in queue are 0)
//
//			 // Final task status report
//			 if (counter >= 3600) {
//			     this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All Files not completely scheduled.", 1);
//			     AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//			     try {
//			         AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			     } catch (Exception e) {
//			         System.out.println("No Task to delete");
//			     }
//			 } else {
//			     this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All Files are completely scheduled.", 1);
//			 }
//
//			 Navigator.navigateTo("TASKS");
//			 Navigator.navigateTo("PLANNER");
//			 Navigator.navigateTo("TASKS");

			 
			 Browser.getBrowserInstance().delay(2);
			 
			 Map<String,ArrayList<String>> map=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_006996_ORIG_V54535_INT_C_ASM_IMP2160pML7SDR_23_ENG_239_ENG-51ST_RT000245_Rev1-0523");
			 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
			 HashMap<String,HashMap<String,HashMap<String,String>>> mymap=VerificationReport.accessVerificationReport().getAllErrors();
			 int count1=0;
			 for(String s1:mymap.keySet()) {
				 int count=0;
		    	 for(String s2:mymap.get(s1).keySet()) {
		    		 if(mymap.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
		    			 count++;
		    			 break;
		    		 }
		    	 }
		    	 if(count==1) {
		    		 count1++;
		    		 break;
		    	 }
		     }
			 if(count1==1) {
				  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 1, 1);
			  }
			  else {
				  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 0, 1);
			  }
			 count1=0;
			  VerificationReport.accessVerificationReport().closeVRInNewWindow(map);
		}
	
	
	public void  checkAndWaitForTask() throws InterruptedException {
	    Object AllTask = null;
	    Object TaskInProgress = null;
	    Object TaskInQueue = null;
	    int alltask = 0;
	    int taskinprogress = 0;
	    int taskinqueue = 0;
	    int counter = 0;
	    int secondCounter = 0;
	    int waitForTaskStartTimeout = 15; // Timeout for waiting for tasks to start in seconds
	    long lastTaskCheckTime = System.currentTimeMillis(); // Store the time of the last task check
	    long timeoutThreshold = waitForTaskStartTimeout * 1000; // Convert to milliseconds
	    AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

	    long waitForStartTime = System.currentTimeMillis(); // Timer for the 15-second waiting period
	    boolean taskStarted = false; // Flag to check if a task started within 15 seconds

	    do {
	        try {
	            AllTask = AdminBaton.execute("Tasks.allTasks", new Vector());
	            ArrayList array = new ArrayList((Vector<String>) AllTask);
	            alltask = array.size();
	        } catch (Exception error) {
	            System.out.println("Error getting all tasks: " + error.toString());
	        }

	        try {
	            TaskInProgress = AdminBaton.execute("Tasks.tasksInProgress", new Vector());
	            ArrayList array = new ArrayList((Vector<String>) TaskInProgress);
	            taskinprogress = array.size();
	        } catch (Exception error) {
	            System.out.println("Error getting tasks in progress: " + error.toString());
	        }

	        try {
	            TaskInQueue = AdminBaton.execute("Tasks.tasksInQueue", new Vector());
	            ArrayList array = new ArrayList((Vector<String>) TaskInQueue);
	            taskinqueue = array.size();
	        } catch (Exception error) {
	            System.out.println("Error getting tasks in queue: " + error.toString());
	        }

	        // Log task statuses for debugging
	        System.out.println("All tasks: " + alltask);
	        System.out.println("Tasks in progress: " + taskinprogress);
	        System.out.println("Tasks in queue: " + taskinqueue);

	        // Check if tasks have started (i.e., taskinprogress > 0)
	        if (taskinprogress == 0 && taskinqueue == 0) {
	            // If no tasks are in progress or queue, check if it has been more than the 15-second wait time
	            if (System.currentTimeMillis() - waitForStartTime >= timeoutThreshold) {
	                System.out.println("No task has started in " + waitForTaskStartTimeout + " seconds.");
	                this.objBrowser.objTLM.addReport("No task started for scheduling after " + waitForTaskStartTimeout + " seconds.", 1);
	                break;
	            }
	        } else {
	            // If task started, proceed to monitor task completion
	            taskStarted = true;
	            break;
	        }

	        // Sleep for a short period before rechecking
	        Thread.sleep(2000);  // Sleep 2 seconds before checking again

	        counter += 1;

	        // Handle case when there are no tasks in progress or queue, and break after 30 seconds of inactivity
	        if (taskinqueue == 0 && taskinprogress == 0 && alltask == 0) {
	            secondCounter += 1;
	            if (secondCounter >= 30) {
	                this.objBrowser.objTLM.addReport("No file comes for scheduling.", 1);
	                break;
	            }
	            Thread.sleep(5000);  // Wait for 5 seconds before rechecking
	        }

	    } while (System.currentTimeMillis() - waitForStartTime < timeoutThreshold);  // Loop u

	    // If no task started within the timeout
	    if (!taskStarted) {
	        this.objBrowser.objTLM.addReport("[ API | checkAndWaitForTask ] : No task started after waiting for " + waitForTaskStartTimeout + " seconds.", 1);
	        
	    }

	    // Now handle task completion check once the task has started
	    do {
	        try {
	            TaskInProgress = AdminBaton.execute("Tasks.tasksInProgress", new Vector());
	            ArrayList array = new ArrayList((Vector<String>) TaskInProgress);
	            taskinprogress = array.size();
	        } catch (Exception error) {
	            System.out.println("Error getting tasks in progress: " + error.toString());
	        }

	        // Log task status for debugging
	        System.out.println("Tasks in progress: " + taskinprogress);

	        // If no tasks in progress, break out of the loop
	        if (taskinprogress == 0) {
	            System.out.println("All tasks completed.");
	            break;
	        }

	        // Sleep for 3 seconds and check again
	        Thread.sleep(3000);  // Sleep for 3 seconds

	        counter += 1;
	        if (counter >= 3600) {
	            System.out.println("Timeout: All tasks not completed in 1 hour.");
	            break;
	        }

	    } while (taskinprogress > 0);  // Loop while tasks are in progress

	    // Final task status report
	    if (counter >= 3600) {
	        this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All Files not completely scheduled.", 1);
	        AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	        try {
	            AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
	        } catch (Exception e) {
	            System.out.println("No Task to delete");
	        }
	    } else {
	        this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All Files are completely scheduled.", 1);
	    }

	    Navigator.navigateTo("TASKS");
	    Navigator.navigateTo("PLANNER");
	    Navigator.navigateTo("TASKS");
	   
	}

		

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_288.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("MXFs");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		ArrayList<String> ext = new ArrayList<>();
		ext.add("xml");
		Folders.accessFolders().addIgnoredFileExtension(ext);
		
	}
}

