
package com.interra.baton.testcaseSuite.Testplan;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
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
public class TP_I_0004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the application  allow the user to import a test plan only in *.xml or *.tpml.");
		attributeMap.put("JIRA_ID", "BTN-27886");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_I_0004");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/*
		 *  for  ipmorting xml 
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		
		Object object = null ;
		Vector para = new Vector();
		para.addElement("AllFormatTestPlan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
		Browser.getBrowserInstance().delay(5);
		Object object1 = null ;
		Vector para1 = new Vector();
		para1.addElement("AllFormatTestPlan1");
		try{
			object1 = AdminBaton.execute("Planner.TestPlans.remove", para1);
			if(object1.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
	   
		String  PathafterQuadPathForTestPlan = null;
		String  PathTPML = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\DefaultTestPlan\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/DefaultTestPlan/";
		}
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathTPML = "batonDump\\Testplan\\";
			
		}
		else{
			PathTPML = "batonDump/Testplan/";
		}
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = PathafterQuadPathForTestPlan.replace("/", "\\");
		}
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathTPML = PathTPML.replace("/", "\\");
		}
		this.importing_testplan(PathafterQuadPathForTestPlan+"AllFormatTestPlan.xml", "AllFormatTestPlan");
		this.importing_testplan(PathTPML+"AllFormatTestPlan1.tpml", "AllFormatTestPlan1");
		   	
	}
	
	public void  importing_testplan(String filepath,String Testplanname){
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :ElementParser.accessParser().getListOfElements("input", webelementpop)){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles") ){	
					if(Elem.getAttribute("accept").equals(".zip, .xml, .tpml")){
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0004 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",1,1);
						String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+filepath;
						Elem.sendKeys(FilePath);
						Browser.getBrowserInstance().delay(1);
						break;
					}
					else{
						TLM.accessTLM().addReport(" [ REPORT | TP_I_0004 ] :  Only .zip, .xml, .tpml value is accepted",1, "EQ",0,1);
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
		Browser.getBrowserInstance().delay(8);
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem :List1){	
			System.out.println(Elem.getText());
			if(Elem.getText().contains("(0 errors 1 warnings 0 license warnings)")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported testplan successfully",1, "EQ",1, 1);
				}}
		Browser.getBrowserInstance().delay(2);
		for (WebElement Elem1 :List1){	
			if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
				System.out.println(Elem1.getText());
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
				break;
			}
		}
		
		if(Testplan.accessTestplan().isTestplanExists(Testplanname)){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : AllFormatTestPlan is imported successfully...",1, "EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : AllFormatTestPlan is imported successfully...",1, "EQ",0,1);
		}
		ArrayList<String> array = new ArrayList<String>();
		array.add(Testplanname);
    	Testplan.accessTestplan().deleteTestplan(array,"OK");
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0004 ..... ",1); 	
     }
}