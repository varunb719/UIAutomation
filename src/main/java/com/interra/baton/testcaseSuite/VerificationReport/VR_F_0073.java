package com.interra.baton.testcaseSuite.VerificationReport;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0073 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Ignore All Button Should also be present for Success Streams>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0073");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0073 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0073.",1);
		 /**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Audio Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3");	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Main Hoon Don.mp3");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
	    	WebElement wb  = Elemantparse.getElementObj();
	    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
	    		try{
	    			if(elem.getAttribute("title").equals("Ignore Errors")){
	    				elem.click();
	    				break;
	    				}
	    			}catch(Exception e){}
	    		}
	    	int flag = 0;
	    	ElementParser Elemantparse2 = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
	    	WebElement wb2  = Elemantparse2.getElementObj();
	    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb2)){
	    		try{
	    			if(elem.getText().equals("All Errors")){
	    				if(elem.getAttribute("data-dojo-attach-point").contains("ignore")){
	    					flag = 1 ;
	    					break;
	    					}
	    				}
	    			}catch(Exception e){}
	    		}
	    TLM.accessTLM().addReport("[REPORT | Testcase] : Ignore All Button Should also be present for Success Streams." ,1,"EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0073.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
