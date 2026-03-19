package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0170 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that by default, the setting Apply format specific section to all essences is disabled in fresh install.>");
		attributeMap.put("JIRA_ID", "BTN-21810 + BTN-30060");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0170");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_J_0170(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_J_0170 ", 1);
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		int flag = 1 ;
		Outter : for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("Apply Format Specific section to all essence")) {
				for(WebElement eleinner: ElementParser.accessParser().getListOfElements("input", ele))
				{
					if(eleinner.getAttribute("type") != null && eleinner.getAttribute("type").equals("checkbox") && eleinner.getAttribute("aria-disabled")!=null && eleinner.getAttribute("aria-disabled").equals("true"))
					{
						flag = 0;
						break Outter;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[ REPORT | TP_J_0170 ] :Verify that the setting Apply format specific section is disabled by default", 1, "EQ", flag, 0);
		
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0170", 1);
		}
}
