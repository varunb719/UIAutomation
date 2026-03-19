package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.Date;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1139 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a default OAR key json file should already be present in Baton and also user can upload new OAR key json file through 'Encrypted OAR' settings.");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1139");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1139(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1139", 1);
		/* Validate oar.key file should already be present in Baton   */
		int file1 = 0;
		Date olddate = null;
		String CheckerDir = "C:" + File.separator + "Baton" + File.separator + "checker_server";
		File Dir = new File(CheckerDir);
		outter : for (File file : Dir.listFiles()){
			if(file.isDirectory() && file.getPath().contains("misc")){
				File innerDir = new File(CheckerDir+ File.separator + "misc");
				for (File innerfile : innerDir.listFiles()){
					if(innerfile.isFile() && innerfile.getPath().contains("oar.key")){
						file1 = 1 ;
						long currentdate = innerfile.lastModified();
					       olddate = new Date(currentdate);
					}
				}
			}
		}
		TLM.accessTLM().addReport("A default oar.key file already present in Baton.", 1, "EQ", 1, file1);

		String oarfile = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\oar.json";
		/*  uploaded OAR JSON file */
		SuiteUtility.accessSuiteUtility().uploadOARjson(oarfile);
		Date date = null;
		for (File file : Dir.listFiles()){
			if(file.isDirectory() && file.getPath().contains("misc")){
				File innerDir = new File(CheckerDir+ File.separator + "misc");
				for (File innerfile : innerDir.listFiles()){
					if(innerfile.isFile() && innerfile.getPath().contains("oar.key")){
						 long lastModified = innerfile.lastModified();
					       date = new Date(lastModified);
					      System.out.println(date);
					}
				}
			}
		}
		int flag = 0;
		if(olddate.before(date)){
			flag = 1;
		}
		TLM.accessTLM().addReport("Medium sensitivity is displayed when Hover on yellow colorbar of Horizontal line errors.", 1, "EQ", 1, flag);
        /* open OAR Encrypted page */
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EncryptedOAR");
		Browser.getBrowserInstance().delay(5);
		/* Click on Publish to Checker Servers */
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Publish to Checker Servers");
		/* Verify Toaster message */
		int correctMessage = SuiteUtility.accessSuiteUtility().verifyToastContent("JSON file published to all Checkers.");
		TLM.accessTLM().addReport("JSON file published to all Checkers.", 1, "EQ", 1, correctMessage);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1139.", 1);
	}
}
