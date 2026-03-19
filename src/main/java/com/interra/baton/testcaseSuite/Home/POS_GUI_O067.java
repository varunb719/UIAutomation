package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O067 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that information like No. Of Checker Servers, No. Of cores, edition and version is displayed in 'About' dialog box");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O067 , POS_GUI_O081");
		attributeMap.put("SVN_REVISION","");	
	}
	public POS_GUI_O067 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O067",	1);

		Map<String , String> map = Home.accessHome().getBatonInfo();
		
		System.out.println("MAP GOT IS :::::::  " + map);
		
		int flag = 0;
		for(String key : map.keySet()){
			if(key.contains("Total No. of Checker Servers")){
				flag++;
			}
			if(key.contains("Edition")){
				flag++;
			}
			if(key.contains("Total No. of cores")){
				flag++;
			}
			if(key.contains("Version")){
				flag++;
			}
		}
		
		System.out.println("FLAG IS :::::: " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Information successfully found in the About dialog ......",1,"EQ", flag, 4);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O067",1); 
     }
}

