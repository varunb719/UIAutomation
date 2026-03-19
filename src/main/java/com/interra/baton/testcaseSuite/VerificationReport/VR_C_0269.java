package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0269 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_C_0269 : Verify that timecode of scene change thumbnails in VR should be as per selected in 'report template'.>");
		attributeMap.put("JIRA_ID", "BTN-34636");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0269");
		attributeMap.put("SVN_REVISION","95580");	
	}
	public VR_C_0269 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0269", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Import a test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("VR_C_0261_Shot_Transition.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		/**Copy Detailed Report Template**/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "VR_C_0269_Detailed_Report_hhmmssmsec", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("VR_C_0269_Detailed_Report_hhmmssmsec");
		/***Edit the copied Report Template**/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("hh:mm:ss:msec");
		insidemap.put("Time Code Format",List);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("VR_C_0269_Detailed_Report_hhmmssmsec", map);
		/**Copy Detailed Report Template**/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "VR_C_0269_Detailed_Report_Frame Index", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("VR_C_0269_Detailed_Report_Frame Index");
		/***Edit the copied Report Template**/
		map.clear();
		insidemap.clear();
		List.clear();
		List.add("Frame Index");
		insidemap.put("Time Code Format",List);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("VR_C_0269_Detailed_Report_Frame Index", map);
		/***Schedule a file**/
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" + File.separator + "MOV" +File.separator + "AppleProRES" + File.separator +"aceofbase.mp4_422_1280_720_60p_48khz.mov";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0261_Shot_Transition");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		VerificationReport.accessVerificationReport().openVRInNewWindow("aceofbase.mp4_422_1280_720_60p_48khz.mov");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		/***Navigate to Scene Change Tab.**/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Scene Change");
		Browser.getBrowserInstance().delay(5);
		/**Click on MPEG2 Video on side container**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Apple ProRes 422 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Apple ProRes 422 Video in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("alt") && elem.getAttribute("alt").contains("Timecode 00:00:17:42") && elem.getAttribute("src").contains("jpg")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Timecode is getting displayed in correct format SMPTE hh:mm:ss:frame.", 1, "EQ", flag, 1);
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0269_Detailed_Report_hhmmssmsec");
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Scene Change");
		Browser.getBrowserInstance().delay(5);
		/**Click on MPEG2 Video on side container**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Apple ProRes 422 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Apple ProRes 422 Video in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("alt") && elem.getAttribute("alt").contains("Timecode 00:00:17:718") && elem.getAttribute("src").contains("jpg")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Timecode is getting displayed in correct format hh:mm:ss:msec.", 1, "EQ", flag, 1);
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0269_Detailed_Report_Frame Index");
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Scene Change");
		Browser.getBrowserInstance().delay(5);
		/**Click on MPEG2 Video on side container**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Apple ProRes 422 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Apple ProRes 422 Video in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("alt") && elem.getAttribute("alt").contains("Timecode 1062") && elem.getAttribute("src").contains("jpg")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Timecode is getting displayed in correct format Frame Index.", 1, "EQ", flag, 1);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(3);
		if(Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0269.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Delete the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0261_Shot_Transition", null);
		
		/**Delete the copied Report Templates**/
		ArrayList<String> array1 = new ArrayList<String>();
		array1.add("VR_C_0269_Detailed_Report_hhmmssmsec");
		array1.add("VR_C_0269_Detailed_Report_Frame Index");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array1);
	}
}