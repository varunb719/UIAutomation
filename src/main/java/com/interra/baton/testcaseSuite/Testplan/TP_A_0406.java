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
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0406 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify user can enable,disable all sub-checks for Chroma change.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0406, TP_A_0407");
		attributeMap.put("SVN_REVISION", "78188");
	}

	public TP_A_0406(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0406, TP_A_0407",
				1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0406");
		Testplan.accessTestplan().openTestplan("TP_A_0406");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Chroma Change");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		Browser.getBrowserInstance().delay(3);
		/** Click on the plus button in restriction tab **/
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate chroma change is only checkable *************/
		if (data.get("Chroma Change").get("Log").equals("---")
				&& data.get("Chroma Change").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Chroma change Check is only checkable not loggable ", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Chroma change Check is only checkable not loggable  ",
					1, "EQ", 0, 1);
		}
		/**
		 * Validation pending for disabled case String ValueToCheck=
		 * "component check=\"true\" enum=\"ChromaChangeTypes\" label=\"Chroma Change Type\" name=\"ChromaChangeType\" restriction=\"ChannelSwap,ColorInversion,ColorLossGain,ColorChange\" rule=\"==\" type=\"enumeration\"/>"
		 * ; int passed = this.VerifyValuesInXML("TP_A_0406", ValueToCheck);
		 * //Validate values in xml TLM.accessTLM().addReport(
		 * " [ REPORT | Testcase 406 ] : check Value should get saved for all checks and reflect in XML "
		 * , 1, "EQ", passed, 1);
		 **/

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Chroma Change", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		// Enable the checks

		WebElement ele = ElementParser.accessParser().processElementAsForm("CHROMA_VIDEO").getElementObj();
		Actions actions = new Actions(objBrowser.getDriverInstance());
		actions.keyDown(Keys.LEFT_CONTROL);
		Select se = new Select(ele);
		se.selectByVisibleText("Channel Swap Detected");
		se.selectByVisibleText("Color Inversion Detected");
		se.selectByVisibleText("Color Loss/Gain Detected");
		se.selectByVisibleText("Color Change Detected");
		actions.keyUp(Keys.LEFT_CONTROL);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		// Validate the checks enabled
		Testplan.accessTestplan().ClickOnTestPlanCheck("Dropout");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Chroma Change");
		String ValueToCheck = "component check=\"true\" name=\"ChromaChangeType\" type=\"enumeration\" label=\"Chroma Change Type\" enum=\"ChromaChangeTypes\" rule=\"==\" restriction=\"ChannelSwap,ColorInversion,ColorLossGain,ColorChange\"/>";
		int passed = this.VerifyValuesInXML("TP_A_0406", ValueToCheck); // Validate values in xml
		TLM.accessTLM().addReport(" [ REPORT | Testcase 407 ] : check Value should get saved for all checks and reflect in XML ", 1, "EQ",
			                        	passed, 1);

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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0406, TP_A_0407", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0406");

	}
}
