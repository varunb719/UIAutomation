package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
public class TP_B_0024 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that while registering a Watch Folder/Smart folder the version name is displayed correctly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0024");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0024 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().importTestplan("AllFormatTP_3_Versions.xml");
		
		int flag=0;
		
		objBrowser.delay(8);

		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);

		
		String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		 TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path1});
		map.put("Name:",new String[]{"SmartFolder_TP_B_0024"});

		/** According to 7.2 **/
		List<WebElement> list = new ArrayList<WebElement>();

		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
						.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
//				web.clear();
				String[] path = map.get("Path");
				web.sendKeys(path[0]);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}

		// To open the folder in left pane
		Browser.getBrowserInstance().delay(3);

		// Click on Register Smart Folder Button
		WebElement webElement = ElementParser.accessParser().processElementAsForm("SMARTFOLDERREGISTER")
				.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(webElement, "div", "RegisterBtn");

		// Pop up will Appear
		WebElement popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		list.clear();
		for (String s : map.keySet()) {
			if (s.equalsIgnoreCase("Name:")) {
				list = ElementParser.accessParser().getListOfElements("input", popElement);
				for (WebElement element : list) {
					if (null != element.getAttribute("data-dojo-attach-point")
							&& element.getAttribute("data-dojo-attach-point").equals("sfNameText")) {
						element.clear();
						String[] path = map.get("Name:");
						element.sendKeys(path[0]);
						break;
					}
				}
			}
			if (s.equalsIgnoreCase("Description:")) {
				String[] path = map.get("Description:");

				WebUtility.accessWebUtility().editFormElementForLabel(popElement, "Description:", "Textarea", path[0],
						"Forward");
			}

		}


		WebUtility.accessWebUtility().selectPopupFormButton(popElement, "input", "wizardnext");
		
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopup("Smart Folder : Pre-QC Filter");
		
		WebUtility.accessWebUtility().selectPopupFormButton(popElement, "input", "browseBtn");
		
		
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", popElement)) {
			if (elm.getText().contains("AllFormatTP_3_Versions")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", elm)) {
					if (elem.getText().contains("Select Version")) {
						elem.click();
						break outer;
					}
				}
			}
		}
		flag=0;
		WebElement versionitem = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("td", versionitem)) {
			System.out.println("The value entered in the value is    " + e.getText());
			if (e.getText().equals("2")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : VERIFIED BY FINDING AND CLICKING ON THE TEST PLAN VERSION.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				flag=1;
				break;
			}
		}
		
		TLM.accessTLM().addReport("VERIFICATION OF TET PLAN VERSION WHILE REGISTERING A SMART FOLDER. ", 1, "EQ", flag, 1);
		
	
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0024 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AllFormatTP_3_Versions");
     }
}