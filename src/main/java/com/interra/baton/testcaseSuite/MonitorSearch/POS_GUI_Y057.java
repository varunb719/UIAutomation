package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y057 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that now user can search on basis of video quality checks.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y057");
		attributeMap.put("SVN_REVISION", "91523");
	}

	public POS_GUI_Y057(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y044", 1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Set the start date time and end date time.
		 */
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();

		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Black Frames");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 4 && internalList.contains("black_5sec_3times.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Black Frames.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Black Frames.", 1, "EQ", 0, 1);
		}
		/**Blockiness**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Blockiness");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 6 && internalList.contains("tom.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Blockiness.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Blockiness.", 1, "EQ", 0, 1);
		}
		/**Blurriness**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Blurriness");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 5 && internalList.contains("Glitch-FULL.mov")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Blurriness.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Blurriness.", 1, "EQ", 0, 1);
		}
		/**Brightness**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Brightness");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 5 && internalList.contains("Glitch-FULL.mov")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Brightness.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Brightness.", 1, "EQ", 0, 1);
		}
		/**Chroma Change**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Chroma Change");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 2 && internalList.contains("Launch_ChromaChange.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Chroma Change.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Chroma Change.", 1, "EQ", 0, 1);
		}
		/**Color Bars**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Color Bars");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 2 && internalList.contains("HdVideo.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Color Bars.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Color Bars.", 1, "EQ", 0, 1);
		}
		/**Contrast**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Contrast");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 6 && internalList.contains("tom_mpeg2video.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Contrast.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Contrast.", 1, "EQ", 0, 1);
		}
		/**Combing Artifact**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Combing Artifact");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 3 && internalList.contains("CMXC07053_TEST_ERRORFIELD_RINGING")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Combing Artifact.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Combing Artifact.", 1, "EQ", 0, 1);
		}
		/**Field Dominance Error**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Field Dominance Error");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 2 && internalList.contains("all14.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Field Dominance Error.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Field Dominance Error.", 1, "EQ", 0, 1);
		}
		/**Field Order**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Field Order");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 2 && internalList.contains("top1.mov")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Field Order.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Field Order.", 1, "EQ", 0, 1);
		}
		/**Freeze Frames**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Freeze Frames");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 5 && internalList.contains("Tom_AllQualityErr.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Freeze Frames.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Freeze Frames.", 1, "EQ", 0, 1);
		}
		/**Pixelation**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Pixelation");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 4 && internalList.contains("photoshop.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Pixelation.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Pixelation.", 1, "EQ", 0, 1);
		}
		/**RGB Color Gamut**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("RGB Color Gamut");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 5 && internalList.contains("demostream.avi")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> RGB Color Gamut.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> RGB Color Gamut.", 1, "EQ", 0, 1);
		}
		/**Upconversion**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Upconversion");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 3 && internalList.contains("top1.mov")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Upconversion.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Upconversion.", 1, "EQ", 0, 1);
		}
		/**Video/Image Signal Levels**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Video/Image Signal Levels");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 3 && internalList.contains("demostream.avi")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Video/Image Signal Levels.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> Video/Image Signal Levels.", 1, "EQ", 0, 1);
		}
		/**White Point**/
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("White Point");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained list is : "+internalList, 1);
		if (internalList.size() == 5 && internalList.contains("ImagesClub.m2v")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> White Point.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  user can search on basis of video quality checks --> White Point.", 1, "EQ", 0, 1);
		}
	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y044", 1);

	}
}
