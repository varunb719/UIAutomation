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
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0748 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<verify on the basis of report template selcted by selecting 'statistics' option and disbaling it.>");
		attributeMap.put("JIRA_ID", "BTN-35217");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0748");
		attributeMap.put("SVN_REVISION","95667");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_A_0748 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0748", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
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
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Statistics");
		/**Click on Reports download option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Statistical Report Option***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Statistical Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Statistical REPORT option in dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Now Click on two checkboxes on popup.***/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup to select Video/Audio Quality Checks is displayed. ", 1);
			WebElement chkbox1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Blockiness");
			if(chkbox1 == null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is not Found for First Label. ", 1);
			} else {
				if(!chkbox1.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the checkbox of first label to select. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox1), 1);
					Browser.getBrowserInstance().delay(2);
					if(!chkbox1.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the checkbox of first label ONCE AGAIN to select. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox1), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			WebElement chkbox2 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Blurriness");
			if(chkbox2 == null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is not Found for Second Label. ", 1);
			} else {
				if(!chkbox2.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the checkbox of second label to select. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox2), 1);
					Browser.getBrowserInstance().delay(2);
					if(!chkbox2.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on the checkbox of second label ONCE AGAIN to select. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox2), 1);
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
			/***Click on Save on the popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("value") && elem.getAttribute("value").contains("Save") && elem.getAttribute("data-dojo-attach-point").contains("submitBtn")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[EXCEPTION | executeTestcase ] : Popup is not diaplyed.", 1, "EQ", 1,0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data1);
		Browser.getBrowserInstance().delay(3);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.clear();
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
		Map<String, ArrayList<String>> data2 = VerificationReport.accessVerificationReport().openVRInNewWindow("People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int flag = verifySelectedCheckboxesonStatisticalReport();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Both the checkboxes are in the selected state.", 1, "EQ", flag, 2);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data2);
		Browser.getBrowserInstance().delay(3);
		/***Logout and Login with another user.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Alreday baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("planner", "planner", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
		Map<String, ArrayList<String>> data3 = VerificationReport.accessVerificationReport().openVRInNewWindow("People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		flag = 0;
		flag = verifySelectedCheckboxesonStatisticalReport();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Both the checkboxes are in the selected state.", 1, "EQ", flag, 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data3);
		Browser.getBrowserInstance().delay(3);
		/***Logout and Login with admin again.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Alreday baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0748.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Remove the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0735", null);
		
		/***Logout and Login with admin again.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Alreday baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
	}
	
	/***Method to verify if Statistical Report Option is present or not ***/
	private int verifySelectedCheckboxesonStatisticalReport() {
		int flag =0;
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Statistics");
		/**Click on Reports download option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Statistical Report Option***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Statistical Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Statistical REPORT option in dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Now Click on two checkboxes on popup.***/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup to select Video/Audio Quality Checks is displayed. ", 1);
			WebElement chkbox1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Blockiness");
			if(chkbox1 == null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is not Found for First Label. ", 1);
			} else {
				if(chkbox1.isSelected()) {
					flag ++;
					Browser.getBrowserInstance().delay(2);
				}
			}
			WebElement chkbox2 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Blurriness");
			if(chkbox2 == null) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : checkbox is not Found for Second Label. ", 1);
			} else {
				if(chkbox2.isSelected()) {
					flag ++;
					Browser.getBrowserInstance().delay(2);
				}
			}
			/***Click on Save on the popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("value") && elem.getAttribute("value").contains("Discard") && elem.getAttribute("data-dojo-attach-point").contains("cancelBtn")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Discard Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[EXCEPTION | executeTestcase ] : Popup is not diaplyed.", 1, "EQ", 1,0);
		}
		return flag;
	}
}