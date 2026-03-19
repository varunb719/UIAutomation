package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y058 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that now user can search on basis of audio quality checks.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y058");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y058. ",1);
		/**Check for Average Level check in Audio**/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Average Level");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 5 && internalList.contains("average_level_check.wav")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Average Level", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Average Level", 1, "EQ", 0, 1);
		}
		
		/**Background Noise**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Background Noise");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 3 && internalList.contains("demostream.avi")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Background Noise", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Background Noise", 1, "EQ", 0, 1);
		}
		
		/**Wow and Flutter**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Wow and Flutter");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 2 && internalList.contains("flutter.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Wow and Flutter", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Wow and Flutter", 1, "EQ", 0, 1);
		}
		
		/**Jitter Noise**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Jitter Noise");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 2 && internalList.contains("Transient_audio_intermitentD3B.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Jitter Noise", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Jitter Noise", 1, "EQ", 0, 1);
		}
		
		/**Level Mismatch**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Level Mismatch");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 3 && internalList.contains("LMismatch_98.96Perc.wav")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Level Mismatch", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Level Mismatch", 1, "EQ", 0, 1);
		}
		
		/**Loudness**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Loudness");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 5 && internalList.contains("Glitch-FULL.mov")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Loudness", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Loudness", 1, "EQ", 0, 1);
		}
		
		/**Phase Mismatch**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Phase Mismatch");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 4 && internalList.contains("Glitch-FULL.mov")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Phase Mismatch", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Phase Mismatch", 1, "EQ", 0, 1);
		}
		
		/**Silence**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Silence");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 5 && internalList.contains("silence.wav")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Silence", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Silence", 1, "EQ", 0, 1);
		}
		
		/**Test Tone**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Test Tone");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 2 && internalList.contains("HdVideo.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Test Tone", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Test Tone", 1, "EQ", 0, 1);
		}
		
		/**Transient Noise**/
		list.clear();
		map.clear();
		internalList.clear();
		map1.clear();
		list.add("Transient Noise");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+internalList, 1);
		if(internalList.size()== 3 && internalList.contains("Transient_audio_intermitentD3B.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Transient Noise", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : user can search on basis of audio quality check --> Transient Noise", 1, "EQ", 0, 1);
		}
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y058. ",1);
		
     }
}


