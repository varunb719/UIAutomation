package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_1113 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that setting of black level is in disable mode in related settings of Black frames");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1113,TP_A_1114");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1113(Browser browser) {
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
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video and Image settings");
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Black Level");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Black Level", 2);
		//verify all the values in the dropdown for all available list items.
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		for(int i =8; i<16; i++)
		{
		if(popup.findElements(By.xpath(".//td[text()='" + i + " bits']")).size()>0)
			flag++;
		}
		TLM.accessTLM().addReport("TP_A_1114 Verification of all the audio bits list items ", 1, "EQ", 8, flag);
		
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("10 bits");
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Black Level");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Black Level", 3);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("12 bits");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		popup = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='BlackLevelSettings']"));
		
		flag = 0;
		if(popup.getText().contains("10 bits") && popup.getText().contains("12 bits"))
			flag = 1;
		
		
		TLM.accessTLM().addReport("TP_A_1114 Verification of saving of values 8 and 10 bits for black levels.", 1, "EQ", 1, flag);
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		TestplanNew.accessTestplanNew().setCheckForFeature("Black Frames");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		flag = 0;
		//check all these elements
		Browser.getBrowserInstance().delay(3);
		WebElement el =TestplanNew.accessTestplanNew().getRestrictionElementByName("excludeInQualityChecks");
		if(el.getAttribute("aria-disabled").equals("true"))
			flag++;
		
		el = TestplanNew.accessTestplanNew().getRestrictionElementByName("MinimumDuration");
		if(el.getAttribute("aria-disabled").equals("true"))
			flag++;
		
		el =TestplanNew.accessTestplanNew().getRestrictionElementByComponentName("BlackLevelSettings").findElement(By.xpath("./div[1]"));
		if(el.getAttribute("class").contains("dijitDisabled"))
			flag++;
		
		el =TestplanNew.accessTestplanNew().getRestrictionElementByComponentName("Sensitivity").findElement(By.xpath("./table[1]"));
		if(el.getAttribute("class").contains("dijitDisabled"))
			flag++;

		
		TLM.accessTLM().addReport("TP_A_1113 VALIDATION OF ALL OPTIONS COMING UP AS DISABLED IN RELATED SETTINGS FOR BLACK FRAMES", 1, "EQ", flag,4);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1113", 1);
		
	}
}
