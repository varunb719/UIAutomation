package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the look and feel of the edit tab of any section template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0048");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_E_0048(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0048", 1);
		int flag =0;

		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Description");
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAMPLE_SECTION"));
		TestplanNew.accessTestplanNew().openTestPlanTab("Edit");
		WebElement featureHeader = TestplanOR.getDisplayedElement("SECOND_PANE").findElement(By.xpath("//th[text()='Feature']"));
		if(TestplanOR.getDisplayedElement("SECOND_PANE").getText().contains("Feature\n Log\n Check"))
			flag++;
		
		TLM.accessTLM().addReport("[ TP_E_0048 | TestCase ] VERIFICATION OF TABLE HEADERS AS PER TP ARCHITECTURE ", 1, "EQ", flag, 1);
		flag=0;
		
		//verification of opening up of restriction pane on clicking on check for feature.
		
		
		TestplanNew.accessTestplanNew().setCheckForFeature("Audio Channels");
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		if(thirdpane.getText().contains("Audio Channel Change detected") && thirdpane.getText().contains("Audio Channels"))
				flag++;
			
		TLM.accessTLM().addReport("[ TP_E_0048 | TestCase ] VERIFICATION OF RESTRICTION PANE OPENING UP ON CLICKING CHECK OF A FEATURE", 1, "EQ", flag, 1);		
	
		flag =0;
		if(TestplanOR.getDisplayedElement("SAVE_CHANGES_SECTION").isEnabled())
			flag=1;
		
		TLM.accessTLM().addReport("[ TP_E_0044 | TestCase ] VERIFICATION OF SAVE CHANGES BUTTON ", 1, "EQ", flag, 1);		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0048", 1);
		
	}
}
