
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_L_0012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a user with User rights can not upload, publish and delete a test image.>");
		attributeMap.put("JIRA_ID", "BTN-25153");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_L_0012");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_L_0012(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
	//	String filepath="/batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		String filepath=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
			
		}
		else{
			filepath = "batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		}
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Tom_AllQualityErr64"); 
		FileDetails.put("Test Images", innermap);
        Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
    	Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Images");
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		int flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "div",wb)) {
		   if(elem.getAttribute("title").equals("Delete") && elem.getAttribute("class").equals("delIcon")){
			   flag+=1;
			   TLM.accessTLM().addReport(" [ REPORT | TP_L_0012 ] : User can not delete test images ",1,"EQ",0, 1);
			   break;
		   }
		   
		}		
		if(flag==0){
			TLM.accessTLM().addReport(" [ REPORT | TP_L_0012 ] : Verify that a user with User rights delete  a test image. ",1,"EQ",1, 1);
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
			
			if(elem.getText().equals("Add")){
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_L_0012 ] : User can not add test images ",1,"EQ",0, 1);
				break;
			}}
			for (WebElement elem : ElementParser.accessParser().getListOfElements( "span",wb)) {
				
			if(elem.getText().equals("Publish to Checker Servers")){
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_L_0012 ] : User can not publish test images ",1,"EQ",0, 1);	
				break;
			}
		}
		if(flag==0){
			TLM.accessTLM().addReport(" [ REPORT | TP_L_0012 ] : Verify that a user with User rights can not upload, publish a test image. ",1,"EQ",1, 1);
		}
	}

		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0012 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
     }
}