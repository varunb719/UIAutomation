package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0525 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if the selected report template in the VR of an already scheduled file is renamed to unicode characters, then the renamed template should get auto-selected in the VR");
		attributeMap.put("JIRA_ID", "BTN-29567");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0525, POS_GUI_S0526");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0525(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0525 ..... ", 1);

		//To schedule a file.
		System.out.println(":::::::::: " +SuiteUtility.accessSuiteUtility().getFTPLocation()+ "/TestStreams/WebVTT1/output7_6_4.vtt");
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation()+ "/TestStreams/WebVTT1/output7_6_4.vtt");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("output7_6_4.vtt");

		//To assign the report template to VR.
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		//To edit the report template name.
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();

		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
//		List<WebElement> ReportNames = wb.findElements(By.tagName("span"));
//		for(WebElement Name : ReportNames){
//			if(Name.getText().equals("Edit")){
//				TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ Name.getText().trim() + " button ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1,
				"EQ", out, 1);
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*", "Edit", "Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚", "Forward");

		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		//To again open the VR.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("output7_6_4.vtt");

		WebElement form = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			try {
				if (elem.getAttribute("title").equals("Configure Report Display")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}

		WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("option", webpopup)){
			System.out.println(elm.getAttribute("selected"));
			System.out.println(elm.getText());
			if(null != elm.getAttribute("selected") && elm.getAttribute("selected").contains("true") && elm.getText().equals("Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚") ){
				text = elm.getText();
			}
		}
		System.out.println("TEXT GOT IS ::::: " + text);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);

		TLM.accessTLM().addReport(" [ Report | TestCase ] : Upon renaming the the report template, correct option found in VR", 1, "EQ", text.contains("Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚") ? 1 : 0, 1);

		//To restore the renamed template.
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();

		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Report");

		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);


		//To again open the VR.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("output7_6_4.vtt");

		form = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			try {
				if (elem.getAttribute("title").equals("Configure Report Display")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}

		webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("option", webpopup)){
			System.out.println(elm.getAttribute("selected"));
			System.out.println(elm.getText());
			if(null != elm.getAttribute("selected") && elm.getAttribute("selected").contains("true") && elm.getText().equals("Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚") ){
				text = elm.getText();
			}
		}
		System.out.println("TEXT GOT IS ::::: " + text);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);

		TLM.accessTLM().addReport(" [ Report | TestCase ] :Verify that even on restoring the original report template, the renamed template will remain selected in the VR of a task", 1, "EQ", text.contains("Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚") ? 1 : 0, 1);


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0525 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		ArrayList<String> array = new ArrayList<String>();
		 array.add("Detailed Report_ç½¨ï¾‚ï½ªèŸ�ï¾‚");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}
