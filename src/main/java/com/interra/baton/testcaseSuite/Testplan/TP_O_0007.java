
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
public class TP_O_0007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that on clicking any of the container/audio/video format in the left pane shows two tab: view and edit.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0007");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_O_0007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",ElementParser.accessParser().processElementAsForm("CENTER_FORM")
						.getElementObj())) {
			if(elem.getText().equals("AAC Audio")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		{
			if(elem.getText().equals("Edit")){
					TLM.accessTLM().addReport("[ REPORT |TP_O_0007 ] : Edit button is present",1, "EQ",1, 1);
					break;
			}		
		}
		int flag = 0;
		TreeMap<String,List<String>> Map=new TreeMap<String,List<String>>();
		List<String> list=new ArrayList<String>();
		outer :for(WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		{
			Table objTable = new Table(elem);
			
			for(WebElement header : ElementParser.accessParser().getListOfElements("th",elem)){
				
				if(header.getText().equals("Synopsis") ||header.getText().equals("Enabled")||header.getText().equals("Severity")||
						header.getText().equals("Check Id")){
					flag++;
					TLM.accessTLM().addReport("[ REPORT |TP_O_0007 ] : Header "+header.getText() +" found",1, "EQ",1, 1);
					
				}
				if(flag==4){
					
					break outer;
				}
			}		
		}
		TLM.accessTLM().addReport("[ REPORT |TP_O_0007 ] : All the given headers found",1, "EQ",flag, 4);
	}
	
		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0007 ..... ",1); 
     }
}