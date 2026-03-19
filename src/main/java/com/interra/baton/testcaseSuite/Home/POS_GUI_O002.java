package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O002 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Look and feel of the home page of the application (All Tasks page).");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O002");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O002 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O002",	1);
		
		
		/**  Check for Tab options in Header. **/
		int header_flag = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("HEADER_MENU").getElementObj();
		for(WebElement elem : wb.findElements(By.tagName("a"))){
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("TASKS"))
			{
				header_flag++;
			}
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("PLANNER"))
			{
				header_flag++;
			}
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("FOLDERS"))
			{
				header_flag++;
			}
			if(elem.getAttribute("name") != null && elem.getAttribute("name").equals("SETUP"))
			{
				header_flag++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tasks, Planner, Folder and Setup tabs are available !!.",1,"EQ", (header_flag == 4 ? 1:0), 1);
		
		/**  Check Sub-Task options **/
		int sub_task_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(elem.getText() != null && elem.getText().equals("Tasks"))
			{
				sub_task_flag++;
			}
			if(elem.getText() != null && elem.getText().equals("Profiles"))
			{
				sub_task_flag++;
			}
			if(elem.getText() != null && elem.getText().equals("Search"))
			{
				sub_task_flag++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tasks, Profile, Search Sub-tasks are available !!.",1,"EQ", (sub_task_flag == 3 ? 1:0), 1);
		
		
		/**  Check option in dropdown. **/
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Clickd on Right Side Drop Down button in header Section", 1);   
			}
		}
		
		int dropdpwn_text_flag = 0;
		WebElement alertpopup=SuiteUtility.accessSuiteUtility().getAlertPopup();
		List<WebElement> alertelement=ElementParser.accessParser().getListOfElements("span",alertpopup);
		for(WebElement element:alertelement){
			if(element.getText() != null && element.getText().equals("Change Password"))
			{
				dropdpwn_text_flag++;
			}
			if(element.getText() != null && element.getText().equals("My Preferences"))
			{
				dropdpwn_text_flag++;
			}
			if(element.getText() != null && element.getText().equals("About"))
			{
				dropdpwn_text_flag++;
			}
			if(element.getText() != null && element.getText().equals("Logout"))
			{
				dropdpwn_text_flag++;
			}
		}	
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Dropdown is available on top right corner of page with "
				+ "options Change password, My preferences, About, Logout !!.",1,"EQ", 
				SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition") ? 2 : dropdpwn_text_flag, 
						SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition") ? 2 : 4);
		
		int button_flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement element:ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(element.getAttribute("class").equals("buttonpanel"))
			{
				for (WebElement elem:ElementParser.accessParser().getListOfElements("a", element))
				{
					if(elem.getText().equals("Summarize Result"))
					{
						button_flag++;
					}
					
					if(elem.getText().equals("Delete"))
					{
						button_flag++;
					}
				}
			}
		}
		
		for (WebElement element:ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(element.getAttribute("class").equals("buttonpanel"))
			{
				for (WebElement elem:ElementParser.accessParser().getListOfElements("span", element))
				{
					if(elem.getText().equals("Save Reports"))
					{
						button_flag++;
					}
					if(elem.getText().equals("Reschedule"))
					{
						button_flag++;
					}
					if(elem.getText().equals("Compare"))
					{
						button_flag++;
					}
				}
			}
		}
		
		System.out.println("FLAG :: " + button_flag);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summarize result, Compare, save reports, Reschedule and Delete tab is displayed on bottom of page. !!.",1,"EQ", (button_flag == 5 ? 1:0), 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O002",1); 
     }
}

