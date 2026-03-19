package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W286 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that if we profile package format files then verification reports "
				+ "should be displayed proper hierarchy of package  format node in UI..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W286");
		attributeMap.put("SVN_REVISION", "73314");
	}

	public POS_GUI_W286(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W286", 1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()
				+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL"
				+ "/BedtimeStories/CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml";
		ArrayList<String> list = new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/** Profile a file. **/
		Folders.accessFolders().profileTask(Path, new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC");
		String[] BedtimeStories_golden = { "Content", "Container", "Digital Cinema Package","PictureTrack_1",
				"Container","MXF"," MXF (ID=1) jp2k_02e61c6f-6efb-4dc6-b3af-acb126b0cb04_video.mxf",
				"Source Package ID = 1","Motion JPEG2000 Video","SoundTrack_1","Container","MXF",
				" MXF (ID=1) wav_c43b3a35-54d5-40d9-a9b3-5828e0a11f65_audio.mxf",
				"Source Package ID = 1","BWF Audio"};
//				"jp2k_02e61c6f-6efb-4dc6-b3af-acb126b0cb04_video.mxf", "Container", "MXF", "Source Package ID = 1",
//				"Motion JPEG2000 Video", "wav_c43b3a35-54d5-40d9-a9b3-5828e0a11f65_audio.mxf", "Container", "MXF",
//				"Source Package ID = 1", "BWF Audio" };
		List<String> BedtimeStories_result = new ArrayList<String>();
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class").equals("trackContainerSuccess treeIconBase")
					|| (elem.getAttribute("class").equals("trackVideoSuccess treeIconBase"))
					|| (elem.getAttribute("class").equals("trackAudioSuccess treeIconBase"))
					|| (elem.getAttribute("class").equals("dijitInline dijitIcon dijitTreeIcon dijitFolderOpened"))) {
				List<WebElement> folder = ElementParser.accessParser().getListOfFollowingSiblingElements(elem);
				TLM.accessTLM().addReport(folder.get(0).getText(), 1);
				BedtimeStories_result.add(folder.get(0).getText());
			}
		}

		int flag = 0;
		try {
			for (int i = 0; i < BedtimeStories_result.size(); i++) {
				for (int j = 0; j < BedtimeStories_golden.length; j++) {
					if (BedtimeStories_result.get(i).equals(BedtimeStories_golden[j])) {
						flag++;
						break;
					}
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Array Out of bound exception appeared!!!", 1);
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Check that different video preview is displayed for different video nodes and each has its proper node information...... ",
				1, "EQ", flag, BedtimeStories_result.size());
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W286", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Folders.accessFolders().addPatternExtension("xml", "Extension");
	}
}
