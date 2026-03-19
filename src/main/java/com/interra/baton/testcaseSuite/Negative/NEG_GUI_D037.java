
package com.interra.baton.testcaseSuite.Negative;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class NEG_GUI_D037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that User cannot  browse non JPEG image for Test Images.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D037");
		attributeMap.put("SVN_REVISION","<72017>");	
	}
	public NEG_GUI_D037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_D037 ..... ",1); 
		
		String filepath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "\\batonDump\\Bitmap\\Back.GIF";
			
		}
		else{
			filepath = "/batonDump/Bitmap/Back.GIF";
		}
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Back"); 
		FileDetails.put("Test Images", innermap);
        Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
        String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
        if(message.equals("Invalid extension. Only jpeg images are accepted for Test.")){
        	this.objBrowser.objTLM.addReport(" [ Mess | TestCase ] : Baton Does not allow to upload file other than jpg if JPG is selected ",1,"EQ",1,1);
        	
        }
        else{
        	
        	this.objBrowser.objTLM.addReport(" [ Mess | TestCase ] : Baton Does not allow to upload file other than jpg if JPG is selected ",1,"EQ",0,1);
        }
        
	}

		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D037 ..... ",1); 
		
		
     }
}