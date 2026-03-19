package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import org.w3c.dom.ls.LSInput;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0006 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that SMTP Server Settings link is working fine...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0006,POS_GUI_S0007");
		attributeMap.put("SVN_REVISION","63157");	
	}
	
	public POS_GUI_S0006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S0006.",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
		SMTP_ServerMAP.put("Baton Email Id *","btnreg4@nda.interraSystems.com");
		SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
		SMTP_ServerMAP.put("Port *","25");
		SMTP_ServerMAP.put("SMTP Account","");
		NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
		/******************************
	 			POS_GUI_S06
		 ****************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		NetworkServices.accessNetworkSer().valuesDropDown("Mail Server");
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = elementparser1.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/********************************************/
		Browser.getBrowserInstance().delay(2);
//		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM"); 
//		WebElement wb = elementparser.getElementObj();
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
//			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")){
//				if(elem.getText().trim().contains("SMTP Server Settings")){
//					WebUtility.accessWebUtility().clickElement(elem);
//					break;
//					}
//				}
//			}
		WebUtility.accessWebUtility().selectFormButton(null, "Test SMTP Server Settings");
		
		/** Validate it with toaster message.*/
		String msg = null;
		msg = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    if(msg.equals("SMTP Server Settings are working properly"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) " + msg,1,"EQ",0, 1);
		
		/********************************************/
		Browser.getBrowserInstance().delay(2);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM"); 
		WebElement wb2 = elementparser2.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", wb2)){
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("toaddr")){
				WebUtility.accessWebUtility().setElementText(elem, Values.get("User"));
				break;
			}
		}
		/********************************************/
		Browser.getBrowserInstance().delay(2);
//		ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("CENTER_FORM"); 
//		WebElement wb3 = elementparser3.getElementObj();
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb3)){
//			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")){
//				if(elem.getText().trim().contains("Test Mail")){
//					WebUtility.accessWebUtility().clickElement(elem);
//					break;
//					}
//				}
//			}
		WebUtility.accessWebUtility().selectFormButton(null, "Send Test Mail");
		/***************************************/
		HashMap<String, String> data = new HashMap<String, String>();
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
	    try{
	    	System.out.println("the value of the subject is   "+data.get("Subject"));
	    	if(data.get("Subject").trim().contains("Test Mail from BATON"))
	    		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
	    	else
	    		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
	    	} catch(Exception e){
	    		TLM.accessTLM().addReport("[REPORT | Testcase] : Mail found on server",1,"EQ",0, 1);
	    		}

		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S0006.",1); 
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
		SMTP_ServerMAP.put("Baton Email Id","btnreg4@nda.interraSystems.com");
		SMTP_ServerMAP.put("SMTP Server","192.168.4.181");
		SMTP_ServerMAP.put("Port","25");
		SMTP_ServerMAP.put("SMTP Account","");
		NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     }
}


