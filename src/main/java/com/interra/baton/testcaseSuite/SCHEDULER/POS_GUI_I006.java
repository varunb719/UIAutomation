package com.interra.baton.testcaseSuite.SCHEDULER;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class POS_GUI_I006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that application allows to select multiple files simultaneously ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I006");
		attributeMap.put("SVN_REVISION","64389");
	}

	public POS_GUI_I006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I006.",	1);
		/**
		 * Register a  Shared Location
		 * List of file schedule
		 * 1.Main Hoon Don.mp3 2.Err_Omkara.mp3 
		 */
		List<String> fileScheduleList=new ArrayList<String>();
		fileScheduleList.add("Main Hoon Don.mp3");
		fileScheduleList.add("Err_Omkara.mp3");
		List<String> internalList= new ArrayList<String>();
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		/************************************************/
		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb=elementparser.getElementObj();
		for(String s: fileScheduleList){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, s, "CheckBox","ON","Backward");
		}
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		/***   Clicking on the Verification button ***/
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, "Audio Test Plan");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "verwizsubmit");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag=0;
		internalList=this.conditionCheck(); internalList.remove("");
		if(internalList.size()==3){
			if(internalList.contains("File") && internalList.contains("Err_Omkara.mp3") && internalList.contains("Main Hoon Don.mp3")){
				flag = 1;
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Scheduler ] : 'The application allows to select multiple files simultaneously.", 1, "EQ", flag, 1);
	}
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0 )
				break;
		}
		List<String> list1= new ArrayList<String>();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l){
			Table objTable = new Table(elem);  
			for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
				list1.add(ele.getText());
			}
		}
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I006 ..... ",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
