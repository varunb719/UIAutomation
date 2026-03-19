package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F535 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a new setting has been added in Report Template > Miscellaneous section with"+
		        "Name “Show CC entries separately for line breaks” of all the existing Report Templates and by default the check should be disabled.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F535");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_F535(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F535", 1);

		/** open Audio Errors Report */
		ReportTemplates.accessReportTemplates().openReportTemplateUsingXpath("Audio Errors Report");
		/** check "Show CC entries separately for line breaks” field is available under Miscellaneous section" **/
		WebElement MiscellaneousField = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Miscellaneous']//following::td[1]"));
		TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] : 'Show CC entries separately for line breaks' field is available under Miscellaneous section.}", 1, "EQ",
				MiscellaneousField.getText().equals("Show CC entries separately for line breaks") ? 1 : 0, 1);
		/** check checkbox is in disabled mode */
		WebElement checkbox = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show CC entries separately for line breaks");
			
		TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] : checkbox of Show CC entries separately for line breaks is disabled by default .}", 1, "EQ",
				!checkbox.isEnabled() ? 1 : 0, 1);
		/** click on edit button */
		// Black Theme Change
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
		
		/** enable checkbox */
	   SuiteUtility.accessSuiteUtility().setCheckBox(checkbox, 1);
	   /** click on Save button **/
	// Black Theme Change
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");

		   SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(12);
	  // SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
	   WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	   Browser.getBrowserInstance().delay(3);
	   SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
	   /** validate chekbox is enabled now */
	   WebElement enablecheckbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Show CC entries separately for line breaks");
	   TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] : 'Show CC entries separately for line breaks' field is available with checkbox which is enabled now .}", 1, "EQ",
				enablecheckbox.isEnabled() ? 1 : 0, 1);
	   /** click on edit button */
	   // Black Theme
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		//SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
	   WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		/** disable checkbox */
		WebElement disablecheckbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Show CC entries separately for line breaks");
		SuiteUtility.accessSuiteUtility().setCheckBox(disablecheckbox, 0);
		// Black Theme Change
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");

		   SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(9);
		
		
		 WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		   Browser.getBrowserInstance().delay(3);
		/** Validate checkbox is disabled now **/
		WebElement checkboxafterDisable = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show CC entries separately for line breaks");
		TLM.accessTLM().addReport(
				" [ REPORT | TP_D_0122 ] : 'Show CC entries separately for line breaks' field is disabled now .}", 1,
				"EQ", !checkboxafterDisable.isEnabled() ? 1 : 0, 1);	   
		
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F535 ..... ", 1);
}
}
