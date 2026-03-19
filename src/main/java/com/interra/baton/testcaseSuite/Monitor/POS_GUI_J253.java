package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J253 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<check that title of the file is displayed in the "
				+ "task page in place of its UUID if we schedule CPL/PKL file.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J253,POS_GUI_J254, POS_GUI_J259 ");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_J253 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J253.",1);
		/** Navigate to Ignored Files in Folder */
		ArrayList<String> list= new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/** Schedule a file.  **/
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL/BedtimeStories";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path	+ "/CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().refreshBrowser();
		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
    	WebElement wb  = parse.getElementObj();
    	int result = 0;
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)){
    		if(elem.getText() != null) {
    			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text of element is : "+ elem.getText(), 1);
    		}
    		if(elem.getText().contains("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC")){
    			result = 1 ;
    			break;
    		}
    	}
    	TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : title of the file is displayed in the "
    			+ "task page in place of its UUID if we schedule CPL/PKL file.", 1, "EQ",result,1);
    	
    	/** POS_GUI_J254 **/
    	/** Reschedule task.  **/
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb1 = elementparser1.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb1, "File", "CheckBox", "ON", "Backward");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().equals("Reschedule")){
				this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Clicked on reschedule button.", 1, "EQ", 
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(8);
		WebUtility.accessWebUtility().refreshBrowser();
		ElementParser parse3 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
    	WebElement wb3  = parse3.getElementObj();
    	int count = 0;
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb3)){
    		if(elem.getText().contains("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC")){
    			count += 1 ;
    		}
    	}
    	TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : title of the file is displayed in the "
    			+ "task page in place of its UUID if we schedule CPL/PKL file.", 1, "EQ",count,2);
    	/** POS_GUI_J259 **/
    	TreeMap<String , String> map= new TreeMap<String, String>();
		String filename = "BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC";
     	map.put("File Name", filename);
		  
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		List<String> internalList= new ArrayList<String>();
		internalList=this.conditionCheck();
		TLM.accessTLM().addReport("List obtaind is : "+internalList.size(), 1);
		//Since it removes duplicates from the condition, hence, size is 2
		if(internalList.size() == 2 && internalList.contains("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Application Search on the basis of Test Plan", 1, "EQ", 1, 1);
					return;
					}
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Application Search on the basis of Test Plan", 1, "EQ", 0, 1);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J253.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Folders.accessFolders().addPatternExtension("xml","Extension");
	}
	
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
		  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);

		return list1;
	}
}
