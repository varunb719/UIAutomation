package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0736 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to edit the order of sequence for HTML Report setting (Edit/Create/Copy )");
		attributeMap.put("JIRA_ID", "BTN-28628");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0736");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0736(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0736", 1);
		/**
		 * Delete all the tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "REPORT736", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("REPORT736");
		/**
		 * Click on Edit Button.
		 */
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT| executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1,
				"EQ", out, 1);
		Browser.getBrowserInstance().delay(3);

		ArrayList<String> list = new ArrayList<>();
		list.add("Errors");
		list.add("Info");
		this.ChangeTabSequence_HTMLREPORT(list);
		
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		
		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Save Button.", 1,
				"EQ", save, 1);

		// Schedule File
	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
				return;
				}

		/**
		 * Wait for task to get finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("REPORT736");

		// Verify the sequence of the tabs
			int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		 WebElement  wb = Elemantparse.getElementObj();
		 List<WebElement> righttablist = new ArrayList<>();
		 righttablist = ElementParser.accessParser().getListOfElements("li", wb);
		if(list.get(0).equals(righttablist.get(0).getAttribute("name")) && list.get(1).equals(righttablist.get(1).getAttribute("name"))){	
		 flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All the tabs have been removed from the report", 1, "EQ",
				flag , 1);
		

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	private void ChangeTabSequence_HTMLREPORT(ArrayList<String> list) {
		
		WebElement wb = null;
		for(String items : list){
			wb = ElementParser.accessParser().processElementAsForm("TABORDERCONTAINER").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("li", wb)){
			if(elem.getText().equals(items)){
				outer :for(WebElement childs : ElementParser.accessParser().getListOfElements("img", elem)){
//					if(childs.getAttribute("src")!=null && childs.getAttribute("src").contains("move-top.png")){
//						TLM.accessTLM().addReport(
					if(childs.getAttribute("class")!=null && childs.getAttribute("class").contains("task_icon_move_top")){
						TLM.accessTLM().addReport(
								" [ REPORT | POS_GUI_S0736] :CLicked on the up icon for tab"+ list  +" to move the up ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(childs), 1);
						break outer;
					}
				}
				
			}
		}
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0736.", 1);
		/**
		 * Delete all the tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("REPORT736");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		Browser.getBrowserInstance().delay(10);
	}
}