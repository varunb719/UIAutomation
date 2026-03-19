
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0575 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that user is able to add multiple values with the help of widgets in MXF --> Video Track Properties");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0575");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0575(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0575", 1);

		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0575");
		Testplan.accessTestplan().openTestplan("TP_A_0575");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Stored WxH"),1);

		List<WebElement> list_2 = new ArrayList<WebElement>();
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		list_2 = ElementParser.accessParser().getListOfElements("span", tablist);
		outer: for (WebElement elem : list_2) {
			if (elem.getAttribute("componentname") != null && elem.getAttribute("componentname").equals("Stored WxH")) {
				for (WebElement tab1 : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (tab1.getAttribute("class") != null&& tab1.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")) {
						this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  Clicked on Plus icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(tab1), 1);

						//						this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  Clicked on Plus icon", 1, "EQ",
						//								WebUtility.accessWebUtility().clickElement(tab1), 1);
						break outer;
					}

				}
			}
		}

		SuiteUtility.accessSuiteUtility().expandComboBoxAfterText("Stored WxH",1);
		String Xpath = "//div[contains(text(),'1080 HD(1920x1088)')]";
		List<WebElement> ele = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
		for(WebElement wb : ele) {
			if(wb.isDisplayed()) {
				WebUtility.accessWebUtility().clickElement(wb);
				break;
			}
		}
		
		
		ele.clear();
		SuiteUtility.accessSuiteUtility().expandComboBoxAfterText("Stored WxH",2);
		//SuiteUtility.accessSuiteUtility().expandComboBoxAfterText("Stored WxH",1);
		Browser.getBrowserInstance().delay(5);
		Xpath = "//div[contains(text(),'QVGA(320x240)')]";
		List<WebElement> ele1 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
		for(WebElement wb : ele1) {
			if(wb.isDisplayed()) {
				WebUtility.accessWebUtility().clickElement(wb);
//				break;
			}
		}

		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(5);

		String report1 = "<component check=\"true\" name=\"Stored WxH\" type=\"complex\" label=\"Stored WxH\" log=\"false\" value_format=\"json\" complex_value_type=\"VideoResolution\" rule=\"!=\" restriction=\"[&quot;1920x1088&quot;,&quot;320x240&quot;]\"/>";
		flag = this.VerifyValuesInXML("TP_A_0575", report1);
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Verify that the changes have been verified in the XMl generated.", 1, "EQ",
				flag, 1);
	}

	private int VerifyValuesInXML(String TestPlanName, String valueToCheck1) {
		/** Export Required TestPlan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null;
		Vector export = new Vector();
		export.addElement(TestPlanName);
		try {
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** Confirm Folder */
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		File newFile = new File(FolderName);
		if (newFile.isDirectory()) {
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		} else {
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is created.", 1);
		}
		/*******************************************************************************/
		/** Store TestPlan on Specified Folder */
		String first_filename = FolderName + "/" + TestPlanName + ".xml";
		File File = new File(first_filename);
		if (File.exists()) {
			File.delete();
		}
		Writer writer;
		try {
			writer = new FileWriter(first_filename);
			writer.write(TaskReport.toString());
			writer.close();
		} catch (IOException e1) {
			System.out.println(e1.getMessage());
		}
		// Reading xml file line by line
		// reading file line by line in Java using BufferedReader
		FileInputStream fis = null;
		BufferedReader reader = null;

		try {
			fis = new FileInputStream(first_filename);
			reader = new BufferedReader(new InputStreamReader(fis));

			System.out.println("Reading File line by line using BufferedReader");
			flag = 0;
			String line = reader.readLine();
			while (line != null) {
				if (line.contains(valueToCheck1)) {
					System.out.println(line);
					flag++;
				}
				line = reader.readLine();
			}

		} catch (FileNotFoundException ex) {
		} catch (IOException ex) {

		} finally {
			try {
				reader.close();
				fis.close();
			} catch (IOException ex) {
			}
		}
		return flag;
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0575, TP_A_1432", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0575");

	}
}
