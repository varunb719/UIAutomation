
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_O_0023 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the error message  on import if the selected  conformance check file is invalid.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0023");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_O_0023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Home.accessHome().batonLogin("admin", "admin", 1);
		String ToasterMsg=null;
		int flag=0;
		String toastermsg=null;	
		String filepath=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			//filepath = "\\doc\\invalidconformance.json";
			filepath = "doc\\invalidconformance.json";
			
		}
		else{
			filepath = "doc/invalidconformance.json";
		}
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = filepath.replace("/", "\\");
		}
		Testplan.accessTestplan().uploadConformanceFile(filepath);	
//		toastermsg=SuiteUtility.accessSuiteUtility().getToasterMessage();		
//		if(toastermsg.equals("Restoration unsuccessful. This is not a valid Baton back up file.")){
//			flag+=1;
//			TLM.accessTLM().addReport("[ REPORT | TP_O_0023 ] :"+toastermsg +"  error message  on import if the selected  conformance check file has invalid extension",1, "EQ",1, 1);
//		}
//		if(flag==0){
//			TLM.accessTLM().addReport("[ REPORT | TP_O_0023 ] :"+toastermsg +" error message  on import if the selected  conformance check file has invalid extension",1, "EQ", 0, 1);
//		}
		
		System.out.println(SuiteUtility.accessSuiteUtility().getToasterMessage());
		SuiteUtility.accessSuiteUtility().verifyToastContent("Restoration unsuccessful.");
		TLM.accessTLM().addReport(" Verification of error message is the main validation point.", 1);
		
	}	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_O_0023 ] : Execution initiated for TP_O_0023 ..... ",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
     }
}