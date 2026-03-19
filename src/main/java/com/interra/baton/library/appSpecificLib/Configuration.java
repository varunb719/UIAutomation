package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Map;

//import org.apache.log4j.Logger;
import org.json.JSONObject;
//import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.Yaml;

//import com.fasterxml.jackson.annotation.JsonInclude;
//import com.fasterxml.jackson.annotation.JsonInclude.Include;
//import com.fasterxml.jackson.dataformat.yaml.snakeyaml.Yaml;
import com.google.gson.Gson;
//import com.interra.rest.Library.CommonUtility;


public class Configuration {
	
//	final static Logger logger = Logger.getLogger(Configuration.class);
	private static Config config;
	private static volatile Configuration objStream = null;

//	public static String user = "name";
	
	public static Configuration accessConfiguration() {
		if (null == objStream) {
				synchronized (Configuration.class) {
					if (null == objStream) {
						objStream = new Configuration();
					}
				}
		
			try {
				File configFile = new File(Configuration.class.getResource("/doc/Yaml/Configuration.yaml").getPath());
				Yaml yaml = new Yaml();
				InputStream in = new FileInputStream(configFile);
				Reader reader = new InputStreamReader(in, "UTF8");
				@SuppressWarnings("unchecked")
				Map<String, Object> map = (Map<String, Object>) yaml.load(reader);
	
				JSONObject jsonObject = new JSONObject(map);
				config = new Gson().fromJson(jsonObject.toString(), Config.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objStream;
		}else
			return objStream;
	}
	
	
	/** @return streams path */
	public String getStreamsPath(String name) {
		return config.getSharedStreamPath();
	}
	
	/** @return Shared Location*/
	public String getSharedLocation() {
		return config.getSharedLocation();
	}
	
	/** @return Shared Location User Name */
	public String getSharedLocationUserName() {
		return config.getSharedLocationUserName();
	}
	
	/** @return Shared Location Password */
	public String getSharedLocationPassword( ) {
		return config.getSharedLocationPassword();
	}
	
	/** @return FTPLocation */
	public String getFTPLocation( ) {
		return config.getFTPLocation();
	}
	
	/** @return FTPLocation */
	public String getFTPLocationUserName( ) {
		return config.getFTPLocation();
	}
	
	/** @return FTPLocation */
	public String getFTPLocationPassword( ) {
		return config.getFTPLocation();
	}
	
	/** @return streams Location */
	public String getStreamLocation( ) {
		return config.getStreamLocation();
	}
	
	/** @return Stream Location User Name */
	public String getStreamLocationUserName( ) {
		return config.getStreamLocationUserName(); 
	}
	
	/** @return Stream Locatio Password */
	public String getStreamLocationPassword( ) {
		return config.getStreamLocationPassword();
	}
	
	public String getBaseURL(){
		return config.getBaseURL();
	}
	
	public String getRestAPIBaseURL(){
		return config.getRestAPIBaseURL();
	}
	public String getBatonHomeURL(){
		return config.getBatonHOmeURL();
	}
	
	public String getStreamPath(String name) {
		return config.getStreamsPath().get(name);
	}
	
	public String getTestPlan(String name) {
		return config.getTestPlans().get(name);
	}
	public String getFTPStreamPath(String name) {
		return config.getFtpStreams().get(name);
	}
	public String getFolderPathinSharedLocation(String name) {
		return config.getFolderPath_SharedLocation();
	}
	
	public String getBvrReport(String name) {
		return config.setBvrReports().get(name);
	}
	
	public String getCloudLocationPath(String name) {
		return config.setCloudFolderPath().get(name);
	}
	
	public String getInterplayLocationCredentials(String name) {
		return config.setInterplayLocationdetails().get(name);
	}
	
	public String getS3LocationCredentials(String name) {
		return config.sets3Locationdetails().get(name);
	}
	public String getGCSLocationCredentials(String name) {
		return config.setGCSLocationdetails().get(name);
	}
	
	public int getCountForWhileLoop(String name) {
		return Integer.parseInt(config.setCountForWhileLoop().get(name));
	}
	
	public int getWaitTimeValue(String name) {
		return Integer.parseInt(config.setWaitTimeValue().get(name));
	}


	public String getAZURELocationCredentials(String name) {
		return config.setAZURELocationdetails().get(name);
	}


	public String getReportTemplateID() {
		// TODO Auto-generated method stub
		return config.setTemplateID();
	}
	
	public String getLanguageReportDumpPath(){
		return config.setLanguageReportDumpPath();
	}
	
	public String getInstallationDrive(){
		return config.getDriveofBatonInstallation();
	}
	
	public String getSheetDumpPath(){
		return config.getSheetDumpPath();
	}
	public String getPerformanceJarRun() {
		return config.getPerformanceJarRun();
	}
	public int getTotalTimeToWait() {
		return config.getTotalTimeToWait();
	}
	public String getBIMPath() {
		return config.getBIMPath();
	}
	public String getExtractionNeeded() {
		return config.getExtractionNeeded();
	}
	public String getFinalBatonFolderPath() {
		return config.getFinalBatonFolderPath();
	}
	public String getPathofOldVersionInstallers() {
		return config.getPathofOldVersionInstallers();
	}
	public String getInstallerEdition() {
		return config.getInstallerEdition();
	}
	public String getpythonEXEPath() {
		return config.getpythonEXEPath();
	}
	public String getBIMScriptPath() {
		// TODO Auto-generated method stub
		return config.getBIMScriptPath();
	}
	public String getPathOfBatchFile() {
		// TODO Auto-generated method stub
		return config.getPathOfBatchFile();
	}
	public String getdbPath() {
		// TODO Auto-generated method stub
		return config.getdbPath();
	}
	public String toUpgradeViaBIM() {
		// TODO Auto-generated method stub
		return config.toUpgradeViaBIM();
	}
	
	public String toInstallLatestBaton() {
		// TODO Auto-generated method stub
		return config.toInstallLatestBaton();
	}
	
	public String pathToCopyInstallersFrom88Location() {
		// TODO Auto-generated method stub
		return config.pathToCopyInstallersFrom88Location();
	}
	
	public String pathToCopyDatabaseFrom88Location() {
		// TODO Auto-generated method stub
		return config.pathToCopyDatabaseFrom88Location();
	}
	
	public String db_BackUp_Path_AfterUpgrade() {
		// TODO Auto-generated method stub
		return config.db_BackUp_Path_AfterUpgrade();
	}
	
	public String getListOfModuleSequence() {
		// TODO Auto-generated method stub
		return config.getListOfModuleSequence();
	}
	
	public String getextractionFolder_Path() {
		// TODO Auto-generated method stub
		return config.getextractionFolder_Path();
	}
	
	public String get_DB_IP() {
		return config.get_DB_IP();
	}
	
	public String get_DB_PORT() {
		return config.get_DB_PORT();
	}
	
	public String get_DB_USERNAME() {
		return config.get_DB_USERNAME();
	}
	
	public String get_DB_PASSWORD() {
		return config.get_DB_PASSWORD();
	}
	
	public String get_REDIS_IP() {
		return config.get_REDIS_IP();
	}
	
	public String get_REDIS_PORT() {
		return config.get_REDIS_PORT();
	}
	
	public String get_REDIS_PASSWORD() {
		return config.get_REDIS_PASSWORD();
	}
	
	public String get(String name) {
		return config.getFtpStreams().get(name);
	}
	
	public List<Map<String, String>> getMailList() {
	    return config.getMailList();
	}
	
}