package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J256 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<check that title of the file is displayed in the profile page in "
				+ "place of its UUID if we profile CPL/PKL file.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J256");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_J256 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for ,POS_GUI_J254.",1);
		/** Navigate to Ignored Files in Folder */
		ArrayList<String> list= new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL/BedtimeStories";
		/** Profile a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path	+ "/CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml");
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(120);
		Profiler.accessProfiler().gotoProfiler();
		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
    	WebElement wb  = parse.getElementObj();
    	int result = 0;
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)){
    		if(elem.getText().contains("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC")){
    			result = 1 ;
    			break;
    		}
    	}
    	TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : check that title of the file is displayed in the "
    			+ "profile page in place of its UUID if we profile CPL/PKL file.", 1, "EQ",result,1);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for ,POS_GUI_J254.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Folders.accessFolders().addPatternExtension("xml","Extension");
	}
}
