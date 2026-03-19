package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_725 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify on one content location: Verify that Profile option is present in Smart folder creation wizard while creating new Smart Folder.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_725, SF_A_695");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_725(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_725, SF_A_695..... ",

				1);

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String passlocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725_copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(passlocation);
		String failpasslocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725_copy_fail");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(failpasslocation);

		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().filecopy(filePath
				+ "/BatonQA/BatonTestingSetup/BatonQA/IBC-2019/Baton/streams/BCC/Streams/Loudness/itu_loudness.mov",
				path);

		
		
		TreeMap<String, TreeMap<String, String[]>> map= new TreeMap<String, TreeMap<String,String[]>>();
     	TreeMap<String, String[]> inneMap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		inneMap.put("Path", new String[]{path});
		inneMap.put("Name:", new String[]{"Setting Smart Folder"});
		inneMap.put("Description:", new String[]{"description of the smaret folder is first out"});
		map.put("Basic Information", inneMap);
		inneMap1.put("File Name:", new String[]{"matches","*.*"});
		inneMap1.put("Profile", new String[]{""});
		inneMap1.put("With priority:", new String[]{"Immediate"});
		map.put("Pre-QC Filters", inneMap1);
		inneMap2.put("Quarantine Operation:", new String[] { "Move file to",passlocation });
		inneMap2.put("Playout Operation:",new String[] { "Move file to", failpasslocation});
		map.put("Post-QC Filters", inneMap2);
		SmartFolder.accessSmartFolder().registerSmartFolderWithSettings(map);
		
		ArrayList<String> list=new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		
		Browser.getBrowserInstance().delay(60);
		list = (ArrayList<String>) (ArrayList<String>) Profiler.accessProfiler().getAllProfileWithIncreasedTimeLimit();
		if (list.contains("itu_loudness.mov")) {
			this.objBrowser.objTLM.addReport("[Smart Folder] :MESS :Profile action is working fine when it is selected via Smart Folder UI Flow", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("[Smart Folder] :MESS :Profile action is working fine when it is selected via Smart Folder UI Flow" + list, 1, "EQ", 0, 1);
			return;
		}
		
		int count = 0;
		while(count<20){
			
			List<String> originlist= new ArrayList<String>();
			List<String> movelistpass= new ArrayList<String>();
			List<String> movelistfail= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			movelistpass=SuiteUtility.accessSuiteUtility().searchFiles(new File(failpasslocation),"(.*)", "pattern");
			movelistfail=SuiteUtility.accessSuiteUtility().searchFiles(new File(passlocation),"(.*)", "pattern");
			if(originlist.size()==0){
		    	if(movelistpass.size()==1 && movelistpass.contains("itu_loudness.mov") && movelistfail.size()==0){
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Profile Action is working fine when selected via BAsic UI of Smart Folder."
		      						 + " .. ", 1, "EQ", 1, 1);
		    		return;
		    	}
		    	
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS : Profile Action is working fine when selected via BAsic UI of Smart Folder."
  						 + " .. ", 1, "EQ", 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_725..... ", 1);

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		try {
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725_copy"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_725_copy_fail"));
	}
}
