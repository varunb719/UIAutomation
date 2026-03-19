package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0060 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify search of conformance checks works on basis of Enabled.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0060");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0060(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0060", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		int yes = get_SearchData("Enabled","Yes ","1","6004");
		Browser.getBrowserInstance().delay(10);
		TLM.accessTLM().addReport("Verify search of conformance checks works on basis of Enabled {YES}.", 1, "EQ", yes, 1);
		int no = get_SearchData("Enabled","No ","1","19606");
		TLM.accessTLM().addReport("Verify search of conformance checks works on basis of Enabled {NO}.", 1, "EQ", no, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0060 ..... ",1); 	
	}
	/*******************
	 * This method is used to return 1/0 based on criteria
	 *******************/
	public int get_SearchData(String att1, String att2, String start, String end ) {
		String condition = null;
		int flag  = 1;
		if(att2.contains("Yes")) {
			condition = "True";
		}
		else if(att2.contains("No")) {
			condition = "False";
		}
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText(att1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(att2);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		Browser.getBrowserInstance().delay(10);
		HashSet<String> h = new HashSet<String>();
		ArrayList<WebElement> Element = new ArrayList<WebElement>();
		List<WebElement> eleList = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
		JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
		String Xpath = null;
		while(!start.equals(end)) {
			start = end;
			eleList = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
			for(WebElement itr : eleList) {
			    if(itr.getAttribute("checkid")!=null && itr.getAttribute("alt")!=null) {
			    	h.add(itr.getAttribute("checkid"));
			    	Element.add(itr);
			    	if(!itr.getAttribute("alt").contains(""+condition+"")) {
			    		flag = 0; break;
			    	}
			    }
			}
			end = Element.get(Element.size()-1).getAttribute("checkid");
			exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			Xpath = "//div[@class = 'dgrid-scroller']//div[@checkid='"+end+"']";
			WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			exc.executeScript("arguments[0].scrollIntoView();", ele2);
			end = Element.get(Element.size()-1).getAttribute("checkid");
		}
		System.out.println("Hash_size: "+h.size());
//		int size = h.size();
		h.clear();
		Element.clear();
		return flag;
	}
}