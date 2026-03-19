package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0258 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Now For Adaptive Bit rate Streams (Ex : ism)  "
				+ "Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0258,VR_A_0259,VR_B_0004,VR_C_0078,VR_C_0080,VR_C_0149");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0258 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0258.",1);
		// Added delay time for loading problem 
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/MP4Streams/DirecTV/Ismc/B000016581S0.ism");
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
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("B000016581S0.ism");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> nodelist = new ArrayList<String>();
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			System.out.println(elem.getText());
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
				nodelist.add(elem.getText().trim());
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Node List 1 : " + nodelist,1);
		if(nodelist.toString().contains("B000016581S0_1460.ismv")&&nodelist.toString().contains("B000016581S0_960.ismv")&&nodelist.toString().contains("B000016581S0_809.ismv")&&
				nodelist.toString().contains("B000016581S0_660.ismv")&&nodelist.toString().contains("B000016581S0_460.ismv")&&nodelist.toString().contains("B000016581S0_260.ismv")&&
				nodelist.toString().contains("B000016581S00_96.isma")&&nodelist.toString().contains("B000016581S01_96.isma")&&nodelist.toString().contains("B000016581S02_96.isma"))
			{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",0, 1);
		}
		/******************************************************************/
		Browser.getBrowserInstance().delay(5);
		for(WebElement wb3 :ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
        	if(wb3.getAttribute("data-dojo-attach-point")!=null && wb3.getAttribute("data-dojo-attach-point").equals("expandAll")){
        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",1, 1);
        		WebUtility.accessWebUtility().clickElement(wb3);
        		break;
        	}
        }
		Browser.getBrowserInstance().delay(5);
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "-"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "-");
	    				}
					break;
					}
				}
			}catch(Exception e){}
		/******************************************************************/
		ArrayList<String> nodelist2 = new ArrayList<String>();
		WebElement wb2 = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",wb2)){
			if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("columnheader")){
				nodelist2.add(elem.getText().trim());
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Node List 2 : " + nodelist2,1);
		if(nodelist2.toString().equals("["+SuiteUtility.accessSuiteUtility().getValue("Check")+", , Smooth Streaming, MP4 File B000016581S0_1460.ismv, MP4 File B000016581S0_960.ismv, "
				+ "MP4 File B000016581S0_809.ismv, MP4 File B000016581S0_660.ismv, MP4 File B000016581S0_460.ismv, MP4 File B000016581S0_260.ismv, "
				+ "MP4 File B000016581S00_96.isma, MP4 File B000016581S01_96.isma, MP4 File B000016581S02_96.isma, "+SuiteUtility.accessSuiteUtility().getValue("Check")+", , "
				+ "H264 Video (ID=1) B000016581S0_1460.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_1460.ismv Closed Caption (ID=1)], "
				+ "H264 Video (ID=1) B000016581S0_960.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_960.ismv Closed Caption (ID=2)], "
				+ "H264 Video (ID=1) B000016581S0_809.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_809.ismv Closed Caption (ID=3)], "
				+ "H264 Video (ID=1) B000016581S0_660.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_660.ismv Closed Caption (ID=4)], "
				+ "H264 Video (ID=1) B000016581S0_460.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_460.ismv Closed Caption (ID=5)], "
				+ "H264 Video (ID=1) B000016581S0_260.ismv, Closed Caption [H264 Video (ID=1) B000016581S0_260.ismv Closed Caption (ID=6)], "
				+ ""+SuiteUtility.accessSuiteUtility().getValue("Check")+", , AAC Audio (ID=2) B000016581S00_96.isma, AAC Audio (ID=3) B000016581S01_96.isma, AAC Audio (ID=4) B000016581S02_96.isma]")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Video And Audio Content Heirarchy Nodes in Verification Report Should Also Include File Name.",1,"EQ",0, 1);
		}
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "+"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "+");
	    				}
					break;
					}
				}
			}catch(Exception e){}
		/**  Validate or tab. **/
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(10);
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("para",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
			if(elem.getText().equals("Smooth Streaming")
					|| elem.getText().equals("MP4 File B000016581S0_1460.ismv")
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_1460.ismv")
					|| elem.getText().equals("MP4 File B000016581S0_960.ismv")
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_960.ismv")
					|| elem.getText().equals("MP4 File B000016581S0_809.ismv")
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_809.ismv")
					|| elem.getText().equals("MP4 File B000016581S0_660.ismv")
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_660.ismv")
					|| elem.getText().equals("MP4 File B000016581S0_460.ismv") 
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_460.ismv")
					|| elem.getText().equals("MP4 File B000016581S0_260.ismv")
					|| elem.getText().equals("H264 Video (ID=1) B000016581S0_260.ismv")
					|| elem.getText().equals("MP4 File B000016581S00_96.isma")
					|| elem.getText().equals("AAC Audio (ID=2) B000016581S00_96.isma")
					|| elem.getText().equals("MP4 File B000016581S01_96.isma")
					|| elem.getText().equals("AAC Audio (ID=3) B000016581S01_96.isma")
					|| elem.getText().equals("MP4 File B000016581S02_96.isma")
					|| elem.getText().equals("AAC Audio (ID=4) B000016581S02_96.isma")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error Node name : " + elem.getText() ,1);
				flag += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct node are present in Error Page" + flag ,1,"EQ",flag, 19);
		Browser.getBrowserInstance().delay(5);
		int flag1 = 0;
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(10);
		WebElement wbElem = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj();
		for (WebElement elm :ElementParser.accessParser().getListOfElements("span",wbElem)){
			if(elm.getAttribute("data-dojo-attach-point") != null && elm.getAttribute("data-dojo-attach-point").equals("titleNode")){
				if(elm.getText().equals("Smooth Streaming")
						|| elm.getText().equals("MP4 File B000016581S0_1460.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_1460.ismv")
						|| elm.getText().equals("Program(ID=1)H264 Video (ID=1) B000016581S0_1460.ismv")
						|| elm.getText().equals("MP4 File B000016581S0_960.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_960.ismv")
						|| elm.getText().equals("Program(ID=2)H264 Video (ID=1) B000016581S0_960.ismv")
						|| elm.getText().equals("MP4 File B000016581S0_809.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_809.ismv")
						|| elm.getText().equals("Program(ID=3)H264 Video (ID=1) B000016581S0_809.ismv")
						|| elm.getText().equals("MP4 File B000016581S0_660.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_660.ismv")
						|| elm.getText().equals("Program(ID=4)H264 Video (ID=1) B000016581S0_660.ismv")
						|| elm.getText().equals("MP4 File B000016581S0_460.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_460.ismv")
						|| elm.getText().equals("Program(ID=5)H264 Video (ID=1) B000016581S0_460.ismv")
						|| elm.getText().equals("MP4 File B000016581S0_260.ismv")
						|| elm.getText().equals("H264 Video (ID=1) B000016581S0_260.ismv")
						|| elm.getText().equals("Program(ID=6)H264 Video (ID=1) B000016581S0_260.ismv")
						|| elm.getText().equals("MP4 File B000016581S00_96.isma")
						|| elm.getText().equals("AAC Audio (ID=2) B000016581S00_96.isma")
						|| elm.getText().equals("MP4 File B000016581S01_96.isma")
						|| elm.getText().equals("AAC Audio (ID=3) B000016581S01_96.isma")
						|| elm.getText().equals("MP4 File B000016581S02_96.isma")
						|| elm.getText().equals("AAC Audio (ID=4) B000016581S02_96.isma")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info Node name : " + elm.getText() ,1);
					flag1 += 1 ;
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct node are present in Info Page" + flag1 ,1,"EQ",flag1, 18);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0258.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
