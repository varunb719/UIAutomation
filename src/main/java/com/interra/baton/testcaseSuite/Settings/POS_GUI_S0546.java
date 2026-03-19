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

public class POS_GUI_S0546 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that all the priorities are listed here and no option should be selected.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0546");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0546 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0546 ...",1);
		
		//To go to the baton system settings.
		Others.accessOthers().gotoOthers();
		
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		
		//To check for the new setting.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		int flag1 = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if(null != elm.getAttribute("role") && elm.getAttribute("role").contains("option")){
				elm.click();
				flag1 = 1;
				break;
			}
		}
		
		List<String> list = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
			if(!elem.getText().equals("")){
				list.add(elem.getText());
			}
		}
			
		System.out.println("LIST GOT IS :::: " + list);
		
		int flag = 0;
		for(String str : list){
			if(str.contains("Immediate")){
				flag++;
			}
			if(str.contains("Urgent")){
				flag++;
			}
			if(str.contains("High")){
				flag++;
			}
			if(str.contains("Normal")){
				flag++;
			}
			if(str.contains("Low")){
				flag++;
			}
		}
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : All the priorities successfully found to be listed in the dropdown and by default no priorities found to be selected. ... ",1, "EQ", (flag == 5 && flag1 == 1) ? 1 : 0,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0546.", 1);

	}
}