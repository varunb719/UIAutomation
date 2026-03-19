package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

//import javafx.scene.control.Alert;

public class POS_GUI_S0691 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that User is Allowed to Export And Save the Report Template>"
				+ "Verify that user is able to import profile email template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0691, POS_GUI_S0693");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0691(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0691, POS_GUI_S0693 ..... ", 1);
		String ReporttemplatePath = null;

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}

		List<String> array = new ArrayList<String>();
		array.add("Detailed Profile Alert E-mail");
		if (Alerts.accessAlerts().isAlertEmailTemplateExists("Detailed Profile Alert E-mail")) {
			TLM.accessTLM().addReport("[ Testcase | Report ] Detailed Profile Alert E-mail alreday exists", 1);
		} else {

			Alerts.accessAlerts().restoreEmailAlertTemplates(array);
		}

		Alerts.accessAlerts().exportEmailAlertTemplates("Detailed Profile Alert E-mail");
		Browser.getBrowserInstance().delay(20);
		/*** Verify If Report template exported ***/
		String path = null;
		File flocation = new File(ReporttemplatePath);
		File newfile = null;
		if (flocation.isDirectory()) {
			for (File f : flocation.listFiles()) {
				TLM.accessTLM().addReport("Found file " + f.getAbsolutePath(), 1);
				newfile = new File(f.getAbsoluteFile() + File.separator + "Detailed Profile Alert E-mail");
				if (newfile.isFile()) {
					flag = 1;
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("DIRECTORY " + path + "NOT FOUND ", 1, "EQ", 1, 0);
		}

		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0693 ] :  Profile Email Alert Template  is Exported successfully...... ", 1,
				"EQ", flag, 1);
		/** Verify that user is able to import profile email template. */

		ArrayList<String> template = new ArrayList<String>();
		template.add("Detailed Profile Alert E-mail");
		RestApiCaller.accessRestApiCaller().deleteListOfEmailTemplate(template, null);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);

		File importfile = new File(ReporttemplatePath);
		path = new File(ReporttemplatePath).listFiles()[0].getAbsolutePath();

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Import");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")) {
				Elem.sendKeys(path + File.separator + "Detailed Profile Alert E-mail");
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", webelementpop)) {
			if (elem.getText().equals("Import")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Import Button sucessfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			}
		}
		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0691 ] :  Profile Email Alert Template  is Imported successfully...... ", 1,
				"EQ", Alerts.accessAlerts().isAlertEmailTemplateExists("Detailed Profile Alert E-mail") ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0691 ..... ",
				1);
		String ReporttemplatePath = null;

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);
	}
}
