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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0524 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if the selected report template in the VR of a profiled file is renamed to alphanumeric characters, then the renamed template should get auto-selected in the VR");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0524");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0524(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0524 ..... ", 1);
		
		//To create a new report template.
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		ReportTemplates.accessReportTemplates().addNewReportTemplate("new template1");

		// To schedule a file.
		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();

		System.out.println("PATH IS :: ::::::::::: " + Path + "/TestStreams/WebVTT1/output7_6_4.vtt");

		Folders.accessFolders().profileTask(Path + "TestStreams/WebVTT1/output7_6_4.vtt", new String[] { "ALL" });

//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Profiler.accessProfiler().waitForTaskFinished();


		// To assign the report template to VR.
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement element : elemList) {
			if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Tasks/Profiles")) {
				TLM.accessTLM().addReport(
						" [ REPORT | BatonSystemSettings ] : Clicking done on the "
								+ element.getAttribute("menuitem").trim() + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("output7_6_4.vtt");

		VerificationReport.accessVerificationReport().configureReportDisplay("new template1");

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		//To edit the report template name.                                                        
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		ReportTemplates.accessReportTemplates().openReportTemplate("new template1");
		
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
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
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*", "Edit", "Template_New1", "Forward");
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		//To again open the VR.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
		wb = elementparser.getElementObj();
		elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement element : elemList) {
			if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Tasks/Profiles")) {
				TLM.accessTLM().addReport(
						" [ REPORT | BatonSystemSettings ] : Clicking done on the "
								+ element.getAttribute("menuitem").trim() + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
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
			if(null != elm.getAttribute("selected") && elm.getAttribute("selected").contains("true") && elm.getText().equals("Template_New1") ){
				text = elm.getText();
			}
		}
		System.out.println("TEXT GOT IS ::::: " + text);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Upon renaming the the report template, correct option found in VR", 1, "EQ", text.contains("Template_New1") ? 1 : 0,
				1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0524 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		ArrayList<String> array = new ArrayList<String>();
		 array.add("Template_New1");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}
