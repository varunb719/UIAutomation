package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_C018 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map = new TreeMap<String, String>();
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that disable content location connection are displayed correctly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C018");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_C018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C018.", 1);

		/** Now Registering a Shared Location */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\TestStreams";
		map.put("Location *", path);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		Browser.getBrowserInstance().delay(5);

		
		//To disable the content location
		String [] contentLoc = new String[1] ;
		contentLoc[0] = map.get("Location *");
		ContentLoc.accessContentLoc().disableConLocation(contentLoc, 1);
		Browser.getBrowserInstance().delay(5);
		String src = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text() = '"+contentLoc[0]+"']/../following-sibling::*[2]/div")).getAttribute("class");
		
		System.out.println("SRC GOT IS ::: " + src);
		
		TLM.accessTLM().addReport(" [ TestCase | POS_GUI_C18  ] : Disable content location connection are displayed correctly.", 1,
				"EQ", src.contains("false") ? 1 : 0 , 1);
		
		//To enable the cntent location
		String [] contentLoc1 = new String[1] ;
		contentLoc1[0] = map.get("Location *");
		ContentLoc.accessContentLoc().EnableConLocation(contentLoc1, 1);
		Browser.getBrowserInstance().delay(5);
		String src1= Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text() = '"+contentLoc[0]+"']/../following-sibling::*[2]/div")).getAttribute("class");
		
		System.out.println("SRC GOT IS ::: " + src1);
		
		TLM.accessTLM().addReport(" [ TestCase | POS_GUI_C019  ] : Enabled content location connection are displayed correctly.", 1,
				"EQ", src1.contains("true") ? 1 : 0 , 1);
						
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_C018.", 1);
		String[] content = new String[1];
		content[0] = map.get("Location *");
		Navigator.navigateTo("Content Locations");
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);
	}
}