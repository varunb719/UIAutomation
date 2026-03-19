package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W145 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting order is retained for Tasks | Profile  page for �File Format� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W145");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_W145(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W144.", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		
		String path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";
		
		String path2 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Broadpeak Tv/stream202.ismv";
				
		String Path3 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path1);
			try {
				AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		parameters = new Vector();
		parameters.addElement(path2);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		parameters = new Vector();
		parameters.addElement(Path3);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
			
		Profiler.accessProfiler().waitForTaskFinished();
		Navigator.navigateTo("Profiles");
		String Xpath1 = "//th[text()='File Format']";
		WebElement elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath1));
		TLM.accessTLM().addReport("Clicking on File ", WebUtility.accessWebUtility().clickElement(elem1));
		String Xpath2  = null;
		List<WebElement> elem_list;
		while(true)
		{
			Xpath2 = "//div[@class='dgrid-sort-arrow ui-icon']";
			elem_list = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath2));
			if(elem_list.size()==1)
				break;
			else
				TLM.accessTLM().addReport("Clicking on File ", WebUtility.accessWebUtility().clickElement(elem1));
		}
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		/** To get the list of sorted file.. **/
		List<String> list = new LinkedList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-File-Format")){
				list.add(elm.getText());
			}
		}
		
		
		int flag = 0;
		if(list.get(0).contains("MP4")){
			flag++;
		}
		if(list.get(1).contains("MP4")){
			flag++;
		}
		if(list.get(2).contains("MXF")){
			flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Files format successfully got sorted on clicking the sort icon .......", 1, "EQ",
				flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W145.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}