package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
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
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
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

public class TP_G_0054 {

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
		attributeMap.put("TESTCASE_ID", "TP_G_0054,TP_G_0056");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_G_0054(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_G_0054", 1);
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		
		 WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		 WorkflowstageValues.put("Select Workflow Stage","Analog Tape Ingest");
		 WorkflowstageValues.put("Select Video Quality Level","High Quality");
		 WorkflowstageValues.put("Select Audio Quality Level","High Quality");
		 DescriptionValues.put("Name:", "TestPlanFromScratch1299");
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
		 Arraylist2.add("Elementary Video Formats");
		 Arraylist3.add("Elementary Audio Formats");
		 Arraylist4.add("Elementary Image Formats");
		 Arraylist5.add("Elementary Text Formats");
		 ElementeryFormats.put("Containers", Arraylist1);
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		 ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		 ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		 Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		 Browser.getBrowserInstance().delay(5);
		 
		 String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "PDFREPORT";
	   	 RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TestPlanFromScratch1299", folderName, TRM.BatonToken);
	     String pdfFilePath = folderName + File.separator + "TestPlanFromScratch1299.pdf";
	   	 File pdfFile = new File(pdfFilePath);
	   	 boolean fileExists = pdfFile.exists() && pdfFile.isFile();

	   	 TLM.accessTLM().addReport( "Validation | Testcase | TP_G_0054 : Scratch TP PDF file exists in folder",1,"EQ", fileExists ? 1 : 0,   1 );
	   	    
		 
		 /************* Open TestPlan. *******************/
		 
		
		 Testplan.accessTestplan().selectTestplanSection("Video Quality");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Halfline Blanking");
		FeatureList.add("Dropout");
		FeatureList.add("Blockiness");
		FeatureList.add("Blurriness");
		FeatureList.add("Combing Artifact");
		FeatureList.add("Freeze Frames");
		FeatureList.add("Black Frames");
		FeatureList.add("Video Signal Level");
		FeatureList.add("Film Grain Noise");
//		
		
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		flag = 0;
		for (String s : FeatureList) {
			if ((data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("---")) ||(data.get(s).get("Check").equals("ON")
				&& data.get(s).get("Log").equals("ON")) ) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + s + " Check is enable and log is "+ data.get(s).get("Log") , 1, "EQ",
						1, 1);
				flag++;
				// FeatureList.remove(0);
			} else if (flag == 7) {
				break;
			} else {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + s + " Check is enable and log is "+ data.get(s).get("Log"), 1, "EQ",
						0, 1);
			}
		}
		FeatureList.clear();
		FeatureList.add("RGB Color Gamut");
		FeatureList.add("Color Bar");
		 data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		if (data.get("RGB Color Gamut").get("Log").equals("OFF")
				&& data.get("RGB Color Gamut").get("Check").equals("ON")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : RGB Color Gamut Log is disable and Check is ON ", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : RGB Color Gamut Log is disable and Check is ON ", 1,
					"EQ", 0, 1);
		}
		if (data.get("Color Bar").get("Log").equals("ON") && data.get("Color Bar").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Color Bar Check is disable and log is ON ", 1, "EQ", 1,
					1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Color Bar Check is disable and log is ON ", 1, "EQ", 0,
					1);
		}
		FeatureList.clear();
		FeatureList.add("Silence");
		FeatureList.add("Test Tone");
		FeatureList.add("Clipping");
		FeatureList.add("Transient Noise");
//		FeatureList.add("Stereo Pair Detection");
		
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		data.clear();
		data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		flag = 0;
		for (String s : FeatureList) {
			if ((data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("---"))
					|| (data.get(s).get("Check").equals("ON") && data.get(s).get("Log").equals("ON"))) {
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
		verifyFileParams.addElement("TestPlanFromScratch1299");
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
				"Format", "Preferred Checkers", "Priority", "Progress", "Scheduled At", "Scheduled By", "Started At", "Scheduled with","Project Folder",
				"Status", "QC Duration", "Task Id", "Task Result", "Test Plan" };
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
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_1298 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1299");
//		
//		/**  Delete Task. */
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
//		
//		
	}
}