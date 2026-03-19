package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_A_0604 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Behavior of VR when the check for data settings is enabled(to be checked in project folder)"
				+ "Verify that if we enable checks for the “Dump Text Information (Closed Captions/Subtitles)” at Data settings in the testplan settings and scheduled given stream with the same testplan then CC data reports dumped in the XLS page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_A_0604,VR_A_0606");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0604(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_A_0604", 1);	
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0604");	
		Testplan.accessTestplan().openTestplan("VR_A_0604");
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		WebElement expand = TestplanOR.getDisplayedElement("EXPAND_ALL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Expand All icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(expand), 1);
		WebElement el = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Log Text Information (Closed Captions/Subtitles)");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+File.separator+
				"SunUp" +File.separator + "C-HD-A-1MIN.mpg";
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + 
				"Mpeg2TPTStreams"+File.separator+ "SunUp" +File.separator + "C-HD-A-1MIN.mpg","VR_A_0604","null");
		 String InstallDir = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null);
		// ================= WAIT FOR TASK =================
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		 String installDir = RestApiCaller.accessRestApiCaller().getInstallationDirectory(null);
		
		 String fileName = new File(Path).getName().replace(".", "_");
		 String projectFolderPath = installDir + File.separator + "projects" + File.separator + fileName + "_" + taskID;

		 File projectFolder = new File(projectFolderPath);
		 File[] runFolders = projectFolder.listFiles(File::isDirectory);
		 Arrays.sort(runFolders, (a, b) -> b.getName().compareTo(a.getName())); // latest first

		 String latestRunPath = runFolders[0].getAbsolutePath();
		 String xmlPath = latestRunPath + File.separator + "textreport.xml";
		 File xmlFile = new File(xmlPath);
		 TLM.accessTLM().addReport("[VR_A_0604] Verify textreport.xml is generated in project folder",1,"EQ",xmlFile.exists()?1:0,1);
		 if (!xmlFile.exists()) return;
		 Document doc = null;
		try {
			doc = XmlUtils.loadXml(xmlPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		 // ================= 2. ROOT NODE VALIDATION =================
		 TLM.accessTLM().addReport("[VR_A_0604] Verify XML root node is <TEXT>",1,"EQ",doc.getDocumentElement().getNodeName().equals("TEXT")?1:0,1);

		 // ================= 3. TOPLEVELINFO VALIDATION =================
		 HashMap<String,String> topAttrs = new HashMap<>();
		 topAttrs.put("level","Video");
		 TLM.accessTLM().addReport("[VR_A_0604] Verify <toplevelinfo level=\"Video\"> present",1,"EQ",XmlUtils.containsTagWithAttributes(doc,"toplevelinfo",topAttrs)?1:0,1);

		 // ================= 4. CLOSED CAPTION VALIDATION =================
		 HashMap<String,String> ccAttrs = new HashMap<>();
		 ccAttrs.put("type","CC608");
		 ccAttrs.put("ServiceCount","1");
		 TLM.accessTLM().addReport("[VR_A_0604] Verify ClosedCaption type=CC608 ServiceCount=1 present",1,"EQ",XmlUtils.containsTagWithAttributes(doc,"ClosedCaption",ccAttrs)?1:0,1);

		 // ================= 5. TEXTNODE VALIDATION =================
		 TLM.accessTLM().addReport("[VR_A_0604] Verify <textnode id=\"CC1\"> present",1,"EQ",XmlUtils.keyExistsInXml(doc,"textnode")?1:0,1);

		 // ================= 6. BLOCK (CAPTION DATA) VALIDATION =================
		 TLM.accessTLM().addReport("[VR_A_0604] Verify decoded caption <Block> entries exist",1,"EQ",XmlUtils.keyExistsInXml(doc,"Block")?1:0,1);
			 
		 RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "CAPTION_DATA");
		 String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		 Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
		 String excelFileName = new File(Path).getName() + ".xls";
		
		 List<String> keys = Arrays.asList(
		        "CC608",
		        "CC708",
		        "so without any further ado,",
		        "representing Orange Grove,"
		        );
		
		 boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "H264 Video (ID=34)", keys );
		 TLM.accessTLM().addReport("Validation VR_A_604  : " + new File(Path).getName() +".  Validation | VR_A_604 |  Caption data exists in Caption/Subitle Sheet EXCEL when TP check  is enabled '", 1, "EQ",
		        xlsResult ? 1 : 0,1);

		 
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0604 ..... ", 1);
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0604", null);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		    
			} catch (Exception e) {
				e.printStackTrace();
		}
	}
}
