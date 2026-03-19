package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_M002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that none of the field should be blank on �Add a user� page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_M002");
		attributeMap
				.put("SVN_REVISION",
						"72222");
	}

	public NEG_GUI_M002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_M002 ..... ",
						1);
        //Add a new user
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "");
		usermap.put("Login ID *", "");
		usermap.put("Password *", "");
		usermap.put("Confirm Password *", "");
		//Accounts.accessAccounts().registerUser(usermap, 1);
		//Validating the input blank fields.
		this.objBrowser.objTLM.addReport("ALB [Checker::registerUser] : This API is used for Register User in Accounts Section.....", 1);
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Add User");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(usermap.keySet().contains("Name *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name *", "Edit", usermap.get("Name *"),"Forward");
		}
		if(usermap.keySet().contains("Login ID *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Login ID *", "Edit", usermap.get("Login ID *"),"Forward");
		}
		if(usermap.keySet().contains("Password *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Password *", "Edit", usermap.get("Password *"),"Forward");
		}
		if(usermap.keySet().contains("Confirm Password *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Confirm Password *", "Edit", usermap.get("Confirm Password *"),"Forward");
		}
		if(usermap.keySet().contains("Email")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Email", "Edit", usermap.get("Email"),"Forward");
		}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "registerUser");
		
		
		WebElement wb1 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb1);
		int flag=0;
		if(s.equals("This value is required.")){
			flag+=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton shows error message if input fields are left empty on adding any user."
						 + " .. ", 1, "EQ",flag, 1);
		
		int count = 0 ;
		WebElement wb2 = SuiteUtility.accessSuiteUtility().getBatonPopup("Add a User");
		
		
		
		for(WebElement e : ElementParser.accessParser().getListOfElements("input", wb2)){
			System.out.println(e.getAttribute("class"));
			if(e.getAttribute("class")!=null && e.getAttribute("class").equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner") ){
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Negative ] : The tool tip icon found", 1, "EQ",1, 1);
				count ++;
				
			}
			if(count == 4){
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Negative ] : Empty Field with Error Icons are there  ", 1, "EQ",1, 1);
				break;
			}
			
		}
		if(count<4){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Empty Field with Error Icons are there  ", 1, "EQ",0, 1);
			
		}
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_M002 ..... ",
						1);

	}

}
