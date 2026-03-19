package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y065 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that when streams are scheduled with check enabled in Test Plan for "
				+ "Program Loudness in Loudness(CALM Act) then Baton is "
				+ "able to search streams when searching on basis of Program Loudness in Loudness (CALM Act).>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y065 , POS_GUI_Y066 ,POS_GUI_Y067");
		attributeMap.put("SVN_REVISION","68398");	
	}
	
	public POS_GUI_Y065 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y065.",1);
		
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Loudness (CALM Act)");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		System.out.println("The internal file list is   "+internalList  +"\nThe size   "+internalList.size());
		if(internalList.size() == 7 && internalList.contains("CMXC07053_TEST_ERRORFIELD_RINGING") && internalList.contains("Glitch-FULL.mov") 
				&& internalList.contains("demostream.avi") && internalList.contains("sample_GXF_PAL_MPEG.gxf") 
				&& internalList.contains("NGIS_TEST1_mpeg_AC3_5.mxf") 
				&& internalList.contains("tom_mjpeg2k_aac.aif") ){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for Audio - > Loudness (CALM Act) in Recent Tasks.", 1, "EQ", 1, 1);
			return;
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for Audio - > Loudness (CALM Act) in Recent Tasks.", 1, "EQ", 0, 1);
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
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y065.",1);
     }
}


