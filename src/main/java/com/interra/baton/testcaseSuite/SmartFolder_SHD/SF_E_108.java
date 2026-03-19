package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_108 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	private static final Pattern RELATED_AV = Pattern.compile("(?i)^\\s*relatedavfiles\\s*=\\s*(.*)$");
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that All WAV Files Main and Related Mentioned in Auxillary files in smart folder settings are getting verified Properly as a single file");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_108, SF_E_109");
		attributeMap.put("SVN_REVISION","94856");
	}

	public SF_E_108(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_108, SF_E_109 ..... ",
		
						1);
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_108";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_108_move";
		
		String project_folder_path = Configuration.accessConfiguration().getInstallationDrive()+ File.separator + "Baton" + File.separator + "projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(project_folder_path);
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		String filePath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton/Baton Customer/JIRA/Unknown Customer/BTN-14724/EHD~888189E",path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		    TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
			inneMap5.put("PDF", new String[]{"With File","Detailed Report"});
			inneMap5.put("XML", new String[]{"With File"});
			inneMap5.put("XLS", new String[]{"With File","Detailed Report"});
			inneMap5.put("BVR", new String[]{"With File"});
			outermap.put("Copy Report", inneMap5);
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		   
			
			Navigator.navigateTo("Smart Folders");
			SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
			Browser.getBrowserInstance().delay(1);
			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
			
			
			
			for(int i = 1 ; i<=3;i++){
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Clicked on plus Icon of Related Setting ", 1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PlusIconRelatedSetting")),1);
			}
			
			
			
			
			/*Enabling Media COntent CheckBox watching*/
			
			for(int i = 1 ; i<=4;i++){
				
				String xpathMediaContentCheckBox = "//div[@class = 'auxFileSF']//tr["+i+"]//label[contains(text(), 'Media content')]";
				
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Enabling Media Content CheckBox ", 1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpathMediaContentCheckBox))), 1);
			}
			
			
			
			/*Setting Text in Related File text field*/
			String[] relatedFiles = {"EHD~888189E_ITAR.WAV","EHD~888189E_MIXMINUSR.WAV","EHD~888189E_RUSR.WAV","EHD~888189E_SPAR.WAV"};
			
			for(int i = 1 ; i<=4;i++){
				String xpathRelatedFiles = "//div[@class = 'auxFileSF']//tr["+i+"]//input[@name = 'auxfiles']";
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Setting Text in Related File text field", 1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(objBrowser.getDriverInstance().findElement(By.xpath(xpathRelatedFiles)), relatedFiles[i-1]),1);
			}
			
			
			
			/*Setting Text in For File text field*/
			String[] ForFiles = {"EHD~888189E_ITAL.WAV","EHD~888189E_MIXMINUSL.WAV","EHD~888189E_RUSL.WAV","EHD~888189E_SPAL.WAV"};
			
			for(int i = 1 ; i<=4;i++){
				String xpathForFiles = "//div[@class = 'auxFileSF']//tr["+i+"]//input[@name = 'file']";
				this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : Setting Text in For File text field", 1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(objBrowser.getDriverInstance().findElement(By.xpath(xpathForFiles)), ForFiles[i-1]),1);
			}
			
			
			int report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
			TLM.accessTLM().addReport(
					" [ REPORT | editSetting ] : Clicking on the Save button for the edit setting page in the Smart Folder.........",
					1, "EQ", report, 1);
			
			/*Now Click on Resume watching*/
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==4 && list.contains("EHD~888189E_ITAL.WAV")
	        		&& list.contains("EHD~888189E_MIXMINUSL.WAV")
	        		&& list.contains("EHD~888189E_RUSL.WAV")
	        		&& list.contains("EHD~888189E_SPAL.WAV")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The Files has been Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File has been Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 
	        }
	        
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
		     int count = 0;
		     int flag=0;
				while(count<60){

					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					
					List<String> moveList= new ArrayList<String>();
					moveList=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");					
					
					if(originlist.size()==0 && moveList.size()==24){
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : All files have been moved with All reports"
		  						 + " .. ", 1, "EQ", flag, 1);
	      
				SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", moveLocation+"/EHD~888189E_ITAL");
				SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", moveLocation+"/EHD~888189E_MIXMINUSL");
				SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", moveLocation+"/EHD~888189E_RUSL");
				SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", moveLocation+"/EHD~888189E_SPAL");
				
				
//				SF_E_109 - Starts Here.
//				Verify that Stream path is proper is Checker.cfg
			Map<String, String> referenceMap = new LinkedHashMap<>();
	        referenceMap.put("EHD~888189E_ITAL_WAV",
	        		path + "\\EHD~888189E_ITAR.WAV");
	        referenceMap.put("EHD~888189E_MIXMINUSL_WAV",
	        		path + "\\EHD~888189E_MIXMINUSR.WAV");
	        referenceMap.put("EHD~888189E_RUSL_WAV",
	                path + "\\EHD~888189E_RUSR.WAV");
	        referenceMap.put("EHD~888189E_SPAL_WAV",
	                path + "\\EHD~888189E_SPAR.WAV");
				
				Path checkers_cfg_path = Paths.get(project_folder_path);
				Map<String, String> currentMap = extractRelatedAVFiles(checkers_cfg_path);
				int flagger = this.compareMaps(referenceMap, currentMap);
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : All the Expected Values are availale in the checker.cfg file."
		  						 + " .. ", 1, "EQ", flagger==4?1:0, 1);
				
				
				
				
				
		}
		
	public static String normalizeKey(String folderName) {
        int last = folderName.lastIndexOf("_");
        if (last == -1) return folderName;
        return folderName.substring(0, last);
    }

    // Normalize value also (in case the value contains dynamic part – usually it does NOT)
    public static String normalizeValue(String value) {
        int last = value.lastIndexOf("_");
        if (last == -1) return value;
        return value.substring(0, last);
    }

    // Extract data from checker.cfg
    public static Map<String, String> extractRelatedAVFiles(Path parentDir) throws IOException {
        Map<String, String> map = new LinkedHashMap<>();

        try (DirectoryStream<Path> ds = Files.newDirectoryStream(parentDir)) {
            for (Path sub : ds) {

                if (!Files.isDirectory(sub)) continue;
                if ("in-process".equalsIgnoreCase(sub.getFileName().toString())) continue;

                Path cfg = sub.resolve("checker.cfg");
                if (!Files.exists(cfg)) continue;

                String relatedAV = "";

                try (Stream<String> lines = Files.lines(cfg, StandardCharsets.UTF_8)) {
                    for (String line : (Iterable<String>) lines::iterator) {
                        Matcher m = RELATED_AV.matcher(line.trim());
                        if (m.matches()) {
                            relatedAV = m.group(1).trim();
                            break;
                        }
                    }
                }

                // Normalize folder name key
                String folderName = sub.getFileName().toString();
                String normalizedKey = normalizeKey(folderName);
                map.put(normalizedKey, relatedAV);
            }
        }
        return map;
    }
    public static String normalizeSlashes(String path) {
        if (path == null) return null;
        return path.replace("/", "\\");  // convert all / to \
    }


    // Compare reference map to current map
    public int compareMaps(Map<String, String> reference, Map<String, String> current) {
        System.out.println("=== Comparison ===");
        int flag = 0;
        for (Map.Entry<String, String> ref : reference.entrySet()) {
            String key = ref.getKey();         
            String value_map = ref.getValue();
            // Normalize slashes
            value_map = normalizeSlashes(value_map);
            String found = current.get(key);
            if (found == null) {
                System.out.println("❌ Missing key: " + key);
                continue;
            }
            found = normalizeSlashes(found);

            if (!value_map.equals(found)) {
                System.out.println("❌ Mismatch for key: " + key);
                System.out.println("   Expected: " + value_map);
                System.out.println("   Found:    " + found);
            } else {
                System.out.println("✔ Match OK for key: " + key);
                flag++;
            }
        }
        return flag;
    }

	
	
	

	/*******************
	 * Clean the State 
	 * *
	 *******************/
	public final void cleanState()  {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_108 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		try{
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			}
			catch(Exception e){
				
			}
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_108";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_108_move";
		
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation);
		
		
		
	}

}
