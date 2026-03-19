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

public class VR_F_0254 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if only few eyeball qc checks are enabled.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0254");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0254 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0254.",1);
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
		 String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		 HashMap<String, String> Details = new HashMap<String, String>();
			Details.put("Path", SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash"
					+ "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd");
			Details.put("TestPlan", "Copied Global Test Plan");
			Details.put("Priority", "null");  
			
			String Action = "With file" ; 
			
			HashMap<String, String> Actionmap = new HashMap<String, String>(); 
			Actionmap.put("QOperation", "ON");
			Actionmap.put("QAction", "Copy file to");
			Actionmap.put("QFileLocation", Path + "watch_1");
			HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();

			Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		 
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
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
		/** Validate the functionality for move. **/
		int count = 0;
		int flag = 0;
		List<String> quardlist1 = new ArrayList<String>();
		while (count < 30) {
			quardlist1 =  null;
			quardlist1 = SuiteUtility.accessSuiteUtility().searchFiles(new File(Path + "watch_1"),"(.*)", "pattern");
			
			System.out.println("The value of the quardlist1 list is   " + quardlist1
					+ "The size of the original list is   " + quardlist1.size());
			
			if (quardlist1.size() == 9 && quardlist1.contains("DASH_vod.mpd") ){
				this.objBrowser.objTLM.addReport(
						" [ Testcase | executeTestcase ] : working fine for move operation.", 1, "EQ",1, 1);
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Quar 1 list : " + quardlist1, 1);
		this.objBrowser.objTLM.addReport(" [ Testcase::executeTestcase] : working fine for move operation.",1,"EQ", flag, 1);
		
		
		MonitorTask.accessMonitorTask().getReportPreviewClick("DASH_vod.mpd");
		Browser.getBrowserInstance().delay(3);
		WebElement PreviewPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", PreviewPopUp)) {
			if (elem.getText() != null && elem.getText().equals("Action Details")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Clicked on Action Details Tab in Preview PopUp" + " .. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		int Count = 0;
		WebElement Batonpopup_ReportPreview = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", Batonpopup_ReportPreview)) {
			this.objBrowser.objTLM.addReport(elem.getText() , 1);
			if (elem.getText().contains("watch_1")|| elem.getText().contains("copy") || elem.getText().contains("qc")) {
				Count += 1 ;
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Info get : " + elem.getText(), 1);
				if(Count>2)
					break;
				}
			}
		if(Count > 2){
			this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] : Post qc action is working properly with manual submission", 1,"EQ", 1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] : Post qc action is working properly with manual submission", 1,"EQ", 0, 1);
		}
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0254.", 1);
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
		export2.addElement("Copied Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
