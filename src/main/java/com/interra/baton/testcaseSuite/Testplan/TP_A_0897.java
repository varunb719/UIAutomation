package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;


import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0897 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the summary of the test plan while registering smart folder ..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0897");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0897(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0897. ",1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		/**
		 * Adding the Pre QC condition */
		String summary=null;
		String message=null;
		TreeMap<String, TreeMap<String, String[]>> map= new TreeMap<String,	TreeMap<String,String[]>>(); 
		TreeMap<String, String[]> inneMap= new  TreeMap<String, String[]>(); 
		TreeMap<String, String[]> inneMap1= new	  TreeMap<String, String[]>(); 
		inneMap.put("Path", new String[]{path});
		inneMap.put("Name:", new String[]{"Seetting Smart Folder"});
		inneMap.put("summary:", new String[]{"summary of the smaret folde"});
		map.put("Basic Information", inneMap); 
		inneMap1.put("File Name:", new  String[]{"matches","*.*"});
		inneMap1.put("QC with Test Plan:", new String[]{"Audio Test Plan"});
		inneMap1.put("Priority:", new String[]{"Immediate"});
		map.put("Pre-QC Filters", inneMap1);
		Browser.getBrowserInstance().setAPIStepMark(20);	  
		SmartFolder.accessSmartFolder().registerSmartFolderWithSettings(map);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		int flag=0;
		for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if(ele.getText().contains("Material eXchange Format (MXF) Test Plan"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found", 1, "EQ", 1,1);
				flag++;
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
				TLM.accessTLM().addReport("Report|Testcase]: summary obtained on hovering:"+elem.getAttribute("title"), 1);
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Testplan found.Operation complete", 1, "EQ", flag, 1);		
		TLM.accessTLM().addReport("Report|Testcase]: Both texts obtained are same:", 1, "EQ", message.equals(summary) ? 1:0, 1);
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.sendKeys(Keys.ESCAPE).build().perform();
		SuiteUtility.accessSuiteUtility().closeBatonPopup();	
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0897", 1);
	}
}
