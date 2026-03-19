package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.exec.ExecuteException;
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

public class POS_GUI_W243 {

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
		attributeMap.put("SCENARIO","<Verify that if we create profiler test plan then "
				+ "Closed Captions/Subtitles check should be disable.>");
		attributeMap.put("JIRA_ID", "BTN-33720");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W243");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W243 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W243.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();

		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path + "/Mpeg2TPTStreams/SunUp/C-HD-A-1MIN.mpg",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("C-HD-A-1MIN.mpg");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan243");
		/********** Get Details of required Feature. *************/
		TreeMap<String,TreeMap<String, String>> ClosedCaptionData = new TreeMap<String, TreeMap<String, String>>();
		ClosedCaptionData = Testplan.accessTestplan().getLCDetailsForSpecificSection("Testplan243", "Closed Caption");
		System.out.println(ClosedCaptionData);
		/********** Validate The log and checks. *************/
		System.out.println("End");
		int flag = 1;
		for(String Feature : ClosedCaptionData.keySet()){
			if(Feature.equals("CC608") || Feature.equals("CC608 Validity") || Feature.equals("CC608 Service Count") 
					|| Feature.equals("Program Rating")){

			}else{
				try{
					if(!ClosedCaptionData.get(Feature).get("Log").equals("false")
							&& ! ClosedCaptionData.get(Feature).get("Check").equals("false")){
						if(!ClosedCaptionData.get(Feature).get("Log").equals("--")
								&& ! ClosedCaptionData.get(Feature).get("Check").equals("--")){

						}else{
							flag = 0;
							break;
						}

					}
				} catch( Exception e) {
				}
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closed Captions features log and check are disable. ",1,"EQ",flag, 1);

		/********** Get Details of required Feature. *************/
		TreeMap<String,TreeMap<String, String>> SubtitleData = new TreeMap<String, TreeMap<String, String>>();
		SubtitleData = Testplan.accessTestplan().getLCDetailsForSpecificSection("Testplan243", "Subtitle");
		System.out.println(SubtitleData);
		/********** Validate The log and checks. *************/
		System.out.println("End");
		int bits = 1;
		for(String Feature : SubtitleData.keySet()){
			try{
				if(!SubtitleData.get(Feature).get("Log").equals("false")    
						&& ! SubtitleData.get(Feature).get("Check").equals("false")){
					bits = 0;
					break;
				}
			}catch(Exception e){}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Subtitles features log and check are disable. ",1,"EQ",bits, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W243.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan243");
	}
}

