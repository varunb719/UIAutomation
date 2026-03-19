package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;


public class TP_A_0046 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> map;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a user with Viewer credentials can not change the testplan description.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0046");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0046(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
//	    map = new TreeMap<String, String>(); 
//		map.put("Name *","Viewer");
//		map.put("Login ID *","Viewer");
//		map.put("Password *","Viewer");
//		map.put("Confirm Password *","Viewer");
//		Accounts.accessAccounts().registerUser(map,1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(Testplan.accessTestplan().isTestplanExists("Copied TestPlan")==false){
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
		/* Login out */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer","viewer",1);	
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Description",1);
		ElementParser elementparser =ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
	    WebElement wb = elementparser.getElementObj();
	    int Flag=0;
	  	for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)){
	  			if(null!=Elem.getAttribute("value") && Elem.getAttribute("value").equals("Save Changes")){
	  				TLM.accessTLM().addReport(" [ REPORT | TP_A_0046 ] :Going to click on save changes ",1, "EQ",0, 1);
	  				Flag+=1;
	  				return;
	  			}
	  		}
	  	if(Flag==0){
	  		 TLM.accessTLM().addReport(" [ REPORT | TP_A_0046 ] :Save changes is not present with user credentials .. ",1,"EQ",1, 1);
	  	}	   
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0046 ..... ",1); 
		Browser.getBrowserInstance().delay(10);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		String [] account={"Viewer"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
		
     }
}