package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0764 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_A_0764 : To verify that user is able to access the functionality of check box schedule by with Admin role, Planner and user.>");
		attributeMap.put("JIRA_ID", "BTN-34684");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0764");
		attributeMap.put("SVN_REVISION","95667");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_A_0764 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0764", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Copy the Report Template***/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "Copy_Detailed_Report_VR_A_0764", "okButton");
		/**Uncheck the checkbox first**/
		int uncheck = uncheckScheduledByCheckbox();
		if(uncheck==1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox has been unchecked. ", 1);
		}
		/**Logout and login as admin**/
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
		int check = selectScheduledByCheckbox();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to access checkbox with Admin Role.", 1, "EQ", check, 1);
		check =0;
		/**Logout and login as planner**/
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
		check = selectScheduledByCheckbox();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to access checkbox with Planner Role.", 1, "EQ", check, 1);
		check =0;
		/**Logout and login as User**/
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
			Home.accessHome().batonLogin("user", "user", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
		check = selectScheduledByCheckbox();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to access checkbox with User Role.", 1, "EQ", check, 1);
		check =0;
		/**Logout and login as admin**/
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0764.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}		
		/**Logout and login as admin**/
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
		Browser.getBrowserInstance().delay(3);
		/** Delete new report. **/
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("Copy_Detailed_Report_VR_A_0764");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
	
	public int uncheckScheduledByCheckbox() {
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Detailed_Report_VR_A_0764");
		/**Navigate to PDF Settings.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		/**Click on Edit button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EDIT Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/**Click on Checkbox named 'Scheduled by'**/
		int flag =0;
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Scheduled By");
		if(elem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox found. ", 1);
			if(elem.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase]: Clicking on checkbox to disable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				if(elem.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase]: Clicking on checkbox ONCE AGAIN to disable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
				} else {
					flag ++;
				}
			}
				
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox element not found. ", 1);
		}
//		/***Click on Save button**/
//		for(WebElement ele : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("containerNode") && ele.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		return flag;
	}
	public int selectScheduledByCheckbox() {
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Detailed_Report_VR_A_0764");
		Browser.getBrowserInstance().delay(5);
		/**Navigate to PDF Settings.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		/**Click on Edit button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EDIT Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/**Click on Checkbox named 'Scheduled by'**/
		int flag =0;
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Scheduled By");
		if(elem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox found. ", 1);
			if(!elem.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase]: Clicking on checkbox to enable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				if(!elem.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase]: Clicking on checkbox ONCE AGAIN to enable the same. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
				} else {
					flag ++;
				}
			}
				
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox element not found. ", 1);
		}
		return flag;
	}
}