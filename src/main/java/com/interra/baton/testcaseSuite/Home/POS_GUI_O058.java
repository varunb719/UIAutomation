package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O058 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that License Upload Pop-up gets closed on pressing Esc key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O058");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O058 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O058",	1);

		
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
		Browser.getBrowserInstance().delay(5);// Changed by 6 feb 2019 by rohit (Because after clicking on SETUP Button it takes little time so i used delay before clicking on upload button
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Upload");
		Browser.getBrowserInstance().delay(5);
		
		/**  Check for Copy Report Template Pop-Up. **/
		int license_upload_pop_flag = 0;
		WebElement license_upload_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(license_upload_pop != null)
		{
			license_upload_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Upload License pop-up has been opened successfully!!.",1,"EQ", license_upload_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Report Template Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Upload License pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == license_upload_pop ? 1:0), 0);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O058",1); 
     }
}

