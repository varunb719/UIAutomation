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
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcException;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0412 {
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
				"Verify that Baton support the complex logic of “Dialogue Normalization” inside AC3 Audio.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0412");
		attributeMap.put("SVN_REVISION", "78188");
	}

	public TP_A_0412(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0412", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0412");
		Testplan.accessTestplan().openTestplan("TP_A_0412");
		Testplan.accessTestplan().selectTestplanSection("Dolby AC3/Atmos Audio");
		// Select check for Dialogue normalization feature in AC3 Audio section
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Dialogue Normalization", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		// Set the conditions
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "DropDown",
				"between", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "32",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "29",
				"Forward", 2);
		// Add 2 more conditions
		List<WebElement> e = ElementParser.accessParser().getListOfElements("span", ele);
		for (WebElement e2 : e) {
			if (e2.getAttribute("data-dojo-attach-point") != null
					&& e2.getAttribute("data-dojo-attach-point").equals("iconNode")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e2) == 1 ? 1 : 0, 1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add  button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "DropDown",
				"between", "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "70",
				"Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "65",
				"Forward", 4);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "DropDown",
				"between", "Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "15",
				"Forward", 5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ele, "Dialogue Normalization", "Edit", "12",
				"Forward", 6);

		Testplan.accessTestplan().ClickOnTestPlanCheck("Audio Type");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Dialogue Normalization");

		// Browser.getBrowserInstance().delay(10);

		// Save the testplan
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		// Validate values in xml
		// 9x - XML :  component name="Dialogue Normalization" type="integer" label="Dialogue Normalization" log="false" check="true" unit="dB" restriction="((v &lt;= 32) and (v &gt;= 29)) or ((v &lt;= 70) and (v &gt;= 65)) or ((v &lt;= 15) and (v &gt;= 12))
		String ValueToCheck = "<component check=\"true\" name=\"Dialogue Normalization\" type=\"integer\" label=\"Dialogue Normalization\" log=\"false\" unit=\"dB\" restriction=\"((v &lt;= 32) and (v &gt;= 29)) or ((v &lt;= 70) and (v &gt;= 65)) or ((v &lt;= 15) and (v &gt;= 12))\"/>";
		int passed = this.VerifyValuesInXML("TP_A_0412", ValueToCheck);
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :Dialogue Normalization Value should get saved and should reflect in XML ", 1,
				"EQ", passed, 1);
	}

	private int VerifyValuesInXML(String TestPlanName, String valueToCheck) {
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

		String Report = TaskReport.toString();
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
				System.out.println(line);
				String text = valueToCheck;
				if (line.contains(text)) {
					flag++;
					break;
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0412", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0412");

	}
}
