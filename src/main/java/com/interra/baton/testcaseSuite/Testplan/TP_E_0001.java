package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_E_0001 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the section level actions are present for all the sections....");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0001");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
//		Copy any built in testplan
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> list1 = new ArrayList<String>();
		list1.add("Audio Description");
		list1.add("Audio Quality");
		String[] arr=new String[]{"Container Description","ASF","AVI","GXF","LXF","MP4","MPEG-2 Program","MPEG-2 Transport","MXF","	Playlist"};					
		for(String elem : arr){
			if(this.DetailsForSpecificSection("Container",elem)==1){
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",0, 1);
			}
			
		}
		
		String[] arr1=new String[]{"AAC Audio","AC3Audio","BWF Audio","DolbyE Audio","LPCM Audio","MPEG Audio","WMA Audio"};					
		for(String elem : arr1){			
			if(this.DetailsForSpecificSection("Audio",elem)==1){				
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",0, 1);
			}
			
		}
		String[] arr2=new String[]{"Video Quality","Video Description","DNxHD Video","DV Video","H.264 Video","HEVC Video","MPEG-2 Video","MPEG-4 Part-2 Video","Motion JPEG2000 Video","QuickTime Video","UnCompressed RGB Video","VC1 Video"};					
		for(String elem : arr2){		
			if(this.DetailsForSpecificSection("Video",elem)==1){
				
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",0, 1);
			}
		}
		String[] arr3=new String[]{"DPI","Subtitle","Burnt In Text","Closed Caption"};					
		for(String elem : arr3){
			if(this.DetailsForSpecificSection("Data",elem)==1){				
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",0, 1);
			}
		}
		String[] arr4=new String[]{"Image Quality","Image Description"};					
		for(String elem : arr4){
			if(this.DetailsForSpecificSection("Image",elem)==1){				
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport("[ REPORT | TP_E_0001 ] :Verified that the section level actions are present for "+elem,1, "EQ",0, 1);
			}
		}
		
	}
	public int DetailsForSpecificSection(String Node,String Section){
		int flag=0;
		  ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb1= elementparser1.getElementObj();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)){
				if(Elem.getText().equals(Node) ){
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Clicking done on the "+Elem.getText()+ " .. ",1,"EQ", WebUtility.accessWebUtility().clickElement(Elem), 1);	
					break;
				}
			}
			Browser.getBrowserInstance().delay(5);
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("tr", wb1)){
					if(tableElem.getText().equals(Section)){
						tableElem.click();
						break;
					}
			}
			Table objTable=null;
			elementparser1=ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
			wb1 = elementparser1.getElementObj();
			for (WebElement objSpan : wb1.findElements(By.tagName("input"))) {
				if(flag==2){break;}
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("testplanBtnEnabled")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").trim().equals("Save As"))) {
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Save as is there for"+Section+".. ",1,"EQ",1, 1);
					flag+=1;
					
				}
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("testplanBtnEnabled")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").trim().equals("Copy From"))) {
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Copy from as is there for"+Section+".. ",1,"EQ",1, 1);
				flag+=1;
				}
			}
			if(flag==2){
				return 1;
				
			}
			return 0;
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0001 ..... ",1); 
     }
}