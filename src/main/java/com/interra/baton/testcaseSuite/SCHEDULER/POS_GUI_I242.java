package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I242 {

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
		attributeMap.put("SCENARIO","Verify that User is allowed to Add comments to Error Reported as Info");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I242");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I242 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I242.",1);
		/**  Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+
				                File.separator+"Interra-DMG"+File.separator+"BTN-9258"+File.separator+"black.mpg", "Global Test Plan With all check enable", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("SETUP");
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		/**  Open VR.  **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "Stream is analyzed with PSE Video Flash");
		data1.put("nodename", "MPEG2 Video (ID=224)");
		data1.put("comment", "New Comment");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		Browser.getBrowserInstance().delay(15);
		String Xpath = "//div[text()='Audit Trail']";
		List<WebElement>elist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
		for(WebElement el : elist) {
			if(el.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", el);
			}
			Browser.getBrowserInstance().delay(7);
		}
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit trial Info : " +validate1 ,1);
		if(validate1.get("1").containsKey("Comment")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info is displayed Under Error Tab in VR With Proper Icon.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info is displayed Under Error Tab in VR With Proper Icon.",1,"EQ",0, 1);
				}
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
			}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I242.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}

}
