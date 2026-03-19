package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0896 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the summary when rescheduling a task using button reschedule with.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0896");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0896 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0896.",1);
		int flag=0;
		/** Schedule a task. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive"
				+ File.separator + "BTN" + File.separator + "Upto_2018"+File.separator+"Bayerischer Rundfunk"
				+File.separator+"BTN-28670"+File.separator+"NET-02365 - BR"+File.separator+"151215EXMM00780_P12_FAIL.mxf","Material eXchange Format (MXF) Test Plan", "Normal");
		String summary=null;
		String message=null;

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		//  Click to Reschedule the file
		WebElement element = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(element, "151215EXMM00780_P12_FAIL.mxf", "CheckBox" ,"ON", "Backward");
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		loop:for(WebElement ele: ElementParser.accessParser().getListOfElements("span", element))
		{
			if(ele.getAttribute("name") != null && ele.getAttribute("name").equals("Reschedule"))
			{
				TLM.accessTLM().addReport("Report|Testcase]:Clicked on dropdown icon to reschedule with",1,"EQ",
						WebUtility.accessWebUtility().clickElement(ele) ==1 ? 1:0 ,1);
				try
				{
					WebElement inner=ElementParser.accessParser().processElementAsForm("RESCHEDULE_WITH").getElementObj();
					for(WebElement eleminner: ElementParser.accessParser().getListOfElements("a", inner))
					{
						if(eleminner.getText().equals("Reschedule With") && eleminner.isDisplayed())
						{
							TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with",1,"EQ",
									WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0 ,1);
							break loop;
						}
					}
				}
				catch(Exception e) {
					TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with"+e.toString(),1);
				}
			}
		}
		Browser.getBrowserInstance().delay(4);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		// Hover on the testplan name
		for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if(ele.getText().contains("Material eXchange Format (MXF) Test Plan"))
			{
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found", 1, "EQ", 1,1);
				JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
				exc.executeScript("arguments[0].scrollIntoView();", ele);
				List<WebElement> col=ElementParser.accessParser().getListOfChildElements(ele);
				WebElement elem =col.get(1);
				Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(elem).perform();
				// Get summary
				summary=col.get(2).getText();
				TLM.accessTLM().addReport("Report|Testplan summary is:,"+summary,1);
				message=	col.get(1).getAttribute("title");
				TLM.accessTLM().addReport("Report|Testcase]: Summary obtained on hovering:"+elem.getAttribute("title"), 1);
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Testplan found.Operation complete", 1, "EQ", flag, 1);		
		TLM.accessTLM().addReport("Report|Testcase]: Both texts obtained are same:", 1, "EQ", message.equals(summary) ? 1:0, 1);
		Actions action = new Actions(objBrowser.getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0896", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}

