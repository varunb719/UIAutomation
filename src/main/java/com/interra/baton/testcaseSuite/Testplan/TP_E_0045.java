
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


public class TP_E_0045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton enable checks of all the features  if user enable  check in Edit tab of any Sample Section in Shared section."
				+ "Verify that Baton disable checks of all the features if user disable  check in Edit tab of any Sample Section in Shared section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_E_0045, TP_E_0046");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_E_0045(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0045", 1);
		int flag =0;

		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Independent");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Description");
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAMPLE_SECTION"));
		TestplanNew.accessTestplanNew().openTestPlanTab("Edit");

		//selecting the name of the 
		TestplanNew.accessTestplanNew().setCheckboxWithName("AllCheck",1);
		
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'checkbox')]//input")))
		{	if(!elem.isSelected())
				flag++;
		}
		
		TLM.accessTLM().addReport("[ TP_E_0045 | TestCase ] VERIFICATION OF ALL CHECKS BEING SELECTED", 1, "EQ", flag, 0);		
	
		TestplanNew.accessTestplanNew().setCheckboxWithName("AllCheck",0);
		flag=0;
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'checkbox')]//input")))
		{	if(elem.isSelected())
				flag++;
		}
		
		TLM.accessTLM().addReport("[ TP_E_0044 | TestCase ] VERIFICATION OF ALL CHECKS NOT BEING SELECTED", 1, "EQ", flag, 0);		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0045", 1);
	
	}
}
