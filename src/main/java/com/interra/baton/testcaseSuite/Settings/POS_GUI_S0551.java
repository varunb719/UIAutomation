package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0551 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Task clean up policy page has been added in Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0551");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0551 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0551 ...", 1);

				
		Others.accessOthers().gotoOthers();
		
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");
		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
		Browser.getBrowserInstance().delay(5);
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		List<String> list = new ArrayList<String>();
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(null != elm.getAttribute("title") && !(elm.getText().equals(""))){
				list.add(elm.getText());
			}
		}
		
		int flag = 0;
		
		for(String str : list){
			if(str.contains("Start removing tasks when task count is more than (Hard cleanup limit)")){
				flag++;
			}
			if(str.contains("Number of tasks to retain (Soft cleanup limit)*")){
				flag++;
			}
			if(str.contains("Remove tasks older than (number of days)")){
				flag++;
			}
			if(str.contains("Cleanup interval")){
				flag++;
			}
//			if(str.contains("Different cleanup policy settings [Failed and Warning Tasks only]")){
//				flag++;
//			}
		}
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Task clean up page successfully found to be displayed  ... ",
				1, "EQ", (flag == 4) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0551.", 1);

	}
}