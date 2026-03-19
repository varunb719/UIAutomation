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

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0238 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that user with Viewer role should not be able to add Eyeball QC errors.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0238");
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0238(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0238.",1);
		 
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Object object = null ;
		 Vector para = new Vector();
		 para.addElement("Global Test Plan");
		 para.addElement("Copied Global Test Plan");
		 try{
		 	object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
		  	System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		 Testplan.accessTestplan().openTestplan("Copied Global Test Plan");
		 Testplan.accessTestplan().selectTestplanSection("Audio");
		 /** Select check and log  **/
		 HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		 ArrayList<String> value = new ArrayList<String>();
		 value.add("Log");
		 map.put("AV Sync", value);
		 Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		 Testplan.accessTestplan().selectTestplanSection("Video");
		 HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		 ArrayList<String> value1 = new ArrayList<String>();
		 value1.add("Log");
		 map1.put("Aspect Ratio", value1);
		 Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		 /** Save Changes */
		 ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		 WebElement sec = sectionparser.getElementObj();
		 List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		 for(WebElement elem : List2){
			 try{
				 if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					 elem.click();
					 break;
					 }
				 }catch(Exception e){}
			 }
		 Browser.getBrowserInstance().delay(10);
		 /**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Copied Global Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash"
					+ "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 try{
			 Home.accessHome().batonLogout(1);
			 }catch(Exception e){
				 System.out.println("Alreday baton is logout");
				 }
		 Browser.getBrowserInstance().delay(3);
		 try{
			 Home.accessHome().batonLogin("viewer","viewer", 1);
			 }catch(Exception e){
				 System.out.println("Baton is login state");
				 }
		Browser.getBrowserInstance().delay(10);
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DASH_vod.mpd");
		 int result  = 0 ;
		 ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
				try{
					if(elem.getAttribute("title") != null && elem.getAttribute("title").equals("Eyeball Review Status")){
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Eyeball Review Status > button  ..... ", 1, "EQ", 
		    					WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
						}
					}catch(Exception e){}
				}
		/**  Click on Start Review button. **/
		WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",webpopup)){
			try{
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("Start Review")){
					TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Start Review > button  ..... ", 1, "EQ", 
		  					WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
					}
				}catch(Exception e){}
		}
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("MANUAL_REVIEW_TABLE");
		WebElement wb1 = elementparser1.getElementObj();
		/**  Click on Add error button. **/
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",wb1)){
			System.out.println(elem.getText());
			if(elem.getText().trim().contains("Aspect Ratio")){
				System.out.println(elem.getText());
				for(WebElement el : ElementParser.accessParser().getListOfDescendantElements(elem)){
					System.out.println(el.getAttribute("title"));
					if(el.getAttribute("title") != null && el.getAttribute("title").equals("Add Error")){
						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Add error > button of <  Aspect Ratio> ..... ", 1, "EQ", 
		    					WebUtility.accessWebUtility().clickElement(el), 1);  
						Browser.getBrowserInstance().delay(3);
						/**  Call addManualError function. **/
						try{
							WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Add New Error");
							if(popup == null){
								result = 0;
							}else{
								result = 1;
							}
						}catch(Exception e){}
						break outer;
						}
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user with Viewer role should not be able to add Eyeball QC errors.",1,"EQ",result, 0);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0238.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			 Home.accessHome().batonLogout(1);
			 }catch(Exception e){
				 System.out.println("Alreday baton is logout");
				 }
		 Browser.getBrowserInstance().delay(3);
		 try{
			 Home.accessHome().batonLogin("admin","admin", 1);
			 }catch(Exception e){
				 System.out.println("Baton is login state");
				 }
	}
}
