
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
public class TP_I_0006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton does not import any of the test plans unless all the test plan has 0 error.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0006");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0006 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/";
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		List<String> testplanlist= new ArrayList<String>(); 
		for (WebElement Elem :ElementParser.accessParser().getListOfElements("input", webelementpop)){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles") ){	
					if(Elem.getAttribute("accept").equals(".zip, .xml, .tpml")){
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0006 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",1,1);
						String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ PathafterQuadPathForTestPlan+"InvalidTestplan.xml";
						if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
							FilePath = FilePath.replace("/", "\\");
		    			}
						Elem.sendKeys(FilePath);
						Browser.getBrowserInstance().delay(1);
						break;
					}
					else{
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0006 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",0,1);
						break;
					}
					
				}
			}
		for(WebElement elem :List1){
			if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
				elem.click();
				break;
			}	
		} 
		Browser.getBrowserInstance().delay(3);
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem :List1){	
			System.out.println(Elem.getText());
			if(Elem.getText().contains("InvalidTestplan( 1 errors 0 warnings 0 license warnings)")){
				Elem.click();
				TLM.accessTLM().addReport(" [ REPORT | TP_I_0006 ] : Imported testplan successfully",1, "EQ",1, 1);
				}}
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		int flag=0;
		List1 = ElementParser.accessParser().getListOfElements("div", webelementpop);
		for (WebElement Elem :List1){	
			System.out.println("Pop up"+Elem.getText());
			if(Elem.getText().equals("InvalidTestplan could not be imported")){
				flag+=1;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_I_0006 ] : Does not import any of the test plans unless all the test plan has 0 error. ",1, "EQ",flag == 1 ? 1 : 0,1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0006 ..... ",1); 
		
     }
}