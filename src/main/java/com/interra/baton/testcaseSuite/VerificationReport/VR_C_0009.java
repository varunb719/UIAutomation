package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0009 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton does not report PCR PIDs as unknown PIDs if PCR PID and Video PIDs are not same.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0009");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_C_0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0009",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/Mpeg2TPTStreams/Aladin.mpg");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Aladin.mpg");
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		ElementParser Elemantparse1 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement wb1  = Elemantparse1.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(elem.getText().equals("MPEG2 Transport")){
    				WebUtility.accessWebUtility().clickElement(elem);
        			break;
        			}
    			}
    		}
    	 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
	        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
	        		wb.click();
	        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the expand  button ",1,"EQ",1, 1);
	        		break;
	        	}
	        }
    	 int result = 0;
     	int flag = 0;
    	ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
    	WebElement wb  = Elemantparse.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
    		if(flag == 0){
    			if(elem.getText().trim().equals("PCR PID(s)")){
    				flag = 1;
    			}
    		}else{
    			if(elem.getText().trim().equals("8191")){
    				result = 1;
    				break;
    			}
    		}
    	}
    	TLM.accessTLM().addReport("[REPORT | Testcase] : Baton does not report PCR PIDs as unknown PIDs if PCR PID and Video PIDs are not same",1,"EQ",result,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0009.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
