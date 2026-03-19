
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0079 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user can import section template"
				+ "Check that user can export section template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_E_0079, TP_E_0075");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_E_0079(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0079", 1);
		int flag =0;
		String filepath = "TP_E_0079_Section.xml";
		
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/";
		}
		String TestplanName = null;
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+filepath;
		
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Description");
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnButtonWithText("Import");
		
		TestplanOR.getElement("CHOOSE_FILES").sendKeys(FilePath);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("IMPORT_POPUP_BUTTON"));
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

		objBrowser.delay(1);
		WebElement newSection = objBrowser.getDriverInstance().findElement(By.xpath("//a[text()='TP_E_0079_Section']"));
		
		if(newSection.isDisplayed())
			flag =1;
		
		TLM.accessTLM().addReport("[ TP_E_0079 | TestCase ] VERIFICATION OF THE IMPORTED SECTION BEING ADDED", 1, "EQ", flag, 1);
		flag=0;
		
		WebUtilityNew.accessWebUtilityNew().clickElement(newSection);
		
		TestplanNew.accessTestplanNew().openTestPlanTab("Description");
		String summary = TestplanOR.getElement("TESTPLAN_DESCRIPTION_SUMMARY").getAttribute("value");
		System.out.println("Summary is " + summary);
		objBrowser.delay(1);
		objBrowser.getDriverInstance().switchTo().frame(0);
		String comments = TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").getText();
		System.out.println("Com2ments are " + comments);
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		
		
		if(summary.equals("Updated Summary. Underwriter One.") && comments.equals("Updated Comments. Underwriter One.")) 
			flag =1;
		
		
		TLM.accessTLM().addReport("[ TP_E_0079 | TestCase ] VERIFICATION OF THE VALUES SUMMARY AND COMMENTS IN IMPORTED SECTION.", 1, "EQ", flag, 1);
	
		//////////////		TP_A_0075 FOLLOWS
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0075", 1);
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Description");
		
		//WebElement exportbtn =TestplanNew.accessTestplanNew().getTestPlanActionElement("TP_E_0079_Section","export");
		
		TestplanNew.accessTestplanNew().clickOnSectionAction("TP_E_0079_Section","exporttp");
		
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		objBrowser.delay(1);
		//WebUtilityNew.accessWebUtilityNew().clickElement(exportbtn);
		
		for(String winHandle : objBrowser.getDriverInstance().getWindowHandles()){
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}

		String contents = objBrowser.getDriverInstance().getPageSource();
		
		flag =0;
		System.out.println(contents);
		if(contents.contains("TP_E_0079_Section") && contents.contains("Updated Summary. Underwriter One."))
			flag =1;
		
		TLM.accessTLM().addReport("[ TP_E_0075 | TestCase ] VERIFICATION OF THE SECTION BEING OPENED CORRECTLY IN NEW TAB ON EXPORT BTN CLICK.", 1, "EQ", flag, 1);
		
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			objBrowser.getDriverInstance().close();
		objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0079", 1);
		objBrowser.getDriverInstance().switchTo().defaultContent();
	}
}
