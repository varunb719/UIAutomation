
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_A_0378 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can specify Multiple severity for drop out.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0378");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0378(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0378", 1);
		int flag =0;
		String content= null;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
			
		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		
		//working on value setting for first set
		
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Serious']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Warning']")));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='more than']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='between']")));
		restrictions.clear();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		ArrayList<WebElement> minvalues = (ArrayList<WebElement>) restrictions.get(0).findElements(By.xpath("//input[@name='Duration']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(0), "0");
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(1), "67");
		
/////////////////////////////
		//working on 2nd set of values
		
		minvalues.clear();
		
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		restrictions = null;
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Warning']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Serious']")));
		minvalues = null;
		minvalues = (ArrayList<WebElement>) restrictions.get(0).findElements(By.xpath("//input[@name='Duration']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(0), "68");
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(1), "167");
		
//		//working on 3rd pane
		
		
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		restrictions = null;
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Serious']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Fatal']")));
	
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='between']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='more than']")));
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		minvalues = null;
		minvalues = (ArrayList<WebElement>) restrictions.get(0).findElements(By.xpath("//input[@name='Duration']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(0), "167");
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		if(restrictions.size()==3)
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF 3 RESTRICTIONS BEING PRESENT. ", 1, "EQ", flag, 1);
		objBrowser.delay(1);
		//deleting a restriction and then checking back on it
		WebElement delete = TestplanOR.getElement("THIRD_PANE").findElement(By.xpath("//div[@title='Delete']"));
		TLM.accessTLM().addReport("Clicking on delete button for restriction", 1, "EQ",  WebUtilityNew.accessWebUtilityNew().clickElement(delete), 1);
		
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		if(restrictions.size()==2)
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF 2 RESTRICTIONS BEING PRESENT AFTER DELETION. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0378", 1);
		
	}
}
