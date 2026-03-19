package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_J_0221 {
	public HashMap<String, String> attributeMap = null;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENERIO", "Verify that on fersh installation, in combination checks option to select Audio track/program is available in advanced settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("SVN_REVISION", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_J_0221");
	}

	public TP_J_0221(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/**********************/
	/** Execute Test Case */
	/**********************/
	public final void executeTestcase(){
		int flag = 0;
		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Black Frames","Silence");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ADVANCED_SETTING_BUTTON"));

		WebElement el = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("All Tracks");
		if(el.isSelected())
			flag++;
		
		TLM.accessTLM().addReport("The value all tracks has been selected amongst the radio buttons", 1, "EQ", 1, flag);
		
		flag = 0;
		el = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Custom Tracks");
		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		
		
		el = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Audio Track Id");
		if(el.getAttribute("value").equals("1"))
			flag++;
			
			
		el = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Audio Program Id");
		if(el.getAttribute("value").equals("1"))
			flag++;
		
		TLM.accessTLM().addReport("Verification of the edit fiedls for Audio track/program ID ", 1, "EQ", 2, flag
				);
	}

	/*********************
	 ** Clean the State **
	 *********************/
	public final void cleanState() {
		
	}
}