package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0121 {


	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that meta settings is available after installation.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0121,POS_GUI_S0122");
		attributeMap.put("SVN_REVISION","63638");	
	}

	public POS_GUI_S0121(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);


	}
	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0121 ..... ",1);
		// Validating the Setting System Name is present 
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Browser.getBrowserInstance().delay(5);
		int flag=0;
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for(WebElement element:ElementParser.accessParser().getListOfElements("ALL", wb)){
			if (null != element.getAttribute("data-dojo-attach-point")&& element.getAttribute("data-dojo-attach-point").equals("systemNameRow"))
			{
				flag+=1;
				break;
			}
		}

		if(flag==0){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : The Others Setting Contain System Name"
							+ " .. ", 1, "EQ", 0, 1);
			return;
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : The Others Setting Contain System Name"
							+ " .. ", 1, "EQ", 1, 1);
		}

		// Putting value in System Name
		ArrayList<String> list = new ArrayList<String>();
		list.add("Edit");
		list.add("Interra");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("System Name", list);
		map.put("1",innermap);
		Others.accessOthers().editbatonSystemSettings(map);
		flag=0;
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		List<WebElement> List = new ArrayList<WebElement>();
		List = ElementParser.accessParser().getListOfElements(
				"td",wb);
		for (WebElement e : List) {
			if (null != e.getAttribute("data-dojo-attach-point")&& e.getAttribute("data-dojo-attach-point").equals("systemNameRow")
					&& e.getText().equals("Interra")) {
				flag++;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : Value has been set in system name"
						+ " .. ", 1, "EQ", flag, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0121 ..... ",1);


	}
}


