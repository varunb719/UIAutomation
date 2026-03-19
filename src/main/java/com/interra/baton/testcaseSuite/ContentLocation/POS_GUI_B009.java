package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_B009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map = new TreeMap<String, String>();
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user with 'user' privileges should be not allowed to change the port and password for existing FTP content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B009");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_B009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B009.", 1);
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		/**Delete the content location, if already registered**/
		String[] content = new String[1];
		content[0] = "ftp://btngui@"+Cl_address+"";
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		try {
			ContentLoc.accessContentLoc().deleteConLocation(content, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content Location not present already. ", 1);
		}
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		// Now Registering a Shared Location 
		map = new TreeMap<String, String>();
		map.put("Address *", Cl_address);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
 		Browser.getBrowserInstance().delay(10);
		if (ContentLoc.accessContentLoc().isContentLocationExists(Cl_address, 1)) {
			TLM.accessTLM().addReport("Content location Registered" + " .. ", 1,"EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("Content location Registered" + " .. ", 1,"EQ", 0, 1);
		}
		//To login with user privileges.
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(3);

		ContentLoc.accessContentLoc().gotoContentLocationPage();
		//To check for the edit button.
		ContentLoc.accessContentLoc().clickLocationName("ftp://btngui@"+Cl_address+"");

		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if(elm.getText().contains("Edit")){
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that user with 'user' privileges should be not allowed to change the port and password for existing FTP content location ", 1,"EQ",flag , 0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B009.", 1);

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		String[] content = new String[1];
		content[0] = "ftp://btngui@"+Cl_address+"";
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);
	}
}