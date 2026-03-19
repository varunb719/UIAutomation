package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1155 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that sensitivity for Horizontal line errors is properly dispalyed in Flat view.");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1155");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1155(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1150", 1);
		
		/* Copy Testplan */
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_1155");
		/* Open copied Testplan */
		Testplan.accessTestplan().openTestplan("TP_A_1155");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/* open Video Quality */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/* Enable check of Dropout */
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		/* Click on Configure Dropout Types */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Configure Dropout Types");
		/* Click on editing */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Editing");
		/* Click on Line Error */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Line Errors");
		/* Click on Horizontal Line Error */
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Horizontal Line Error']//preceding::input[@type='checkbox' and @data-dropouttype='HorizontalLineError']"));
		WebUtility.accessWebUtility().clickElement(el);
		
		// As discussed with PP - adding save button after changes in checks feature- BTN-49181 (Suspended)
				Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
				
		/* Click on flat view */
		TLM.accessTLM().addReport("Opening flat view for the test plan", 1, "EQ",1, 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW")));
		/* Click on expand All */
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL"));
		String bodycontents  = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();
		System.out.println(bodycontents);
		int flag = 0;
		if(bodycontents.contains("Sensitivity") && bodycontents.contains("is Medium")){
			flag=1;
		
		}
		TLM.accessTLM().addReport("Sensitivity is Medium.", 1, "EQ", 1, flag);

}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1150.", 1);
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1155");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
