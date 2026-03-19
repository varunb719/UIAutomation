package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that default word list if deleted can be restored");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_N_0036");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_N_0036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_N_0036", 1);
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		WebElement wbObj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabel(wbObj, "All", "CheckBox", "ON", "Backward");
		
		WebElement webelem =  Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@class='dgrid-row-table']//th[1]"));
			WebUtility.accessWebUtility().clickElement(webelem);
			TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < All checkbox > ....", 1, "EQ", 1, 1);
		
		
		// Click delete button
		wbObj=ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
//		for(WebElement e: ElementParser.accessParser().getListOfElements("span", wbObj))
//		{
//			if(e.getText() != null && e.getText().equals("Delete"))
//					{
//				       TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Delete button.",1,"EQ",
//								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//				       break;
//					}
//		}
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		// Confirm on popup
		WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement e: ElementParser.accessParser().getListOfElements("input", popupelem))
		{
		if(e.getAttribute("value") != null && e.getAttribute("value").equals("OK"))
					{
				 TLM.accessTLM().addReport(	" [ REPORT | Testcase ] :Confirm deletion.",1,"EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				    
				       break;
					}
		}
		Browser.getBrowserInstance().delay(10);
		//Restore
//		wbObj=ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
//		for(WebElement e: ElementParser.accessParser().getListOfElements("span", wbObj))
//		{
//			if(e.getText() != null && e.getText().equals("Restore"))
//					{
//				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] :Clicked on restore button.",1,"EQ",
//						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//				   
//				       break;
//					}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Restore");
	popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
	 for(WebElement e: ElementParser.accessParser().getListOfElements("option", popupelem))
		 {
		 //Select wordlist to restore
			 if(e.getText().equals("All"))
					 {
				 TLM.accessTLM().addReport(	" [ REPORT | Testcase ] :Selected wordlist All.",1,"EQ",
							WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				        break;
					 }
		 }
			

		 for(WebElement e3: ElementParser.accessParser().getListOfElements("a", popupelem))
		 {
			 if(e3.getText().equals("Restore"))
			 {
				 TLM.accessTLM().addReport(	" [ REPORT | Testcase ]  wordlist All restored.",1,"EQ",
							WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				       break;
					 }
		 }
		 String confirm = null;
		 try{
			 confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			 TLM.accessTLM().addReport("[ REPORT | Testcase ] : Wordlist \"All\" is restored ", 1,"EQ",
				                    confirm.contains("1 word list(s) restored") ? 1 : 0, 1);
		 }catch(Exception e){
			 TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Wordlist \"All\" is restored . Reason : " + e.getMessage() ,1,"EQ",0, 1);
			 }
		 
		 flag=0;
		 ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser1.getElementObj();
			List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
			for (WebElement Name : SettingName) {
				if (Name.getText().equals("All")) {
					flag=1;
					break;
				}
			}
			
			TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Wordlist All verified ",1,"EQ",flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_N_0036..... ", 1);
	}
}

