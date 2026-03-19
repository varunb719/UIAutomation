package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y171 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	public TreeMap<String, ArrayList<String>> AddRemove;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that column configuration icon is displayed in Search page>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y171");
		attributeMap.put("SVN_REVISION","72262");	
	}
	
	public POS_GUI_Y171(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y171, POS_GUI_Y171 ..... ",1);
		
		//Naviagte to Tasks-> Search.
		
		
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		//Clicking on Search Button
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(
						" [ REPORT | searchTasks ] : Clicking done on the Search "
								+ e.getText()
										.trim() + " .. ",
						1,
						"EQ",
						WebUtility.accessWebUtility().clickElement(
								e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		
		//POS_GUI_Y171
		//Verify Configure Column Button.
		ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc = ConfigureColumnButton.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			if(e.getAttribute("title").contains("Configure Columns")){
				
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Configure button is Displayed", 1, "EQ",
						e.isDisplayed() ? 1 : 0, 1);
				break;
			}
			
		}
		//POS_GUI_Y171
		
		AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("File");
		ColumnsToRemove.add("Scheduled at");
		ColumnsToRemove.add("Result");
		AddRemove.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		int flag = 1 ;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			String s = elem.getText();
			if(s.equals("File") || s.equals("Scheduled at") || s.equals("Result")){
				flag = 0;
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : The given columns has been removed", 1, "EQ",flag, 1);
			}
		}
		if(flag == 1){
			TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : The given columns has been removed", 1, "EQ",flag, 1);
			
		}
	}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y171 ..... ",1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		//Clicking on Search Button
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(
						" [ REPORT | searchTasks ] : Clicking done on the Search "
								+ e.getText()
										.trim() + " .. ",
						1,
						"EQ",
						WebUtility.accessWebUtility().clickElement(
								e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		AddRemove.clear();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("File");
		ColumnsToAdd.add("Scheduled at");
		ColumnsToAdd.add("Result");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		/**  Delete Task. */
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
    
		
	}
}


