package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
public class TP_G_0003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of Select container format for this test plan...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_G_0003");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_G_0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
	  TreeMap<String ,List<String> > Glodenmap = new TreeMap<String,List<String> >();
	  Glodenmap.put("Containers", Arrays.asList("AVI", "BW64", "DV", "GXF", "LXF", "Matroska", "MP4", "MPEG2PS", "MPEG2TS", "MXF", "REDCODE", "VAST"));
	  Glodenmap.put("Elementary Audio Formats", Arrays.asList("AACAudio", "AC3Audio","AC4Audio", "ADPCMAudio", "AIFFAudio", "BWFAudio", "DolbyEAudio", "DTSAudio", "FLACAudio", "LPCMAudio", "MP3Audio", "VorbisAudio"));  
	  Glodenmap.put("Elementary Image Formats", Arrays.asList("GIF", "JPEG", "PNG","PSD"));
	  Glodenmap.put("Elementary Text Formats", Arrays.asList("ANC", "DVMetadata", "SCCSubtitle", "Subtitle"));
	  Glodenmap.put("Elementary Video Formats", Arrays.asList("ARRIHDEVideo", "ARRIRAWVideo" , "AV1Video", "AVSVideo", "CineonVideo", "DNGVideo", "DPXVideo","DVVideo", "EXRVideo", "H264Video", "HEVCVideo", "J2CVideo", "MPEG2Video", "MPEG4Part2Video", "MVCVideo", "TARGAVideo", "TIFFVideo"));	  
	 List<WebElement> List = new ArrayList<WebElement>();
	 Testplan.accessTestplan().gotoTestplanPage();
	// Click on create button
	 Browser.getBrowserInstance().delay(5);
	 ElementParser  elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	 WebElement wb=elementparser.getElementObj();
	 for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
		 if(Elem.getText().equals("Create")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :0, 1);		 
		 break;
		 }
		 }
		 Browser.getBrowserInstance().delay(5);
		 // Click on Built In Test Plan
		 WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("scratchButton")){		 
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",	 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);	
		 break;
		 }
		 }
		 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		 for(WebElement elem:List){
			 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
				 elem.click();
				 break;
			 }
		 }
		 int flag=0;
		 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 for(WebElement elem:List){
			 if(elem.getTagName().equals("div")){
				 if(elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Collapse All")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ 	mess | Testcase ] : Collapse All is there on the pop up  .. ",1,"EQ",1, 1);
				 }
				 
				 if(elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Expand All")){
					 flag+=1;
				 TLM.accessTLM().addReport(" [ 	mess | Testcase ] : Expand All is there on the pop up  .. ",1,"EQ",1, 1);}
			 }
			 
		 }
		 TLM.accessTLM().addReport(" [ 	mess | Testcase ] : Both  Expand All  and Collapse All are  there on the pop up  .. ",1,"EQ",flag==2?1:0, 1);
		 flag=0;
		 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		 for(WebElement elem:List){
			 if(flag==2){break;}
			 if(elem.getAttribute("data-dojo-attach-point")!=null){	
				 
				 if(elem.getAttribute("data-dojo-attach-point").equals("backButton")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ 	mess | Testcase ] : Back button is present on the pop up  .. ",1,"EQ",1, 1);
				 }
				 if(elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ 	mess | Testcase ] : Next button is present on the pop up  .. ",1,"EQ",1, 1);
				 }
				 
			 }
		 }
		 TLM.accessTLM().addReport(" [ 	REPORT | Testcase ] : Both Next and back button are present  .. ",1,"EQ",flag==2?1:0, 1);
		 flag=0;
		
		 TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
		 List<String> innerList = new ArrayList<String>();
		 String Node= null;
		 List=ElementParser.accessParser().getListOfElements("div",webelementpop);
		 for(WebElement elem:List){
			 if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
				 List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
				 for(WebElement tr : List1){
					 if(tr.getAttribute("name")!=null ){
						 innerList.add(tr.getAttribute("name").trim());
					 }				 
			 }
				 map.put(Node,innerList);	
				 innerList = new ArrayList<String>();
			 }
			 if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
				 flag=0;
				 Node=elem.getText().trim();
				 flag+=1;
			 }
		 }
		 
		 System.out.println(Glodenmap);
		 System.out.println(map);
		 System.out.println(Glodenmap.equals(map));
		 // To BE Modified : Garima [ New Checks added ]
		// {Containers=[ASFFile, AVI, DV, GXF, LXF, MP4, MPEG2PS, MPEG2TS, MXF, Matroska, REDCODE, VAST], Elementary Audio Formats=[AACAudio, AC3Audio, ADPCMAudio, AIFFAudio, BWFAudio, DTSAudio, DolbyEAudio, FLACAudio, LPCMAudio, MP3Audio, VorbisAudio], Elementary Image Formats=[GIF, JPEG, PNG], Elementary Text Formats=[ANC, DVMetadata, SCCSubtitle, Subtitle], Elementary Video Formats=[CineonVideo, DPXVideo, DVVideo, EXRVideo, H264Video, HEVCVideo, J2CVideo, MPEG2Video, MPEG4Part2Video, MVCVideo, TARGAVideo, TIFFVideo, VC1Video, VP9Video]}
		// {Containers=[ASFFile, AVI, DV, GXF, LXF, MP4, MPEG2PS, MPEG2TS, MXF, Matroska, REDCODE, VAST], Elementary Audio Formats=[AACAudio, AC3Audio, ADPCMAudio, AIFFAudio, BWFAudio, DTSAudio, DolbyEAudio, FLACAudio, LPCMAudio, MP3Audio, VorbisAudio], Elementary Image Formats=[GIF, JPEG, PNG, PSD], Elementary Text Formats=[ANC, DVMetadata, SCCSubtitle, Subtitle], Elementary Video Formats=[ARRIRAWVideo, AVSVideo, CineonVideo, DNGVideo, DPXVideo, DVVideo, EXRVideo, H264Video, HEVCVideo, J2CVideo, MPEG2Video, MPEG4Part2Video, MVCVideo, TARGAVideo, TIFFVideo, VC1Video]}

		TLM.accessTLM().addReport(" [ 	REPORT | Testcase ] : ALL the check are present with respect to thier keys  .. ",1,"EQ",Glodenmap.equals(map)==true?1:0, 1);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0003 ..... ",1); 
    
	  }
	  
}
