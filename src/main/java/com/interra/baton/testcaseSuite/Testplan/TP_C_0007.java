package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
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
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_C_0007 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that Baton shows the check box of supported format in disabled if user logged in Baton with user credentials...");
		attributeMap.put("JIRA_ID", "BTN-22090,	BTN-26763");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0007");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_C_0007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		//TODO IMPORT Global Test Plan
		//Copy any built in testplan
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");		
		if(!Testplan.accessTestplan().isTestplanExists("Copied TestPlan")){
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("Copied TestPlan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Supported Formats",1);
		
		
		WebElement wb1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@widgetid='formatsContent']"));
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("ALL",wb1)) {
			String formatName = null;
		    if(spanObj.getText().trim().equals("Elementary Image Formats")||spanObj.getText().trim().equals("Elementary Text Formats")||spanObj.getText().trim().equals("Elementary Audio Formats")||
    	    			spanObj.getText().trim().equals("Elementary Video Formats")){
		    	formatName = spanObj.getText();
		    	System.out.println(formatName);
//		    	if(ElementParser.accessParser().getParentElement(spanObj).getAttribute("aria-pressed").equals("false")){
		    		spanObj.click();
//		    	}
		    	Browser.getBrowserInstance().delay(1);
		    	String Xpath = "//table[@type='"+formatName+"']";
		    	WebElement wbelem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		    	for(WebElement elem1 :wbelem.findElements(By.tagName("input"))){
				    if(elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("checkbox")){
					   if(elem1.isEnabled()!=false){
						   TLM.accessTLM().addReport(" [ REPORT | TP_C_0007 ] :  checbox is enabled for"+elem1.getAttribute("name"),1, "EQ",0, 1);
//						   return;
					   }
					   else{
						   TLM.accessTLM().addReport(" [ REPORT | TP_C_0007 ] :  checbox is enabled for"+elem1.getAttribute("name"),1, "EQ",1, 1);
					   }
				   }
			   }
		    }
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_C_0007 ] :shows the check box of supported format in disabled if user logged in Baton with user credentials",1, "EQ",1, 1);
		WebElement wb= ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj();
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null &&Elem.getAttribute("value").equals("Save Supported Formats")){
				TLM.accessTLM().addReport(" [ REPORT | TP_C_0007 ] : Save Supported Formats button is existed with user credentials",1, "EQ",0, 1);
				   return;  
					   }
				    }
	 TLM.accessTLM().addReport(" [ REPORT | TP_C_0007 ] : Save Supported Formats button is not  existed with user credentials",1, "EQ",1, 1);	  
		   }
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0007 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}