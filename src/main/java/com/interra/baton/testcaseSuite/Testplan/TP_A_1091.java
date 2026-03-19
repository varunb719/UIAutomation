package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1091 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Light Level and Mastering display check is displayed in Video description features, only when \"HEVC Video\" is present in supported formats of that Test Plan");
		attributeMap.put("JIRA_ID", "Btn-33987");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1091");
		attributeMap.put("SVN_REVISION","92538");	
	}
	public TP_A_1091(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1091..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1091");
		Testplan.accessTestplan().openTestplan("TP_A_1091");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TLM.accessTLM().addReport("Light Level : Feature is being present before any changes ",1,"EQ",get_feature("LightLevel") , 1);
		TLM.accessTLM().addReport("Mastering Display : Feature is present before any changes ",1,"EQ",get_feature("Mastering Display") , 1);
		Testplan.accessTestplan().Open_Supported_Formats("Elementary Video Formats");
		for(WebElement itr : this.getAllCheckboxesAfterText("HEVC Video")) {
			TLM.accessTLM().addReport("Set CheckBox after text",1);
			Browser.getBrowserInstance().delay(5);
			SuiteUtility.accessSuiteUtility().setCheckBox(itr, 0);
		}
		TLM.accessTLM().addReport("Clicking on Save Supported Formats button ", 1, "EQ", WebUtility.accessWebUtility().clickElement(get_WebeleElement()), 1);
		Testplan.accessTestplan().openTestplan("TP_A_1091");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		TLM.accessTLM().addReport("Light Level : Feature is being disabled ",1,"EQ",TestplanNew.accessTestplanNew().getCheckState("LightLevel") , 0);
		TLM.accessTLM().addReport("Mastering Display : Feature is being disabled ",1,"EQ",TestplanNew.accessTestplanNew().getCheckState("Mastering Display") , 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1091..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1091");
	}

	/*** This API is used to return all the Webelement of a feature check ***/
	public ArrayList<WebElement> getAllCheckboxesAfterText(String txt)
	{
		return (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+txt+"']//following::input[@type='checkbox'][1]"));

	}

	/*** This API is used to get Webelement of Bottom Button ***/
	public WebElement get_WebeleElement() {
		String xpath = "//input[@value='Save Changes']";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	/*** This API is used to check whether the particular Feature present or not ***/
	public int get_feature(String feature) {
		String Xpath = "//tr[@name='"+feature+"']";
		List<WebElement>list = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
		return list.size();
	}
}
