package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W289 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the option to start review should not be available in the Profile reports.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W289");
		attributeMap.put("SVN_REVISION","73314");	
	}
	public POS_GUI_W289 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W289",	1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + 
				"/BatonQA/BatonTestingSetup/BatonQA/JIRA_Issues/BTN-12755/Nashville Wives_101_DomesticText-cut.mov";
		/** Schedule a file. **/
		Folders.accessFolders().profileTask(Path , new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Nashville Wives_101_DomesticText-cut.mov");
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb  = Elemantparse.getElementObj();
		int result = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			try{
				if(elem.getAttribute("style").equals("display: none;")){
					result = 1;
					break;
				}
			}catch(Exception e){}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Start Review button should not present.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W289",1); 
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
     }
}

