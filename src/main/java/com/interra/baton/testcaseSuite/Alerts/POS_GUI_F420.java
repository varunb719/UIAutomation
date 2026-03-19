package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F420 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Check that Test SMTP Server setting and Test mail button "
				+ "is working properly with SSL security option  in Mail Server>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F420");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F420 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// TODO : Change According to SSL server. Jira is reported for system team.
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F420.",1);
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","btnreg4@nda.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.177");
     	SMTP_ServerMAP.put("Port *","25");
     	SMTP_ServerMAP.put("SMTP Account","btn_akashb@nda.interrasystems.com");
     	SMTP_ServerMAP.put("Password","CMmzG^t6HUhw");
     	SMTP_ServerMAP.put("Security *","ssl");
     	//Clicking On the Test SMTP Server Settings Buttons
		TLM.accessTLM().addReport("[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or "
				+ "SNMP Managers from Network Services DropDown.... ", 1, "EQ", 
				NetworkServices.accessNetworkSer().valuesDropDown("Mail Server"), 1);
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
				List <WebElement> list = ElementParser.accessParser().getListOfElements("td", wb);
				for( WebElement elem :list){
					System.out.println(elem.getText());
					if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents") ){
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list1 = new ArrayList<WebElement>();						
				list1=ElementParser.accessParser().getListOfElements("ALL", DropDown.getElementObj());									
				for(WebElement  elem1 : list1){
					if(elem1.getAttribute("role")!=null && elem1.getAttribute("role").equals("presentation")&& SMTP_ServerMAP.get(key).equals(elem1.getText()) ){
						WebUtility.accessWebUtility().clickElement(elem1);
						break;
					}
				}				
			}
		}
//		for (WebElement objSpan : wb.findElements(By.tagName("span"))) {
//			if (objSpan.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")
//					&& (objSpan.getText() != null && objSpan.getText().trim().replace("\t", "").equals("Test SMTP Server Settings"))) {
//				TLM.accessTLM().addReport("[ REPORT | Testcase ] :  Clicked on the button successfully.",1, "EQ", 
//						WebUtility.accessWebUtility().clickElement(objSpan) == 1 ? 1 :0 , 1);
//				break;
//				}
//			}
		
		
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().selectFormButton(null,"Test SMTP Server Settings");
     	//Validation of the Toaster Message
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("SMTP Server Settings are invalid");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Application shows error message "
				+ "if the value of SMTP server is inappropriate.", 1, "EQ", 1, flag);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F420.", 1);
		/** Set SMTP Server Settings. According to SSl. **/
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
     	SMTP_ServerMAP.put("Baton Email Id *","btnreg4@nda.interrasystems.com");
     	SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
     	SMTP_ServerMAP.put("Port *","25");
     	SMTP_ServerMAP.put("SMTP Account","");
     	SMTP_ServerMAP.put("Password","");
     	SMTP_ServerMAP.put("Security *","none");
     	NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
		}
	

    }



