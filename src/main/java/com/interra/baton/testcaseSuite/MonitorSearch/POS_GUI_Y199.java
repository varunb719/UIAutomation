package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y199 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can save search on the basis of the search criteria "
				+ "Smart Folders, in case of multiple selection.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y199");
		attributeMap.put("SVN_REVISION","68398");	
	}
	
	public POS_GUI_Y199 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y199.",1);
		/****************** Search with Watch Folder Name. ***************************/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump\\WatchDump\\watch_3");
		list.add("ftp://btngui@192.168.4.41/BatonDump/WatchDump/watch_3");
		map1.put("Smart Folder", list); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		/******************* Validate search through Watch Folder. ******************************/
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size()==9 && internalList.contains("13033b03.mp3")&& internalList.contains("Err_Omkara.mp3")
				&& internalList.contains("Main Hoon Don.mp3")&& internalList.contains("asdf.mp3")
				&& internalList.contains("exact_10_kB.mp3")&& internalList.contains("small.mp3")
				&& internalList.contains("abc.mp3")&& internalList.contains("file_10kB_less_1Byte.mp3")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "Smart Folder: - > FTP Location in Recent Tasks.", 1, "EQ", 1, 1);
			return;
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for Smart Folder: - > FTP Location in Recent Tasks.", 1, "EQ", 0, 1);
		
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
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y199.",1);
     }
}



