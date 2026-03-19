package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0155 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the Pattern section is blank on test plan import if the check was enabled before import and the setting is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0155");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_J_0155(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0155.. ", 1);
		
		
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().importTestplan("TP_J_0155_Baton_6_5.xml");
		
		
		objBrowser.delay(3);
		Testplan.accessTestplan().openTestplan("TP_J_0155_Baton_6_5");

		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Data settings");
		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", we))
		{
			if(elem.getAttribute("nameofnode")!=null && elem.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia"))
			{
				for(WebElement ele : ElementParser.accessParser().getListOfElements("input", elem))
					if(ele.getAttribute("role")!=null  && ele.getAttribute("role").equals("checkbox") && ele.getAttribute("aria-checked")!= null && ele.getAttribute("aria-checked").equals("true"))
					{	flag++;
						break;
					}
			}
		}
		
		 we = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
			
			for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", we))
			{
				if(elem.getAttribute("nameofnode")!=null && elem.getAttribute("nameofnode").equals("Pattern"))
				{
					for(WebElement ele : ElementParser.accessParser().getListOfElements("input", elem))
					{	
						if(ele.getAttribute("type")!=null  && ele.getAttribute("type").equals("text") && ele.getText().equals(""))
						{	flag++;
							break;
						}
					}
				}
			}
			
			TLM.accessTLM().addReport("[TP_J_0155] VERIFICATION OF ANALYZE SIDE CAR CHECKBOX AND PATTERN TEXT BOX ", 1, "EQ", flag, 2);
		
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0155 ..... ", 1);
	}
}

