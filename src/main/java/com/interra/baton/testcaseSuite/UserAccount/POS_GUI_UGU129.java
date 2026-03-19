package com.interra.baton.testcaseSuite.UserAccount;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU129 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Validate Copy API Token to Clipboard");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU129");
	}

	public POS_GUI_UGU129(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU129.", 1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Browser.getBrowserInstance().delay(5); 
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("admin");
		
 int ret1 = 0;
		try {
		        Accounts.accessAccounts().deleteApiTokenIfExists();

		        ret1 = Accounts.accessAccounts().genAPITokenWithExpiry("21");
		        TLM.accessTLM().addReport("API Token generation:", 1, "EQ", ret1 == 1 ? 1 : 0, 1);
		        Accounts.accessAccounts().copyApiToken();

	} catch (Exception e) {
		        System.out.println("Unexpected error in API token logic: " + e.getMessage());
}
int ret2 = 0;
	    try {
	            WebElement tokenElem = SuiteUtility.accessSuiteUtility().getspanDOJO("tokenText").get(0);
	            String tokenText = tokenElem.getText().trim();

	            String clipboardText = (String) Toolkit.getDefaultToolkit()
	                    .getSystemClipboard().getData(DataFlavor.stringFlavor);

	                if (tokenText.contains(clipboardText.trim())) { TLM.accessTLM().addReport("Clipboard validation successful.\nExpected: " + tokenText + "\nActual: " + clipboardText,1, "EQ", ret2 == 1?1:0 , 1 );
	                    ret2 = 1;
	                } else {
	                    TLM.accessTLM().addReport( "Clipboard validation failed.\nExpected: " + tokenText + "\nActual: " + clipboardText, 1, "EQ", 0, 1 );
	                }
	   } catch (Exception e) { TLM.accessTLM().addReport( "Exception during clipboard validation: " + e.getMessage(), 1, "EQ", 0, 1 );
	         }
		
	    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU129 ] : Copy API Token to Clipboard : ",  1, "EQ", ret2 == 1 ? 1 : 0, 1);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU129 ..... ",
				1);
		 Accounts.accessAccounts().deleteApiTokenIfExists(); 
	}
}
