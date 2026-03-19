package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y094 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that when streams named in unicode are scheduled with check enabled in Test Plan for “High Frequency Noise” then Baton is able to search streams when searching on basis of High Frequency Noise.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y094");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y094(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y094. ",1);
		/**Import the required Test Plan**/
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().importTestplan("POS_GUI_Y094.xml");
		/**
		 * Copy the file from source to destination
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String srcPath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\GXFStreams\\NBCUniversal\\NBCNYBadAudioSource\\562442H.ProRes_SD.gxf";
//		String Path ="\\\\192.168.4.41\\BatonGuiAutomation_FTP\\BatonDump\\WatchDump\\play_1\\結果結果.gxf";
//		String destPath= "\\\\192.168.4.41\\BatonGuiAutomation_FTP\\BatonDump\\WatchDump\\play_1";
		String Path=SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/play_1/結果結果.gxf";
	    String destPath=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().filecopy(srcPath, destPath);
		File f1 = new File(destPath+File.separator+"562442H.ProRes_SD.gxf");
		File f2 = new File(destPath+File.separator+"結果結果.gxf");
		boolean b = f1.renameTo(f2);
		if(b==true) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is renamed successfully.", 1);
		}
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_Y094", "High");
		/**Now search for this File**/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("High Frequency Noise");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 2 && internalList.contains("結果結果.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Film Grain Noise", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Film Grain Noise", 1, "EQ", 0, 1);
		}
		
		/**Delete the file at the destination**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(destPath);
		
		/**Delete The Test Plan imported**/
		ArrayList<String> array = new ArrayList<String>();
		array.add("POS_GUI_Y094");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
	}
	/**
	 * This method is used to verify the result
	 */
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
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y094. ",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
     }
}


