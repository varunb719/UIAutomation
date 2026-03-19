
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_O_0018 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the user is able to export the conformance check , and import other conformance check succesfully");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0018, TP_O_0019");
		attributeMap.put("SVN_REVISION","<63489>");	
		// WINDOWS ONLY RIGHT NOW
	}
	public TP_O_0018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		WebUtility.accessWebUtility().refreshBrowser();
		Home.accessHome().batonLogin("admin", "admin", 1);
		WebUtility.accessWebUtility().refreshBrowser();
		String ToasterMsg=null;
		int flag=0;
		String filepath=null;
		
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			//filepath="C:\\Users\\"+System.getProperty("user.name")+ "\\Downloads\\TP_Exports";
			filepath = Browser.getBrowserInstance().getDownloadFolderPath();
			
			
			}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(filepath);
	
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("Conformance Checks");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Export");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Export");
		Browser.getBrowserInstance().delay(8);
		
		File f = new File(filepath);
		
		for(File file1: f.listFiles())
		{	System.out.println(file1.getName());
			if(file1.getName().equals("conformancecheck.json"))
			{
				flag++;
			}
		}

		TLM.accessTLM().addReport(" Verification of the file being exported! ", 1,"EQ",flag,1);
//		TP_O_0019
		String oldfilepath = "batonDump" + File.separator +"ConformanceChecks" + File.separator + "conformancecheck.json"; 
		Testplan.accessTestplan().uploadConformanceFile(oldfilepath);
		SuiteUtility.accessSuiteUtility().verifyToastContent("Restore done successfully.");
		
//		filepath = File.separator +  "batonDump" + File.separator +"ConformanceChecks" + File.separator + "conformancecheck.js";
//		TestplanNew.accessTestplanNew().verifyConformanceCheck("17605", "VAST", "disabled", "The VAST file does not contain any 'Ad' element.");
//		Testplan.accessTestplan().uploadConformanceFile(filepath);
		
	}	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_O_0018 ] : Execution initiated for TP_O_0018 ..... ",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
     }
}