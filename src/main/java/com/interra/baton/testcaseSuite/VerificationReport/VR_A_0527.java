package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0527 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that if we scheduled unicode package format files  then verification reports should be displayed proper hierarchy of package  format node in UI.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0527");
		attributeMap.put("SVN_REVISION","73314");	
	}
	public VR_A_0527 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_R0809",	1);
		/** Copy File to shared location */
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL/BedtimeStories";
		String Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Location);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Path, Location);
		/** Rename file. **/
		File file1 = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1/CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml");
		if(file1.isFile()){
			File file2 = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
					+ "/BatonDump/WatchDump/watch_1/뮻호뮻호.xml");
			if(file1.renameTo(file2)){
				TLM.accessTLM().addReport("File renamed properly. ",1);
			} else {
				TLM.accessTLM().addReport("File not renamed properly. ",1);
			}
		}
		ArrayList<String> list= new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/** Schedule a file. **/
		String filepath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()	+ "/BatonDump/WatchDump/watch_1/뮻호뮻호.xml";
		Folders.accessFolders().scheduleTask(filepath,"Global Test Plan","High");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC");
		String[] BedtimeStories_golden = {"Content","Container","Digital Cinema Package","jp2k_02e61c6f-6efb-4dc6-b3af-acb126b0cb04_video.mxf","PictureTrack_1","Container",
				"MXF","Source Package ID = 1","Motion JPEG2000 Video","wav_c43b3a35-54d5-40d9-a9b3-5828e0a11f65_audio.mxf","SoundTrack_1","Container","MXF",
				"Source Package ID = 1","BWF Audio"};
		List<String> BedtimeStories_result = new ArrayList<String>();
		WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			if(elem.getAttribute("class").equals("trackContainerSuccess treeIconBase") || 
					(elem.getAttribute("class").equals("trackVideoSuccess treeIconBase")) ||
					(elem.getAttribute("class").equals("trackAudioSuccess treeIconBase")) || 
					(elem.getAttribute("class").equals("dijitInline dijitIcon dijitTreeIcon dijitFolderOpened")))
			{
				List<WebElement> folder = ElementParser.accessParser().getListOfFollowingSiblingElements(elem);
				TLM.accessTLM().addReport(folder.get(0).getText(),1);
				BedtimeStories_result.add(folder.get(0).getText());
				}
			}
				
		int flag = 0;
		try{
			for(int i = 0; i < BedtimeStories_result.size(); i++){
				for(int j = 0; j < BedtimeStories_golden.length; j++){
					if(BedtimeStories_result.get(i).equals(BedtimeStories_golden[j])){
						flag ++;
						break;
						}
					}
				}
			}catch(Exception e){
				TLM.accessTLM().addReport("Array Out of bound exception appeared!!!",1);
				}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Check that different video preview is displayed for different video nodes and each has its proper node information...... ", 1, "EQ", 
    			flag, BedtimeStories_result.size());
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0527",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

     }
	  
	  private void waitforprofiletofinish()
		{
			int Exit = 0;
			int file = 0;
			int max = 0;
			do{
				Exit = 0;
				WebUtility.accessWebUtility().refreshBrowser();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
					try{
						if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
							if(elem.getAttribute("src").contains("status_finished")
									|| elem.getAttribute("src").contains("status_aborted")
									|| elem.getAttribute("src").contains("status_cancelled")){
								file ++;
								this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
								}else{
									Exit = 1;
									this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
									Browser.getBrowserInstance().delay(2);
									max ++;
									break;
									}
							}
						}catch(Exception e){
							}
					}
				if(Exit == 0){
					this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
							+ "All File ( "+ file +" ) get completed scheduled.",1);
					}
				}while(Exit == 1 || max >100) ;
		}
}

