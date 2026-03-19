package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0658 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that license status tab is working fine."
				+ "Verify that the “Number of Licensed Player Apps” should be removed from License status page."
				+ "Enterprise Only: Verify that Baton does not show operating system and bit information in the License page if no checker is registered with Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S658");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_S0658 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S658",1);
		/** Navigate to License tab under Setup **/
		WebElement wb = null;		
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(3);
		/** Check for heading Checker Server before Deleting Checker Server  **/
		int checker_server_flag = 0;
		/** Delete Checker Server  **/
		Checkers.accessCheckers().deleteAllCheckers();
		
		/** Navigate to License tab  **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(3);
		outer:
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on License tab under SETUP!!.",1,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break outer;
			}
		}

		/** Check for heading Checker Server after Deleting Checker Server  **/
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		checker_server_flag = 0;
		for (WebElement div_elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if(div_elem.getAttribute("data-dojo-attach-point") != null && 
					div_elem.getAttribute("data-dojo-attach-point").equals("LicenseInfoContainer"))
			{
				for (WebElement elem : ElementParser.accessParser().getListOfElements("th", div_elem)) {
					if(elem.getText().equals("Checker Server"))
					{
						checker_server_flag++;
					}
				}
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_K111 ] : Checker Server is not available in License tab before deleting Checker Server !!.",1,
				"EQ",checker_server_flag, 0);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S658",1);
		
		TreeMap<Integer, HashMap<String, String>> checkersMap = new TreeMap<Integer, HashMap<String, String>>();
		HashMap<String, String> innerMap = new HashMap<String, String>();
		innerMap.put("Address", SuiteUtility.accessSuiteUtility().getSystemIP());
		innerMap.put("Port", "9000");
		checkersMap.put(1, innerMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap);
     }
}

