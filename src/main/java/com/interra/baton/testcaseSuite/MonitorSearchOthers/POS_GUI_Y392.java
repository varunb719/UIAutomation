package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y392 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify user is able to search streams having errors of 'Narrow/Full Range'.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y392");
		attributeMap.put("SVN_REVISION", "65370");
	}

	public POS_GUI_Y392(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y392 ..... ", 1);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);
		
		List<String> internalList= new ArrayList<String>();
		// Enable check of Narrow/Full Range" present under "Video Signal Level of Global Test plan
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		HashMap<String, ArrayList<String>> map2 = new HashMap<String, ArrayList<String>>();
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Browser.getBrowserInstance().delay(2);
//		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[@src='/resource/image/new_image/vq_dropdown_hidden.png']"));
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dropdownhidden']"));
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(el);		
		WebUtility.accessWebUtility().clickElement(el);
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map2.put("Narrow/Full Range", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map2);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);

		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/bodyguard.mp4";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		// To create the search criteria.
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Video/Image Signal Levels");
		map1.put("Video/Image", list);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map, map1, "OFF", "POS_GUI_Y392");
		
		//To logout and again login.
		/**
		 * Now open a save query
		 */
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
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
				.processElementAsForm("DELETESEARCHQUERY");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("POS_GUI_Y392")){

				TLM.accessTLM()
				.addReport(
						" [ REPORT | Testcase ] : Clicking done on the TestPlanSave saved query  "
								 + "..... ",
						1,
						"EQ",
						WebUtility.accessWebUtility()
								.clickElement(elem) == 1 ? 1 : 0, 1);
		break;
			}
		}
		internalList.clear();
		internalList=this.conditionCheck();
			if( internalList.contains("bodyguard.mp4") ) {
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] :  user is able to search streams having errors of 'Narrow/Full Range........"
									 + " .. ", 1, "EQ", 1, 1);
					
			}
			else{
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] : user can save a filter searched on basis of Test Plan and then user can see this searched filter using Select saved Search...."
								 + " .. ", 1, "EQ", 0, 1);
			  }
		
		
}
		
		
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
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
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y392 ..... ", 1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y392");
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

	}
}