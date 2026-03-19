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
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_875 {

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
						"<Verify that on resuming/suspending from Smart folder listing page, button inside smart folder should be changed to resume/suspend watching inside smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_875");
		attributeMap
				.put("SVN_REVISION",
						"66225");
	}

	public SF_A_875(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_875 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 */
	     map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2"});
		map1.put("Name:",new String[]{ "SmartFolderwatch_2"});
		map1.put("Description:", new String[]{"SmartFolderwatch_2 without Settings"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
        String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
        //System.out.println("The toaster message is   "+s);
		//Click on Resume watching
        
//        //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(map1.get("Path")[0]);
        SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(map1.get("Path")[0]);
        
        ArrayList<String> list= new ArrayList<String>();
        list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2");
        SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up new files only" );
        
        
        
    	  String[] path=map1.get("Path");
    	  
		
        if(path[0].startsWith("ftp://btngui@")){
			//System.out.println("Running Smart Folder Test cases is of FTP location");
		}
		else{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path[0]=path[0].replaceAll("/", "\\\\");
			//System.out.println("The smart Folder Path is    "+path[0]);
			}
			else{
				//System.out.println("Code is running in Mac");
			}
		}
		

		// SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

		Browser.getBrowserInstance().delay(10);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("HEADER_SETTING")
								.getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(
							"dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport(
								"MESS : Home | Click on Right Side Drop Down button in header Section",
								1);
			}
		}
		// TODO: Check in Master need to do it as
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("HEADER_SETTING")
								.getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(
							"upButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport(
								"MESS : Home | Click on Right Side Up button in header Section",
								1);
			}
		}
		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openSmartFolder(path[0]);
		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"span",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().equals(
					"Post QC Filters (Applied in the order shown)")) {
				element.click();
				break;
			}
		}
		int count =0;
		WebElement element = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM").getElementObj();
        
        for(WebElement elem:ElementParser.accessParser().getListOfElements("button", element)){
        	//System.out.println("The text of the elem is   "+elem.getText());
        if(elem.getText().trim().equalsIgnoreCase("Suspend Watching")){
        	count=1;
        	break;
        }
        }
        
		  //Now Suspend watching
		  SmartFolder.accessSmartFolder().smartFolderSuspendWatching(list);
		  //Now Validating Again that it has stop watching 
		  
		  SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

			Browser.getBrowserInstance().delay(10);
			for (WebElement element1234 : ElementParser.accessParser()
					.getListOfElements(
							"div",
							ElementParser.accessParser()
									.processElementAsForm("HEADER_SETTING")
									.getElementObj())) {
				if (null != element1234.getAttribute("data-dojo-attach-point")
						&& element1234.getAttribute("data-dojo-attach-point").equals(
								"dropDownButton")) {
					element1234.click();
					this.objBrowser.objTLM
							.addReport(
									"MESS : Home | Click on Right Side Drop Down button in header Section",
									1);
				}
			}
			// TODO: Check in Master need to do it as
			for (WebElement element12 : ElementParser.accessParser()
					.getListOfElements(
							"div",
							ElementParser.accessParser()
									.processElementAsForm("HEADER_SETTING")
									.getElementObj())) {
				if (null != element12.getAttribute("data-dojo-attach-point")
						&& element12.getAttribute("data-dojo-attach-point").equals(
								"upButton")) {
					element12.click();
					this.objBrowser.objTLM
							.addReport(
									"MESS : Home | Click on Right Side Up button in header Section",
									1);
				}
			}
			Browser.getBrowserInstance().delay(2);
			SmartFolder.accessSmartFolder().openSmartFolder(path[0]);
			Browser.getBrowserInstance().delay(5);
			for (WebElement element11 : ElementParser.accessParser()
					.getListOfElements(
							"span",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (element11.getText().equals(
						"Post QC Filters (Applied in the order shown)")) {
					element11.click();
					break;
				}
			}
			WebElement element1 = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM").getElementObj();
	        
	        for(WebElement elem:ElementParser.accessParser().getListOfElements("button", element1)){
	        	//System.out.println("The text of the elem is   "+elem.getText());
	        if(elem.getText().trim().equalsIgnoreCase("Resume Watching")){
	        	count+=1;
	        	break;
	        }
	        }
	        
	        //System.out.println("The value of the count is    "+count);
		  this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that �scan status� when smart folder is �Being watched� state and user click on �Suspend Watching�...... ", 1, "EQ", count, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_875 ..... ",
						1);
try{
	SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
}
	catch(Exception e){
		
	}
		
		
	}

}
