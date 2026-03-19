package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1109 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton reports warning message if user enable check of IDR frequency and slice count if Accelerated HEVC decoder is enabled and test plan is imported.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1109");
		attributeMap.put("SVN_REVISION","92639");	
	}
	public TP_A_1109(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Test Case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1109..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_1109");
		Testplan.accessTestplan().openTestplan("TP_A_1109");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("HEVC Video settings");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Use Accelerated HEVC Decoder");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Use Accelerated HEVC Decoder"),1);
		TestplanNew.accessTestplanNew().ClickOnSection("Video");
		Testplan.accessTestplan().selectTestplanSection("HEVC Video");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		value.add("Check");	
		map.put("IDR Frequency", value);
		map.put("Slice Count", value);
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		/** To get the Pop Up Message **/
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", SuiteUtility.accessSuiteUtility().getBatonPopup())){
			if(elm.getAttribute("class").contains("dijitDialogPaneContent")){
				text = elm.getText();
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		TLM.accessTLM().addReport(" [ REPORT | TP_A_1109 ] : Verify that Baton reports warning message if user enable check of IDR frequency and slice count if Accelerated HEVC decoder is enabled.  ", 1, "EQ", (text.contains("Baton will not report IDR Frequency and Slice Count as Accelerated HEVC Decoder is enabled in Test Plan Settings.")) ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1109..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1109");
	}
}