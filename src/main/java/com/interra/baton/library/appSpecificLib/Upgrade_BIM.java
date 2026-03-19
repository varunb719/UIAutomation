package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.controller.TLM;

public class Upgrade_BIM {
	private XmlRpcClient AdminBaton;
	DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	LocalDateTime timeBeforUpgradeInstallation;
	
	
private static volatile Upgrade_BIM objUpgrade_BIM = null;
	
	public static Upgrade_BIM accessPreUpgrade_SilentInstallation() {
		if (null == objUpgrade_BIM) {
			synchronized (Upgrade_BIM.class) {
				if (null == objUpgrade_BIM) {
					objUpgrade_BIM = new Upgrade_BIM();
				}
			}
		}
		return objUpgrade_BIM;
	}
	
	
	

	public void upgradeWithBIM() {


		String pythonExePath = Configuration.accessConfiguration().getpythonEXEPath();
		String bimScriptPath = Configuration.accessConfiguration().getBIMScriptPath();
		int totalTimeToWait = Configuration.accessConfiguration().getTotalTimeToWait();

		TLM.accessTLM().addReport("Going To delete Baton Installation Manager. ", 1);
		String drive = Configuration.accessConfiguration().getInstallationDrive();
		String[] listOfFoldersinInstallationDrive;
		File f = new File(drive);
		listOfFoldersinInstallationDrive = f.list();
		String pathofInstallationFolder = "";
		try {
			for (String path : listOfFoldersinInstallationDrive) {
				if (path.contains("Baton_Installation_Manager_v")) {
					pathofInstallationFolder = drive + File.separator + path;
					FileUtils.deleteDirectory(new File(pathofInstallationFolder));
					TLM.accessTLM().addReport("Baton Installation Manager folder deleted successfully. ", 1);
					break;

				}
			}
		} catch (IOException e) {
			TLM.accessTLM().addReport("Exception Occurred while deleting Baton Installation Manager.", 1);
		}

		LocalDateTime timeBeforUpgradeInstallation = LocalDateTime.now();

		TLM.accessTLM().addReport("Upgrade installation process is going to start via BIM", 1);
		TLM.accessTLM().addReport("The upgradation to new Baton is started at " + (LocalDateTime.now()).toString(), 1);

		// RUN BIM Script written in Python.
		String currentWorkingDirectory = System.getProperty("user.dir");
		String bimScriptFolderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator +"doc"+File.separator +"BIMInstallerScript";
		String command = pythonExePath + " " + bimScriptPath + " >" + currentWorkingDirectory + "\\out.txt";
		try {

			ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command, bimScriptFolderPath);
			builder.redirectErrorStream(true);
			Process p = builder.start();
			BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
			String line;
			while (true) {
				line = r.readLine();
				System.out.println(line);
				
				if (line == null) {
					break;
				}
			}
				
				
			File file=new File("D:\\WorkSpace_8x\\AutomatedBatonSuite\\out.txt");    //creates a new file instance  
			FileReader fr=new FileReader(file);   //reads the file  
			BufferedReader br=new BufferedReader(fr);  //creates a buffering character input stream  
			StringBuffer sb=new StringBuffer();    //constructs a string buffer with no characters  
			line = null;  
			while((line=br.readLine())!=null)  
			{  
				sb.append(line);      //appends line to string buffer  
				sb.append("\n"); 
				if(line.contains("Installation Failed")){
					System.out.println("Exception Occurred in Installing Baton via BIM. Hence stopping the regression.");
					System.exit(0) ;
				}
			}  
			fr.close();
			
			TLM.accessTLM().addReport("Command which Install Baton via BIM is completed.", 1);

			// Copying output.txt to particular folder
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		try {
			int count = 0;
			int waitingTimeCount = ((totalTimeToWait) * 60 * 60) / 10;
			TLM.accessTLM().addReport("### Check if Post Installation of Baton Is Completed.   ", 1);
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Object response = "false";
			while (count < waitingTimeCount) {
				try {

					response = AdminBaton.execute("Baton.installationIsComplete", new Vector());
					TLM.accessTLM().addReport("The response of the API is >> >>> " + response, 1);
					TLM.accessTLM().addReport(" ### Post Installation of Baton Is Completed. >> " + response, 1);
					if (response.toString().equals("true")) {

						LocalDateTime timeafterUpgradeIsCompleted = LocalDateTime.now();
						TLM.accessTLM().addReport(" ### Post Installation of Baton Is Completed AT >>> "
								+ timeafterUpgradeIsCompleted.toString(), 1);

						long diff = ChronoUnit.MINUTES.between(timeBeforUpgradeInstallation,
								timeafterUpgradeIsCompleted);
						TLM.accessTLM().addReport("### Total Time Taken to Upgrade is >>> >>> " + String.valueOf(diff) + " Minutes.", 1);


						break;
					} else {
						Thread.sleep(10000);
						count = count + 1;
						TLM.accessTLM().addReport("Post Installation is in process >> The value of the counter is " + (count), 1);
					}
				} catch (Exception e) {
					TLM.accessTLM().addReport("Exception occurred while in upgradation >> " + e.getMessage(), 1, "EQ", 0, 1);
					break;

				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Error occurred while uploading the license. Please check the license" + e.getMessage(), 1, "EQ", 0, 1);
		}
	}
}
