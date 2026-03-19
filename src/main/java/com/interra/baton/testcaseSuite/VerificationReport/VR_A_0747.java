package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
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

public class VR_A_0747 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<verify on the basis of report template selcted by selecting 'statistics' option and disbaling it.>");
		attributeMap.put("JIRA_ID", "BTN-35217");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0747");
		attributeMap.put("SVN_REVISION","95384");	
	}
	public VR_A_0747 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0747", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Make the required changes in Report Template**/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/**Disable Statistics for this template **/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().contains("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/***Click on Checkbox before Statistics***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Statistics");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Statistics Checkbox is found. ", 1);
			if(chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox to unselect the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
				if(chkbox.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox ONCE AGAIN to unselect the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
					Browser.getBrowserInstance().delay(2);
				}
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is not found.", 1);
		}
		/***Click on Save Button***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().contains("Save")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
//		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator + "Korea Telecom" + File.separator + "BTN-35217" + File.separator + "People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts";
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive" + File.separator + "BTN" + File.separator +"2019" + File.separator + "Korea Telecom" + File.separator + "BTN-35217" + File.separator + "People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts";
		/**Import a test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("VR_A_0735.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0735");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		// Open the verification report    
		Map<String, ArrayList<String>> data1 = VerificationReport.accessVerificationReport().openVRInNewWindow("People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int flag = verifyStatisticalReportOption();
		int statisticsTabflag = verifyStatisticsTabResult();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Verified that Statiscal Report Option is not present if 'Statistics' tab is disabled from template. ", 1, "EQ", flag, 0);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Verified that Statistics Tab is not present. ", 1, "EQ", statisticsTabflag, 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data1);
		Browser.getBrowserInstance().delay(3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0747.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Remove the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0735", null);
		
		/***Remove the changes as done earlier**/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/**Enable Statistics for this template **/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().contains("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/***Click on Checkbox before Statistics***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Statistics");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Statistics Checkbox is found. ", 1);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox to enable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
				if(!chkbox.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on checkbox ONCE AGAIN to enable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
					Browser.getBrowserInstance().delay(2);
				}
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is not found in clean state.", 1);
		}
		/***Click on Save Button***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().contains("Save")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
	}
	
	/***Method to verify if Statistical Report Option is present or not ***/
	private int verifyStatisticalReportOption() {
		/**Check for Report Option.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Report Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Verify that Statistical Report is present. **/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Statistical Report")) {
				flag =1;
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		return flag;
	}
	
	/***Method to verify Statistics Tab ***/
	private int verifyStatisticsTabResult() {
		/**Verify if Statistics Tab is displayed. **/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(5);
		int flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
			if (elem.getAttribute("title").trim().contains("Statistics") && elem.isDisplayed()) {
				flag = 1;
				break;
			}
		}
    	Browser.getBrowserInstance().delay(5);
		return flag;
	}
}