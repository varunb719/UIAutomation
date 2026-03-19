package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0482 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user cannot enter alphanumeric or special characters in 'Port No' while editing the SNMP Manager Settings");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0482");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0482(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0482 ..... ", 1);

		TreeMap<String, String> RegisterMap = new TreeMap<String, String>();
		RegisterMap.put("SNMP Manager IP *", "192.168.4.141");
		RegisterMap.put("Community *", "public");
		RegisterMap.put("Port *", "ABC12");
		NetworkServices.accessNetworkSer().RegisterSNMPmanagers(RegisterMap);
		int flag=0;
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm(
//				"CENTER_FORM");
		
		WebElement wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s = SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
		if(s.equals("The value entered is not valid.")){
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : user cannot enter alphanumeric or special characters in 'Port No' while editing the SNMP Manager Settings", 1, "EQ", flag,
				1);
		
//		TreeMap<String, String> EditMap = new TreeMap<String, String>();
//		EditMap.put("SNMP Manager IP *", "192.168.4.141");
//		EditMap.put("Community *", "private");
//		
//		int i = NetworkServices.accessNetworkSer().editSNMPsetting(EditMap);
//		
//		System.out.println("VALUE OF I " +  i);
//		
//		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0481..... ", 1);
		NetworkServices.accessNetworkSer().deleteSNMP(new String[] { "192.168.4.141"});
	}
}
