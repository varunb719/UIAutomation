package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_J_0176 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify dropdown with values  fatal is added under conformance check in testplan setting page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0176");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_J_0176(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0176",1);
	
//		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
//		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
//		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
//		
//		
//		int flag =0;
//		ElementParser epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
//		for(WebElement we : ElementParser.accessParser().getListOfElements("td", epo.getElementObj()))
//		{
//			System.out.println(we.getText());
//			if(we.getAttribute("id").equals("ApplyFormatSpecificsectiontoallessence"))
//			{System.out.println("ID found");		
//				for(WebElement elem: ElementParser.accessParser().getListOfElements("input", we))
//				{	
//					if(elem.getAttribute("type")!= null && elem.getAttribute("type").equals("checkbox") && (!elem.isEnabled()))
//					{	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Checkbox verified as disabled.", 1, "EQ", 1, 1);
//						flag =1;
//						break;
//					}	
//				}
//				break;
//			}				
//		}
//		
//		if(flag == 0)
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The checkbox couldnt be verified. ", 1, "EQ", 0, 1);
//		
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Conformance Checks settings");
		
		ElementParser epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(epo.getElementObj(), "Conformance Checks", "CheckBox","ON", "Forward", 1);
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", epo.getElementObj()))
		{
			if(elem.getAttribute("value")!= null && elem.getAttribute("value").equals("custom"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		int flag=0;
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(epo.getElementObj(), "Custom", "CheckBox","ON", "Forward", 1);
		//dropdown becomes visible
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(epo.getElementObj(), "Custom", "EditDropdown","10", "Forward", 1);
		epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", epo.getElementObj()))
			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("enable"))
			{		WebUtility.accessWebUtility().clickElement(elem);
					break;
			}
		
		String temp= "";
		
		epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		Select severitysel = null;		
		outer:
		for(WebElement elem : ElementParser.accessParser().getListOfElements("select", epo.getElementObj()))
		{
			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("severity"))
			{	
				for(WebElement option1 : ElementParser.accessParser().getListOfElements("option", elem))
				{
					if(option1.getText()!= null &&( option1.getText().equals("Fatal")  || option1.getText().equals("Warning") || option1.getText().equals("Serious") ))
					{	temp = temp + option1.getText() + ", ";
						flag ++;
						if(flag == 3)
							break outer;
					}
				}
			}
		}
		
		if(flag == 3)
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The values verified in the dropdown for severity. Values found: " + temp, 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The values couldnt be verified in the dropdown for severity. Values found: " + temp, 1, "EQ", 0, 1);
		}
		
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_J_0176 ] : Clean state execution initiated for TP_J_0176. Nothing to do. ",1); 
	
		
	  }
}