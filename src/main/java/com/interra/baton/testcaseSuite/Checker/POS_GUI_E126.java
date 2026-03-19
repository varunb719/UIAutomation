package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E126 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that when CopyFileAlways = false is set then "
				+ "file do not get copied locally.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E126");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_E126 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E126.",1);
		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "//MP4/MOV/MTV/Baton_vs_Harding/LBC085326.mov");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		Browser.getBrowserInstance().delay(10);
		/** Validation : File should not be there**/
		int flag = 1;
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			outter : for(String name : file1.list()){
				if(name.contains("LBC085326")){
					File file2 = new File(oldDir + File.separator + name );
					for(String filename : file2.list()){
						if(filename.contains("LBC085326")){
							flag = 0;
							break outter;
							}
						}
										
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : file do not get copied locally." + flag,1,"EQ",flag, 1);
		}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E126.", 1);
		
	}
	public String getBatonSitePath() {
		String path = null;
		if(new File("C:/batonSites").exists()){
			return "C:/batonSites";
			
		}
		
		if(new File("D:/batonSites").exists()){
			return "D:/batonSites";
			
		}
		return null;
	}

}
