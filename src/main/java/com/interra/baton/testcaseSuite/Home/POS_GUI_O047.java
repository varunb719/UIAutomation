package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_O047 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that remove smart folder Pop-up gets closed on pressing Esc key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O047");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O047 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O047",	1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\MXFStreams";
		TreeMap<String, String[]> sf_map= new TreeMap<String, String[]>();
		sf_map.put("Path",new String[]{path});
		sf_map.put("Name:",new String[]{ "POS_GUI_O047_SF"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(sf_map);
		
		Browser.getBrowserInstance().delay(10);
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		String[] smartfolderarray = {path};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement tableElem : ElementParser.accessParser()
				.getListOfElements("table", wb)) {
			for (String smartfolderlocation : smartfolderarray) {
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow(smartfolderlocation, null) != -1) {
					objTable.getCellInstance(0, 0).click();
					break;
				}
			}
		}
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "deleteSmartFolderButton");
		
		
		/**  Check for Delete Smart Folder Pop-Up. **/
		int sfolder_pop_flag = 0;
		WebElement sfolder_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(sfolder_pop != null)
		{
			sfolder_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Delete Smart Folder create pop-up has been opened successfully!!.",1,"EQ", sfolder_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		Browser.getBrowserInstance().delay(10);
		
		/**  Check for Report Template Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Delete Smart Folder pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == sfolder_pop ? 1:0), 0);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O047",1); 
     }
}

