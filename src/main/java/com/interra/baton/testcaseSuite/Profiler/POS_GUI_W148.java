package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W148 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting order is retained for Tasks | Profile | Recent Profiles page for �Result� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W148");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_W148(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W148.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/smallStream/abc.mp3";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Broadpeak Tv/stream202.ismv";
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/UniCodeMP3/abc.h264";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		Vector parameters2 = new Vector();
		parameters2.addElement(path2);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters2);
		} catch (Exception e) {
			e.printStackTrace();
		}

		Vector parameters3 = new Vector();
		parameters3.addElement(path1);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters3);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Profiler.accessProfiler().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
		
		
		String Xpath1 =  "//th[text()='Result']";
		WebElement elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath1));
		TLM.accessTLM().addReport("Clicking on Result Column ", WebUtility.accessWebUtility().clickElement(elem1));
		
		String Xpath2  = null;
		List<WebElement> elem_list;
		while(true)
		{
			Xpath2 = "//th[text()='Result' and contains(@class,'sort-down')]";
			elem_list = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath2));
			if(elem_list.size()==1)
				break;
			else
				TLM.accessTLM().addReport("Clicking on File ", WebUtility.accessWebUtility().clickElement(elem1));
		}
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", form)){
//			if(null != elem.getAttribute("class")  && elem.getAttribute("class").contains("field-ResultAfterReview dgrid-sortable") ){
//				elem.click();
//				break;
//			}
//		}
//		
//		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
//			if (null != elm.getAttribute("class")&& elm.getAttribute("class").contains("field-ResultAfterReview dgrid-sortable dgrid-sort-down")) {
//				for (WebElement wb : ElementParser.accessParser().getListOfElements("div", elm)) {
//					wb.click();
//					System.out.println("Successfully clicked on the scheduling time sorting");
//					break outer;
//				}
//			} 
//		}

		/** To get the list of sorted file.. **/
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		List<String> list = new LinkedList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("a", form)) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("FileNameLink")) {
				list.add(elm.getText());
			}
		}

		System.out.println("LIST GOT IS :::: " + list);
		int flag = 0;
		if(list.get(0).contains("abc.mp3")){
			flag++;
		}
		if(list.get(1).contains("stream202.ismv")){
			flag++;
		}
		if(list.get(2).contains("abc.h264")){
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Files successfully got sorted on clicking the sort icon.", 1, "EQ",	flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W148.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}