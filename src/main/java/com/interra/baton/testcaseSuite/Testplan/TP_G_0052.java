package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.spi.FileSystemProvider;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.poi.hssf.record.common.FeatFormulaErr2;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_G_0052 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify user is able to create new testplan from scratch.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0052");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_G_0052(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_G_0052", 1);
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		
		 WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		 WorkflowstageValues.put("Select Workflow Stage","Digital File Ingest");
		 WorkflowstageValues.put("Select Video Quality Level","Medium Quality");
		 WorkflowstageValues.put("Select Audio Quality Level","Medium Quality");
		 DescriptionValues.put("Name:", "TestPlanFromScratch1297");
		 DescriptionValues.put("Summary:", "Test Plan From Scratch");
		 DescriptionValues.put("Description:", "Test Plan Description");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist1 = new ArrayList<String>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 ArrayList<String> Arraylist4 = new ArrayList<String>();
		 ArrayList<String> Arraylist5 = new ArrayList<String>();
		 Arraylist1.add("Containers");
		 ElementeryFormats.put("Containers", Arraylist1);
		 Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		 Browser.getBrowserInstance().delay(5);
		 /************* Open TestPlan. *******************/
		
		 Testplan.accessTestplan().selectTestplanSection("Video Quality");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Dropout");
		FeatureList.add("Blockiness");
		FeatureList.add("Blurriness");
		FeatureList.add("Combing Artifact");
		FeatureList.add("Freeze Frames");
		FeatureList.add("Black Frames");
		FeatureList.add("RGB Color Gamut");
		FeatureList.add("Color Bar");
//		FeatureList.add("Out of Range Pixels");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		flag = 0;
		for (String s : FeatureList) {
			if (data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("---")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + s + " Check is enable and log is off ", 1, "EQ",
						1, 1);
				flag++;
				// FeatureList.remove(0);
			} else if (flag == 6) {
				break;
			} else {

				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + s + " Check is enable and log is off ", 1, "EQ",
						0, 1);
				// FeatureList.remove(0);

			}
		}
		if (data.get("RGB Color Gamut").get("Log").equals("OFF")
				&& data.get("RGB Color Gamut").get("Check").equals("ON")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : RGB Color Gamut Check is disable and log is ON ", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : RGB Color Gamut Check is disable and log is ON ", 1,
					"EQ", 0, 1);
		}
		if (data.get("Color Bar").get("Log").equals("ON") && data.get("Color Bar").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Color Bar Check is disable and log is ON ", 1, "EQ", 1,
					1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Color Bar Check is disable and log is ON ", 1, "EQ", 0,
					1);
		}
//		if (data.get("Out of Range Pixels").get("Check").equals("ON")
//				&& data.get("Out of Range Pixels").get("Log").equals("ON")) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Out of Range Pixels Check is enable and log is ON ", 1,
//					"EQ", 1, 1);
//		} else {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Out of Range Pixels Check is enable and log is ON ", 1,
//					"EQ", 0, 1);
//		}
		FeatureList.clear();
		FeatureList.add("Silence");
		FeatureList.add("Test Tone");
		FeatureList.add("Clipping");
		FeatureList.add("Stereo Pair Detection");

		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		data.clear();
		data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		flag = 0;
		for (String s : FeatureList) {
			if ((data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("---"))
					|| (data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("ON"))
					     || (data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("OFF"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] :" + s + " Check is enable and log is " + data.get(s).get("Log"), 1,
						"EQ", 1, 1);
				flag++;
			} else if (flag == 5) {
				break;
			} else {

				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + s + " Check is enable and log is off ", 1, "EQ",
						0, 1);
			}
		}

		//Verify only containers formats is enabled and rest is disabled
		
		
		// Schedule file
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("TestPlanFromScratch1297");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("Shakira.mp4");
		try {
			if (windowdata != null) {
				this.objBrowser.objTLM.addReport("STEP :Verification report is opened successfully.", 0, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport("STEP : Verification report is opened successfully.", 0, "EQ", 0, 1);
			}
		} catch (Exception e) {
		}
		String[] keys = new String[] { "Allocated Cores", "Checker Server", "Completed At", "File Path", "File Size",
				"Format", "Preferred Checkers", "Priority", "Progress", "Scheduled At", "Scheduled By", "Started At", "Scheduled with", 
				"Project Folder", "Status", "QC Duration", "Task Id", "Task Result", "Test Plan" };
		int flag = 0;
		
		TreeMap<String, String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("Shakira.mp4");
		System.out.println(data2);
		for (String key : data2.keySet()) {
			for (String sublist : keys) {
				
				if (sublist.equals(key) && data2.get(key) != null) {
					flag += 1;
					break;
				}
				
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :Verify that Task Details tab is  working properly in Verification Report.", 1,
				"EQ", flag == 19 ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		Testplan.accessTestplan().testplanSettingsSection("TestPlanFromScratch1297","Supported Formats",1);
		//verify only container formats are selected.
		FeatureList.clear();
		FeatureList.add("Elementary Video Formats");
		FeatureList.add("Elementary Audio Formats");
		FeatureList.add("Elementary Text Formats");
		FeatureList.add("Elementary Image Formats");
		this.VerifyOnlyContainerFormatsSelected(FeatureList);

	}

	public void VerifyOnlyContainerFormatsSelected(ArrayList<String> FeatureList) {
		//open all tabs
		flag=0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
					&& elem.getAttribute("aria-pressed").equals("false")) {
				elem.click();
				flag++;
			}
			if(flag==4){
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		 flag=0;
		outer : for(String s: FeatureList){
			 
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("table",wb)) {
			 System.out.println(elem.getAttribute("type"));
				if (elem.getAttribute("type") != null && elem.getAttribute("type").equals(s)){
					List<WebElement> Childs = new ArrayList<WebElement>(); 
					Childs = ElementParser.accessParser().getListOfElements("input", elem);
					for(WebElement ele : Childs){
						if(ele.getAttribute("type").equals("checkbox") && ele.isSelected()){
							flag++;
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] :"+ele.getAttribute("name")+" is found selected" , 1,
									"EQ", 0, 1);
							break outer;
						}
							
					}
				}
			}
		 }
		 if(flag==0){
			 TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] :Only Container formats are selected is found selected" , 1,
						"EQ", 1, 1); 
		 }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0052 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1297");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}
}