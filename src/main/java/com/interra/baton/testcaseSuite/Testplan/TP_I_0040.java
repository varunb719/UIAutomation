package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0040 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new Field package bitrate� has been added in the criteria section of Video Quality,is disabled Video Description and all Video Format specific formats with a help icon displaying the information about the same when User Imports a new Test Plan..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0040");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_I_0040(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0040", 1);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_I_0040");
		Testplan.accessTestplan().openTestplan("TP_I_0040");
		//Add new section
		Testplan.accessTestplan().addSection("Video", "Quality", "Video Quality", "Video Quality_1", "Add Section");
		//Add new criteria
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		Browser.getBrowserInstance().setAPIStepMark(1);

		Testplan.accessTestplan().createNewCriteria("Video Quality_1", data);
		
		/* Validate m3u8 feature is added and disabled*/
//		WebElement elem1=ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING").getElementObj();
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
		int flag=0;
		outer:for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", elem1))
		{
			if(ele.getText().contains("Package Bitrate"))
			{
				TLM.accessTLM().addReport("[Report|Testcase]: Package Bitrate Field is added", 1);
		
		for(WebElement e2: ElementParser.accessParser().getListOfElements("ALL", ele))
		{
			if( flag==1 && e2.getTagName().equals("table") && e2.getAttribute("aria-disabled") != null && e2.getAttribute("aria-disabled").equals("true") && e2.getAttribute("role") != null && e2.getAttribute("role").equals("listbox"))
			   {
				flag++;
				TLM.accessTLM().addReport("[Report|Testcase]: Package Bitrate Field is disabled", 1);
				break outer;
			}
			
//			else if(e2.getTagName().equals("img") && e2.getAttribute("src").contains("about.png"))
			else if(e2.getTagName().equals("div") && e2.getAttribute("id").contains("helpIcon"))
			 {
				 TLM.accessTLM().addReport("[Report|Testcase]: Info icon is present", 1);
				 flag++;
			 }
			
			 
		}		
			
			}
		}
		TLM.accessTLM().addReport("Report|Testcase] : All conditions validated", 1, "EQ", flag, 2);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_I_0040.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0040");
	}

}



