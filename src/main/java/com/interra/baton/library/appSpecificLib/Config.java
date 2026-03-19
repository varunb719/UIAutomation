package com.interra.baton.library.appSpecificLib;


import java.util.List;
import java.util.Map;

//import com.fasterxml.jackson.annotation.JsonInclude;
//import com.fasterxml.jackson.annotation.JsonInclude.Include;



public class Config {

	/** @return streams path */
	public String getSharedStreamPath() {
		return sharedlocation;
	}

	/** @return Shared Location */
	public String getSharedLocation() {
		return SharedLocation;
	}

	/** @return Shared Location User Name */
	public String getSharedLocationUserName() {
		return SharedLocationUserName;
	}

	/** @return Shared Location Password */
	public String getSharedLocationPassword() {
		return SharedLocationPassword;
	}

	/** @return FTP Location */
	public String getFTPLocation() {
		return FTPLocation;
	}
	
	/** @return FTP Location User Name*/
	public String getFTPLocationUserName( ) {
		return FTPUserName;
	}
	
	/** @return FTP Location Password */
	public String getFTPLocationPassword( ) {
		return FTPPassword;
	}

	/** @return streams Location */
	public String getStreamLocation() {
		return StreamLocation;
	}

	/** @return Stream Location User Name */
	public String getStreamLocationUserName() {
		return StreamLocationUserName;
	}

	/** @return Stream Location Password */
	public String getStreamLocationPassword() {
		return StreamLocationPassword;
	}
	
	/** @return Base URL */
	public String getBaseURL(){
		return BaseURL;
	}
	
	public String getRestAPIBaseURL(){
		return RestAPIBaseURL;
	}
	
	/** @return Large Stream Path */
	public String getSharedLargeStreamPath(){
		return SharedLargeStreamPath;
	}
	
	/** @return Large Stream Path */
	public String getBatonHOmeURL(){
		return BatonHomeURL;
	}
	public String setTemplateID(){
		return TemplateID;
	}
	
	public String getFolderPath_SharedLocation(){
		return FolderpathSharedLocation;
	}
	
	/** @return streams path */
	public Map<String, String> getStreamsPath() {
		return streamPath;
	}
	
	public Map<String, String> getTestPlans() {
		return testPlans;
	}
	
	public Map<String, String> getFtpStreams() {
		return ftpTestStreams;
	}
	
	public Map<String, String> setBvrReports() {
		return bvrReports;
	}
	
	public Map<String, String> setCloudFolderPath() {
		return cloudsFolderPath;
	}
	
	public Map<String, String> sets3Locationdetails() {
		return S3LocationDetails;
	}
	
	public Map<String, String> setCountForWhileLoop() {
		return countForWhileLoop;
	}
	
	public Map<String, String> setWaitTimeValue() {
		return WaitTime;
	}
	public Map<String, String> setInterplayLocationdetails() {
		return AvidInterPlayDetails;
	}
	public Map<String, String> setGCSLocationdetails() {
		return GCSLocationDetails;
	}
	public Map<String, String> setAZURELocationdetails() {
		// TODO Auto-generated method stub
		return AZURELocationDetails;
	}
	public String setLanguageReportDumpPath() {
		// TODO Auto-generated method stub
		return LanguageReportDumpPath;
	}
	public String getDriveofBatonInstallation() {
		return drive;
	}
	public String getSheetDumpPath() {
		return sheetDumpPath;
	}
	public String getPerformanceJarRun() {
		return performanceJarRun;
	}
	public int getTotalTimeToWait() {
		return timeToWaitInHours;
	}
	public String getBIMPath() {
		return BIMPath;
	}
	public String getExtractionNeeded() {
		return extractionRequired;
	}
	public String getFinalBatonFolderPath() {
		return finalBatonFolderPath;
	}
	public String getPathofOldVersionInstallers() {
		return oldVersionInstallers;
	}
	public String getInstallerEdition() {
		return installerEdition;
	}
	
	public String getpythonEXEPath() {
		return pythonExePath;
	}
	
	public String getBIMScriptPath() {
		// TODO Auto-generated method stub
		return bimScriptPath;
	}
	public String getPathOfBatchFile() {
		// TODO Auto-generated method stub
		return pathOfBatchFile;
	}
	public String getdbPath() {
		// TODO Auto-generated method stub
		return dbPath;
	}
	public String toUpgradeViaBIM() {
		// TODO Auto-generated method stub
		return ToUpgradeViaBIM;
	}
	public String toInstallLatestBaton() {
		// TODO Auto-generated method stub
		return ToInstallLatestBaton;
	}
	
	public String pathToCopyInstallersFrom88Location() {
		// TODO Auto-generated method stub
		return PathToCopyInstallersFrom88Location;
	}
	
	public String pathToCopyDatabaseFrom88Location() {
		// TODO Auto-generated method stub
		return PathToCopyDatabaseFrom88Location;
	}
	
	public String db_BackUp_Path_AfterUpgrade() {
		// TODO Auto-generated method stub
		return DB_backUpPath;
	}
	
	public String getListOfModuleSequence() {
		// TODO Auto-generated method stub
		return module_sequence;
	}
	
	public String getextractionFolder_Path() {
		// TODO Auto-generated method stub
		return extractionFolder;
	}
	
	public String get_DB_IP() {
		// TODO Auto-generated method stub
		return DB_IP;
	}
	
	public String get_DB_PORT() {
		// TODO Auto-generated method stub
		return DB_PORT;
	}
	
	public String get_DB_USERNAME() {
		// TODO Auto-generated method stub
		return DB_USERNAME;
	}
	
	public String get_DB_PASSWORD() {
		// TODO Auto-generated method stub
		return DB_PASSWORD;
	}
	
	public String get_REDIS_IP() {
		// TODO Auto-generated method stub
		return REDIS_IP;
	}
	
	public String get_REDIS_PORT() {
		// TODO Auto-generated method stub
		return REDIS_PORT;
	}
	
	public String get_REDIS_PASSWORD() {
		// TODO Auto-generated method stub
		return REDIS_PASSWORD;
	}
	
	

	public List<Map<String, String>> getMailList() {
	    return MailList;
	}

	
	String sharedlocation;
	private Map<String, String> testPlans;
	private Map<String, String> countForWhileLoop;
	private Map<String, String> streamPath;
	private Map<String, String> ftpTestStreams;
	private Map<String, String> bvrReports;
	private Map<String, String> cloudsFolderPath;
	private Map<String, String> S3LocationDetails;
	private Map<String, String> AZURELocationDetails;
	private Map<String, String> GCSLocationDetails;
	private Map<String, String> AvidInterPlayDetails;
	private Map<String, String> WaitTime;	
	private List<Map<String, String>> MailList;
	
	String SharedLocation;
	String SharedLocationUserName;
	String SharedLocationPassword;
	String FTPLocation;
	String FTPUserName;
	String FTPPassword;
	String StreamLocation;
	String StreamLocationUserName;
	String StreamLocationPassword;
	String secretkey;
	String accesskey;
	String bucketname;
	String BaseURL;
	String RestAPIBaseURL;
	String SharedLargeStreamPath;
	String BatonHomeURL;
	String FolderpathSharedLocation;
	String MediumCount;
	String TemplateID;
	String LanguageReportDumpPath;
	String drive;
	String sheetDumpPath;
	String performanceJarRun ;
	int timeToWaitInHours;
	String BIMPath;
	String extractionRequired;
	String finalBatonFolderPath;
	String oldVersionInstallers;
	String installerEdition;
	String pythonExePath;
	String bimScriptPath;
	String pathOfBatchFile;
	String dbPath;
	String ToUpgradeViaBIM;
	String ToInstallLatestBaton;
	String PathToCopyInstallersFrom88Location;
	String PathToCopyDatabaseFrom88Location;
	String DB_backUpPath;
	String module_sequence;
	String extractionFolder;
	String DB_IP;
	String DB_PORT;
	String DB_USERNAME;
	String DB_PASSWORD;
	String REDIS_IP;
	String REDIS_PORT;
	String REDIS_PASSWORD;
	
	
}
