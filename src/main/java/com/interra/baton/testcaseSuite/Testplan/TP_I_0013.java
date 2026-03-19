package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent only: Verify that the user is not able to import test plans with viewer credentials..>+"
				+ "Verify that viewer user cannot add any eye ball QC checks present at global level.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_I_0013, TP_K_0001, TP_D_0064");
		attributeMap.put("SVN_REVISION","<76706>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_I_0013 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/** step 0 : login through viewer credentials*/
		TreeMap<String,String> map = new TreeMap<String, String>(); 
		map.put("Name *","Viewer1");
		map.put("Login ID *","Viewer1");
		map.put("Password *","Viewer1");
		map.put("Confirm Password *","Viewer1");
		Accounts.accessAccounts().registerUser(map,1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("Viewer1","Viewer1",1);
		/** step 1 : checking for import button */
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if(Elem.getText().trim().equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | TP_I_0013 ] :Import button is present through user credentials....",
						1, "EQ", 0, 1);
				return;
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_I_0013 ] :Import button is not present through user credentials....",1, "EQ", 1, 1);
		/*******************	
		 * TC_TC_1438
		 * Verify that user will not be able to add or delete any tags when user log in Baton  with viewer role*
		 *******************/
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if(Elem.getText().trim().equals("Add/ Remove Tags")){
				TLM.accessTLM().addReport(" [ REPORT | TP_I_0013 ] :AddRemove Tag button is not present  button is present through viewer credentials....",
						1, "EQ", 0, 1);
				return;
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_I_0013 ] :AddRemove Tag button is not present through viewer credentials....",1, "EQ", 1, 1);
		
		/*******************	
		 * TC_TC_1134
		 *  Verify that viewer user cannot add any eye ball QC checks present at global level.*
		 *******************/
		int flag=1;
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		 elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if(Elem.getText().trim().equals("Add") && Elem.isDisplayed()){
				flag=0;
				break;
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_I_0013 ] :Add button is present after user login with viewer rights",
				1, "EQ", flag, 1);
		
	}
	
	/*******************	
	 * Clean the State *
	 *******************/
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0013.",1);
		/**step2 : login through admin */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);	
		String [] account={"Viewer"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
     }
}