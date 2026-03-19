package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the field 'Clean up tasks older than number of days' does not accept alphabets, alphanumerics and special char.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0048");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0048 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0048 ...", 1);

		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");
		Browser.getBrowserInstance().delay(3);

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		int flag = 0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", form)) {
//			if (elem.getText().contains("Cleanup Tasks older than (number of days)")) {
			if (elem.getText().contains("Remove tasks older than (number of days)")) {
				for (WebElement elm : ElementParser.accessParser().getListOfElements("input", elem)) {
					if (null != elm.getAttribute("type") && elm.getAttribute("type").equals("checkbox")) {
						elm.click();
						break outer;
					}
				}
			}
		}
		String str[] = new String[] {"interra" , "Interra123" , "@#$" };

		List<String> list = new ArrayList<String>();

		for (String s : str) {
			loop: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", form)) {
				if (elem.getText().contains("Remove tasks older than (number of days)")) {
					for (WebElement elm : ElementParser.accessParser().getListOfElements("input", elem)) {
						try {
							if (elm.isDisplayed() && elm.getAttribute("type").contains("text")) {
								elm.sendKeys(s);
								System.out
								.println("TOOLTIP" + SuiteUtility.accessSuiteUtility().getToolTipMessage(true));
								list.add(SuiteUtility.accessSuiteUtility().getToolTipMessage(true));
								elm.sendKeys("");
								elm.clear();
								break loop;
							}
						} catch (Exception e) {
							System.out.println("EXCEPTION GOT ");
						}
					}
				}
			}
		}

		for(String str1 : list){
			if(str1.contains("Please enter a numeric value.")){
				flag++;
			}
		}

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Task cleanup older than number of days only accepts numeric value  ... ",
				1, "EQ", (flag > 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0048.", 1);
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