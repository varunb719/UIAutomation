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

public class VR_F_0255 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that 2 type of Results will be shown Tasks Page , Report Preview page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_F_0255, VR_F_0148");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0255 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0255.",1);
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 AddRemove = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		 ColumnsToAdd.add("Auto QC Result");
		 AddRemove.put("ADD", ColumnsToAdd);
		 MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Object object = null ;
		 Vector para = new Vector();
		 para.addElement("Disabled_Formats_Global Testplan");
		 para.addElement("Copied DisableAllLogandCheck_Testplan");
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
		 Testplan.accessTestplan().openTestplan("Copied DisableAllLogandCheck_Testplan");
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
		 verifyFileParams1.addElement("Copied DisableAllLogandCheck_Testplan");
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
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 Browser.getBrowserInstance().delay(5);
		 /** Validation Point : no error. **/
		 int flag = 0;
		 TreeMap<String, TreeMap<String,String>> data = MonitorTask.accessMonitorTask().getReportPreviewInfo("DASH_vod.mpd", "File Info");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data for All Pass : " + data ,1);
		 
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "0");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "0");
		 
		 if( data.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("Result")).equals(SuiteUtility.accessSuiteUtility().getValue("Success")+" ("+SuiteUtility.accessSuiteUtility().getValue("File has")+" "+SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s errors\"")+", 0 "+SuiteUtility.accessSuiteUtility().getValue("warnings")+")") ){
			 flag = 1;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 2 type of Results will be shown Tasks Page , Report Preview page. For all Pass" ,1,"EQ",flag, 1);
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DASH_vod.mpd");
		 /** Add Eye ball QC Error. **/
		 Map<String, Map<String, String>> Data = new HashMap<String, Map<String, String>>();
		 Map<String, String> map7 = new HashMap<String, String>();
		 map7.put("Start Time:", "00:00:00:04");
		 map7.put("End Time:", "00:00:00:08");
		 map7.put("Severity:", "Warning");
		 map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map7.put("Description:", "Error for Mpeg");
		 map7.put("Comment:", "Comment for Mpeg");
		 Data.put("AV Sync", map7);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		 
		 /** Add Eye ball QC Error. **/
		 Map<String, Map<String, String>> Data1 = new HashMap<String, Map<String, String>>();
		 Map<String, String> map8 = new HashMap<String, String>();
		 map8.put("Start Time:", "00:00:00:04");
		 map8.put("End Time:", "00:00:00:08");
		 map8.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map8.put("Description:", "Error for Mpeg");
		 map8.put("Comment:", "Comment for Mpeg");
		 Data1.put("Aspect Ratio", map8);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data1);
		 
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Validation Point : no error. **/
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int flag1 = 0;
		 TreeMap<String, TreeMap<String,String>> data1 = MonitorTask.accessMonitorTask().getReportPreviewInfo("DASH_vod.mpd", "File Info");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data for All Pass : " + data1 ,1);
		 
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "0");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "2");
		 
		 System.out.println(data1.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("Result")));
		 if( data1.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("Result")).equals(SuiteUtility.accessSuiteUtility().getValue("Failure")+" ("+SuiteUtility.accessSuiteUtility().getValue("File has")+" "+SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s errors\"")+", 0 "+SuiteUtility.accessSuiteUtility().getValue("warnings")+")") ){
			 flag1 = 1;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 2 type of Results will be shown Tasks Page , Report Preview page. For all Pass" ,1,"EQ",flag1, 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0255.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_1");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_2");
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied DisableAllLogandCheck_Testplan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		AddRemove.clear();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Auto QC Result");
		AddRemove.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
	}
}
