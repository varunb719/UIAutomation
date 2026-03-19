package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.List;
import javax.mail.Folder;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class POS_GUI_I355 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int flag = 0;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check by specifying cores while scheduling so that the specified cores is less than the cores per task specified globally");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I355,POS_GUI_I356");
		attributeMap.put("SVN_REVISION", "92421");
		attributeMap.put("Edition", "NotSL8");
	}
	public POS_GUI_I355(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I355", 1);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "8"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(60);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-ANIMAX.MXF";
		ScheduleTask(Path, "AllFormatTestPlan", "High");
		TLM.accessTLM().addReport("The number of allocated core is showing same in Global Checker",1,"EQ",flag,4);
		/** Wait for completion of file. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int result = ReschedueTask(Path,"AllFormatTestPlan",4, "High");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TLM.accessTLM().addReport("[ POS_GUI_I356 ] :  The number of allocated core is showing same in Global Checker While Rescheduing File ",1,"EQ",result,4);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_I355", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}
	public void ScheduleTask(String Path,String TestPlan,String Priority){
		TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : This API schedule File/Folder for verification.", 1);
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> list = new ArrayList<WebElement>();
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				//				web.clear();
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = null;
		WebElement wb = null;
		try {
			elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
			wb = elementparser.getElementObj();
			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		}catch(Exception error) {}
		//Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return;
		}
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, TestPlan);
		//Setting Priority
		if (Priority.equals("null")){
			this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
		} else {
			/******** Select Priority. *********/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
				try{
					if(elem.getText().contains(Priority)){
						this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
								1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					}
				} catch(Exception e){	}
			}
		}
		WebElement elem =  SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element : ElementParser.accessParser().getListOfElements("option", elem)){
			if(element.getText().equals("1") || element.getText().equals("2") || element.getText().equals("3") || element.getText().equals("4"))
				flag++;
		}
		Folders.accessFolders().clickverifybutton(webelementpop);
	}
	public int ReschedueTask(String Task, String TestPlan, int Core, String Priority) {
		Navigator.navigateTo("TASKS");
		String[] TaskName = {"TEST-ANIMAX.MXF"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task1:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task1, "CheckBox", "ON", "Backward");
		}
		
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		loop:for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Reschedule"))
			{
				TLM.accessTLM().addReport("Report|Testcase]:Clicked on dropdown icon to reschedule with",1,"EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0 ,1);
				try
				{
					WebElement inner=ElementParser.accessParser().processElementAsForm("RESCHEDULE_WITH").getElementObj();
					for(WebElement element: ElementParser.accessParser().getListOfElements("a", inner))
					{
						if(element.getText().equals("Reschedule With") && element.isDisplayed())
						{
							TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with",1,"EQ",
									WebUtility.accessWebUtility().clickElement(element) ==1 ? 1:0 ,1);
							break loop;
						}
					}
				}
				catch(Exception e) {
					TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with"+e.toString(),1);
				}
			}
		}
		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, TestPlan);
		//Setting Priority
		if (Priority.equals("null")){
			this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
		} else {
			/******** Select Priority. *********/
			for (WebElement elem1 : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
				try{
					if(elem1.getText().contains(Priority)){
						this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
								1,"EQ",WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					}
				} catch(Exception e){	}
			}
		}
		int flag1=0;
		WebElement elem1 =  SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element : ElementParser.accessParser().getListOfElements("option", elem1)){
			if(element.getText().equals("1") || element.getText().equals("2") || element.getText().equals("3") || element.getText().equals("4"))
				flag1++;
		}
		Folders.accessFolders().clickverifybutton(webelementpop);
		Browser.getBrowserInstance().delay(4);
		return flag1;
	}
}

