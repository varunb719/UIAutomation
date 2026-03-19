package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0329 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a setting Restrict number of files for Scheduling is added in settings->miscellaneous page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0329");
		attributeMap.put("SVN_REVISION","72451");
	}

	public POS_GUI_S0329 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0329.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		
		int restrict_checkbox = 0;
		int restrict_textbox = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().equals("Restrict number of maximum files for scheduling"))
			{
				for (WebElement sett_elem : ElementParser.accessParser().getListOfElements("input", elem))
				{
					if(sett_elem.getAttribute("id").contains("dijit_form_CheckBox") && 
								sett_elem.getAttribute("aria-checked").equals("false") && 
									sett_elem.getAttribute("aria-disabled").equals("true"))
					{
						restrict_checkbox++;
					}
					
					if(sett_elem.getAttribute("id").contains("dijit_form_NumberTextBox") && 
									sett_elem.getAttribute("aria-disabled").equals("true") &&  
												sett_elem.getAttribute("value").equals("10,000"))
									
					{
						restrict_textbox++;
						break;
					}
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Checkbox for setting < Restrict number of maximum files for scheduling > has been checked and disabled ..... ", 1, "EQ", restrict_checkbox, 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Value textbox for setting < Restrict number of maximum files for scheduling > has been disabled and default value is been set as < 10,000 >..... ", 1, "EQ", restrict_textbox, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0329.",1);
	}

}