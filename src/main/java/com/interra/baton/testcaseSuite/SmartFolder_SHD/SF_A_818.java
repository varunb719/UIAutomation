package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_818 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on one content location: Verify that a registered smart folder can be de-registered also using de-register a smart folder icon on folder page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_818");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public SF_A_818 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_818",	1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> sf_map= new TreeMap<String, String[]>();
		sf_map.put("Path",new String[]{path});
		sf_map.put("Name:",new String[]{ "SF_A_818"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(sf_map);
		
		
		String smartfolderpath[]={path};
		
		int flag= 1;
		SmartFolder.accessSmartFolder().deleteSmartFolder(smartfolderpath, 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().trim().equals("No Smart Folder registered.")) {
               flag=0;
               break;
			}
		}
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: The Selected Smart Folder has beeen deleted successfully...............", 1,"EQ",flag,0);
		
		
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for SF_A_818",1); 
     }
}

