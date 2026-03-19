package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0766 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_A_0766 : To verify the user is able to to enable/disable information for cover page is available in various built-in report templates.>");
		attributeMap.put("JIRA_ID", "BTN-34684");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0766");
		attributeMap.put("SVN_REVISION","95667");
		attributeMap.put("Edition", "NotStandard");
		
	}
	public VR_A_0766 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0766", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Copy the Report Template***/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "Copy_Detailed_Report_VR_A_0766", "okButton");
		/**Uncheck the checkbox first**/
		int uncheck = uncheckScheduledByCheckbox();
		if(uncheck==1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox has been unchecked. ", 1);
		}
		int check = selectScheduledByCheckbox();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to access 'Scheduled By' checkbox.", 1, "EQ", check, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0766.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/** Delete new report. **/
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("Copy_Detailed_Report_VR_A_0766");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
	
	public int uncheckScheduledByCheckbox() {
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Detailed_Report_VR_A_0766");
		/**Navigate to PDF Settings.***/
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
		Browser.getBrowserInstance().delay(2);		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
		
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
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		return flag;
	}
	public int selectScheduledByCheckbox() {
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Detailed_Report_VR_A_0766");

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
		Browser.getBrowserInstance().delay(2);		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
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