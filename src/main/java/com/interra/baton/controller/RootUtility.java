package com.interra.baton.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.Vector;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.yaml.snakeyaml.Yaml;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class RootUtility {

	private static volatile RootUtility objRootUtility = null;

	public static RootUtility accessRootUtility() {
		if (null == objRootUtility) {
			synchronized (RootUtility.class) {
				if (null == objRootUtility) {
					objRootUtility = new RootUtility();
				}
			}
		}
		return objRootUtility;

	}
	
	/* This function is used to give permission to any file or folder in linux */
	public void grantPermissionLinux(String path) {
		if(! System.getProperty("os.name").startsWith("Windows")){
    		try {
    			ProcessBuilder processBuilder = new ProcessBuilder();
    			processBuilder.command("bash", "-c", "chmod 777 -R " + path);
    			Process process = processBuilder.start();
    		} catch (IOException e) {
    			e.printStackTrace();
    		}
		}
	}
	
	public void deleteDir(File dir) {
		File[] files = dir.listFiles();
		if (files != null) {
			for (final File file : files) {
				deleteDir(file);
				file.delete();
			}
		}
		dir.delete();
	}

	public void deleteAllfilesOfDir(String dirPath) {
		File dir = new File(dirPath);
		File[] files = dir.listFiles();
		if (files != null) {
			for (File file : files) {
				file.delete();
			}
		}
	}
	
	
	/** Return OS name */
	public String getMachinePlatform() {
		return System.getProperty("os.name").startsWith("Win") ? "Win" : "Mac";
	}
	
	public static String getTempLocationPath() {
		Random r = new Random();
		int number = r.nextInt(9999 - 1000) + 1000;
		String currentPath = System.getProperty("user.dir");
		String chromePath = currentPath + File.separator + "ChromeTemp";
		String tmpPath = chromePath + File.separator + String.valueOf(number);
		String path = null;
		if (!new File(tmpPath).exists()) {
			if (new File(tmpPath).mkdirs()) {
				path = tmpPath;
			} else {
				if (!new File(chromePath).exists()) {
					if (new File(chromePath).mkdirs()) {
						path = chromePath;
					}
				} else {
					path = chromePath;
				}
			}
		} else {
			path = tmpPath;
		}
		String os = System.getProperty("os.name").toLowerCase();
		if (!os.contains("win")) {
			try {
				ProcessBuilder processBuilder = new ProcessBuilder();
				processBuilder.command("bash", "-c", "chmod 777 -R " + path);
				Process process = processBuilder.start();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return path;
	}
	
	public String batonEdition_Version_BuildNumber(String URL) {
		try {
			String strLine = null;
			String version = null;
			String edition = null;
			String build = null;
			String cfgFeature = null;
			Yaml yaml = new Yaml();
			// String machineName = System.getenv("COMPUTERNAME").toUpperCase();

			// Read features.cfg file to gather information
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
				if (URL.contains("localhost")) {
					cfgFeature = "C:\\Baton\\api_server\\config\\features.yaml";
				} else {
					String split = URL.split("//")[1];
					String finalip = split.split(":")[0];

					cfgFeature = "\\\\" + finalip
							+ "\\c$\\Baton\\api_server\\config\\features.yaml";
					
				}

			} else {
				cfgFeature = "\\Volumes\\api_server\\config\\features.yaml";
			}

			FileInputStream fstream = new FileInputStream(cfgFeature);
			Map<String, Object> data = yaml.load(fstream);
			edition = data.get("edition").toString().replace("_edition", "").toUpperCase();
			Map<String, Object> versiondata = (Map<String, Object>) data.get("version");
			version = versiondata.get("major").toString()+"."+versiondata.get("minor").toString()+"."+versiondata.get("patch").toString();
			if(!versiondata.get("post_release_tag").toString().equals(""))
				version = version+"_"+versiondata.get("post_release_tag").toString();
			build = versiondata.get("build").toString();

			// Create Directory for current regression
			return edition + "_" + version + "_" + build;

		} catch (Exception e) {
			System.out.println(e.getMessage());
			return " ";
		}
	}

	public ArrayList<String> readCheckerFile() {
		ArrayList<String> checkerArr = new ArrayList<String>();
        // File path of the text file you want to read
		String filePath = System.getProperty("user.dir")+File.separator+"checkers.txt";
        
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            for (String line : lines) {
                System.out.println(line);
                if(line.contains(",")) {
                	List<String> list = new ArrayList<>(Arrays.asList(line.split(",")));

                }
                else {
                	checkerArr.add(line.trim());
                }
            }
        } catch (IOException e) {
        	InetAddress ipAddr = null;
			try {
				ipAddr = InetAddress.getLocalHost();
			} catch (UnknownHostException e1) {
				e1.printStackTrace();
			}
			String address = ipAddr.getHostAddress();
			checkerArr.add(address);
        }
		return checkerArr;
    }
	
	public void increaseToasterTime(String token) {
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("disable_dojo_build", true);	
	
		
		String filePath = Configuration.accessConfiguration().getInstallationDrive()+"Baton\\frontend\\baton\\resource\\js\\btn\\core\\Growler.js"; // Replace with the actual file path
		try {
			RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, token);
			
            // Read the file content into a list of strings
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            // Update specific lines based on observations
            List<String> updatedLines = lines.stream()
                    .map(line -> {
                        if (line.trim().equals("timeout: 6000,")) {
                            return "        timeout: 20000,"; // Update timeout value
                        } else if (line.trim().equals("opacity: 0") && lines.indexOf(line) + 1 < lines.size()
                                && lines.get(lines.indexOf(line) + 1).contains("500")) {
                            return "                opacity: 0";
                        } else if (line.contains("500")) {
                            return line.replace("500", "8000"); // Update animation duration
                        }
                        return line; // Return unchanged line if no match
                    })
                    .collect(Collectors.toList());

            // Write the updated lines back to the file
            Files.write(Paths.get(filePath), updatedLines);

            System.out.println("Growler.js has been successfully updated!");
        } catch (IOException e) {
            System.err.println("An error occurred while updating the file: " + e.getMessage());
        }
	}
	
}
