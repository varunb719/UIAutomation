package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class NEG_GUI_K005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that application does not create a SMTP connection if value of Port is Incorrect>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_K005");
		attributeMap
				.put("SVN_REVISION",
						"65003");
	}

	public NEG_GUI_K005(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_K005 ..... ",
						1);
       
		/**
		 * Register a  SMTP  
		 */
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","baton@noida.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.2");
     	SMTP_ServerMAP.put("Port *","763");
     	
     	
     	//Clicking On the Test SMTP Server Settings Buttons
     	
     	this.objBrowser.objTLM.addReport(" [ API | MAIL SERVER ] : SET_Mail_Server_Settings API ................ ",1);
		TLM.accessTLM().addReport("[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or SNMP Managers from Network Services DropDown.... ", 1, "EQ", NetworkServices.accessNetworkSer().valuesDropDown("Mail Server"), 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		for(String key : SMTP_ServerMAP.keySet()){
		   if(SMTP_ServerMAP.get(key)=="null"){
			   SMTP_ServerMAP.put(key,"");
		   }
			if(!key.equals("Security *")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb,key,"Edit",SMTP_ServerMAP.get(key),"Forward");
			}
			else{
				List <WebElement> list = ElementParser.accessParser().getListOfElements("span", wb);
				for( WebElement elem :list){
					System.out.println(elem.getText());
					if(elem.getAttribute("role")!=null && elem.getAttribute("role").equals("option") && SMTP_ServerMAP.get(key).equals(elem.getText())){
						WebUtility.accessWebUtility().clickElement(elem);
					}
				}
				WebUtility.accessWebUtility().editFormElementForLabel(wb,key,"Combo",SMTP_ServerMAP.get(key),"Forward");
			}
		}

		WebUtility.accessWebUtility().selectFormButton(null, "Test SMTP Server Settings");
	
     	
     	//Validation of the Toaster Message
     	
     	
     	String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(s.contains("SMTP Server Settings are invalid")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application shows error message if the value of port is inappropriate.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application shows error message if the value of port is inappropriate........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_K005 ..... ",
						1);
		
		 
		
	
	}
}
