package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0011 {

	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that the user is able to import test plans with planner credentials..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0011");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0011 (Browser browser) {
		objBrowser = browser;
		
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/** step 0 : login through planner credentials*/
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\DefaultTestPlan\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/DefaultTestPlan/";
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		Testplan.accessTestplan().gotoTestplanPage();
		/** step 1 : going to import after login through planner */
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :ElementParser.accessParser().getListOfElements("input", webelementpop)){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles") ){	
					if(Elem.getAttribute("accept").equals(".zip, .xml, .tpml")){
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0011 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",1,1);
						String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+"AllFormatTestPlan.xml";
						if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
							FilePath = FilePath.replace("/", "\\");
		    			}
						Elem.sendKeys(FilePath);
						Browser.getBrowserInstance().delay(1);
						break;
					}
					else{
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0011 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",0,1);
						break;
					}
					
				}
			}
		for(WebElement elem :List1){
			if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | TP_I_0011 ] :  click on import button",1, "EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0,1);
				break;
			}	
		} 
		Browser.getBrowserInstance().delay(8);
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem :List1){	
			if(Elem.getText().contains("AllFormatTestPlan (0 errors 1 warnings 0 license warnings)")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported testplan successfully",1, "EQ",1, 1);
				}}
		Browser.getBrowserInstance().delay(2);
		for (WebElement Elem1 :List1){	
			if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
				break;
			}
		}
		/** step 2 : checking either testplan is existed or not.*/
		if(Testplan.accessTestplan().isTestplanExists("AllFormatTestPlan")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : AllFormatTestPlan is imported successfully...",1, "EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : AllFormatTestPlan is imported successfully...",1, "EQ",0,1);
		}
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0011 ..... ",1);
		/**step3 : login through admin */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/**step4 : now deleting the imported testplan */
     	Object object = null;
		Vector para = new Vector();
		para.addElement("AllFormatTestPlan");
		try {
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......", 1, "EQ",
						1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......", 1, "EQ",
						0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
     }
}