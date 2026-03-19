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

public class TP_O_0059 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify search of conformance checks works on basis of Severity.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0059");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0059(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {	
		
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0059", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		int Serious = get_SearchData("Severity","Serious ","1","6004");
		Browser.getBrowserInstance().delay(10);
		TLM.accessTLM().addReport("Conformance checks works on basis of Severity.{Serious}", 1, "EQ", Serious, 1);
		int Warning = get_SearchData("Severity","Warning ","1","6024");
		Browser.getBrowserInstance().delay(10);
		TLM.accessTLM().addReport("Conformance checks works on basis of Severity.{Warning}", 1, "EQ",Warning, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0059 ..... ",1); 	
	}
	public int get_SearchData(String att1, String att2, String start, String end ) {
		int result = 1;
		String condition = att2;
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText(att1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(att2);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		Browser.getBrowserInstance().delay(10);
		HashSet<String> h = new HashSet<String>();
		ArrayList<WebElement> Element = new ArrayList<WebElement>();
		List<WebElement> eleList1 = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
		List<WebElement> eleList2 = ElementParser.accessParser().getListOfElements("span", CommonUtility.getElement("SCROLLER"));
		JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
		while(!start.equals(end)) {
			start = end;
			eleList1 = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
			for(WebElement itr : eleList1) {
			    if(itr.getAttribute("checkid")!=null) {
			    	h.add(itr.getAttribute("checkid"));
			    	Element.add(itr);
			    }
			}
			eleList2 = ElementParser.accessParser().getListOfElements("span", CommonUtility.getElement("SCROLLER"));
			for(WebElement itr : eleList2) {
			    if(itr.getAttribute("role") != null && itr.getAttribute("role").contains("option")) {
			    	if(!itr.getText().contains(condition.trim())) {
			    		result = 0;
			    		break;
			    	}
			    	
			    }
			}
			end = Element.get(Element.size()-1).getAttribute("checkid");
			exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", getWebeleElement(end));
			end = Element.get(Element.size()-1).getAttribute("checkid");
		}
		System.out.println("Result Value is "+ result);
		try {
			return result;
		}
		finally {
			h.clear();
			Element.clear();
			eleList1.clear();
			eleList2.clear();
		}
	}
	
	public WebElement getWebeleElement(String data) {
		String Xpath = "//div[@class = 'dgrid-scroller']//div[@checkid='"+data+"']";
		WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return ele2;
	}
}