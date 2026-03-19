package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0123 {


	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that System name field accepts alphanumeric characters......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0123");
		attributeMap.put("SVN_REVISION","63638");	
	}

	public POS_GUI_S0123(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);


	}
	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0123 ..... ",1);
		// Putting value in System Name
		ArrayList<String> list = new ArrayList<String>();
		list.add("Edit");
		list.add("Interra123");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("System Name", list);
		map.put("1",innermap);
		Others.accessOthers().editbatonSystemSettings(map);
		//TODO : Validation Left as the Feature is not working in the Build 

		int flag = 0;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("td",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){

			if(elem.getAttribute("data-dojo-attach-point")!=null && elem.getAttribute("data-dojo-attach-point").equals("systemNameRow") ){
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)){
					if(ele.getText()!=null && ele.getText().equals("Interra123")){
						flag++;
						break outer;
					}
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ Testcase | Report ] : System name field accepts alphanumeric characters.",1, "EQ",flag, 1 );
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0123 ..... ",1);
		// Putting value in System Name
		ArrayList<String> list = new ArrayList<String>();
		list.add("Edit");
		list.add("");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("System Name", list);
		map.put("1",innermap);
		Others.accessOthers().editbatonSystemSettings(map);
		Browser.getBrowserInstance().delay(10);
	}
}


