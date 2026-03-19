package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.Date;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_J_0230 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify if for particular checker, 'encrypted oar json file' is uploaded then 'Encrypted OAR JSON file' is shown as 'Present' in Checker Server UI." +
		                  "Verify if for particular checker, 'encrypted oar json file' is not uploaded then 'Encrypted OAR JSON file' is shown as 'Not Present' in Checker Server UI.");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_230, TP_J_231");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_J_0230(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_230", 1);
		/* Upload OAR json File */
		String oarfile = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\oar.json";
		SuiteUtility.accessSuiteUtility().uploadOARjson(oarfile);
		/* validate OAR file */
		int file1 = 0;
		String CheckerDir = "C:" + File.separator + "Baton" + File.separator + "checker_server" ;
		File Dir = new File(CheckerDir);
		    for (File file : Dir.listFiles()){
			if(file.isDirectory() && file.getPath().contains("misc")){
				File innerDir = new File(CheckerDir+ File.separator + "misc");
				for (File innerfile : innerDir.listFiles()){
					if(innerfile.isFile() && innerfile.getPath().contains("oar.key")){
						file1 = 1 ;
					}
				}
			}
		}
		TLM.accessTLM().addReport("oar.key file is present in Baton.", 1, "EQ", 1, file1);
		
	/* Open checker server UI */
	
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_J_230.", 1);
		String oarfile = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\oar.json";
		SuiteUtility.accessSuiteUtility().uploadOARjson(oarfile);
	}
}
