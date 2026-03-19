package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0400 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that Verification Progress TIME-OUT deafult value in the Baton");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0400 , POS_GUI_S0399");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0400(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0400 ..... ", 1);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}

		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");

		Browser.getBrowserInstance().delay(10);

		WebElement parent = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elem.getText().contains("Verification progress timeout")) {
				parent = ElementParser.accessParser().getParentElement(elem);
				break;
			}
		}

		String value = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", parent)) {
			if (null != elm.getAttribute("value") && elm.getAttribute("value").equals("90")) {
				value = elm.getAttribute("value");
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : Verification Progress Timeout value successfully found out to be 90 by default",
				1, "EQ", value.equals("90") ? 1 : 0, 1);

		String tooltip = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", parent)) {
			if (null != elm.getAttribute("value") && elm.getAttribute("value").equals("90")) {
				WebUtility.accessWebUtility().setElementText(elm, "4");
			}
		}

		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		Browser.getBrowserInstance().delay(7);

		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : For wrong input correct error tooltip found",
				1, "EQ", tooltip.contains("Value should be an integer between 5 and 180 inclusive of both.") ? 1 : 0,
				1);
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elem.getText().contains("Verification progress timeout")) {
				parent = ElementParser.accessParser().getParentElement(elem);
				break;
			}
		}

		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", parent)) {
			if (null != elm.getAttribute("type") && elm.getAttribute("type").equals("text")&&
					null != elm.getAttribute("aria-invalid") && elm.getAttribute("aria-invalid").equals("true")) {
				elm.clear();
				WebUtility.accessWebUtility().setElementText(elm, "40");
				break;
			}
		}

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elem.getText().contains("Verification progress timeout")) {
				parent = ElementParser.accessParser().getParentElement(elem);
				break;
			}
		}
		int flag =0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", parent)) {
			if (null != elm.getAttribute("value") && elm.getAttribute("value").equals("40")) {
				flag=1;
				break;
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : For input between 5 t0 180 value set successfully", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0400..... ", 1);
		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");

		Browser.getBrowserInstance().delay(10);

		WebElement parent = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elem.getText().contains("Verification progress timeout")) {
				parent = ElementParser.accessParser().getParentElement(elem);
				break;
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", parent)) {
			if (null != elm.getAttribute("type") && elm.getAttribute("type").equals("text")&&
					null != elm.getAttribute("aria-invalid") && elm.getAttribute("aria-invalid").equals("true")) {
				elm.clear();
				WebUtility.accessWebUtility().setElementText(elm, "90");
				break;
			}
		}

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}
}
