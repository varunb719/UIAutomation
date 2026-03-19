
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import org.openqa.selenium.JavascriptExecutor;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_E_0047 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the different shared sections present in the section template.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0047");
		attributeMap.put("SVN_REVISION","<23092016>");	
	}
	public TP_E_0047(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0047 ..... ",1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj(); 
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		WebElement wb = elementparser.getElementObj();
		int flag=0;
		int result=0;
		List<WebElement> list = new ArrayList<WebElement>();
		List<WebElement> list2 = new ArrayList<WebElement>();
		List<String> sectionList = new ArrayList<String>();
		sectionList.add("Format Independent");
		sectionList.add("Quality");
		sectionList.add("Format Specific");
//		sectionList.add("Audio");
		for(String section : sectionList){
		for(WebElement div : wb.findElements(By.tagName("div"))){
			if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTreeRow")){
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for(WebElement span : list1){
					if(flag==1 && span.getAttribute("class")!=null && span.getAttribute("class").equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : "+span.getText()+" is in closed now going to click on + ",1, "EQ",WebUtility.accessWebUtility().clickElement(span), 1);						
						for(WebElement span1 : div.findElements(By.tagName("span"))){
							if(flag==1 && span1.getAttribute("class")!=null && span1.getAttribute("class").equals("dijitInline dijitIcon dijitTreeIcon dijitFolderClosed")){
								TLM.accessTLM().addReport(" [ MESS | Testcase ] : "+span1.getText()+" is in closed now going to click on + ",1, "EQ",WebUtility.accessWebUtility().clickElement(span1), 1);						
							}
						}		
					}
					if(span.getText().equals(section)){
						flag=1;
					}
				}
			}
		}		
		}
		JavascriptExecutor js = (JavascriptExecutor)Browser.getBrowserInstance().getDriverInstance() ;

		//scroll down to particular element
		Browser.getBrowserInstance().delay(3);
		 elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		 wb = elementparser.getElementObj(); 
		for(WebElement span1 : ElementParser.accessParser().getListOfElements("span", wb)){
			if(span1.getAttribute("class")!=null && span1.getAttribute("class").equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){
				js.executeScript("arguments[0].scrollIntoView();", span1);
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : "+span1.getText()+" is in closed now going to click on + ",1, "EQ",WebUtility.accessWebUtility().clickElement(span1), 1);	
				//span1.click();
				break;
			}
		}
		List<String> list1 = new ArrayList<String>();
		List<String> list4 = new ArrayList<String>();
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
	    wb = elementparser.getElementObj();
		for(WebElement span : wb.findElements(By.tagName("span"))){
			if(span.getAttribute("class")!=null && span.getAttribute("class").equals("dijitTreeLabel")){				
				list1.add(span.getText());
				}
			
		}
		list4 = this.Addlist();
		//Section field is also added thats why need to remove .
		list1.remove(0);
		System.out.println("Lst 1 "  + list1);

		System.out.println("Lst 4 "  + list4);
		Set<String> set1 = new HashSet<>(list1);
		Set<String> set4 = new HashSet<>(list4);

		if (set1.equals(set4)) {
		    TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verify the different shared sections present in the section template", 1, "EQ", 1, 1);
		} else {
		    TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verify the different shared sections present in the section template", 1, "EQ", 0, 1);
		}
//		if(list1.equals(list4)){
//			TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verify the different shared sections present in the section template",1, "EQ",1, 1);
//		}
//		else{
//			TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verify the different shared sections present in the section template",1, "EQ",0, 1);
//		}
	}

	public List<String> Addlist(){
//		Lst 1 [Format Independent, Audio Description, Container, Video Description, Quality, Audio Quality, 
//		       Analog Tape Ingest, Digital File Ingest, Digital Tape Ingest, Edit, Transcode, Video Quality, Analog Tape Ingest, 
//		       Digital File Ingest, Digital Tape Ingest, Edit, Transcode, 3D Video Quality, Format Specific, Audio, AAC Audio, Dolby AC3/Atmos Audio, 
//		       AC4 Audio, BWF Audio, DolbyE Audio, LPCM Audio, MPEG Audio, Container, AVI, MXF, GXF, LXF, Matroska, MP4, MPEG-2 Program, MPEG-2 Transport, 
//		       VAST, Text, Burnt In Text, Subtitle, Text Description, Closed Caption, DPI, Dolby Vision Metadata, Video, Canopus Video, DV Video,
//		       MPEG-4 Part-2 Video, QuickTime Video, TIFF Video, UnCompressed RGB Video, DNxHD Video, DPX Video, H.264 Video, HEVC Video, Motion 
//		       JPEG2000 Video, MPEG-2 Video, File, Playlist, Image, Image Quality, Image Description, Combination, Combination Of Quality Checks]

		
				 
				 
		List<String> list3 = new ArrayList<String>();
		list3.add("Format Independent");list3.add("Audio Description");list3.add("Container");list3.add("Video Description");
		list3.add("Quality");list3.add("3D Video Quality");list3.add("Audio Quality");list3.add("Analog Tape Ingest");
		list3.add("Digital File Ingest");list3.add("Digital Tape Ingest");list3.add("Edit");list3.add("Transcode");
		list3.add("Video Quality");list3.add("Analog Tape Ingest");list3.add("Digital File Ingest");list3.add("Digital Tape Ingest");
		list3.add("Edit");list3.add("Transcode");
		list3.add("Format Specific");
		list3.add("Audio");list3.add("AAC Audio");list3.add("Dolby AC3/Atmos Audio");list3.add("AC4 Audio");
		list3.add("BWF Audio");list3.add("DolbyE Audio");list3.add("LPCM Audio");list3.add("MPEG Audio");		
		
		list3.add("Container");
		list3.add("AVI");list3.add("GXF");list3.add("LXF");list3.add("Matroska");list3.add("MP4");list3.add("MPEG-2 Program");
		list3.add("MPEG-2 Transport");
		list3.add("MXF");	list3.add("VAST");
		list3.add("Text");list3.add("Burnt In Text");
		list3.add("Closed Caption");list3.add("DPI");list3.add("Dolby Vision Metadata");list3.add("Subtitle");
		list3.add("Text Description");
		list3.add("Video");list3.add("Canopus Video");list3.add("DV Video");list3.add("DNxHD Video");list3.add("DPX Video");list3.add("Motion JPEG2000 Video");
		list3.add("FFV1 Video");
		list3.add("UnCompressed RGB Video");
		list3.add("Sony 360RA Audio");
		list3.add("H.264 Video");list3.add("HEVC Video");list3.add("MPEG-2 Video");list3.add("MPEG-4 Part-2 Video"); 
		list3.add("QuickTime Video");list3.add("TIFF Video");list3.add("UnCompressed RGB Video");
	
		
		
		list3.add("Combination");list3.add("Combination Of Quality Checks");
		
		
		list3.add("Image");list3.add("Image Description");list3.add("Image Quality");
		
		
		list3.add("File"); list3.add("Playlist");
//		list3.add("Audio");list3.add("AAC Audio");list3.add("Dolby AC3/Atoms Audio");list3.add("AC4 Audio");list3.add("BWF Audio");
//		list3.add("DolbyE Audio");list3.add("LPCM Audio");list3.add("MPEG Audio");
		
		return list3;
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0047 ..... ",1); 
     }
}