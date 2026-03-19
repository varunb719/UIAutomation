package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0056 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private ArrayList<String> tagname = new ArrayList<String>();

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that the filtering of Test plans according to tags should use logic of OR within a group and logic of AND across groups..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0056");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0056(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0056", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_D_056");
		Testplan.accessTestplan().copyTestPlanUsingAPI("MP4 Test Plan", "TP_D_0056");
		
		// Select testplan and add/remove tags
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_056", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track@2", "Add");
		taglist.put("Format@4K","Add");
		Testplan.accessTestplan().editTags(taglist);
         Browser.getBrowserInstance().delay(4);;
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0056", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> Mp4tag = new LinkedHashMap<String, String>();
		Mp4tag.put("Audio Track@6", "Add");
		Mp4tag.put("Format@4K", "Add");
		
		Testplan.accessTestplan().editTags(Mp4tag);
		
		
		HashMap<String, ArrayList<String>> tags = new HashMap<>();
		ArrayList<String> subtag = new ArrayList<String>();
		tags.put("Audio Track", subtag);
		subtag.add("2");
		subtag.add("6");
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		
		//Validate or loogic
		 wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag = 0;
		ArrayList<String> tagname = new ArrayList<String>();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			tagname.add(eleminner.getText());
			if (eleminner.getText().equals("TP_D_0056") || eleminner.getText().equals("TP_D_056")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
			TLM.accessTLM().addReport("Report|Testcase]: testplans with OR logic applied are listed", 1, "EQ", flag, 2);
           WebUtility.accessWebUtility().refreshBrowser();
           Browser.getBrowserInstance().delay(4);;
            flag=0;
            subtag.clear();
            ArrayList<String> subtag_and = new ArrayList<String>();
    		tags.clear();
    		subtag_and.add("4K");
    		subtag.add("6");
       		tags.put("Format", subtag_and);

    		tags.put("Audio Track", subtag);
    		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
              flag=0;
              wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
              for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
            	  if(eleminner.getText().isEmpty() == false) {
      			tagname.add(eleminner.getText());
            	  
      			if (eleminner.getText().equals("TP_D_0056") || eleminner.getText().equals("TP_D_056")) {
      				flag++;
      				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
      			}
      		}    
              }
              TLM.accessTLM().addReport("Report|Testcase]: testplans with AND logic applied are listed", 1, "EQ", flag, 1);
          
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0056", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0056");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_056");
	}
}
