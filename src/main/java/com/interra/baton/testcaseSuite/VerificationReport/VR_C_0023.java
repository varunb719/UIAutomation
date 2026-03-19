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

public class VR_C_0023 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Info tab works properly for each node in profiled Report....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0023");
		attributeMap.put("SVN_REVISION","71847");	
	}
	public VR_C_0023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0023.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path + "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");
		Browser.getBrowserInstance().delay(3);
		/************ Check The Track Id layout. *******************/		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");	
		String[] Info_Content = new String[]{"Container","MPEG2 Video","AES3 Audio"};
        ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
        WebElement tab = tabparser.getElementObj();
        for(String Info :  Info_Content){
        	 for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tab)){
             	if(elem.getText()!=null && elem.getText().equals(Info)){
             		elem.click();
             		Browser.getBrowserInstance().delay(2);
             		break;
             		}
             	}
        	 ArrayList<String> list = new ArrayList<String>();
        	 WebElement wb = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj();
        	 for (WebElement wbElem :ElementParser.accessParser().getListOfElements("div",wb)){
        		 if(null != wbElem.getAttribute("class") && wbElem.getAttribute("class").equals("dijitTitlePane")
        				 && wbElem.isDisplayed()){
        			 list.add(wbElem.getAttribute("class"));
        			 }
        		 }
        	 if(list.size() ==1){
        		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info tab works properly for "+ Info +" in profiled Report",1,"EQ",1,1);
        		 } else{
        			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info tab works properly for "+ Info +" in profiled Report",1,"EQ",0,1);
        			 }
        	 }
        VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
        }			

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0023.",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		}
     
}

