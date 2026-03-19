package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0203 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify new interface for testplan level is shown with Override Audio Level section");
		attributeMap.put("JIRA_ID", "BTN-34246");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0203");
		attributeMap.put("SVN_REVISION","92698");	
	}
	public TP_J_0203(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0203", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0203");
		Testplan.accessTestplan().openTestplan("TP_J_0203");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("0 (Only Eyeball)");
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Audio Level:')]"));;
		TLM.accessTLM().addReport("[Report] : Audio Level is being disabled ",1, "EQ", ele.isDisplayed()?1:0, 0);


//
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
//		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("3 (Full Decoding)");
//
//		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//
//
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);

		////		String color = driver.findElement(By.xpath("xpath_value")).getCssValue("color");
		////		System.out.println(color);
		////		String hex = Color.fromString(color).asHex();
		////		System.out.println(hex);
		//		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='sliderbutton_red round']"));
		//		String color = ele.getCssValue("border-color");
		//		System.out.println(Color.fromString(color).asHex());
		//		System.out.println(Color.fromString(color).asRgba());
		//		
		//		System.out.println(ele.getCssValue(""));
		//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct message is displayed.{ Error: Invalid element 'testplan' found.  Document root tag must be instructions }  ", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0203 ..... ",1); 	
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0203");
	}
}