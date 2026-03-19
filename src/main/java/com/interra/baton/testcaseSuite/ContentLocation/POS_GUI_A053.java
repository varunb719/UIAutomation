package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_A053 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that when the hidden setting named “Enable listing of folders starting with dot(.) under content location” is disabled then the folder/files displayed in input should be displayed in the explorer window from where files are scheduled"
				+ "Verify that when the hidden setting named “Enable listing of folders starting with dot(.) under content location” is enabled then the folder/files displayed in input should be displayed in the explorer window from where files are scheduled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A053,POS_GUI_A054");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A053(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A053 ..... ", 1);
		int state = 0;
		SuiteUtility.accessSuiteUtility().EnabledisableAlwaysReattemptAbortedTask(state);

		/*** Open the URL:”http://192.168.4.142:8080/Baton/@@settings.html” ***/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
		/*** Now check for the setting named: “Enable listing of folders starting with dot(.) under content location”. ***/
//		WebElement check = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name=\"enableDotFolder\"]"));
		WebElement check = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		List<WebElement>elist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		for(WebElement el : elist) {
			if(el.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", el);
			}
			Browser.getBrowserInstance().delay(7);
		}
		
		System.out.println(check.isSelected());
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_A053 ] : The setting “Enable listing of folders starting with dot(.) under content location” should be disabled by default.", 1, "EQ", check.isSelected()?0:1, 1);
		
		/*** Now create folders as given in input and also place some files as given in input in each folder and then try to schedule all the file. ***/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);

		File f1 = new File(path+"\\ankit");
		f1.mkdir();
		File f2 = new File(path+"\\an.kit");
		f2.mkdir();
		File f3 = new File(path+"\\.ankit");
		f3.mkdir();
		
		File f1_1 = new File(path+"\\ankit\\.strea.mxf");
		try {
			f1_1.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f1_2 = new File(path+"\\ankit\\strea.Copy.mxf");
		try {
			f1_2.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f1_3 = new File(path+"\\ankit\\stream.mxf");
		try {
			f1_3.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		File f2_1 = new File(path+"\\an.kit\\.strea.mxf");
		try {
			f2_1.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f2_2 = new File(path+"\\an.kit\\strea.Copy.mxf");
		try {
			f2_2.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f2_3 = new File(path+"\\an.kit\\stream.mxf");
		try {
			f2_3.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		File f3_1 = new File(path+"\\.ankit\\.strea.mxf");
		try {
			f3_1.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f3_2 = new File(path+"\\.ankit\\strea.Copy.mxf");
		try {
			f3_2.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File f3_3 = new File(path+"\\.ankit\\stream.mxf");
		try {
			f3_3.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);	
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(path);
		
		int checkexists = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(".ankit");
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path);

		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		List<String> list = MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_A053 ] : The folders given in the input filed should be displayed and folder having name “.ankit” should not be displayed in xplorer window and "
				+ "user should be able to schedule the file", 1, "EQ", (list.size()==9 && checkexists==0)?1:0, 1);

		/*** POS_GUI_A054 starts here ***/
		
		/*** Open the URL:”http://192.168.4.142:8080/Baton/@@settings.html” ***/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		Browser.getBrowserInstance().delay(5);
		
		/***  Now check for the setting named: “Enable listing of folders starting with dot(.) under content location”.
		 * Enable the check for “Enable listing of folders starting with dot(.) under content location.  ***/
		check = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		List<WebElement> elist1 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		for(WebElement el : elist1) {
			if(el.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", el);
			}
			Browser.getBrowserInstance().delay(7);
		}
		
		WebUtility.accessWebUtility().clickElement(check);
		System.out.println(check.isSelected());
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_A053 ] : The setting “Enable listing of folders starting with dot(.) under content location” should be enabled", 1, "EQ", check.isSelected()?1:0, 1);
		
		/*** Now create folders as given in input and also place some files as given in input in each folder and then try to schedule all the file. ***/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save");
		path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);		
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(path);
		
		checkexists = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(".ankit");
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path);

		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		list = MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_A053 ] : The folders given in the input filed should be displayed and folder having name “.ankit” should not be displayed in xplorer window and "
				+ "user should be able to schedule the file", 1, "EQ", (list.size()==9 && checkexists==1)?1:0, 1);

		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A053 ..... ", 1);
	
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		int state = 1;
		SuiteUtility.accessSuiteUtility().EnabledisableAlwaysReattemptAbortedTask(state);
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		Browser.getBrowserInstance().delay(5);
		
		/***  Now check for the setting named: “Enable listing of folders starting with dot(.) under content location”.
		 * Enable the check for “Enable listing of folders starting with dot(.) under content location.  ***/
		WebElement check = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		List<WebElement> elist1 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//input[@name=\"enable_dot_folder\"]"));
		for(WebElement el : elist1) {
			if(el.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", el);
			}
			Browser.getBrowserInstance().delay(7);
		}
		
		WebUtility.accessWebUtility().clickElement(check);
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save");
	}
	

}
