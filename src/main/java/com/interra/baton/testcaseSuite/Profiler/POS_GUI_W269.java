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

public class POS_GUI_W269 {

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
		attributeMap.put("SCENARIO","<Verify that user can profile the given subtitle stream  "
				+ "and create a test plan from the given subtitle stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W269");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W269 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W269.",1);
//		String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath();
		String Path = SuiteUtility.accessSuiteUtility().get88Location()+ "/JiraStreamArchive/BTN/Upto_2018/BT (British Telecom)/BTN-22797/Avco_THTL_UKH_25fps.STL";
		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("Avco_THTL_UKH_25fps.STL");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan269");
		Browser.getBrowserInstance().delay(10);

		/********** Get Details of required Feature. *************/
		TreeMap<String,TreeMap<String, String>> SubtitleData = new TreeMap<String, TreeMap<String, String>>();
		SubtitleData = Testplan.accessTestplan().getLCDetailsForSpecificSection("Testplan269", "Subtitle");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : " + SubtitleData,1);
		int bits = 1;
		for(String Feature : SubtitleData.keySet()){
			if(Feature.equals("Frame Rate")){
				try{
					if(SubtitleData.get(Feature).get("Log").equals("true")    
							&&  SubtitleData.get(Feature).get("Check").equals("true")){
						bits = 0;
						break;
					}
				}catch(Exception e){}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Subtitles features log and check are disable. ",1,"EQ",bits, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W269.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan269");
	}
}

