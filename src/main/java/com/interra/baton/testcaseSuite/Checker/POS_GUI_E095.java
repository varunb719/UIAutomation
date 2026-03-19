package com.interra.baton.testcaseSuite.Checker;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E095 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton would show �allocated cores limit� equal to the values as given in the license.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E095, POS_GUI_E096, POS_GUI_E098");
		attributeMap.put("SVN_REVISION", "64227");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E095(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E095.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		int flag = 0;

		/** Edit Checker core per task. */
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "2");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);

		// To upload the expired license.
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad.lic";
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(FilePath);
			Browser.getBrowserInstance().delay(70);
		}
		catch (UnsupportedEncodingException e) {
			Browser.getBrowserInstance().delay(70);
			e.printStackTrace();
		}
		
		//To go to the checker page.
		Checkers.accessCheckers().gotoCheckerServerPage();
		
		String text = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			System.out.println(elm.getText());
			if(elm.getText().contains("Total licensed cores :")){
				text = elm.getText();
				break;
			}
		}

		System.out.println("TEXT GOT IS ::: " + text);
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_E095 ] :All the validation points found to be correct ...........",
				1, "EQ", text.contains("0") ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E095.", 1);
		/** To upload the license.. **/
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCoreUsingAPI(checkerCoreMap);
	}
}