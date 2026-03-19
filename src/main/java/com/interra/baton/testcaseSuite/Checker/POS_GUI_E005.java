package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that checker is connected and ready state.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E005,POS_GUI_E021");
		attributeMap.put("SVN_REVISION", "63054");
	}

	public POS_GUI_E005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E005.", 1);
		/** Edit Checker core per task. */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> checker_Deatiles = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		System.out.println(checker_Deatiles);
		
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);

		List<String> Golden2 = new ArrayList<String>();
		Golden2.add("CheckerServerSummary:");
		Golden2.add("Total:1|");
		Golden2.add(
				"Primary:1|Secondary:0|Active:1|Backup:0|Up:1|Down:0|Compatible:1|Incompatible:0|Licensed:1|Unlicensed:0|Usable:1|Local:1|Shrinkable:0");
		Golden2.add("CoreSummary:");
		Golden2.add(
				"Primaryupcores:"+checker_Deatiles.get("Allocated Cores")+"|Secondaryupcores:0|Activeupcores:"+checker_Deatiles.get("Allocated Cores")+"|Backupupcores:0|Auto-Shrinkableupcores:0|Usablecores:"+checker_Deatiles.get("Allocated Cores")+"|Coresinuse:0|Usablefreecores:"+checker_Deatiles.get("Allocated Cores"));
		System.out.println("GOLDEN2 ");
		// Goto Checker Server
		if (Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker serveris already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);

		HashMap<String, String> data1 = null;
		data1 = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		data1.put("Cores per Task", "4");
		data1.put("Allocated Cores", "4");
		
		Golden2.add("Totallicensedcores:32|Checkerslicense:"+checker_Deatiles.get("Total Cores")+"|Totalallowedcores:"+checker_Deatiles.get("Allocated Cores")+"|Totalupcores:"+checker_Deatiles.get("Total Cores")+"|TotalAuto-Shrinkablecores:0");

		if (data1.get("Cores per Task").equals("4")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Cores per Task of checker is correct.", 1, "EQ",
					1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Cores per Task of checker is correct.", 1, "EQ",
					0, 1);
		}
		if (data1.get("Allocated Cores").equals("4")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Cores per Task of checker is correct.", 1, "EQ",
					1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Cores per Task of checker is correct.", 1, "EQ",
					0, 1);
		}
		if (data1.get("Type").equals("Local")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Type of checker is correct.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Type of checker is correct.", 1, "EQ", 0, 1);
		}
		if (data1.get("Tasks").equals("0")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Tasks of checker is correct.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Tasks of checker is correct.", 1, "EQ", 0, 1);
		}
		if (data1.get("Status").equals("Active")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Status of checker is correct.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Status of checker is correct.", 1, "EQ", 0, 1);
		}
		if (data1.get("Priority").equals("Primary")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker is correct.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Priority of checker is correct.", 1, "EQ", 0, 1);
		}
		if (data1.get("Total Cores").equals("4") || data1.get("Total Cores").equals("8")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Total Cores of checker is correct.", 1, "EQ", 1,
					1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Total Cores of checker is correct.", 1, "EQ", 0,
					1);
		}
		if (data1.get("Checker Server Address").contains(Localchecker + "@9000")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Checker Server Address of checker is correct.", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Checker Server Address of checker is correct.", 1,
					"EQ", 0, 1);
		}
		if (data1.get("Ready").contains("true")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Ready state of checker is correct.", 1, "EQ", 1,
					1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Ready state of checker is correct.", 1, "EQ", 0,
					1);
		}
		if (data1.get("Connected").contains("true")) {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Connected state of checker is correct.", 1, "EQ",
					1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Connected state of checker is correct.", 1, "EQ",
					0, 1);
		}
		/* Get List of Summary and core summary. */
		List<String> list1 = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().contains(":"))
				list1.add(elem.getText().replace(" ", ""));
		}

		System.out.println("LIST1 GOT iS ::::::: " + list1);
		System.out.println("Golden2 GOT iS ::::::: " + Golden2);
		System.out.println("LIST1 GOT iS ::::::: " + list1.size());
		System.out.println("Golden2 GOT iS ::::::: " + Golden2.size());
		
		if (Golden2 != null && list1 != null && (Golden2.size() == list1.size())) {
			Golden2.removeAll(list1);
			if (Golden2.isEmpty()) {
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Data of checker is correct.", 1, "EQ", 1, 1);
			} else {
				System.out.println(Golden2);
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Data of checker is correct.", 1, "EQ", 0, 1);
			}
		} else {
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Data of checker is correct.", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E005.", 1);
	}

}
