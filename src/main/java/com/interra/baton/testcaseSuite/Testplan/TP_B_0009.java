package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
public class TP_B_0009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can schedule any stream with versioned test plan. "
				+ "Verify that the Test plan version name is same in the Recent Task page  as the version name given while creating a Test plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_B_0009, TP_B_0022");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0009 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().importTestplan("AllFormatTP_3_Versions.xml");
		int flag=0;
		
		objBrowser.delay(3);
				
		//schedule file
	
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MXF";
		String TestPlan = "AllFormatTP_3_Versions";
		String Priority= "Normal";
		String Version = "2";
		Folders.accessFolders().scheduleTaskWithVersion(Path, TestPlan, Priority, Version);		
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		//verify
		objBrowser.delay(3);
		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		WebElement we = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		for(WebElement elem: ElementParser.accessParser().getListOfElements("tr", we))
		{
			if(elem.getText().contains("AllFormatTP_3_Versions (version 2)") && elem.getText().contains("10 minutes.mxf"))
			{	flag++;
				break;
			}
		}
		
		
		TLM.accessTLM().addReport("[ REPORT | TP_B_0009 ] :  VERIFICATION OF SCHEDULING OF FILE WITH MULTIPLE VERSION TEST PLAN. ",1, "EQ",flag, 1);

		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
	
		flag=0;
		for(WebElement elem: ElementParser.accessParser().getListOfElements("td", we))
		{
			if(elem.getText().contains("AllFormatTP_3_Versions (version 2)"))
			{	
				actions.moveToElement(elem).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				System.out.println(tooltip);
				if(tooltip.equalsIgnoreCase("AllFormatTP_3_Versions [2 (b)]"))
					flag=1;
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | TP_B_0022 ] :  VERIFICATION OF SCHEDULING OF TOOLTIP OF SCHEDULED FILE WITH MULTIPLE VERSION TEST PLAN. ",1, "EQ",flag, 1);
			
		
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0009 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AllFormatTP_3_Versions");
}
	  
	  
}