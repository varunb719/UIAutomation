package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1140 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that in 'PSE Video Flash', a new related setting has come 'Mark regions for all video frames for Baton Media Player', check in both Video quality and imgae quality sections.");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1140");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1140(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1150", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		/* Open Testplan */
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		/* open Video Quality */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/* Enable check of Dropout */
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		/* open Related Settings */
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		/* Validation 1: check 'Mark regions for all video frames for Baton Media Player is added' */
		WebElement Videoelems = SuiteUtility.accessSuiteUtility().getSpanElementText("Mark regions for all video frames for Baton Media Player");
		int flag = 0;
		if(Videoelems.isDisplayed()){
			flag = 1;
		}
		TLM.accessTLM().addReport("Mark regions for all video frames for Baton Media Player is added in Video Quality.", 1, "EQ", 1, flag);
		
		Testplan.accessTestplan().selectTestplanSection("Image Quality");
		/* Enable check of Dropout */
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		/* open Related Settings */
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		/* Validation 2: check 'Mark regions for all video frames for Baton Media Player is added' */
		WebElement Imageelem = SuiteUtility.accessSuiteUtility().getSpanElementText("Mark regions for all video frames for Baton Media Player");
		 flag = 0;
		 if(Imageelem.isDisplayed()){
			flag = 1;
		 }

		TLM.accessTLM().addReport("Mark regions for all video frames for Baton Media Player is added in Video Quality.", 1, "EQ", 1, flag);

}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1140.", 1);
	}
}
