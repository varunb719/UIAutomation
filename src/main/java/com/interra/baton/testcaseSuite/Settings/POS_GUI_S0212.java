package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0212 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Check for the functionality of export button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0212");
		attributeMap.put("SVN_REVISION", "64785");
	}

	public POS_GUI_S0212(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0212 ] : Execution initiated for POS_GUI_S0212 ..... ",
				1);
		String filepath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			filepath = "C:" + File.separator + "Baton" + File.separator + "api_server" + File.separator
					+ "var" + File.separator + "backup";
		} else {
			filepath = "Volumes" + File.separator + "Baton" + File.separator + "api_server" + File.separator
					+ "var" + File.separator + "backup";
		}

		File dest1 = new File(filepath);

		if (dest1.exists()) {
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(filepath);
		} else {

		}

		ReportTemplates.accessReportTemplates().ExportReportTemplate("Baton Default Report");

		Browser.getBrowserInstance().delay(5);

		File location = new File(filepath);
		File[] files = location.listFiles();
		String pathabs = files[0].getAbsolutePath();
		File location1 = new File(pathabs);
		File[] filesinside = location1.listFiles();
		int flag = 0;
		for (File file1 : filesinside) {
			if (file1.getName().equals("Baton Default Report")) {
				flag += 1;
				TLM.accessTLM().addReport(
						" [ Testcase | POS_GUI_S0212 ] : " + file1.getName() + " report template is present...... ", 1,
						"EQ", 1, 1);
				TLM.accessTLM().addReport(
						" [ Testcase | POS_GUI_S0212 ] : Deleting " + file1.getName()
								+ " report templates from the destination path.. ",
						1, "EQ", file1.delete() ? true ? 1 : 0 : false ? 0 : 1, 1);
				break;
			}
		}
		if (flag == 0) {
			TLM.accessTLM().addReport(
					" [ Testcase | POS_GUI_S0212 ] :The Functionality Of Export Button is not working fine. ", 1, "EQ",
					0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0212 ..... ",
				1);
		String filepath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			filepath = "C:" + File.separator + "Baton" + File.separator + "api_server" + File.separator
					+ "var" + File.separator + "backup";
		} else {
			filepath = "Volumes" + File.separator + "Baton" + File.separator + "api_server" + File.separator
					+ "var" + File.separator + "backup";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(filepath);
	}

}
