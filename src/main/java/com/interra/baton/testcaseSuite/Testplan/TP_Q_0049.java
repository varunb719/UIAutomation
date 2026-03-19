
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0049 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the info tool tip in Bitrate criteria is modified to specify VAST container also.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0049");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0049(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0049", 1);
		int flag =0;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().addSection("Video", "Quality", "Video Quality", "VQ1", "Add Section");
		
		
		this.editDescriptionAndMap("Video","VQ1");
		TLM.accessTLM().addReport("Clicking on add criteria button", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("CREATENEWCRITERA")),1);
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().howerOnAboutIconAfterText("Package Bitrate");
		flag = 0;
//		flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("or VAST or both are selected in Container.");
//		flag+= SuiteUtility.accessSuiteUtility().verifyToolTipText("This setting is applicable only if either MPEG-2 Transport");
		flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("This setting is applicable only if either MPEG-2 Transport in Container\nor VAST in Packages or both are selected.");
		
		TLM.accessTLM().addReport("TP_Q_0049 : VERIFICATION OF TOOLTIP TEXT", 1, "EQ", flag, 1);		
	}
	public void editDescriptionAndMap(String parent, String section){
		
		this.selectTestplanSection(parent, section);
		String xpath = "//td[normalize-space(text())='"+section+"']";
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		Browser.getBrowserInstance().delay(1);
		
		xpath = "//div[@name='"+section+"' and @title='Edit description and map']";
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				
	}
	
	public void selectTestplanSection(String sectionParent, String section){
    	/***************************************************************************
    	 * <This API is used to select section of a testplan.>
    	 * Parameter :  String section = "Video Quality";
    	 * Calling : Testplan.accessTestplan().selectTestplanSection("Video Quality");
    	 **************************************************************************/
    	Browser.getBrowserInstance().objTLM.addReport("ALB [Testplan::selectTestplanSection] : used to select section of a testplan.", 1);
    	/**  Select Test Plan Tab. */

    	try{
    	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("TESTPLAN_LISTOFTABS").findElement(By.xpath("//span[contains(text(),'"+ sectionParent+"')]")));
    	
    	Browser.getBrowserInstance().delay(1);
    	//click on the section
    	TLM.accessTLM().addReport("Click on section: " + section, 1, "EQ", 1, 
    	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("TESTPLAN_SECTION").findElement(By.xpath("//td[contains(text(),'"+ section+"')]")))
    	);
    	
    	
    	}catch(Exception e)
    	{
    		TLM.accessTLM().addReport("Exception caught in SELECT TESTPLAN SECTON" + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
    	}
    }
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0049", 1);
	}
}
