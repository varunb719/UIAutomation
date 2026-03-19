package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.IOUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I043 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that aborted task should not be reattempted if the task is aborted due to license error.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I043");
		attributeMap.put("SVN_REVISION", "73418");
	}

	public POS_GUI_I043(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException *
	 ************************/
	public final void executeTestcase() throws IOException {
		
		// TODO : Return for licence issue
		if(true)
			return;

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I043 ..... ", 1);
		
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/interrad.lic";
		String FilePath2 = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/interrad2.lic";
		FileInputStream fis = new FileInputStream(FilePath);
	    String content = IOUtils.toString(fis, Charset.defaultCharset());
	    content = content.replace("FEATURE BATONM2V","##FEATURE BATONM2V");
	    FileOutputStream fos = new FileOutputStream(FilePath2);
	    IOUtils.write(content, new FileOutputStream(FilePath2), Charset.defaultCharset());
	    fis.close();
	    fos.close();
		
//		/delete the license file from the bin folder
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("C:/batonSites/Bin/interrad.lic");
		
//		/UploadLicense
		SuiteUtility.accessSuiteUtility().uploadlicense(FilePath2);
		
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/BlackFrames/stereo.m2v";

		Folders.accessFolders().scheduleTask(filePath, "Global Test Plan With all check enable", "null");

		
		
		int i = 0;
			outer:for(i=0;i<3;i++) {
			SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			try{
			for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {

				if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("status_aborted.png")) {
					this.objBrowser.objTLM.addReport(" [Report::Scheduler] : The file has been aborted ", 1, "EQ", 1,
							1);
					break outer;
				}
			}
			}
			catch(Exception e){
				this.objBrowser.objTLM.addReport(" [Report::Scheduler] : The file has been aborted ", 1, "EQ", 0,
						1);
			}
		}
		
		Browser.getBrowserInstance().delay(30);
		int count = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			
			if(elem.getText()!=null && elem.getText().equals("stereo.m2v")){
				count++;
			}
		}
		if(count==2){
		this.objBrowser.objTLM.addReport(
				" [Report::MonitorTask] : The aborted file should not get rescheduled after deleting the file from locationn", 1, "EQ", 0, 1);
		}
		
		else{
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The aborted file should not get rescheduled after deleting the file from locationn", 1, "EQ", 1, 1);
			
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I041 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String FilePath2 = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/interrad2.lic";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("C:/batonSites/Bin/interrad.lic");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FilePath2);
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/interrad.lic";
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(FilePath);
		} catch (UnsupportedEncodingException e) {
		
			e.printStackTrace();
		}

	}
}


