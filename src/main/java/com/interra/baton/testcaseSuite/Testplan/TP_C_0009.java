package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.TreeMap;
import java.util.Vector;
public class TP_C_0009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that Baton shows the check box of supported format in disabled if user logged in Baton with user credentials...");
		attributeMap.put("JIRA_ID", "BTN-22090");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0009");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_C_0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);	
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
//		Copy any built in testplan
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(!Testplan.accessTestplan().isTestplanExists("Copied TestPlan")){
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
			TLM.accessTLM().addReport(" [ REPORT | TP_C_0009 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Supported Formats",1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		WebElement wb = elementparser.getElementObj();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats").getElementObj())) {
		   if(spanObj.getText().trim().equals("Elementary Image Formats")||spanObj.getText().trim().equals("Elementary Text Formats")||spanObj.getText().trim().equals("Elementary Audio Formats")||
		    	    			spanObj.getText().trim().equals("Elementary Video Formats")){
		    	    				spanObj.click(); 
		    			}
		    		}
		for(WebElement elem1 :ElementParser.accessParser().getListOfElements("input",wb)){
		    if(elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("checkbox")){
					   if(elem1.isEnabled()!=true){
						   TLM.accessTLM().addReport(" [ REPORT | TP_C_0009 ] :  checbox is disabled for"+elem1.getAttribute("name"),1, "EQ",0, 1);
						   return;
					   }
				   }
			   }
		TLM.accessTLM().addReport(" [ REPORT | TP_C_0009 ] :shows the check box of supported format is enabled if user logged in Baton with planner credentials",1, "EQ",1, 1);
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser.getElementObj();
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null &&Elem.getAttribute("value").equals("Save Changes")){
				TLM.accessTLM().addReport(" [ REPORT | TP_C_0009 ] : Save Supported Formats button is existed with planner credentials",1, "EQ",1, 1);
				   return;  
					   }
				    }
	 TLM.accessTLM().addReport(" [ REPORT | TP_C_0009 ] : Save Supported Formats button is not  existed with planner credentials",1, "EQ",0, 1);	  
		   }
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		  
		  
		  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0009 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}