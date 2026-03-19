package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y040 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<When start & end dates are in valid formats...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y040");
		attributeMap.put("SVN_REVISION","64095");	
	}
	
	public POS_GUI_Y040(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		
		 
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y040 ..... ",1);
		
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		
     	map.put("Start Date and Time", "2016-07-11");
     	map.put("End Date and Time", "2016-07-13");
		  
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(10);
		  for(WebElement element:ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
					String of  = SuiteUtility.accessSuiteUtility().getValue("of");
					String tasks = SuiteUtility.accessSuiteUtility().getValue("Tasks");
					if(element.getText().contains(of+" 20 "+tasks)){
	                    flag=1;
	                    break;
					}
				}
			}
		  internalList=this.conditionCheck();
		  System.out.println(internalList.size());
			if(internalList.size()==19 && internalList.contains("Shakira.mp4") && internalList.contains("Naam Adaa Likhna.mp3") && internalList.contains("Data2")
					&& internalList.contains("10 minutes.mxf") && internalList.contains("Short Documentary On The Niqab In France [English Subtitles] [Francais].mp4") 
					&& internalList.contains("DEAD PIXELS.mov") && internalList.contains("asdf.mp3") && internalList.contains("exact_10_kB.mp3")&& internalList.contains("small.mp3")
					&& internalList.contains("file_10kB_less_1Byte.mp3")&& internalList.contains("abc.mp3")
					&& internalList.contains("562442H.ProRes_SD.gxf")&& internalList.contains("PGBN4027000K")
					&& internalList.contains("¥«¹«§«¹«©2.mp3")&& internalList.contains("_THD0A~F.MP3")
//					&& internalList.contains("���������2.mp3")&& internalList.contains("_THD0A~F.MP3")
					&& internalList.contains("Sabse Bada Rupaiyya.mp3")&& internalList.contains("WALKINGTALL_LONEJUSTICE-Apple ProRes 422 (HQ).mov")
					&& internalList.contains("TESTSTILL-01.mov")&& internalList.contains(SuiteUtility.accessSuiteUtility().getValue("File")) && flag==1
					){
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] :  Application Search on the basis of start & end dates"
									 + " .. ", 1, "EQ", 1, 1);
					return;
			}
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  Application Search on the basis of start & end dates"
								 + " .. ", 1, "EQ", 0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y040 ..... ",1); 
     }
}


