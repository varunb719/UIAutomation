package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O115 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify hidden setting is added \"Disable translation in XML report\" and by default this is unchecked.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O115");
		
	}

	public POS_GUI_O115(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {

	    this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O115", 1);	  
	    String html = (String) RestApiCaller.accessRestApiCaller().getHiddenSettings(null, null);

	    boolean exists = (boolean) RestApiCaller.accessRestApiCaller().getHiddenSettings("Disable translation in XML report", null);
	    TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O115 ] : Setting 'Disable translation in XML report' exists.", 1, "EQ", exists ? 1 : 0, 1);

	    Object value = RestApiCaller.accessRestApiCaller().getCheckboxValueFromHtml(html, "Disable translation in XML report");

	    System.out.println(value);
	    if (value instanceof Boolean) {
	        boolean checked = (Boolean) value;
	        System.out.println("Checked == " +  checked);
	        TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O115 ] : Checkbox 'Disable translation in XML report' is unchecked by default.", 1, "EQ", !checked ? 1 : 0, 1);
	    } else {
	        TLM.accessTLM().addReport("[ ERROR | POS_GUI_O115 ] : " + value, 1, "EQ", 0, 1);
	    }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O115", 1);


	}
}
