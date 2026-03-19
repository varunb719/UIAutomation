package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0090 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that profiled report for any stream opens properly...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_A_0090");
		attributeMap.put("SVN_REVISION","71847");	
	}
	public VR_A_0090(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0090.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path + "/MP4Streams/test2.mp4");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("test2.mp4");
		Browser.getBrowserInstance().delay(3);
		/************* Check The Track Id layout. *******************/
		String[] tabs = new String[]{"Info","Summary"};
		for(String tab : tabs){
			VerificationReport.accessVerificationReport().clickRightSectionTab(tab);
			Browser.getBrowserInstance().delay(3);
		}
		int flag = 0;
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		try{
			 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
		        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
		        		wb.click();
		        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the expand  button ",1,"EQ",1, 1);
		        		break;
		        	}
		        }
			}
			catch(Exception e){}
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
    	WebElement wb  = Elemantparse.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
    		if(flag == 1){
    			if(elem.getText().contains("01:00:00:000")){
    				flag = 3;
    				break;
    			}
    		}else if(elem.getText().contains("Duration")){
    			flag = 1;
    		}
    	}
		/************* Close Verification Report. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Track Id layout is correct. ",1,"EQ",flag, 3);
		Profiler.accessProfiler().gotoProfiler();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("test2.mp4");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan225");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan225");

 }			

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0090 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/********************** Remove TestPlan *************************/
		Vector export2 = new Vector();
		export2.addElement("Testplan225");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		}
     
}

