package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class TP_J_0218 {
	
	public HashMap<String, String> attributeMap = null;
	private final void intializeTestCase(){
		attributeMap = new HashMap<String,String>();
		attributeMap.put("SCENERIO", "Check that, Error message is displayed if we not enable the Subtitle check under Burt In Text and we enable the Subtitle in Partial Quality Analysis");
		attributeMap.put("JIRA_ID", "BTN-31611 & BTN-34671");
		attributeMap.put("TESTCASE_ID", "TP_J_0218");
		attributeMap.put("SVN_REVISION", "92686");
		attributeMap.put("PRIORITY", "1");
	}
	public  TP_J_0218(Browser browser){
		intializeTestCase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/*******************
	 * Execute Test Case
	 ******************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0218", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0218");
		Testplan.accessTestplan().openTestplan("TP_J_0218");
		TestplanNew.accessTestplanNew().ClickOnSection("Data");
		Testplan.accessTestplan().selectTestplanSection("Burnt In Text");
//		TestplanNew.accessTestplanNew().setCheckForFeature("Subtitle Detection");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(1.5);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
		/*** Select Subtitle from DropDown ***/
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> list_2 = new ArrayList<WebElement>();
		list_2 = ElementParser.accessParser().getListOfElements("table", wb);
		for (WebElement e : list_2) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals(
					"listbox")) {
				e.click();
				break;
			}
		}
		list_2.clear();
		elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = elementparser1.getElementObj();
		list_2 = ElementParser.accessParser().getListOfElements("td", wb);
		for (WebElement elem : list_2) {
			if(elem.getText().trim().equals("Subtitle")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Color Bars",1,"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Start Time", "10");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("End Time", "20");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/**$ To get the popup msgs $**/
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", SuiteUtility.accessSuiteUtility().getBatonPopup("Status Message"))){
			if(elm.getAttribute("class").contains("dijitDialogPaneContent")){
				text = elm.getText();
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | License_375 ] : Expected Error is showing { Error: 'Subtitle' should be checked in burnt in text section of this testplan. }", 1, "EQ", (text.contains("Error: 'Subtitle' should be checked in burnt in text section of this testplan.")) ? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Status Message");
	}
	/***************
	 * Clean State  *
	 ***************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ Report | cleanState ] : Execution initiated for TP_J_0218 ..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0218");
	}
}