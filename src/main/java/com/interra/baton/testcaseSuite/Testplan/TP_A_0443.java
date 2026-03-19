
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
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
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0443 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that AFD change Check has been added and position of Active format is displayed Properly in test Plan created from profile>"
				+ "VERify that check for Us relative timecode is available in comon settings.");
		attributeMap.put("JIRA_ID", "BTN-21587");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0443, TP_J_0071");
		attributeMap.put("SVN_REVISION", "73889");
	}

	public TP_A_0443(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0443",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/Mpeg2TPTStreams/sony/AFD Streams/Editor Generated/AFD useless/AFD_active_format_f.ts", new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("AFD_active_format_f.ts");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"TestPlan0796");

		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("TestPlan0796");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Active Format");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("Active Format").get("Log").equals("OFF") && data.get("Active Format").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Active Format features log is found and is disable ", 1, "EQ", 1,
					1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Active Format features log is found and is disable", 1, "EQ", 0,
					1);
		}
		
		/********Verify AFD change Check is added ***********/
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		int Row = objTable.getRowCount();
    		for(int i =0; i<Row; i++){
    			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    				try{
    					if(elem.getText().trim().equals("Active Format")){
    						//elem.click();
    						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
									+ elem.getText().trim() + " Feature ",1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    						break;
    						}
    					}catch(Exception e){}
    				}
    			}
    	}
		int flag = 0;
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)){
			if(elem.getText()!=null && elem.getText().trim().equals("AFD Change detected")){
			flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :AFD change Check has been found", 1, "EQ",flag,1);
		flag =0;
		
		//Verification for TP_J_0071 Added by Negi
		
//		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
//
//		WebElement elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1,"Selective Analysis","CheckBox","ON","Forward", 1);
//		
//		//clicking on the partial verification section
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
//			if (elem.getAttribute("value")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("partial-verification")){
//				TLM.accessTLM().addReport(" [ REPORT | TP_J_0071] :Clicked on partial verification" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
//		
//		WebElement checkbox = null;
//		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
//			if (elem.getAttribute("dojoattachpoint")!=null && elem.getAttribute("dojoattachpoint").equals("partialVerificationInput") ){
//				checkbox = elem;
//				//this is the copntainer containing checkbox 
//				break;
//			}
//		}	
//		
//		if(checkbox.getText().contains("Use relative timecode"))
//			flag++;
//		
//		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", wb))
//		{
//			if(elem.getAttribute("type")!= null && elem.getAttribute("type").equals("checkbox"))
//			{		flag++;
//					break;
//			}	
//		}
//		
//		TLM.accessTLM().addReport(" [ REPORT | TP_J_0071]: Verification for final label and checkbox. " , 1, "EQ", flag, 2);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0443", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlan0796");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	

	}
}