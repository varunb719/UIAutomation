package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.response.Response;



public class RestApiCaller {

	private static final String String = null;
	public UserLogin objUserLogin = null;
	private static RestApiCaller objRestApiCaller = null;
	private LicenseREST objLicenseREST = null;
	private CheckerREST objCheckers = null;
	private ContentLocREST objContentLocREST = null;
	private ProfileREST objProfileREST = null;
	private TasksREST objTasksREST = null;
	private VrREST objVrREST = null;
	private TestplanREST objTestplanREST= null;
	private SettingsREST ObjSettingsREST = null;
	private UserAccountREST ObjUserAccountREST = null;
	private TemplateREST objTemplateREST = null;
	private AlertsREST objAlertREST = null;	
	private SNMPREST objSNMPREST = null;	
	private String token = null;
	private SmartFolder_RestAPIs objSmartFoldeRest = null;
	private  HOMEREST objHOMEREST = null;
	private  MISCREST objMISCREST = null;
	private  SearchTaskREST objSearchTaskREST = null;
	

	// private constructor
	private RestApiCaller() {
		this.objUserLogin = new UserLogin();
		this.objCheckers = new CheckerREST();
		this.objLicenseREST = new LicenseREST();
		this.objContentLocREST = new ContentLocREST();
		this.objProfileREST = new ProfileREST();
		this.objTasksREST = new TasksREST();
		this.objVrREST = new VrREST();
		this.objTestplanREST = new TestplanREST();
		this.ObjSettingsREST = new SettingsREST();
		this.ObjUserAccountREST = new UserAccountREST();
		this.objTemplateREST = new TemplateREST();
		this.objAlertREST = new AlertsREST();
		this.objSNMPREST = new SNMPREST();
		this.objSmartFoldeRest = new SmartFolder_RestAPIs();
		this.objHOMEREST = new HOMEREST();
		this.objMISCREST = new MISCREST();
		this.objSearchTaskREST = new SearchTaskREST();
		
		
	}

	// Static constructor
	public static RestApiCaller accessRestApiCaller() {
		if (objRestApiCaller == null) {
			synchronized (RestApiCaller.class) {
				if (objRestApiCaller == null) {
					objRestApiCaller = new RestApiCaller();
				}
			}
		}
		return objRestApiCaller;
	}

	// UserLogin
	/*****************************************************
	 * Methods implemented here are associated with the user login/ logout
	 * credentials.
	 * 
	 * @return
	 *****************************************************/
	@SuppressWarnings("static-access")
	public String getBatonTokenID(String userName, String password) {
		return String.valueOf(this.objUserLogin.userLogin(userName, password, "access"));
	}
	
	public Object uploadLicense(String licPath, String token) {
		return this.objLicenseREST.uploadLicense("upload_vm_license", licPath, token, "");
	}
	
	public Response exportSystemInformation(String token) {
		return this.objLicenseREST.responseExportSystemInformation(token);
	}
	
	public String getInstallationDirectory(String token){
		String dir = this.objLicenseREST.getInstallationDirectory(token);
		return dir;
	}
	
	public String changePassword(String oldPassword, String newPassword, String token){
		String dir = this.objHOMEREST.changePassword(oldPassword,newPassword,token);
		return dir;
	}
	// ALERT 
	public String getIdOfGivenAlert(String alertName){
		return this.objAlertREST.getIdOfGivenAlert(alertName);
	}
	
	public Object getListofAllAlerts(String paramExtractor){
		return this.objAlertREST.getListofAllAlerts(paramExtractor);
	}
	
	public void performActionOnMultipleAlert(List<String> alertList , String function){
		 this.objAlertREST.performActionOnMultipleAlert(alertList,function);
	}
	public void performActionOnSingleAlert(String AlertPage,String OldAlert ,String NewAlert ,String option){
		 this.objAlertREST.performActionOnSingleAlert( AlertPage, OldAlert , NewAlert , option);
	}
	

	public String deleteSingleAlert(String alertName, String option){
		return this.objAlertREST.deleteSingleAlert(alertName, option);
	}
	
	public String deleteMultipleAlerts(List<String> value , String option){
		return this.objAlertREST.deleteMultipleAlerts(value, option);
	}
	
	public String createAlert(String Page,HashMap<String,String> alertInfo){
		return this.objAlertREST.createAlert(Page, alertInfo);
	}
	
	public String editAlert(String Page,HashMap<String,String> alertInfo){
		return this.objAlertREST.editAlert(Page, alertInfo);
	}

	public JSONObject createMailingList(HashMap<String, String> mailingListInfo) {
	    return this.objAlertREST.CreateMailingList(mailingListInfo);
	}
	
	
	public JSONObject createContactList(HashMap<String, String> contactListInfo) {
	    return this.objAlertREST.CreateContactList(contactListInfo);
	}
	
	public JSONObject updateMailingList_AddContact(String mailingListUid, String newContactUid) {
	    return this.objAlertREST.updateMailingList_AddContact(mailingListUid, newContactUid);
	}

	public String exportEmailAddressBook(JSONArray uidList) {
		return this.objAlertREST.ExportEmailAddressBook(uidList);
	}
	public JSONArray getEmailAddressBook() {
	    return this.objAlertREST.getEmailAddressBook();
	}	
	
	public String deleteEmailAddressBook(List<String> mailingList){
		return this.objAlertREST.deleteEmailAddressBook(mailingList);
	}
	
	
	public String getHostMachineName(String token){
		String hostMachineName = this.objLicenseREST.getHostMachineName(token);
		return hostMachineName;
	}
	
	
	
	
	public ArrayList<String> getAllRegisterCheckers(String token){
		return this.objLicenseREST.getAllRegisterCheckers(token);
	}
	
	///////// CHECKER API's CALLER /////////
	public String registerChecker(String ipAddress, int port, String token){
		return this.objCheckers.registerChecker(ipAddress, port, token);
	}
	
	public String deleteAllChecker(String token){
		return this.objCheckers.deleteAllChecker(token);
	}
	
	public HashMap<String, Integer> getListOfAllCheckers(String token) {
		HashMap<String, Integer> scanResponse = (HashMap<String, Integer>) this.objCheckers.getListOfCheckers(token);
		return scanResponse; 
	}
	
	public HashMap<String, String> getCheckerDataOfGivenChecker(String address, String token) {
		HashMap<String, String> scanResponse = (HashMap<String, String>) this.objCheckers.getCheckerDataOfGivenChecker(address, token);
		return scanResponse; 
	}
	
	public String updateCoresofGivenID(Integer id, Integer allocated_cores, Integer core_per_task, String token) {
		String scanResponse = this.objCheckers.updateCoresofGivenID(id, allocated_cores, core_per_task, token);
		return scanResponse; 
	}
	
	public Boolean checkProvidedCheckerIsAlive(Integer id, String token) {
		Boolean scanResponse = this.objCheckers.checkProvidedCheckerIsAlive(id, token);
		return scanResponse; 
	}
	public String make_Checker_Primary_Secondary(JSONArray checkersID, String state, String token) {
		String apiResponse = this.objCheckers.make_Checker_Primary_Secondary( checkersID,  state,  token);
		return apiResponse; 
	}
	
	public void setCheckerUsesAtDefaultLimit(String token) {
		this.objCheckers.setCheckerUsesAtDefaultLimit(token);
	}
	
	
	public Integer getIdOfChecker(String checker, String token) {
	    return this.objCheckers.getIdOfChecker(checker, token);
	}
	
	
	public String deleteParticularChecker(String id, String token) {
	    return this.objCheckers.deleteParticularChecker(id, token);
	}
	
	
	public String actionsOnChecker(Integer id, String action, String path, String token) {
	    return this.objCheckers.actionsOnChecker(id, action, path, token);
	}
	/////////// PROFILE API's CALLER /////////
	public Object getListOfAllProfile(String paramExtractor, String token){
		return this.objProfileREST.getListOfAllProfile(paramExtractor, token);
	}
	
	public Object createProfiles(String mediaFilePath, String token){
		return this.objProfileREST.CreateProfiles(mediaFilePath, token);
	}
	
	public String deleteProfiles(String token){
		return this.objProfileREST.deleteProfiles(token);
	}
	
	public String getIDOfProfile(String mediaFilePath, String token){
		return this.objProfileREST.getIDOfProfile(mediaFilePath, token);
	}
	
	public String deleteGivenProfile(String mediaFilePath, String token){
		return this.objProfileREST.deletePerticularProfile(mediaFilePath, token);
	}
	
	public Object getDataOfPerticularProfile(String mediaFilePath, String token){
		return this.objProfileREST.GetDataOfPerticularProfile(mediaFilePath, token);
	}
	
	public void getProfiledFileReportOfGivenFile(String mediaFilePath, String type) {
		this.objProfileREST.getProfiledFileReportOfGivenFile(mediaFilePath, type, null);
	}
	
	/////////// CONTENT LOCATION API's CALLER /////////
	public HashMap<String, String> getListOfContentLocation(String token) {
		HashMap<String, String> scanResponse = this.objContentLocREST.getListOfContentLocation(token);
		return scanResponse; 
	}
	
	public Object registerContentLocation(String locationType, TreeMap<String, String> contentLoc, String token){
		return this.objContentLocREST.RegisterContentLocation(locationType, contentLoc, token);
	}
	
	public String deleteSpecificContentLocation(String LocPath, String token){
		return this.objContentLocREST.deleteSpecificContentLocation(LocPath, token);
	}
	
	public String getContentLocationIdOfGivenPath(String LocPath, String token) {
		  String scanResponse1 = this.objContentLocREST.getContentLocationIdOfGivenPath(LocPath, token);
		return scanResponse1;
	}
	
	public String getContentLocationDetailofGivenId(String LocId, String token) {
		 String scanResponse1 = this.objContentLocREST.getContentLocationDetailofGivenId(LocId, token);
		return scanResponse1;
	}
	
	public String deleteMultipleContentLocation(ArrayList<String> LocPath, String token){
		return this.objContentLocREST.deleteMultipleContentLocation(LocPath, token);
	}
	
	public Object updateContentLocationOfGivenLocation(String locationPath, String locationType, TreeMap<String, String> contentLoc, String token){
		return this.objContentLocREST.updateContentLocationOfGivenLocation(locationPath, locationType, contentLoc, token);
	}
	
	public Object actionOnContentLocation(String actionType, ArrayList<String> contentLocList, String token){
		return this.objContentLocREST.actionOnContentLocation(actionType, contentLocList, token);
	}
	
	/////////// TASK API's CALLER /////////
	public Object getListOfAllTask (String ParamExtractor, String token){
		return this.objTasksREST.getListOfAllTask (ParamExtractor, token);
	}
	
	public Object getListOfprovidedTypeTask (String ParamExtractor, String type, String token){
		return this.objTasksREST.getListOfprovidedTypeTask (ParamExtractor, type, token);
	}
	
	public Object createTask (String ParamExtractor, String type, HashMap<String, String> taskMap, String token){
		return this.objTasksREST.CreateTask (ParamExtractor, type, taskMap, token);
	}
	
	public Object deleteIgnoredFile ( ArrayList<String> List){
		return this.objTasksREST.deleteIgnoredFile (List);
	}
	public Object addPatternExtension ( String patternExt){
		return this.objTasksREST.addPatternExtension (patternExt);
	}
	public String addBookmark(String contentLocation){
		return this.objTasksREST.addBookmark(contentLocation);
	}
	public String deleteBookmark(List<String> bookmarkNames){
		return this.objTasksREST.deleteBookmark(bookmarkNames);
	}
	
	public Object getListOfBookmark (String ParamExtractor ){
		return this.objTasksREST.getListOfBookmark(ParamExtractor);
	}
	public Object createMutipleTask (String ParamExtractor, HashMap<String, Object> taskMap, String token){
		return this.objTasksREST.CreateMutipleTask (ParamExtractor, taskMap, token);
	}
	
	public String deleteAlltask(String token){
		return this.objTasksREST.deleteAlltask(token);
	}
	
	public String getIdOftask(String mediaFilePath, String token){
		return this.objTasksREST.getIdOftask(mediaFilePath, token);
	}
	
	public Object GetDataOfPerticularTaskid(String mediaFilePath, String token){
		return this.objTasksREST.GetDataOfPerticularTaskid(mediaFilePath, token);
	}
	
	public String deleteGivenTaskid(String mediaFilePath, String token){
		return this.objTasksREST.deletePerticularTaskid(mediaFilePath, token);
	}
	
	//actionType = 'priority', 'reschedule', 'cancel', 'abort', 'move_to_top'
	public String actionOnGivenTaskid(String mediaFilePath, HashMap<String, Object> actionMap, String token){
		return this.objTasksREST.actionOnGivenTaskid(mediaFilePath, actionMap, token);
	}
	
	//'change_priority', 'reschedule', 'cancel', 'abort', 'move_to_top' - Only for admin role: 'abort_all_running', 'cancel_all_ready',
	//'reschedule_all_cancelled', 'reschedule_all_aborted', 
	//'delete_all_finished', 'delete_all_cancelled', 'delete_all_aborted', 'delete_all_profiles', 'delete_all_completed', 'delete_all'
	public String actionOnAllTask(ArrayList<String> mediaFilePathList, HashMap<String, Object> actionMap, String token){
		return this.objTasksREST.actionOnAllTask(mediaFilePathList, actionMap, token);
	}
	
	public Object getTaskInfoOfAllTask(String token){
		return this.objTasksREST.getTaskInfoOfAllTask(token);
	}
	
	public String actionOnAutoRefresh(Boolean val, String token){
		return this.objTasksREST.actionOnAutoRefresh(val, token);
	}
	
	
	public String ignoreActions(String action, String taskID){
		return this.objVrREST.ignoreActions(action, taskID);
	}
	
	public String reviewButtonAction(String action, String taskID){
		return this.objVrREST.reviewButtonAction(action, taskID);
	}
	
	public String addReportComment(String taskID, String comment, String star ){
		return this.objVrREST.addReportComment( taskID,  comment,  star);
	}
	
	public String editReportComment(String taskID, String comment, String star ){
		return this.objVrREST.editReportComment( taskID,  comment,  star);
	}
	
	public String addReportCommentWithoutRating(String taskID, String comment ){
		return this.objVrREST.addReportCommentWithoutRating( taskID,  comment);
	}
	public String editReportCommentWithoutRating(String taskID, String comment ){
		return this.objVrREST.editReportCommentWithoutRating( taskID,  comment);
	}
	
	public void configureReportDisplay(String NewTemplate ){
		this.objVrREST.configureReportDisplay( NewTemplate );
	}
	
	public JSONObject getVR_content_hierarchy(String taskID){
		return this.objVrREST.getVR_content_hierarchy(taskID);
	}
	
	
	public void getTypeOfReportOfGivenFile(String mediaFilePath, String type) {
		this.objTasksREST.getTypeOfReportOfGivenFile(mediaFilePath, type, null);
	}
	
	public File getRMLPath(String mediaFilePath, String scheduleType, String template_Name) {
		return this.objTasksREST.getRMLPath(mediaFilePath, scheduleType, template_Name, null);
	}
	
	public Object getReportPrviewTaskInformation(String FilePath) {
		return this.objTasksREST.getReportPrviewTaskInformation(FilePath, token);
	}
//	public Map<String, TreeMap<String, ArrayList<String>>> getVRSummaryData(String taskID){
//		return this.objVrREST.getVRSummaryData( taskID);
//	}
	
	
	public JSONObject getVRSumarryData(String fileName) {
	    return this.objVrREST.getVRSumarryData(fileName);
	}
	
	
	
	public JSONArray getVRInfoData() {
	    return this.objVrREST.getVRInfoData();  // updated return type
	}
	
	public JSONObject getInfoSchema() {
	    return this.objVrREST.getInfoSchema();
	}

	
	
	
	
	/////////TESTPLAN API's CALLER ////////
	public Object getListOfAllTestplan (String ParamExtractor, String token){
		return this.objTestplanREST.getListOfAllTestplan (ParamExtractor, token);
	}
	
	public String importTestplan(ArrayList<String> tpList, String token){
		return this.objTestplanREST.ImporTestplan(tpList, token);
	}
	
	public void getjsonOfTestplan(String tpName, String downloadPath, String token){
		this.objTestplanREST.getjsonOfTestplan(tpName, downloadPath, token);
	}
	
	public void getxmlOfTestplan(String tpName, String downloadPath, String token){
		this.objTestplanREST.getxmlOfTestplan(tpName, downloadPath, token);
	}
	
	public void getpdfOfTestplan(String tpName, String downloadPath, String token){
		this.objTestplanREST.getpdfOfTestplan(tpName, downloadPath, token);
	}
	
	public String getIdOfGivenTestplan(String tpName, String token){
		return this.objTestplanREST.getIdOfGivenTestplan(tpName, token);
	}
	
	public String deletePerticularTestplan(String tpName, String token){
		return this.objTestplanREST.deletePerticularTestplan(tpName, token);
	}
	
	public String deleteAllTestplan(String token){
		return this.objTestplanREST.deleteAllTestplan(token);
	}
	
	public String performActionOfSelectedTestplan(String tpName, String actionName, String token){
		return this.objTestplanREST.performActionOfSelectedTestplan(tpName, actionName, token);
	}
	
	public void performActionOnMultipleTestplan(ArrayList<String> tpNames, String actionName){
		this.objTestplanREST.performActionOnMultipleTestplan(tpNames, actionName);
	}
	
	public void createTestplanVersion(String tpName, String versionName, String token){
		this.objTestplanREST.createTestplanVersion(tpName, versionName ,token);
	}
	
	public void deleteGivenTestplanVersionNumber(String tpName, Integer VersionNumber, String token){
		this.objTestplanREST.deleteGivenTestplanVersionNumber(tpName, VersionNumber,token);
	}
	
	
	public String createCopyOfParticularSectionOfTestplan(String tpName, HashMap<String, String> updateMap, String token){
		return this.objTestplanREST.createCopyOfParticularSectionOfTestplan(tpName, updateMap, token);
	}
	
	public String applySharedSectionToTestplan(String tesplanName, HashMap<String, String> updateMap, String token){
		return this.objTestplanREST.applySharedSectionToTestplan(tesplanName, updateMap, token);
	}
	
	public void exportJSONAllversionsOfTestplan(String tpName, String downloadPath, String token){
		this.objTestplanREST.exportJSONAllversionsOfTestplan(tpName, downloadPath, token);
	}
	
	public void exportAllVersionOfTestplan(String tpName, String downloadPath, String token){
		this.objTestplanREST.exportAllVersionOfTestplan(tpName, downloadPath, token);
	}
	public Object getAllFormatsOTestplan(){
		return this.objTestplanREST.getAllFormatsOTestplan();
	}
	
	public Object createTestplanFromScratch(TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription,
			TreeMap<String, ArrayList<String>> ElementeryFormats, int Confirmationflag){
		return this.objTestplanREST.createTestplanFromScratch(WorkflowstageAndDescription,ElementeryFormats,Confirmationflag);
	}
	
	public Object generateProfiledTestPlan(ArrayList<String> list, String testPlanName) {
		return this.objTestplanREST.generateProfiledTestPlan(list,testPlanName);
	}
	
	////////Settings////////
	public Object getSMTPSettings(String token){
		return this.ObjSettingsREST.getSMTPSettings(token);
	}
	public String updateSMTPSettings(HashMap<String, Object> SMTPSettings, String token){
		return this.ObjSettingsREST.updateSMTPSettings(SMTPSettings, token);
	}
	
	public String updateBatonSystemSetting(List<HashMap<String, Object>> settingsList, String token){
		return this.ObjSettingsREST.updateBatonSystemSetting(settingsList, token);
	}
	
	

	public String EnableOrDisableSMTPServer(String action, String token){
		return this.ObjSettingsREST.EnableOrDisableSMTPServer(action, token);
	}
	public String clear_queueOfSMTPServer(String token){
		return this.ObjSettingsREST.clear_queueOfSMTPServer(token);
	}
	public String CheckSMTPTestServer(HashMap<String, Object> SMTPSettings, String token){
		return this.ObjSettingsREST.CheckSMTPTestServer(SMTPSettings, token);
	}
	public String SendTestMailOnSMTPServer(HashMap<String, Object> SMTPSettings, String token){
		return this.ObjSettingsREST.SendTestMailOnSMTPServer(SMTPSettings, token);
	}
	
	/*********************** USER ACCOUNT  Garima --  ***************************/     
	public Object addUserAccount(Map<String, String> userAccountMap, String token) { 
		return this.ObjUserAccountREST.addUserAccount(new HashMap<>(userAccountMap), token);
	}
	
	public Object addGroupAccount(Map<String, String> groupAccountMap, String token){
		return this.ObjUserAccountREST.addGroupAccount(groupAccountMap, token);
	}
	
	public  List<HashMap<java.lang.String, Object>> getListofAllUsers(String token){
		return this.ObjUserAccountREST.getListOfAllUsers(token);
	}
	
	public  List<HashMap<java.lang.String, Object>> getListofAllGroups(String token){
		return this.ObjUserAccountREST.getListOfAllGroups(token);
	}
	
	public String deleteUserGroups(JSONObject entityList, String token, String entityType) {
	    return this.ObjUserAccountREST.deleteUserGroups(entityList, token, entityType);
	}
	
	public List<HashMap<String, Object>> getAccountsRole(String token){
		return this.ObjUserAccountREST.getAccountsRole(token);
	}
	
	public String editSelectedGroup(String groupName, String[] listOfpermissions) {
		return this.ObjUserAccountREST.editSelectedGroup(groupName, listOfpermissions, token);
	}
	
	public String addLDAPServer(HashMap<String, String> LDAPServerMap){
		return this.ObjUserAccountREST.addLDAPServer(LDAPServerMap, token);
	}
	
	public String activateLDAPServer(){
		return this.ObjUserAccountREST.activateLDAPServer(token);
	}
	
	public String updateLDAPServerRolesOfParticularUser(String userName, String[] LDAPServerRolesList) {
		return this.ObjUserAccountREST.updateLDAPServerRolesOfParticularUser(userName, LDAPServerRolesList, token);
	}
	
	public HashMap<String, Object> getParticularLDAPUserData(String userName){
		return this.ObjUserAccountREST.getParticularLDAPUserData(userName, token);
	}
	
	public String deleteLDAPServer() {
		return this.ObjUserAccountREST.deleteLDAPServer(token);
	}
	
	public String updateLDAPGroupPermissionOfGivenGroup(String userName, String[] LDAPPermissionList) {
		return this.ObjUserAccountREST.updateLDAPGroupPermissionOfGivenGroup(userName, LDAPPermissionList, token);
	}
	/*************************************** UserAccount - END *******************************/
	
	
//	public  HashMap<String, String> getDetailofUser(String userName , String token){
//		return this.ObjUserAccountREST.getListOfUsers(token);
//	}
	
	//////Repoprt Template//////
	public HashMap<String,String> getReportTemplate(String token){
		return this.objTemplateREST.getReportTemplate(token);
	}
	
	public String getGivenReportTemplateId(String name, String token){
		return this.objTemplateREST.getGivenReportTemplateId(name, token);
	}
	
	public String addEmailTemplate(HashMap<Object, Object> emailTemplate, String token){
		return this.objTemplateREST.addEmailTemplate(emailTemplate, token);
	}
	
	public String deleteGivenReportTemplate(String name, String token){
		return this.objTemplateREST.deleteGivenReportTemplate(name, token);
	}
	
	public String deleteListOfEmailTemplate(ArrayList<String> nameList, String token){
		return this.objTemplateREST.deleteListOfEmailTemplate(nameList, token);
	}
	
	public String addReportTemplate(String ReportTemplate, String token){
		return this.objTemplateREST.addReportTemplate(ReportTemplate, token);
	}

	public String updateHiddenSetting(JSONObject obj_hidden_settings, String token) {
		return this.objTemplateREST.updateHiddenSetting(obj_hidden_settings, token);
		// TODO Auto-generated method stub
	}	
	public Object getHiddenSettings(String ParamExtractor, String token) {
		return this.ObjSettingsREST.getHiddenSettings(ParamExtractor, token);
		// TODO Auto-generated method stub
	}
	
	public Object getCheckboxValueFromHtml(String html, String settingText) {
	    return this.ObjSettingsREST.getCheckboxValueFromHtml(html, settingText);
	}
	
	public String actionOnEmailTemplate(String EmailTemplate, String CopyEmailTemplate, String action, String token) {
		return this.objTemplateREST.actionOnEmailTemplate(EmailTemplate, CopyEmailTemplate,  action , token);
		
	}
	
	public List<Map<String, Object>> getListOfAllEmailTemplate(String token) {
	    return this.objTemplateREST.getListOfAllEmailTemplate(token);
	}
	
	
	public String actionOnEmailTemplateRestore(String EmailTemplate, String action, String token) {
		return this.objTemplateREST.actionOnEmailTemplateRestore(EmailTemplate,  action , token);		
	}
	
	
	public String actionOnReportTemplate(String ReportTemplate, String CopyReportTemplate, String action, String token) {
		return this.objTemplateREST.actionOnReportTemplate(ReportTemplate, CopyReportTemplate,  action , token);
		
	}
	
	public String updateReportTemplate(String templateName, JSONObject jsonObject) {
		return this.objTemplateREST.updateReportTemplate(templateName, jsonObject, null);
	}
	
	
	public String importReportTemplate(String ReportTemplate, Boolean override) {
		return this.objTemplateREST.importReportTemplate(ReportTemplate, override, null);
	}
	public String updateReportTemplateByRemovingSections(String templateName,List<String> sectionsToDisable ) {
	    return this.objTemplateREST.updateReportTemplateBySchema(templateName, sectionsToDisable );
	}
	public HashMap<String, Integer> getListOfAllSNMP(String token) {
	    return this.objSNMPREST.getListOfSNMP(token);
	}
	
	
	public String registerSNMP(String ipAddress, String community, int port, String token) {
	    return this.objSNMPREST.registerSNMP(ipAddress, community, port, token);
	}
//	public boolean isContentLocationExists_API(String path, int i) {
//		return this.objTemplateREST.isContentLocationExists_API(path, token);
//		
//	}
	
	public Response registerSmartFolder(String streampath, String folderName, String folderDescription, String token){
		return this.objSmartFoldeRest.registerSFUsingRESTAPI(streampath, folderName, folderDescription, token);
	}
	
	public Response registerVirtualSmartFolder(String folderName, String folderDescription, String token){
		return this.objSmartFoldeRest.registerVirtualSmartFolder(folderName, folderDescription, token);
	}

	public Response resumeWatchingSmartFolder(JSONArray sfIds, String resumeStatus) {
		
		return this.objSmartFoldeRest.smartFolderResumeWatching_RestAPI(sfIds, resumeStatus);
	}
	
	public JSONArray getListOfSmartFolderIDs(ArrayList<String> list) {
		// TODO Auto-generated method stub
		return this.objSmartFoldeRest.getListOfSmartFolderIDs(list);
	}

	public Response addPrePostFilters_RESTAPI(TreeMap<String, TreeMap<String, String[]>> outermap,
			String sfId_Local, String filterType, String token) {
		return this.objSmartFoldeRest.addPrePostFilters_RESTAPI(outermap, sfId_Local, filterType, token);
		
	}
	
	public Response addPrePostDefaultAction_RestAPI(TreeMap<String, TreeMap<String, String[]>> outermap,
			String sfId_Local, String filterType, String token) {
		return this.objSmartFoldeRest.addPrePostDefaultAction_RestAPI(outermap, sfId_Local, filterType, token);
		
	}

	public Response deleteVirtualSmartFolder(String name, String token) {
		return this.objSmartFoldeRest.deleteVirtualSmartFolder(name, token);
		
	}
	
	public Response deleteSmartFolder(String name, String token) {
		return this.objSmartFoldeRest.deleteSmartFolder(name, token);
		
	}

	public Response updatePrePostFilters_RESTAPI(TreeMap<String, TreeMap<String, String[]>> outermap,
			String sfId_Local, String filterID, String token) {
		return this.objSmartFoldeRest.updatePrePostFilters_RESTAPI(outermap, sfId_Local, filterID, token);
		
	}

	public String getSmartFolderDetails(String sfId_Local) {
		// TODO Auto-generated method stub
		return this.objSmartFoldeRest.getSmartFolderDetails(sfId_Local);
	}
	
	public String getVirtualSmartFolderDetails(String sfId_Local) {
		// TODO Auto-generated method stub
		return this.objSmartFoldeRest.getVirtualSmartFolderDetails(sfId_Local);
	}
	

	public JSONArray getListOfVirtualSmartFolderIDs(ArrayList<java.lang.String> list) {
		// TODO Auto-generated method stub
		return this.objSmartFoldeRest.getListOfVirtualSmartFolderIDs(list);
	}
	
	public String deleteAllFiltersOfVirtualSmartFolder(String name, String token) {
		return this.objSmartFoldeRest.deleteAllFiltersOfVirtualSmartFolder(name, token);
		
	}
	
	public Object getSilkData() {
		return this.objMISCREST.getSilkData(token);
	}
	
	public String clearALLSilkDB() {
		return this.objMISCREST.clearALLSilkDB(token);
	}
	
	public String getAPIToken() {
		return this.objMISCREST.getAPIToken(token);
	}
	
	public Integer updatePDFReportSetting(String footerText, String company_name, String imagePath) {
		return this.objMISCREST.updatePDFReportSetting(footerText, company_name, imagePath) ;
	}

	public String updateLogoImageInReportTemplate(JSONObject jsonLogo) {
		return this.objTemplateREST.updateLogoImageInReportTemplate(jsonLogo);
		
	}

	public String deleteUploadedLogo(JSONObject json) {
		return this.objTemplateREST.deleteUploadedLogo(json);
		
	}

	public String updateMyPreferences(JSONObject objConfig) {
		return this.objMISCREST.updateMyPreferences(objConfig) ;
		
	}
	
	public Object GetGivenReportTemplateData(String templateName){
		return this.objTemplateREST.GetGivenReportTemplateData(templateName, null) ;
	}

	public String restoreReportTemplate(JSONArray ReportTemplates) {
		return this.objTemplateREST.restoreReportTemplate(ReportTemplates, token);
		
	}
	
	//SaveTaskSearch API's
	public String saveSearchTasks(String text, JSONObject searchCrietarea) {
		return this.objSearchTaskREST.saveSearchTasks(text, searchCrietarea, token);
	}
	
	public String deleteSavedSearch(String searchName) {
		return this.objSearchTaskREST.deleteSavedSearch(searchName, token);
	}
	public Object getSavedSearchList() {
		return this.objSearchTaskREST.getSavedSearchList(token);
	}
	public String configureCurrentCloumn(JSONArray list1) {
		return this.objSearchTaskREST.configureCurrentCloumn(list1, token) ;
	}

	public String enable_disable_setting_copysharedFilesForVerification(int iD, boolean param, JSONArray contentLocationsIDs) {
		return this.objCheckers.enable_disable_setting_copysharedFilesForVerification(iD, param,contentLocationsIDs,  token);
		
	}
}
