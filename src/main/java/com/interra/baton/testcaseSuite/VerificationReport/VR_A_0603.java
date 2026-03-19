package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0603 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","check that for same report template two different locales are "
				+ "set one at my settings tab and one at report templates then check for the "
				+ "behavior if the file is scheduled properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0603");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public VR_A_0603(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0603.", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { "Spanish", "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/*************************************/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Make changes on Report Template. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"), 1);
			//	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit"),1);
		WebElement element = ElementParser.accessParser().processElementAsForm("REPORT_DISPLAY_OPTION_TABLE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(element,"Select Report language","DropDown","French","Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save"), 1);
		//		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save"),1);
		/*************************************/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path + "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/** Open VR. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video (ID=2,Parent=2)");
		int flag = 0;
		for(int i=0; i<11;i++){
			try{
				System.out.println(data2.get("MPEG2 Video (ID=2,Parent=2)").get(i+"").get("description"));
				if(data2.get("MPEG2 Video (ID=2,Parent=2)").get(i+"").get("description").trim().contains("El nivel de vídeo MPEG es High. Criterios especificados: Reportar como Serio si  ‘Level’ no esta Main.")){
					flag = 1;                                                                             
					break;                                                                                
					}
				}catch(Exception e){
					}
			}
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Data : " + data2, 1);
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Errors of verification Report successfully found in spanish upon settings in preferences.", 1, "EQ", flag, 1);
//		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_A_0603 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/************** Clean State Work. ***********************/
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Clean State Work.", 1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Make changes on Report Template. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"), 1);
			//	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit"),1);
		WebElement element = ElementParser.accessParser().processElementAsForm("REPORT_DISPLAY_OPTION_TABLE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(element,"Select Report language","DropDown","English","Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save"), 1);
//		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save"),1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
	}
}
