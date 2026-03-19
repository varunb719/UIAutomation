package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_575 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Veiryf that option to select e-mail template is displayed in Smart folder alerts with all the e-mail templates in drop down.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_575");
		attributeMap
				.put("SVN_REVISION",
						"66448");
	}

	public SF_A_575(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_575 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
		
	    SmartFolder.accessSmartFolder().clickonAddFilter(path);
	    List<String> alertelem=new ArrayList<String>();
		WebElement elem=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("input", elem)){
		if(element.getAttribute("data-dojo-attach-point")!=null && element.getAttribute("data-dojo-attach-point").equals("configureBtn")){
			element.click();
			break;
		}
		}		
		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopup(
				"Edit Alert Details");	
        for(WebElement element2:ElementParser.accessParser().getListOfElements("option", element)){
        	alertelem.add(element2.getText());
        }
        		
		
		
		
		if( alertelem.contains("Detailed Alert E-mail") && alertelem.contains("Task Summary Alert E-mail") && alertelem.contains("Short Notification Alert E-mail")&& alertelem.contains("Detailed Profile Alert E-mail")
				&& alertelem.contains("New Template") 
				){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :E-mail template is displayed and all the registered E-mail templates are being displayed in the drop down....."
	  						 + " .. ", 1, "EQ", 1, 1);
			return;
		}
		
	    
	    
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : E-mail template is displayed and all the registered E-mail templates are being displayed in the drop down.:...."
	  						 + " .. ", 1, "EQ", 0, 1);
		   
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_575 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
	
	}

}
