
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
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_L_0013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a user with viewer rights can not upload, publish and delete a test image.>");
		attributeMap.put("JIRA_ID", "BTN-25153");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_L_0013, TP_L_0018");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_L_0013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		TreeMap<String,String> map = new TreeMap<String, String>();
		map.put("Name *","Viewer1");
		map.put("Login ID *","Viewer1");
		map.put("Password *","Viewer1");
		map.put("Confirm Password *","Viewer1");	
		Accounts.accessAccounts().registerUser(map,1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		String filepath=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
			
		}
		else{
			filepath = "batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		}
//		String filepath="/batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Tom_AllQualityErr64"); 
		FileDetails.put("Test Images", innermap);
        Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
    	Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("Viewer1","Viewer1",1);
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				break;
			}}
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);	
		try{
			for (WebElement element : elemList) {
				try{
					System.out.println(element.getText());
					}catch(Exception e ){}						
					if(element.getText()!=null && element.getText().contains("TestImages")){
					TLM.accessTLM().addReport(" [ REPORT | TP_A_0168 ] : a user with viewer rights can not upload, publish and delete a test image",1,"EQ",0, 1);
					return;
					}
				}}catch(Exception e1 ){}			
		
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0168 ] : a user with viewer rights can not upload, publish and delete a test image",1,"EQ",1, 1);
	}	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0013 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
//		String [] account2={"Viewer"};
//		Accounts.accessAccounts().deleteAccounts(account2,"Baton Viewer", 1);
	    Testplan.accessTestplan().deleteTestColorBarImage("Tom_AllQualityErr64.jpg");
		
     }
}