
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


public class TP_A_0371 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can specify multiple severities in Back ground noise.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0371");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0371(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0371", 1);
		int flag =0;
		String content= null;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Background Noise");
		
		
		//clicking on add button 2 times for 3 total restrictions on which we have to do editing		
		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Serious']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Warning']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='more than']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='between']")));
		
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		ArrayList<WebElement> minvalues = (ArrayList<WebElement>) restrictions.get(0).findElements(By.xpath("//input[@name='Minimum Duration']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(0), "0");
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(1), "15");
		
		//2nd set
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		restrictions = null;
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Warning']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Serious']")));
		minvalues.clear();
		minvalues = (ArrayList<WebElement>) restrictions.get(0).findElements(By.xpath("//input[@name='Minimum Duration']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(0), "15");
		WebUtilityNew.accessWebUtilityNew().setElementText(minvalues.get(1), "25");
				
		
		//working on 3rd pane
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		restrictions = null;
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='between']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='more than']")));
		minvalues.clear();
		restrictions.clear();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		WebUtilityNew.accessWebUtilityNew().clickElement(restrictions.get(0).findElement(By.xpath("//span[text()='Serious']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALERT_MENU_POPUP").findElement(By.xpath("//td[text()='Fatal']")));
		WebUtilityNew.accessWebUtilityNew().setElementText(restrictions.get(0).findElement(By.xpath("//input[@name='Minimum Duration']")),"25");
		
		
		
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Background Noise");
		
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		if(restrictions.size()==3)
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF 3 RESTRICTIONS BEING PRESENT. ", 1, "EQ", flag, 1);
		
		//deleting a restriction and then checking back on it
		objBrowser.delay(1);
		WebElement delete = TestplanOR.getElement("THIRD_PANE").findElement(By.xpath("//div[@title='Delete']"));
		TLM.accessTLM().addReport("Clicking on delete button for restriction", 1, "EQ",  WebUtilityNew.accessWebUtilityNew().clickElement(delete), 1);
		
		
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Navigator.navigateTo("TASKS");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Background Noise");
		flag=0;
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		if(restrictions.size()==2)
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF 2 RESTRICTIONS BEING PRESENT AFTER DELETION. ", 1, "EQ", flag, 1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0371", 1);
		
	}
}
