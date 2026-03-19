package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W272 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that profiling of TARGA format is working fine and "
				+ "user is able to generate correct testplan from TARGA profile.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W272");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W272 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W272.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path + "/Baton Regression/BatonQA/StreamsforPriorityRegression/"
				+ "7.0/TARGA/1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET/"
				+ "1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET_00000.tga",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET_00000.tga");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan272");
		Browser.getBrowserInstance().delay(10);
		/********** Open TestPlan. *************/
		Testplan.accessTestplan().openTestplan("Testplan272");
		/***********   Click on Testplan Setting. ************/
		Browser.getBrowserInstance().delay(2); 
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
			if(elem.getText().trim().equals("Test Plan Settings")){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***********   Click on Setting Tab. ************/
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_SETTING_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(Elem.getText().equals("Supported Formats")){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ Elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***********   Click on Setting Tab. ************/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Elementary Video Formats");
		ElementParser settingtabparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		wb = settingtabparser.getElementObj();
		int flag = 0 ;
		int checked = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(flag == 1){
				if(Elem.getAttribute("type") != null && Elem.getAttribute("type").equals("checkbox")){
					if(Elem.isSelected()){
						checked = 1;
					}
					break;
				}
			} else if(Elem.getText().equals("TARGA Video")){
				flag = 1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : TIFF Video type features log is disable.",1,"EQ",checked, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W272.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan272");
	}
}

