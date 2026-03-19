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
public class TP_J_0219 {

	public HashMap<String, String> attributeMap = null;
	private final void intializeTestCase(){
		attributeMap = new HashMap<String,String>();
		attributeMap.put("SCENERIO", "Check that able to save testplan if we enable the Subtitle check under Burt In Text and we enable the Subtitle in Partial Quality Analysis");
		attributeMap.put("JIRA_ID", "BTN-31611,BTN-34671");
		attributeMap.put("TESTCASE_ID", "TP_J_0219,TP_J_0220");
		attributeMap.put("SVN_REVISION", "92686");
		attributeMap.put("PRIORITY", "2");
	}
	public  TP_J_0219(Browser browser){
		intializeTestCase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/*******************
	 * Execute Test Case
	 ******************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0219", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0219");
		Testplan.accessTestplan().openTestplan("TP_J_0219");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Configuration");
		TestplanNew.accessTestplanNew().setCheckForFeature("Width");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Speech Presence");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TestplanNew.accessTestplanNew().ClickOnSection("Data");
		Testplan.accessTestplan().selectTestplanSection("Burnt In Text");
		TestplanNew.accessTestplanNew().setCheckForFeature("Subtitle Detection");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(5);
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
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Start Time", "00:00:10:000");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("End Time", "00:00:20:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
//		List<WebElement> ele  = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'Use Relative Timecode')]"));
//		TLM.accessTLM().addReport("[Report : TP_J_0220 ]: Use Relative Timecode is Support has been added ", 1, "EQ", ele.size(), 1);
		int flag = 0;
		if(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis").isSelected()) {
			flag++;
		}
		if(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis").isEnabled()) {
			flag++;
		}
		TLM.accessTLM().addReport("[ Report : Validation ] : Setting are saved as par given input ",1, "EQ", flag, 2);
	}
	/***************
	 * Clean State  *
	 ***************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ Report | cleanState ] : Execution initiated for TP_J_0219 ..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0219");
	}
}