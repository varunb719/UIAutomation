
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0083 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Video->MPEG-2 section. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0083");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0083(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0083", 1);
		int flag =0;
		String content= null;
		try {
		
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
				TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
				TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
				WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
				WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
				WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
				WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
				DescriptionValues.put("Name:", "TP_A_0083");
				DescriptionValues.put("Summary:", "Test Plan From Scratch");
				DescriptionValues.put("Description:", "Test Plan Description");
				WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
				WorkflowstageAndDescription.put("Description", DescriptionValues);
				TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
				ArrayList<String> arr1 = new ArrayList<String>();
				ArrayList<String> arr2 = new ArrayList<String>();
				ArrayList<String> arr3 = new ArrayList<String>();
				ArrayList<String> arr4 = new ArrayList<String>();
				ArrayList<String> arr5 = new ArrayList<String>();
				arr1.add("Containers");
				arr2.add("Elementary Video Formats");
				arr3.add("Elementary Audio Formats");
				ElementeryFormats.put("Containers",arr1);
				ElementeryFormats.put("Elementary Video Formats",arr2);
				ElementeryFormats.put("Elementary Audio Formats",arr3);
			 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		
		Testplan.accessTestplan().openTestplan("TP_A_0083");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");
		 
		//before 7.4
		//String golden = "{Encoded bitrate={Log=OFF, Check=OFF}, MB Count per Slice={Log=---, Check=OFF}, frame_pred_frame_dct={Log=---, Check=OFF}, repeat_first_field={Log=---, Check=OFF}, Subtitles in Teletext PAL={Log=OFF, Check=OFF}, temporal_reference={Log=---, Check=OFF}, Profile={Log=ON, Check=ON}, bit_rate_value={Log=OFF, Check=OFF}, WSS PAL={Log=OFF, Check=OFF}, SeqHdr and SeqExtn={Log=---, Check=OFF}, VITC PAL/NTSC={Log=OFF, Check=OFF}, progressive_sequence={Log=ON, Check=OFF}, progressive_frame={Log=---, Check=OFF}, Picture Coding Type={Log=OFF, Check=OFF}, GOP Status={Log=OFF, Check=OFF}, GOP Header={Log=OFF, Check=OFF}, vbv_delay={Log=---, Check=OFF}, intra_dc_precision={Log=---, Check=OFF}, picture_structure={Log=OFF, Check=OFF}, q_scale_type={Log=---, Check=OFF}, top_field_first={Log=ON, Check=OFF}, Caption Data={Log=OFF, Check=OFF}, intra_vlc_format={Log=---, Check=OFF}, alternate_scan={Log=---, Check=OFF}, OP47 Data={Log=OFF, Check=OFF}, SMPTE328M Timecode={Log=OFF, Check=OFF}, Encoded VBV Buffer Size={Log=OFF, Check=OFF}, bit_rate_extension={Log=OFF, Check=OFF}, Level={Log=ON, Check=ON}, Frame Size={Log=---, Check=OFF}}";
		String golden = "{Encoded bitrate={Log=OFF, Check=OFF}, MB Count per Slice={Log=---, Check=OFF}, frame_pred_frame_dct={Log=---, Check=OFF}, repeat_first_field={Log=---, Check=OFF}, Subtitles in Teletext PAL={Log=OFF, Check=OFF}, temporal_reference={Log=---, Check=OFF}, Profile={Log=ON, Check=OFF}, bit_rate_value={Log=OFF, Check=OFF}, WSS PAL={Log=OFF, Check=OFF}, SeqHdr and SeqExtn={Log=---, Check=OFF}, VITC PAL/NTSC={Log=OFF, Check=OFF}, progressive_sequence={Log=ON, Check=OFF}, progressive_frame={Log=---, Check=OFF}, Picture Coding Type={Log=OFF, Check=OFF}, GOP Status={Log=OFF, Check=OFF}, GOP Header={Log=OFF, Check=OFF}, vbv_delay={Log=---, Check=OFF}, intra_dc_precision={Log=---, Check=OFF}, picture_structure={Log=OFF, Check=OFF}, q_scale_type={Log=---, Check=OFF}, top_field_first={Log=ON, Check=OFF}, Caption Data={Log=OFF, Check=OFF}, intra_vlc_format={Log=---, Check=OFF}, alternate_scan={Log=---, Check=OFF}, OP47 Data={Log=OFF, Check=OFF}, SMPTE328M Timecode={Log=OFF, Check=OFF}, Encoded VBV Buffer Size={Log=OFF, Check=OFF}, bit_rate_extension={Log=OFF, Check=OFF}, Level={Log=ON, Check=OFF}, Frame Size={Log=---, Check=OFF}}";
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Caption Data");
		FeatureList.add("Encoded bitrate");
		FeatureList.add("Frame Size");
		FeatureList.add("GOP Status");
		FeatureList.add("Level");
		FeatureList.add("WSS PAL");
		FeatureList.add("MB Count per Slice");
		FeatureList.add("OP47 Data");
		FeatureList.add("Picture Coding Type");
		FeatureList.add("Profile");
		FeatureList.add("SMPTE328M Timecode");
		FeatureList.add("SeqHdr and SeqExtn");
		FeatureList.add("Subtitles in Teletext PAL");
		FeatureList.add("Encoded VBV Buffer Size");
		FeatureList.add("VITC PAL/NTSC");
		FeatureList.add("alternate_scan");
		FeatureList.add("bit_rate_extension");
		FeatureList.add("bit_rate_value");
		FeatureList.add("frame_pred_frame_dct");
		FeatureList.add("GOP Header");
		FeatureList.add("intra_dc_precision");
		FeatureList.add("intra_vlc_format");
		FeatureList.add("picture_structure");
		FeatureList.add("progressive_frame");
		FeatureList.add("progressive_sequence");
		FeatureList.add("q_scale_type");
		FeatureList.add("repeat_first_field");
		FeatureList.add("temporal_reference");
		FeatureList.add("top_field_first");
		FeatureList.add("vbv_delay");
		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		 TLM.accessTLM().addReport("CURRENT MAP > " + mlogschecks,1);
		 TLM.accessTLM().addReport("golden MAP > " + golden,1);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All logs and checks verified for MPEG-2 Video.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : MPEG-2 logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
//		for(String feat : FeatureList)
//		{
//			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
//			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//			content = tabparser.getElementObj().getText();
//			if((content.contains("Divicom 608") && content.contains("SCTE-20 608")) || content.contains("Encoded Bitrate") || content.contains("Frame Size") || content.contains("GOP Status") || content.contains("Level") || (content.contains("Aspect Ratio") && content.contains("Subtitles within Teletext") && content.contains("Subtitling Mode") && content.contains("WSS Change")) || content.contains("MB Count per Slice") || content.contains("OP47 Data") || content.contains("Picture Coding Type") || content.contains("Profile") || (content.contains("SMPTE328M") && content.contains("Start Timecode") && content.contains("SMPTE328M Timecode Discontinuity")) || content.contains("SeqHdr and SeqExtn is not present") || content.contains("Subtitles") || content.contains("Encoded VBV Buffer Size") || (content.contains("VITC") && content.contains("Start Timecode") && content.contains("VITC Discontinuity")) || content.contains("alternate_scan") || content.contains("bit_rate_extension") || content.contains("bit_rate_value") || content.contains("frame_pred_frame_dct") || (content.contains("Drop Frame Flag") && content.contains("GOP Start Timecode")) || content.contains("intra_dc_precision") || content.contains("intra_vlc_format") || content.contains("picture_structure") || content.contains("progressive_frame") || content.contains("progressive_sequence") || content.contains("q_scale_type") || content.contains("repeat_first_field") || content.contains("temporal_reference") || content.contains("top_field_first") || content.contains("vbv_delay"))
//			{
//				flag ++;
//			}else
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Feature verification failed for "+  feat, 1, "EQ", 0, 1);
//		}
//		
//		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION FOR LABELS IN ALL FEATURES. No of fields matched " + flag , 1, "EQ", FeatureList.size(), flag);
//		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0083", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0083");
	}
}
