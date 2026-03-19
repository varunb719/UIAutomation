package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F377 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that the Alert event is triggered when Manual review required is completed by User.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F377");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F377 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F377.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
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
		/**  Create Alert.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","POS_GUI_F377");
		alertInfo.put("When","Required review for task is finished");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);		
		/**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Copied Global Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator +
					"Baton Regression" + File.separator + "BatonQA"	+ File.separator 
					+ "StreamsforPriorityRegression" + File.separator + "PackageFormat" 
					+ File.separator + "MPEGDash" + File.separator + "BTN-10395" + File.separator 
					+ "DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete" + File.separator
					+ "DASH_vod.mpd");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DASH_vod.mpd");
		 /** Add Eye ball QC Error. **/
		 Map<String, Map<String, String>> Data = new HashMap<String, Map<String, String>>();
		 Map<String, String> map7 = new HashMap<String, String>();
		 map7.put("Start Time:", "00:00:00:04");
		 map7.put("End Time:", "00:00:00:08");
		 map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map7.put("Description:", "Error for Mpeg");
		 map7.put("Comment:", "Comment for Mpeg");
		 Data.put("AV Sync", map7);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] Mail Data : " +data,1);
			if(data.get("Subject").trim().equals("Required review for task is finished"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			if(data.get("Attachment(s)").contains("DASH_vod"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			
		}
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.get("eventName").equals("Required review for task is finished")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp.get("eventName").equals("Required review for task is finished")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.get("eventName").equals("Required review for task is finished")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F377.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
	}

}
