
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user is able to import multiple test plans maximum upto 5 at a time.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_I_0001");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0001 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		String PathafterQuadPathForTestPlan = null;
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();		
		List<String> List2 = new ArrayList<String>();
		List2.add("Audio Test Plan.xml");
		List2.add("Advanced Systems Format (ASF) Test Plan.xml");
		List2.add("Allchecks_enabled_globaltestplan.xml");
		List2.add("AllFormatTestPlan.xml");
		List2.add("Data Test Plan.xml");
		List2.add("LXF Test Plan.xml");
		int flag=0;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\DefaultTestPlan\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/DefaultTestPlan/";
		}
		
		for(String testplan : List2){
			flag+=1;
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
			for (WebElement Elem :ElementParser.accessParser().getListOfElements("input", webelementpop)){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles") && Elem.isDisplayed()){	
					String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+testplan;	
					if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
						FilePath = FilePath.replace("/", "\\");
	    			}
					try{
						Elem.sendKeys(FilePath);
					}catch(Exception e){
						if(flag==6){
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that the user is able to import multiple test plans maximum upto 5 at a time",1, "EQ",1, 1);
							return;
							}
					}
					if(flag==6 && !TestplanOR.getDisplayedElement("CHOOSE_FILES_9_0").isEnabled())
					{	
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that the user is able to import multiple test plans maximum upto 5 at a time",1, "EQ",1, 1);
						return;
					}
						
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that the user is able to import multiple test plans maximum upto 5 at a time",1, "EQ",0, 1); 
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0001 ..... ",1); 
     }
}