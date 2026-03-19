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
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0226 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify working for Alerts for Eyeball QC platform.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0226");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0226(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0226.",1);
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Object object = null ;
		 Vector para = new Vector();
		 para.addElement("Audio Test Plan");
		 para.addElement("Copied Audio Test Plan");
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
		 Testplan.accessTestplan().openTestplan("Copied Audio Test Plan");
		 Testplan.accessTestplan().selectTestplanSection("Audio");
		 /** Select check and log  **/
		 HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		 ArrayList<String> value = new ArrayList<String>();
		 value.add("Log");
		 map.put("AV Sync", value);
		 Testplan.accessTestplan().selectFeturesLogAndCheck(map);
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
		 /** Get mail details. */
		 HashMap<String, String> data = new HashMap<String, String>();
		 HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		 /**  Clean mail in queue.  */
		 NetworkServices.accessNetworkSer().ClearEMailQueue();
		 /**  Initialize Listener.  */
		 this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		 this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		 this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		 /**  Create Alert.  */
		 String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		 			
		 String page = "Task Alerts";
		 HashMap<String,String> alertInfo = new HashMap<String,String>();
		 alertInfo.put("Name","Task_report_is_reviewed");
		 alertInfo.put("When","Task report is reviewed");
		 alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		 alertInfo.put("Using Template","New Template");
		 alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		 alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		 alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		 alertInfo.put("Send this alert for tasks scheduled by","Current User");
		 // Create new alert.
		 Alerts.accessAlerts().addAlerts(page, alertInfo);
		 
		 /**  Schedule a file.  */
		 Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				 + "/MP3/Err_Omkara.mp3","Copied Audio Test Plan" ,"null");
		 /**  Wait for completion of file.  */
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		 /** Ignore All Error. */
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		 /** Ignore All error. **/
		 Map<String, String> map2 = new HashMap<String, String>();
		 map2.put("Item:", "Slate");
		 map2.put("Severity:", "Serious");
		 map2.put("Start Time:", "00:00:00:04");
		 map2.put("End Time:", "00:00:00:08");
		 map2.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map2.put("Description:", "Error for Mpeg");
		 map2.put("Comment:", "Comment for Mpeg");
		 VerificationReport.accessVerificationReport().addManualError("MPEG Audio", map2);
		 	
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 Browser.getBrowserInstance().delay(15);
		 /**  Get data from Mail.  */
		 data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		 System.out.println(data.get("Subject"));
		 TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail : " + data.get("Subject") ,1);
		 try{
			 if(data.get("Subject").trim().equals("Task report is reviewed"))
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			 else
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			 System.out.println(data.get("Attachment(s)"));
			 TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail : " + data.get("Attachment(s)") ,1);
			 if(data.get("Attachment(s)").contains("Err_Omkara"))
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
			 else
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
			 }catch(Exception e){}
		 /**  Get data from HTTP.  */
		 HashMap<String,String> http = new HashMap<String,String>();
		 HashMap<String,String> tcp = new HashMap<String,String>();
		 HashMap<String,String> udp = new HashMap<String,String>();
		 try {
			 http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			 
			 if(http.get("eventName").equals("Task report is reviewed") && http.get("title").equals("Err_Omkara.mp3")){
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
			 
			 if(tcp.get("eventName").equals("Task report is reviewed") && tcp.get("title").equals("Err_Omkara.mp3")){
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
			 
			 if(udp.get("eventName").equals("Task report is reviewed") && udp.get("title").equals("Err_Omkara.mp3")){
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0226.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied Audio Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
