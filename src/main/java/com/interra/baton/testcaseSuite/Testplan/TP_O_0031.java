
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_O_0031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that on fresh installation a new conformance check 'Video format found in MP4 is not allowed' has been added with check id as 1611.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_O_0031");
		attributeMap.put("SVN_REVISION","74997");	
	}
	public TP_O_0031(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0031", 1);
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().gotoConformanceChecks();
		
		
		ElementParser parser5 = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement wb5 = parser5.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", wb5)){
			if(elem.getAttribute("value").equals("50")){
				elem.click();
				break;
				
			}
		}
			ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb= elementparser1.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)){
			System.out.println(elem.getText());
			if(elem.getText().equals("QuickTime")){
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		elementparser1=ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		wb= elementparser1.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null,"Edit");
		
		elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser1.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)){
			System.out.println(elem.getText());
			if(elem.getAttribute("checkid")!=null && elem.getAttribute("checkid").equals("1611")){
				
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		
	}

		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0031 ..... ",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
     }
}