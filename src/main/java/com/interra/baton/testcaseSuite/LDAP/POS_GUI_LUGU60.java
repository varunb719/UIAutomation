package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_LUGU60 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that LDAP server is getting Registered with new Registration page and Additional Attributes"
				+ "Verify that LDAP server should not be registered in case Login Attribute is Blank");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU60, POS_GUI_LUGU61");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU60(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU60.", 1);

		/**** Go to Accounts | LDAP Server Page ****/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		/**** Click on Register LDAP Button ****/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Register");
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		
		ArrayList<String> attributes = new ArrayList<>();
		attributes.add("Host *");
		attributes.add("Port *");
		attributes.add("Use SSL");
		attributes.add("Bind Distinguish Name*");
		attributes.add("Bind password");
		attributes.add("Login Attribute *");
//		attributes.add("Role Attribute");
		
		/**** Check for Attributes Present to Register LDAP Server ****/
		int flag = 0;
		for(String str : attributes){
			WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[contains(text(),'"+str+"')]"));
			if(elm!=null && elm.isDisplayed()){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Mentioned Attributes are present in Registration Page", 1, "EQ",
				flag, attributes.size());
		
		/**** Check Default Values of Attibutes Present ****/
		flag = 0;
		for (String str : attributes){
			WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
			System.out.println(values.getAttribute("value"));
			if((str.contains("Host *") && values.getAttribute("value").contains("localhost")) || (str.contains("Port *") && values.getAttribute("value").contains("389")) ||
					(str.contains("Login Attribute *") && values.getAttribute("value").contains("sAMAccountName"))){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Default Values are correct", 1, "EQ",
				flag, 3);
		
		
		/** POS_GUI_LUGU61 - starts here ****/
		/**** Add the Values as given in Pre-requisite ****/
		/**** Keep the Login Attribute Blank ****/
		for (String str : attributes){
			WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
			if(str.contains("Host *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "192.168.4.19");
			}
			if(str.contains("Port *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "389");
			}
			if(str.contains("Bind Distinguish Name*")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "CN=media,CN=Users,DC=interranoida,DC=com");
			}
			if(str.contains("Bind password")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "X5b4-NoFriPH");
			}
			if(str.contains("Login Attribute *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "");
			}
//			if(str.contains("Role Attribute")){
//				WebUtilityNew.accessWebUtilityNew().setElementText(values, "title");
//			}
		}
		
		
		/**** Click on Register ****/
//		List<WebElement> register = SuiteUtility.accessSuiteUtility().getlinkText("Register");
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("register");
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())){
//			if(null != element.getAttribute("class") && element.getAttribute("class").equals("setupformButton")){
				if(null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("register")){
				
				TLM.accessTLM().addReport(" [ REPORT | registerLDAPServer ] : Clicked on Register Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
				}
			}
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on register. ", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(register.get(0)), 1);
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : LDAP server page should not be registered and proper error message should be displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToolTipText("This value is required."), 1);
		
		/** POS_GUI_LUGU61 - ends here ****/
		
		/******************************************************/
		
		/**** Add the Values as given in Pre-requisite ****/
		for (String str : attributes){
			WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
			if(str.contains("Host *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "192.168.4.19");
			}
			if(str.contains("Port *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "389");
			}
			if(str.contains("Bind Distinguish Name*")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "CN=media,CN=Users,DC=interranoida,DC=com");
			}
			if(str.contains("Bind password")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "X5b4-NoFriPH");
			}
			if(str.contains("Login Attribute *")){
				WebUtilityNew.accessWebUtilityNew().setElementText(values, "sAMAccountName");
			}
//			if(str.contains("Role Attribute")){
//				WebUtilityNew.accessWebUtilityNew().setElementText(values, "title");
//			}
		}
		
		/**** Click on Register ****/
//		register = SuiteUtility.accessSuiteUtility().getlinkText("Register");
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on register. ", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(register.get(0)), 1);
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("register");
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())){
//			if(null != element.getAttribute("class") && element.getAttribute("class").equals("setupformButton")){
				if(null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("register")){
				
				TLM.accessTLM().addReport(" [ REPORT | registerLDAPServer ] : Clicked on Register Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
				}
			}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : LDAP server gets 'Registered Succesfully' toaster message.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("LDAP Server registered successfully"), 1);
		
		Browser.getBrowserInstance().delay(1);

		List<WebElement> verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='There is no LDAP Server registered.']"));

		System.out.println(verify.size());
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : LDAP server should get registered Properly.", 1, "EQ",
				verify.size(), 0);
		
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU60", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		//RestApiCaller.accessRestApiCaller().deleteLDAPServer();
		
	}
}
