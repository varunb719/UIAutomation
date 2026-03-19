
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0156 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int flag = 0;
	int rows, cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new button Add Audio Track layout is present in Audio settings of testplan settings and its working fine.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0156,TP_J_0171");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0156(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().testplanSettingsSection("Global Test Plan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		// Provide 1 if user need to put open add track layout popup from inside
		// test plan settings
		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Add Audio Track Layout");
		if(webelementpop!=null){
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0156] : Verify that a new button Add Audio Track layout is present in "
					+ "Audio settings of testplan settings and its working fine.",1, "EQ", 1, 1);
			for(WebElement eleminner: ElementParser.accessParser().getListOfElements("div", webelementpop))
			{
				if( eleminner.getAttribute("class") !=null && eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitButtonText")
					&& eleminner.getAttribute("data-dojo-attach-point") != null && eleminner.getAttribute("data-dojo-attach-point").equals("containerNode,textDirNode"))
					{
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown of audio track layout", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1:0, 1);
					break;
					}
			}
			// TP_J_171: Check that tracks 48,64 are added
			ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			WebElement wb = elementparser1.getElementObj();
			for(WebElement list: ElementParser.accessParser().getListOfElements("td",wb))
			{
				if(list.getText().equals("48") || list.getText().equals("64") )
				{
					TLM.accessTLM().addReport("Report|Testcase]: Track found:"+list.getText(), 1, "EQ", 1, 1);
					flag++;
				}
				if(flag==2)
					break;
			}
			TLM.accessTLM().addReport("Report|Testcase]: 48 and 64 tracks are added in track layout", 1, "EQ", flag, 2);
				}
			
			else{
			TLM.accessTLM().addReport(
					" [ REPORT | TP_J_0156] : Verify that a new button Add Audio Track layout is present in Audio settings of testplan settings and its working fine..",
					1, "EQ", 0, 1);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
		// Provide 1 if user need to put open add track layout popup from inside
		// test plan settings
		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(0);
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Add Audio Track Layout");
		if(webelementpop!=null){
			TLM.accessTLM().addReport(
					" [ REPORT | TP_J_0156] : Verify that a new button Add Audio Track layout is present in Audio settings of testplan settings and its working fine..",
					1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport(
					" [ REPORT | TP_J_0156] : Verify that a new button Add Audio Track layout is present in Audio settings of testplan settings and its working fine..",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0156 ..... ", 1);
	}
}