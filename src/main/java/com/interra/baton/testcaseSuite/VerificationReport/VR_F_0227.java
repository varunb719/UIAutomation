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
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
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

public class VR_F_0227 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that newly created user should be able to add Eyeball QC errors.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0227");
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0227(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0227.",1);
		 
		 TreeMap<String,String> usermap;
		 usermap = new TreeMap<String, String>();
		 usermap.put("Name *", "User1177");
		 usermap.put("Login ID *", "User1177");
		 usermap.put("Password *", "User1177");
		 usermap.put("Confirm Password *", "User1177");
		 Accounts.accessAccounts().registerUser(usermap, 1);
		 HashMap <String, String> LoginID = new HashMap <String, String>();
		 LoginID.put("Login ID", "User1177");
		 HashMap <String, String> Roles = new HashMap <String, String>();
		 Roles.put("Baton Viewer", "yes");
		 Roles.put("Test Plans Manager", "yes");
		 Roles.put("User", "yes");
		 HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		 data.put("Login ID", LoginID);
		 data.put("Roles", Roles);
		 Accounts.accessAccounts().editUserAccount(data, "Save");
		 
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
			 Home.accessHome().batonLogin("User1177","User1177", 1);
			 }catch(Exception e){
				 System.out.println("Baton is login state");
				 }
		Browser.getBrowserInstance().delay(10);
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DASH_vod.mpd");
		 /** Ignore All error. **/
		 Map<String, String> map2 = new HashMap<String, String>();
		 map2.put("Item:", "Slate");
		 map2.put("Severity:", "Serious");
		 map2.put("Start Time:", "00:00:00:04");
		 map2.put("End Time:", "00:00:00:08");
		 map2.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map2.put("Description:", "Error for Mpeg");
		 map2.put("Comment:", "Comment for Mpeg");

		VerificationReport.accessVerificationReport().addManualError("H264 Video (ID=1) DASH_vodvideo_Track1.m4v", map2);
		HashMap<String, HashMap<String, HashMap<String, String>>> map3 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("H264 Video (ID=1) DASH_vodvideo_Track1.m4v");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Details of Added error. : " + map3,1);
		int result = 0;
		try{
			if(map3.get("H264 Video (ID=1) DASH_vodvideo_Track1.m4v").get("1").keySet().contains("severity") && map3.get("H264 Video (ID=1) DASH_vodvideo_Track1.m4v").get("1").keySet().contains("description")
					&& map3.get("H264 Video (ID=1) DASH_vodvideo_Track1.m4v").get("1").get("synopsis").equals("The check specified on the Header Type of the AAC audio failed.")){
				result = 1 ;
				}
			}catch(Exception e){}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Eyeball checks which are disabled but present in testplan should also be shown in Add Error window.",1,"EQ",result, 1);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0227.", 1);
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
