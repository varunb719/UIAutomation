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
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I238 {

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
		attributeMap.put("SCENARIO","<Verify that Error Reported With Severity as Info Should not be Counted as Errors.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I238,POS_GUI_I246");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I238 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I238.",1);
		/**  Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg", "Global Test Plan With all check enable", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR.  **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		Browser.getBrowserInstance().delay(3);
		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int Flag = 0;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb2 = elementparser2.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb2)){
			try{
				if(elem.getText().trim().equals("17 errors, 1 warnings, 1 info")){
					Flag = 1 ;
					break;
					}
				}catch(Exception e){}
			}
		int flag = 0;
		int FileResult = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			System.out.println("elem : " + elem.getTagName());
			if(flag == 1){
					if(elem.getText().trim().contains("Stream is analyzed with ITU-R BT.1702 2018 (v1.0) algorithm and low sensitivity")){
						FileResult = 1;
						break;
					}
				}else{
					try{
						if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("severity_info")){
							flag = 1;
						}
					}catch(Exception e){}
				}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Info is displayed Under Error Tab in VR With Proper Icon.",1,"EQ",FileResult, 1);
		if(Flag == 1 ){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Error Reported With Severity as Info Should not be Counted as Errors.",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Error Reported With Severity as Info Should not be Counted as Errors.",1,"EQ",0,1);
			}
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I238.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}

}
