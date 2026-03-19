
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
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
public class TP_L_0002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user is able to upload any jpeg image.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_L_0002, TP_L_0014");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_L_0002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Home.accessHome().batonLogin("admin", "admin",1);
		String filepath=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
			
		}
		else{
			filepath = "batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		}
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = filepath.replace("/", "\\");
		}
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Tom_AllQualityErr64"); 
		FileDetails.put("Test Images", innermap);
        Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
        if(Testplan.accessTestplan().isImageExists("Tom_AllQualityErr64", "Test Images") == 1){
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0002 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",1, 1);
        }
        else{
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0002 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",0, 1);
        }
        //Testplan.accessTestplan().deleteTestColorBarImage("Tom_AllQualityErr64");
        Testplan.accessTestplan().deleteImages("Tom_AllQualityErr64","Test Images");
        
        System.out.println(Testplan.accessTestplan().isTestColorBarImageExists("Tom_AllQualityErr64"));
        if(Testplan.accessTestplan().isTestColorBarImageExists("Tom_AllQualityErr64") != 1){
        	TLM.accessTLM().addReport(" [ REPORT | TP_A_0171 ] : Tom_AllQualityErr64 is not exiting after deletion  ON THE TEST IMAGE PAGE",1,"EQ",1, 1);
        	return;
        }
        else{
        	TLM.accessTLM().addReport(" [ REPORT | TP_A_0171 ] : Tom_AllQualityErr64 is not exiting after deletion  ON THE TEST IMAGE PAGE",1,"EQ",0, 1);
        }
       
        
	}

		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0002 ..... ",1); 
     }
}