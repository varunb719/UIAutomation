package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

//import org.apache.poi.util.SystemOutLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_N_0024 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Duplicate list names not allowed "
				+ "Duplicate words in a list not allowed"
				+ "Unicode words can be added in word lists.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0024, TP_N_0034, TP_N_0025");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0024",1); 
		String msg = "";
		int flag =0;
		//Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().addWordList("duplicate");
		//Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().addWordList("duplicate");
		
		//Word list (duplicate) already exist
	
		SuiteUtility.accessSuiteUtility().verifyToastContent("Word list with this name already exists.");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
			
		// UNICODE CHECK - ERROR MSG VERIFICATION FOR DUPLICATES "TP_N_0034", "TP_N_0025"
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().addWordsToWordList("duplicate", "astext", "뮻호뮻호");
		//WebUtility.accessWebUtility().selectFormButton(null, "Done");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		//verify added word
		WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().contains("뮻호뮻호")){
				flag =1;
				break;
			}
		}
		
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word 뮻호뮻호 verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word 뮻호뮻호 couldnt be verified.", 1, "EQ", 0, 1);
		
		Browser.getBrowserInstance().delay(5);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		
		 ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		 WebElement wb = elementparser1.getElementObj();
	
		 //Click on Edit Button
		for (WebElement Name : ElementParser.accessParser().getListOfElements("button", wb)) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("edit")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		//Click on Add button
		for (WebElement Name : ElementParser.accessParser().getListOfElements("button", wb)) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("wordText")) {
				Name.clear();
				WebUtility.accessWebUtility().clickElement(Name);
				Name.sendKeys("뮻호뮻호");
				break;
			}
		}
		
		String prescreentext = Browser.getBrowserInstance().getDriverInstance().getPageSource();
		for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (Name.getText().equalsIgnoreCase("Add")) {
				Name.click();
				TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ",
						1, "EQ", 1, 1);
				break;
			}
		}

		SuiteUtility.accessSuiteUtility().verifyToastContent("Word(s) already in list: 뮻호뮻호");
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0024 ] : Execution initiated for TP_N_0024, TP_N_0034, TP_N_0025 ..... ",1); 
     }
}