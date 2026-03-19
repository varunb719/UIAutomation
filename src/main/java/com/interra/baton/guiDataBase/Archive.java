package com.interra.baton.guiDataBase;

import java.util.HashMap;
import java.util.Map;

public class Archive {
	
	private Map<String,String> mapArchive = null;
	private String xPathLogicalName = null;
	
	
	private enum xPathLogicalNameList {
		// ---------------- Main Menu --------
		HEADER_MENU,
		HEADER,
		TEST_FORM,
		MENU_FORM,
		CENTER_FORM,
		BATON_POP_UP,
		LOCATION_TABLE,
		TOASTER_FORM,
		LOGIN_FORM,
		HEADER_SETTING,
		CHROMA_VIDEO,
		ALERT_POPUP,
		BREADCRUM,
		TESTPLAN_REGION,
		TESTPLAN_SETTING_TAB,
		MASTER_TOOL_TIP,
		ALERT_MENU_POPUP,
		SCHEDULE,
		TPSECTIONCOMPARE,
		TASKACTION,
		TEXTAREA,
		NORMALTABLE,
		IFRAME,
		TestplanSupoortedFormats,
		TestplanSupoortedFormatsExpansionFORM,
		SaveSupoortedFormatsFORM,
		STATUSMESSAGE,
		EXPLORELOCATION,
		SEARCHTASK,
		TESTPLANVERSIONFORM,
		SEARCHTABLE,
		DELETESEARCHQUERY,
        SEARCHFORM,
        BOTTOMBUTTON,
        CHECKER_DRAG_DROP,
        MAPPING_TABLE,
        TOOLTIP,
        EXPORTFILEPATH,
        USERPERMISSION,
        VR_ACTION_TAB,
        VR_RIGHT_TAB,
        VR_CENTERCONTENTPANE,
        VR_BUTTON_PANEL,
        VR_HIERARCHYTREE,
        VRREPORTSUMMARY,
        VRTASKDETAILS,
		VR_COMMENTFORM,
		REPORT_COMMENT_FORM,
        FOLDER_BOTTOM_BUTTON,
        VR_PROFILE_TREE,
        VRREPORTERROR,
        VRINFOCONTAINER,
        //SMartFolder PART IDS
        SMARTFOLDERREGISTER,
        SMARTFOLDERALERTS,
        SELECTCRITERIA,
        PREFILTERSLIST,
        ALERTLIST,
        LISTBOX_FORM,
        IMAGEFORM,
        POSTQCFILTERLIST,
        ACTIONTYPEPREPOSTSMARTFOLDER,
        SMARTFOLDERCRITERIA,
        SMARTFOLDERSUBCRITERIA,
         SMARTFOLDERDEFAULTPERFORMACTION,
        SMARTFOLDERDEFAULTALERT,
        //TestPlan IDs
		SUPPORTED_FORMAT_POPUP,
		TESTPLAN_VERIFICATION_IFRAME,
        TESTPLAN_TAB,
        TESTPLAN_SECTION,
        TESTPLAN_FEATURES,
        TESTPLAN_RESTRICTION_PANE,
        TESTPLAN_BOTTOM_BUTTON,
        TESTPLAN_RESTRICTION_TAB,
        TESTPLAN_RESTRICTION_DROPDOWN,
        TESTPLAN_RESTRICTION_LOGPAN,
        TESTPLAN_CRITERIA,
        TESTPLAN_CRITERIA_SETTING,
        TESTPLAN_CRITERIA_MAPLIST,
        TESTPLAN_SELECT_SOURCE,
        TESTPLAN_TEMPLATE_LISTING,
        TESTPLAN_PROFILE_LISTING,
        TESTPLAN_SETTING_CONTENT_PAGE,
        TESTPLAN_DIRECTIVE_CONTAINER,
		SECTIONSACTION,
        SECTIONS_FORM,
        FOLDERBUTTON,
		VRREPORTSUMMARY1,
        VRACTION_FORM,
        COMMENTCONTAINER,
        TESTPLANPAGE_TABLE_FORM,
        TASK_QUEUE_MSG,
        TASK_FOOTER,
		TESTPLAN_DESCRIPTION_BUTTONPANEL,
		TASK_PAGE_ACTION,
		SMARTFOLDEREDITCRITERIA,
		SMARTFOLDEREDITPERFORMTHESEACTION,
		TESTPLAN_ACTION_FORM,
		SEARCH_PREVIEW,
		Available_Column,
		Current_Column,
		ERROR_COMMENTS_PANE,
        LDAP_CONTAINER,
		MORE_SETTING,
		VR_ALL_ERROR_PANE,
		VRLEFT_FORM,
        CORE_SUMMARY,
        WATCH_FOLDER_GENRALINFO, 
        AUDIT_TIME_FILTER,
        AUDIT_TRAIL_FILTER_EVENT,
        TRAIL_LIST,
        COMMENT_ROLE,
        DROPDOWN_MENU,
        LISTBOX,
		COMPARE_REPORTPANE,
        COMPARE_REPORTPANE_ALL_DETAILS,
        COMPARE_REPORTPANE_Errors_DETAILS,
        EXPLORER_ACTIONS,
        WATCH_FOLDER_ACTION,
        WATCH_FOLDER_READVIEW,
        TOP_HEADER,
        ERROR_SUBTAB,
        TABLIST,
        DISKUSAGE_TAB,
        CHECKBOXTREE_REPORTTEMPLATE,
        VR_LEFTBAR,
        VR_RIGHTBAR,
        COMPARE_VR_BOTTOMBUTTON,
        TP_LEVELTABLE,
		WATCHFOLDERMIGRATIONPAGE,
		SECTION_VIEW,
		SECTION_EDIT_VISIBLEVIEW,
	    COMBNATIONCHECKPANE,
	    TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE, 
	    TESTPLAN_SECTION_DESCRIPTION_COMMENT,
	    TESTPLAN_CONFORMANCEBOTTOMPANEL,
	    TESTPLAN_ACTIVENODE_GLOBALSETTINGS,
		SUMMARY_TAB,
		PAGINATION_TESTPLAN,
		TESTPLAN_LIST,
        EXPAND_COLLAPSE_HIERARCHY,
        TESTPLAN_RESTRICTION_MULTIPLECOMPONENT,
        DEINTERLACING_METHOD_DROPDPOWN,
        VIDEOQUALITY_REGIONS,
        SELECTIVE_QUALITY_ANALYSIS_INPUT,
        COMPARE_TAB,
        STATISTICS_CONTAINER,
        MANUAL_REVIEW_TABLE,
        CONFORMANCE_CHECKINFO_TABLE,
        FEATURESEARCH_TESTPLAN,
        WATCH_FOLDER_GRID_BOX, 
        FLATVIEW,
        TPSECTIONVIEWER,
        LICENSESTATUSCONTAINER,
        VR_TIMELINE_CONTAINER,
        TASK_TOOLTIP,
        TUNDRA,
        PRIORITY_BUTTON_PANEL,
        TASKMANAGERSETTINGS,
        MULTISELECTPOPUP,
        COMBOBOX_POPUP,
        DICT_WORDCONTAINER,
        COMBOBOX_POPUP_RELATED_SETTINGS,
        AUDIOPROGRAMCONFIGURATION,
        FRAMELAYOUT_RESTRICTIONTAB,
        REPORT_SUMMARY_CONTAINER,
        ERROR_SUB_TAB,
        TIMELINE_CONTAINER,
        TOOLTIPPERRORSPAN,
		TESTPLANPAGE_TAGS,
		TABORDERCONTAINER,
		REPORT_DISPLAY_OPTION_TABLE,
		CHECKER_TAB_AREA,
		DASHBOARD_DATABASE,
		DASHBOARD_VERIFICATIONMANAGER,
		DASHBOARD_VMCONTENT,
		DASHBOARD_VMCONTENT_NEW,
		DASHBORAD_CONTENTLOCATIONCONTENT,
		DASHBORAD_CHECKERCONTENT,
		DASHBORAD_TASK,
		TASK_TAB,
		DASHBORAD_RESOURCEUSAGE,
        CONFORMANCECHECK_LEFTBAR,
		BASE_ACTION,
		STANDARD_TAGS,
		HELP_POPUP,
		CHECK_LIST,
		TESTPLAN_SLATELAYOUT,
        TESTPLAN_TAG_LIST,
		DASHBORAD_RUNTIMEINFO,
		DASHBORAD_DATABASE,
		BATONHEALTH_TASK,
		BATONHEALTH_SYSTEMALERT,
		PROFILESELECTORFORM,
		DASHBORAD_LICENSE,
		CONF_LEFTBAR,
		RESCHEDULE_WITH,
		SCHEDULE_FILTERTAG,
		AUDIOTRACKLAYOUTGROUP,
		BODY_MAIN,		
		TESTPLANTOCOMPARISIONNODE,
		PAGE_LOADING,
		VR_SUMMARY_PANE,
		AUDITCONTAINER,
		TABLE_DATA,
		REVIEW_SESSION_MAIN,
		SPEECH_CONTENT,
		REPORT_COMPARISON_PAGE,
		HEALTH_SMART_FOLDER,
		CONFROMANCE_PAGE_BOTTOM_BUTTON,
		SCENECHANGECONTAINER,
		LICENSEDATATABLE,
		;		
		
		
	}

	public Archive(String xPathLogicalName) {
		this.xPathLogicalName = xPathLogicalName;
		this.mapArchive = new HashMap<String,String>();
		this.processArchive();
	}
	
	private void processArchive() {
		switch(xPathLogicalNameList.valueOf(this.xPathLogicalName)) {		
		
		//---------------------- Elements associated with MENU section -----------------------------------//
		case HEADER_MENU:
			this.mapArchive.put("HEADER_MENU", "//ul[@data-dojo-attach-point='headers']");
			break;
		case HEADER:
			this.mapArchive.put("HEADER", "//div[@id='header']");
			break;
		case TEST_FORM:
			this.mapArchive.put("TEST_FORM", "//div[@id='content']");
			break;
		case MENU_FORM:
			this.mapArchive.put("MENU_FORM", "//div[@data-dojo-attach-point='menu']");
			break;			
		case CENTER_FORM:			
			this.mapArchive.put("CENTER_FORM","//div[@data-dojo-attach-point='content']");
			break;
		case BATON_POP_UP:
			this.mapArchive.put("BATON_POP_UP", "//div[@role='dialog']");
			break;
		case LOCATION_TABLE:
			this.mapArchive.put("LOCATION_TABLE", "//div[@class='dgrid-row-table']");
			break;			
		case TOASTER_FORM:
			this.mapArchive.put("TOASTER_FORM", "//div[@id='growlerDijit']");					
			break;
		case LOGIN_FORM:
			this.mapArchive.put("LOGIN_FORM", "//div[@id='content-login']");
			break;
		case HEADER_SETTING:
			this.mapArchive.put("HEADER_SETTING", "//div[@class='headerUserDiv']");
		    break;
		case ALERT_POPUP:
			this.mapArchive.put("ALERT_POPUP", "//div[@role='alertdialog']");
			break;
		case BREADCRUM:
            this.mapArchive.put("BREADCRUM", "//div[@id='breadcrumbs']");
            break;
		case ALERT_MENU_POPUP:
            this.mapArchive.put("ALERT_MENU_POPUP", "//div[@class='dijitPopup dijitMenuPopup']");
            break;    
		case SCHEDULE:
            this.mapArchive.put("SCHEDULE", "//div[@class='dijitContentPane dijitBorderContainer-child dijitBorderContainer-dijitContentPane dijitBorderContainerPane dijitAlignCenter']");
            break;
		case TASKACTION:
			this.mapArchive.put("TASKACTION", "//div[@data-dojo-attach-point='containerNode']");
            break;	
        case SECTIONSACTION:
			this.mapArchive.put("SECTIONSACTION", "//div[@data-dojo-attach-point='treeNode']");
            break;	
		case TESTPLAN_REGION:
			 this.mapArchive.put("TESTPLAN_REGION", "//div[@role='region']");
	         break; 
		case TESTPLAN_SETTING_TAB:
			this.mapArchive.put("TESTPLAN_SETTING_TAB", "//div[@class='dijitTabController dijitTabContainerTop-tabs dijitAlignTop']");
	         break; 
		case TEXTAREA:
			 this.mapArchive.put("TEXTAREA", "//div[@id='dijitEditorBody']");
	         break;    
		case NORMALTABLE:
			 this.mapArchive.put("NORMALTABLE", "//div[@data-dojo-attach-point='descriptionPane']");
	         break; 
		case IFRAME:
			this.mapArchive.put("IFRAME", "//div[@id='dijitEditorBody']");
	         break; 
		case TESTPLAN_VERIFICATION_IFRAME:
			this.mapArchive.put("TESTPLAN_VERIFICATION_IFRAME", "//table[@class='AlternateBlueWithHeader']");
			break;
		case TestplanSupoortedFormats:
			this.mapArchive.put("TestplanSupoortedFormats", "//div[@id='formatsContent']");
	         break; 
		case SaveSupoortedFormatsFORM:
			this.mapArchive.put("SaveSupoortedFormatsFORM", "//div[@id='fileFormatsForm']");
	         break; 
		case STATUSMESSAGE:
			this.mapArchive.put("STATUSMESSAGE", "//div[@class='plannerDialog dijitDialog dijitDialogFocused dijitFocused']");
	         break;         
		case EXPLORELOCATION:
			this.mapArchive.put("EXPLORELOCATION", "//div[@class='dijitContentPane xplorertree']");
			break;
		case SEARCHTASK:
			this.mapArchive.put("SEARCHTASK", "//table[@class='dijitReset dijitMenuTable']");
			break;
		case TESTPLANVERSIONFORM:
			this.mapArchive.put("TESTPLANVERSIONFORM", "//div[@id='versionsContent']");
	         break; 
		case SEARCHTABLE:
			this.mapArchive.put("SEARCHTABLE","//div[@role='grid']");
			break;
		case DELETESEARCHQUERY:
			this.mapArchive.put("DELETESEARCHQUERY","//div[@dojoattachpoint='containerNode']");
		     break;
        case SEARCHFORM :
			this.mapArchive.put("SEARCHFORM","//div[@data-dojo-attach-point='searchform']");
			break;
        case BOTTOMBUTTON :
			this.mapArchive.put("BOTTOMBUTTON","//div[@data-dojo-attach-point='buttons']");
			break;
        case MAPPING_TABLE :
			this.mapArchive.put("MAPPING_TABLE","//div[@data-dojo-attach-point='gridContainer']");
			break;
        case CHECKER_DRAG_DROP :
			this.mapArchive.put("CHECKER_DRAG_DROP","//div[@class='checkerContainer']");
			break;
        case TOOLTIP :
        	this.mapArchive.put("TOOLTIP","//div[@id='dijit__MasterTooltip_0']");
        	break;
        case EXPORTFILEPATH:
        	this.mapArchive.put("EXPORTFILEPATH","//div[@class='contentContainer']");
        	break;
        case USERPERMISSION:
        	this.mapArchive.put("USERPERMISSION","//div[@class='dijitContentPane userPermission dijitTabPane dijitTabContainerTop-child dijitTabContainerTop-dijitContentPane']");
        	break;
        case VR_ACTION_TAB:
        	this.mapArchive.put("VR_ACTION_TAB","//div[@data-dojo-attach-point='ActionTabs']");
        	break;
        case VR_RIGHT_TAB:
        	this.mapArchive.put("VR_RIGHT_TAB","//div[@data-dojo-attach-point='RightTabsPane']");
        	break;
        case VR_CENTERCONTENTPANE:
        	this.mapArchive.put("VR_CENTERCONTENTPANE","//div[@data-dojo-attach-point='CenterContentPane']");
        	break;
        case VR_BUTTON_PANEL:
        	this.mapArchive.put("VR_BUTTON_PANEL","//div[@class='vreportButtonPanel']");
        	break;
        case VR_HIERARCHYTREE : 
        	this.mapArchive.put("VR_HIERARCHYTREE","//div[@class='hierarchytree']");
        	break;
		case VRREPORTSUMMARY1:
        	this.mapArchive.put("VRREPORTSUMMARY1","//div[@data-dojo-attach-point='infoContainer']");
        	break;
        case VRREPORTSUMMARY:
        	this.mapArchive.put("VRREPORTSUMMARY","//div[@data-dojo-attach-point='CenterContentPane']");
        	break;
        case VRTASKDETAILS:
//			this.mapArchive.put("VRTASKDETAILS", "//table[@class='taskDetailTable']");
			this.mapArchive.put("VRTASKDETAILS", "//table[@class='settingsTable']");
			break;	
		case VRACTION_FORM:
			this.mapArchive.put("VRACTION_FORM", "//div[@class='dijitPopup dijitMenuPopup']");
			break;
		case VRLEFT_FORM:
			this.mapArchive.put("VRLEFT_FORM", "//div[@class='dojoxExpandoContent']");
			break;	
        case COMMENTCONTAINER:
			this.mapArchive.put("COMMENTCONTAINER", "//div[@data-dojo-attach-point='CommentsContainer']");
			break;
        case AUDITCONTAINER:
			this.mapArchive.put("AUDITCONTAINER", "//div[@data-dojo-attach-point='AuditContainer']");
			break;	
        case SCENECHANGECONTAINER:
			this.mapArchive.put("SCENECHANGECONTAINER", "//div[@data-dojo-attach-point='SceneChangeContainer']");
			break;	
        case VR_COMMENTFORM:
			this.mapArchive.put("VR_COMMENTFORM", "//div[@class='dgrid dgrid-grid ui-widget dgrid_vreport_comment']");
			break;	
        case SMARTFOLDERREGISTER:
        	this.mapArchive.put("SMARTFOLDERREGISTER", "//div[@region='center']");
        	break;
        case SMARTFOLDERALERTS:
        	this.mapArchive.put("SMARTFOLDERALERTS", "//div[@data-dojo-attach-point='editpostqcalerts']");
        	break;
        case SELECTCRITERIA:
        	this.mapArchive.put("SELECTCRITERIA","//div[@class='checkboxes']");
        	break;
        case PREFILTERSLIST:
        	this.mapArchive.put("PREFILTERSLIST","//div[@data-dojo-attach-point='preFiltersList']");
        	break;	
        case ALERTLIST:
        	this.mapArchive.put("ALERTLIST","//select[@data-dojo-attach-point='alertOptions']");
        	break;
        case LISTBOX_FORM:
			this.mapArchive.put("LISTBOX_FORM", "//table[@role ='listbox']");
			break;
        case IMAGEFORM:
			this.mapArchive.put("IMAGEFORM", "//div[@class ='tpImgHeader']");
			break;
        case TESTPLAN_TAB :
        	this.mapArchive.put("TESTPLAN_TAB","//div[@class='dijitTabController dijitTabContainerLeft-tabs dijitTabNoLayout']");
        	break;
        case TESTPLAN_SECTION :
        	this.mapArchive.put("TESTPLAN_SECTION","//div[@data-dojo-attach-point='firstColumn']");
        	break;
        case TESTPLAN_FEATURES :
        	this.mapArchive.put("TESTPLAN_FEATURES","//div[@data-dojo-attach-point='secondColumn']");
        	break;
        case TESTPLAN_RESTRICTION_PANE :
        	this.mapArchive.put("TESTPLAN_RESTRICTION_PANE","//div[@data-dojo-attach-point='restrictionPane']");
        	break;
        case TESTPLAN_BOTTOM_BUTTON :
        	this.mapArchive.put("TESTPLAN_BOTTOM_BUTTON","//div[@data-dojo-attach-point='actionNode']");
        	break;
        case POSTQCFILTERLIST:
        	this.mapArchive.put("POSTQCFILTERLIST","//div[@data-dojo-attach-point='postFiltersList']");
        	break;
        case ACTIONTYPEPREPOSTSMARTFOLDER:
        	this.mapArchive.put("ACTIONTYPEPREPOSTSMARTFOLDER","//select[@data-dojo-attach-point='actiontypeselect']");
            break;
        case SMARTFOLDERCRITERIA:
        	this.mapArchive.put("SMARTFOLDERCRITERIA","//select[@data-dojo-attach-point='categorydom']");
        	break;
        case SMARTFOLDERSUBCRITERIA:
        	this.mapArchive.put("SMARTFOLDERSUBCRITERIA","//select[@data-dojo-attach-point='subcategorydom']");
        	break;
        case TESTPLAN_RESTRICTION_TAB :
        	this.mapArchive.put("TESTPLAN_RESTRICTION_TAB","//div[@data-dojo-attach-point='thirdColumn']");
        	break;
        case TESTPLAN_RESTRICTION_DROPDOWN :
        	this.mapArchive.put("TESTPLAN_RESTRICTION_DROPDOWN","//div[@class='dijitPopup dijitMenuPopup']");
        	break;
        case TESTPLAN_RESTRICTION_LOGPAN :
        	this.mapArchive.put("TESTPLAN_RESTRICTION_LOGPAN","//div[@data-dojo-attach-point='logPane']");
        	break;
        case TESTPLAN_CRITERIA:
        	this.mapArchive.put("TESTPLAN_CRITERIA","//div[@data-dojo-attach-point='settingColumn']");
        	break;
        case TESTPLAN_CRITERIA_SETTING:
        	this.mapArchive.put("TESTPLAN_CRITERIA_SETTING","//div[@data-dojo-attach-point='contentTable']");
        	break;
        case TESTPLAN_CRITERIA_MAPLIST:
        	this.mapArchive.put("TESTPLAN_CRITERIA_MAPLIST","//table[@id='sectionMappingList']");
        	break;
		case REPORT_COMMENT_FORM :
        	this.mapArchive.put("REPORT_COMMENT_FORM","//div[@data-dojo-attach-point='reportCommentListDiv']");
			break;
		case SECTIONS_FORM:
        	this.mapArchive.put("SECTIONS_FORM","//div[@class='dgrid-content ui-widget-content']");
        	break;  
        case FOLDER_BOTTOM_BUTTON:
        	this.mapArchive.put("FOLDER_BOTTOM_BUTTON","//div[@data-dojo-attach-point='locExplorerActions']");
        	break;
        case TESTPLAN_SELECT_SOURCE:
        	this.mapArchive.put("TESTPLAN_SELECT_SOURCE","//table[@class='dialogTableWithoutBorder']");
        	break;
        case TESTPLAN_TEMPLATE_LISTING:
        	this.mapArchive.put("TESTPLAN_TEMPLATE_LISTING","//div[@data-dojo-attach-point='tplisting']");
        	break;
        case TESTPLAN_PROFILE_LISTING:
        	this.mapArchive.put("TESTPLAN_PROFILE_LISTING","//div[@data-dojo-attach-point='profileContent']");
        	break;
        case VR_PROFILE_TREE:
        	this.mapArchive.put("VR_PROFILE_TREE","//div[@class='dijitTreeContainer']");
        	break;
        case SMARTFOLDERDEFAULTPERFORMACTION:
        	this.mapArchive.put("SMARTFOLDERDEFAULTPERFORMACTION","//table[@data-dojo-attach-point='widgetstable']");
        	break;
        case SMARTFOLDERDEFAULTALERT:
        	this.mapArchive.put("SMARTFOLDERDEFAULTALERT", "//div[@data-dojo-attach-point='alertswidgetdom']");
        	break;
        case TESTPLAN_SETTING_CONTENT_PAGE:
        	this.mapArchive.put("TESTPLAN_SETTING_CONTENT_PAGE","//div[@data-dojo-attach-point='contentPage']");
        	break;
		case VRREPORTERROR:
        	this.mapArchive.put("VRREPORTERROR","//div[@data-dojo-attach-point='errorDisplayPane']");
        	break;
		case VR_ALL_ERROR_PANE:
        	this.mapArchive.put("VR_ALL_ERROR_PANE","//div[@data-dojo-attach-point='allErrorsPane']");
        	break;
        case VRINFOCONTAINER: 
        	this.mapArchive.put("VRINFOCONTAINER","//div[@class='infocontainer']");  
        	break;    
        case FOLDERBUTTON:
        	this.mapArchive.put("FOLDERBUTTON","//div[@data-dojo-attach-point='locExplorerActions']");
        	break;
        case TESTPLAN_DESCRIPTION_BUTTONPANEL:
        	this.mapArchive.put("TESTPLAN_DESCRIPTION_BUTTONPANEL","//div[@class='buttonpanel1']");
        	break;      	
        case TESTPLANPAGE_TABLE_FORM:
        	this.mapArchive.put("TESTPLANPAGE_TABLE_FORM","//div[@class='dgrid dgrid-grid ui-widget dgrid_testplan']");
        	break; 
        case TASK_QUEUE_MSG:
        	this.mapArchive.put("TASK_QUEUE_MSG","//div[@class='CoreSummaryBar']");
        	break; 	
        case TASK_FOOTER:
        	this.mapArchive.put("TASK_FOOTER","//div[@class='dgrid-footer']");
        	break;
        case SUPPORTED_FORMAT_POPUP:
        	this.mapArchive.put("SUPPORTED_FORMAT_POPUP","//div[@class='dijitDialogPaneActionBar']");
        	break;
        case TASK_PAGE_ACTION:
        	this.mapArchive.put("TASK_PAGE_ACTION","//div[@data-dojo-attach-point='pageactions']");
        	break;
        case SMARTFOLDEREDITCRITERIA:
        	this.mapArchive.put("SMARTFOLDEREDITCRITERIA","//div[@data-dojo-attach-point='criteriawidgetdom']");
        	break;
        case SMARTFOLDEREDITPERFORMTHESEACTION:
        	this.mapArchive.put("SMARTFOLDEREDITPERFORMTHESEACTION","//div[@data-dojo-attach-point='actionswidgetdom']");
        	break;
        case TESTPLAN_DIRECTIVE_CONTAINER:
        	this.mapArchive.put("TESTPLAN_DIRECTIVE_CONTAINER","//div[@class='directivesContainer']");
            break;
        case TESTPLAN_ACTION_FORM:   
        	this.mapArchive.put("TESTPLAN_ACTION_FORM","//form[@id='testplanActionsForm']");
            break;
        case SEARCH_PREVIEW:   
        	this.mapArchive.put("SEARCH_PREVIEW","//div[@data-dojo-attach-point='searchPreview']");
            break;
        case Available_Column:   
        	this.mapArchive.put("Available_Column","//div[@class='grbar leftbar']");
            break;
        case Current_Column:   
        	this.mapArchive.put("Current_Column","//div[@class='grbar rightbar']");
            break;
        case ERROR_COMMENTS_PANE:   
        	this.mapArchive.put("ERROR_COMMENTS_PANE","//div[@data-dojo-attach-point='errorCommentsPane']");
            break;
        case LDAP_CONTAINER:   
        	this.mapArchive.put("LDAP_CONTAINER","//div[@data-dojo-attach-point='ldapContainer']");
            break;
        case MORE_SETTING:   
        	this.mapArchive.put("MORE_SETTING","//div[@data-dojo-attach-point='moreSettingsTable']");
            break;
        case CORE_SUMMARY:   
        	this.mapArchive.put("CORE_SUMMARY","//div[@data-dojo-attach-point='coreSummary']");
            break;
        case WATCH_FOLDER_GENRALINFO:   
        	this.mapArchive.put("CORE_SUMMARY","//div[@data-dojo-attach-point='generalbox']");
            break;
        case AUDIT_TIME_FILTER:   
        	this.mapArchive.put("AUDIT_TIME_FILTER","//table[@data-dojo-attach-point='auditTimeFilter']");
            break;
        case AUDIT_TRAIL_FILTER_EVENT:   
        	this.mapArchive.put("AUDIT_TRAIL_FILTER_EVENT","//div[@data-dojo-attach-point='auditTrailFilterEvent']");
            break;
        case TRAIL_LIST:   
        	this.mapArchive.put("TRAIL_LIST","//div[@data-dojo-attach-point='trailList']");
            break;
        case TABLE_DATA:   
        	this.mapArchive.put("TABLE_DATA","//div[@data-dojo-attach-point='tableData']");
            break;
        case REVIEW_SESSION_MAIN:   
        	this.mapArchive.put("REVIEW_SESSION_MAIN","//div[@data-dojo-attach-point='reviewsession_main']");
            break;
        case COMMENT_ROLE:
			this.mapArchive.put("COMMENT_ROLE", "//table[@role='menu']");
			break;
        case DROPDOWN_MENU:
			this.mapArchive.put("DROPDOWN_MENU", "//table[@class='dropDownMenu']");
			break;
        case LISTBOX:
			this.mapArchive.put("LISTBOX", "//div[@role='listbox']");
			break;
 		case COMPARE_REPORTPANE:
			this.mapArchive.put("COMPARE_REPORTPANE", "//div[@class='dijitTabPaneWrapper dijitTabContainerTop-container dijitAlignCenter']");
			break;
        case COMPARE_REPORTPANE_ALL_DETAILS:
			this.mapArchive.put("COMPARE_REPORTPANE_ALL_DETAILS", "//div[@class='dijitTabContainer dijitTabContainerTop dijitContainer dijitLayoutContainer dijitTabContainerNested dijitTabPane dijitTabContainerTop-child dijitTabContainerTop-dijitTabContainerTop']");
			break;
        case COMPARE_REPORTPANE_Errors_DETAILS:
			this.mapArchive.put("COMPARE_REPORTPANE_Errors_DETAILS", "//div[@class='dijitTabPaneWrapper dijitTabContainerTop-container dijitTabPaneWrapperNested dijitAlignCenter']");
			break;
        case EXPLORER_ACTIONS :
        	this.mapArchive.put("EXPLORER_ACTIONS","//div[@data-dojo-attach-point='locExplorerActions']");
			break;
        case WATCH_FOLDER_ACTION :
        	this.mapArchive.put("WATCH_FOLDER_ACTION","//div[@data-dojo-attach-point='watchfolderListActions']");
			break;
        case WATCH_FOLDER_READVIEW :
        	this.mapArchive.put("WATCH_FOLDER_READVIEW","//div[@data-dojo-attach-point='watchfolderReadView']");
			break;
        case TOP_HEADER :
        	this.mapArchive.put("TOP_HEADER","//div[@id='header']");
			break;
        case ERROR_SUBTAB:
			this.mapArchive.put("ERROR_SUBTAB", "//div[@data-dojo-attach-point='errorSubTab']");
			break;
        case TABLIST:
			this.mapArchive.put("TABLIST", "//div[@role='tablist']");
			break;
        case DISKUSAGE_TAB:
			this.mapArchive.put("DISKUSAGE_TAB", "//div[@data-dojo-attach-point='diskMemUsageTab']");
			break;
        case CHECKBOXTREE_REPORTTEMPLATE :
        	this.mapArchive.put("CHECKBOXTREE_REPORTTEMPLATE","//div[@data-dojo-attach-point='CheckBoxTree']");
			break;
        case VR_LEFTBAR :
        	this.mapArchive.put("VR_LEFTBAR","//div[@data-dojo-attach-point='leftBar']");
			break;
        case VR_RIGHTBAR :
        	this.mapArchive.put("VR_RIGHTBAR","//div[@data-dojo-attach-point='rightBar']");
			break;
        case COMPARE_VR_BOTTOMBUTTON:
        	this.mapArchive.put("COMPARE_VR_BOTTOMBUTTON","//div[@data-dojo-attach-point='controlpane']");
			break;
        case TP_LEVELTABLE:
        	this.mapArchive.put("TP_LEVELTABLE","//table[@name='tplevelTable']");
			break;
		case WATCHFOLDERMIGRATIONPAGE:
        	this.mapArchive.put("WATCHFOLDERMIGRATIONPAGE","//div[@class='folderGenericBtns']");
			break;
		 case SECTION_VIEW:
	        	this.mapArchive.put("SECTION_VIEW","//div[@data-dojo-attach-point='mainContent']");
				break;
		 case SECTION_EDIT_VISIBLEVIEW:
	        	this.mapArchive.put("SECTION_EDIT_VISIBLEVIEW","//div[@class='dijitTabContainerTopChildWrapper dijitVisible']");
				break;
		case COMBNATIONCHECKPANE:
        	this.mapArchive.put("COMBNATIONCHECKPANE","//div[@data-dojo-attach-point='CombinationCheckPane']");
			break;	
		case TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE:
			 this.mapArchive.put("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE", "//table[@class='normaltable']");
	         break;
		case TESTPLAN_SECTION_DESCRIPTION_COMMENT:
			 this.mapArchive.put("TESTPLAN_SECTION_DESCRIPTION_COMMENT", "//div[@class='dijitEditorIFrameContainer']");
	         break;
		case TESTPLAN_CONFORMANCEBOTTOMPANEL:
			 this.mapArchive.put("TESTPLAN_CONFORMANCEBOTTOMPANEL", "//div[@class='buttonpanel']");
	         break;
		case TESTPLAN_ACTIVENODE_GLOBALSETTINGS:
			 this.mapArchive.put("TESTPLAN_ACTIVENODE_GLOBALSETTINGS", "//div[@data-dojo-attach-point='wipeNode']");
	         break;
        case SUMMARY_TAB:
        	this.mapArchive.put("SUMMARY_TAB", "//div[@data-dojo-attach-point='summaryTab']");
        	break;
        case TASK_TAB:
        	this.mapArchive.put("TASK_TAB", "//div[@data-dojo-attach-point='taskTab']");
        	break;
        case PAGINATION_TESTPLAN:
        	this.mapArchive.put("PAGINATION_TESTPLAN", "//div[@class='dgrid-pagination']");
        	break;
        case TESTPLAN_LIST:
        	this.mapArchive.put("TESTPLAN_LIST", "//div[@data-dojo-attach-point='testplansList']");
        	break;
        case EXPAND_COLLAPSE_HIERARCHY:
			 this.mapArchive.put("EXPAND_COLLAPSE_HIERARCHY", "//div[@data-dojo-attach-point='expandCollapseHierarchy']");
             break;
        case TESTPLAN_RESTRICTION_MULTIPLECOMPONENT:
        	this.mapArchive.put("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT", "//td[@data-dojo-attach-point='multiplecomponentdata']");
        	break;
        case DEINTERLACING_METHOD_DROPDPOWN:
        	this.mapArchive.put("DEINTERLACING_METHOD_DROPDPOWN", "//div[contains(@class,'dijitPopup dijitMenuPopup')]");
        	break;
        case VIDEOQUALITY_REGIONS:
        	this.mapArchive.put("DEINTERLACING_METHOD_DROPDPOWN", "//td[@id='VideoQualitySettings_VideoQualityRegions']");
        	break;
        case SELECTIVE_QUALITY_ANALYSIS_INPUT:
        	this.mapArchive.put("SELECTIVE_QUALITY_ANALYSIS_INPUT", "//div[@dojoattachpoint='selectiveQualityAnalysisInput']");
        	break;
        case COMPARE_TAB:
        	this.mapArchive.put("COMPARE_TAB", "//div[@id='comapreTabConatiner']");
        	break;
        case STATISTICS_CONTAINER:
        	this.mapArchive.put("STATISTICS_CONTAINER", "//div[@data-dojo-attach-point='StatisticsContainer']");
        	break;
        case MANUAL_REVIEW_TABLE:
        	this.mapArchive.put("MANUAL_REVIEW_TABLE", "//table[@class='manualReviewTable']");
        	break; 
        case CONFORMANCE_CHECKINFO_TABLE:
        	this.mapArchive.put("CONFORMANCE_CHECKINFO_TABLE", "//div[@class='dgrid dgrid-grid ui-widget dgrid_conformance_checkInfo']");
        	break;
        case FEATURESEARCH_TESTPLAN:
        	this.mapArchive.put("FEATURESEARCH_TESTPLAN", "//span[@data-dojo-attach-point='breadBox']");
        	break;
        
        case WATCH_FOLDER_GRID_BOX:
        	this.mapArchive.put("WATCH_FOLDER_GRID_BOX", "//div[@data-dojo-attach-point='watchfolderGridBox']");
        	break;
        case FLATVIEW:
        	this.mapArchive.put("FLATVIEW", "//div[@data-dojo-attach-point='previewNode']");
        	break;
        case TPSECTIONVIEWER:
        	this.mapArchive.put("TPSECTIONVIEWER", "//div[@id='tpSectionViewer']");
        	break;
        case TPSECTIONCOMPARE:
        	this.mapArchive.put("TPSECTIONCOMPARE", "//span[@text='Sections']");
        	break;
        	
        case LICENSESTATUSCONTAINER:
        	this.mapArchive.put("LICENSESTATUSCONTAINER", "//div[@data-dojo-attach-point='LicenseStatusContainer']");
        	break;
        case VR_TIMELINE_CONTAINER:
			this.mapArchive.put("VR_TIMELINE_CONTAINER", "//div[@data-dojo-attach-point='timelineBgnd']");
			break;
        case TASK_TOOLTIP:
			this.mapArchive.put("TASK_TOOLTIP", "//div[@class='dijitTooltip dijitTooltipBelow dijitTooltipABRight']");
			break;
        case TUNDRA:
			this.mapArchive.put("TUNDRA", "//body[contains(@class,'tundra')]");
			break;
        case PRIORITY_BUTTON_PANEL:
			this.mapArchive.put("PRIORITY_BUTTON_PANEL", "//ul[@data-dojo-attach-point='PriorityddButtonsPanel']");
			break;
        case TASKMANAGERSETTINGS:
        	this.mapArchive.put("TASKMANAGERSETTINGS", "//div[@data-dojo-attach-point='taskManagerSettings']");
        	break;
        case MULTISELECTPOPUP:
        	this.mapArchive.put("MULTISELECTPOPUP", "//div[@class='dijitPopup dijitTooltipDialogPopup']");
        	break; 
        case COMBOBOX_POPUP:
        	this.mapArchive.put("COMBOBOX_POPUP", "//div[@class='dijitPopup dijitComboBoxMenuPopup customComboBoxMenu']");
        	break; 
        case DICT_WORDCONTAINER:
        	this.mapArchive.put("DICT_WORDCONTAINER", "//td[@data-dojo-attach-point='wordContain']");
        	break;
        case COMBOBOX_POPUP_RELATED_SETTINGS:
        	this.mapArchive.put("COMBOBOX_POPUP_RELATED_SETTINGS", "//div[@class='dijitPopup dijitComboBoxMenuPopup']");
        	break;
        case AUDIOPROGRAMCONFIGURATION:
        	this.mapArchive.put("AUDIOPROGRAMCONFIGURATION", "//tr[@nameofnode='AudioProgramConfiguration']");
        	break;
        case FRAMELAYOUT_RESTRICTIONTAB:
        	this.mapArchive.put("FRAMELAYOUT_RESTRICTIONTAB", "//select[@name='Frame Layout']");
        	break;
        case REPORT_SUMMARY_CONTAINER:
        	this.mapArchive.put("REPORT_SUMMARY_CONTAINER", "//div[@data-dojo-attach-point='reportSummaryContainer']");
        	break;
        case TIMELINE_CONTAINER:
        	this.mapArchive.put("TIMELINE_CONTAINER", "//div[@data-dojo-attach-point='TimelineContainer']");
        	break;
        case ERROR_SUB_TAB:
        	this.mapArchive.put("ERROR_SUB_TAB", "//div[@data-dojo-attach-point='errorSubTab']");
        	break;
        case TOOLTIPPERRORSPAN:
        	this.mapArchive.put("TOOLTIPPERRORSPAN", "//span[@class='tooltiperrorspan']");
        	break;
        case CHROMA_VIDEO:
        	this.mapArchive.put("CHROMA_VIDEO", "//select[@name='ChromaChangeType']");
        	break;
		case TESTPLANPAGE_TAGS:
        	this.mapArchive.put("TESTPLANPAGE_TAGS", "//div[@data-dojo-attach-point='testplanTagsBar']");
        	break;
		case TABORDERCONTAINER:
        	this.mapArchive.put("TABORDERCONTAINER", "//div[@data-dojo-attach-point='tabOrderContainer']");
        	break;
		case REPORT_DISPLAY_OPTION_TABLE:
        	this.mapArchive.put("REPORT_DISPLAY_OPTION_TABLE", "//div[@region='center']");
        	break;
		case CHECKER_TAB_AREA:
        	this.mapArchive.put("CHECKER_TAB_AREA", "//div[@data-dojo-attach-point='checkerTab']");
        	break;
		case DASHBOARD_DATABASE:
        	this.mapArchive.put("DASHBOARD_DATABASE", "//table[@data-dojo-attach-point='Database']");
        	break;
		case DASHBOARD_VERIFICATIONMANAGER:
        	this.mapArchive.put("DASHBOARD_VERIFICATIONMANAGER", "//table[@data-dojo-attach-point='Verification Manager']");
        	break;
		case DASHBOARD_VMCONTENT:
        	this.mapArchive.put("DASHBOARD_VMCONTENT", "//div[@data-dojo-attach-point='vmTab']");
        	break;
		case DASHBOARD_VMCONTENT_NEW:
        	this.mapArchive.put("DASHBOARD_VMCONTENT_NEW", "//div[@class='v-data-table h-min-100 health-simple-table v-data-table--dense theme--light']");
        	break;
		case DASHBORAD_CONTENTLOCATIONCONTENT:
        	this.mapArchive.put("DASHBORAD_CONTENTLOCATIONCONTENT", "//div[@data-dojo-attach-point='checkerConnectivityTab']");
        	break;
		case DASHBORAD_CHECKERCONTENT:
        	this.mapArchive.put("DASHBORAD_CHECKERCONTENT", "//div[@data-dojo-attach-point='checkerTab']");
        	break;
		case DASHBORAD_TASK:
        	this.mapArchive.put("DASHBORAD_TASK", "//div[@data-dojo-attach-point='taskTab']");
        	break;
		case DASHBORAD_RESOURCEUSAGE:
        	this.mapArchive.put("DASHBORAD_RESOURCEUSAGE", "//div[@data-dojo-attach-point='diskMemUsageTab']");
        	break;
        case CONFORMANCECHECK_LEFTBAR:
			this.mapArchive.put("CONFORMANCECHECK_LEFTBAR", "//nav[@data-dojo-attach-point='leftBar']");
			break;
		case BASE_ACTION:
			this.mapArchive.put("BASE_ACTION", "//div[@data-dojo-attach-point='tileDiv']");
			break;
		case STANDARD_TAGS: 
			  this.mapArchive.put("STANDARD_TAGS", "//table[@class='groupTagDropDown']");
			  break;
		case HELP_POPUP :
			this.mapArchive.put("HELP_POPUP", "//div[@class='dijitDialog dlgBPBox dijitLayoutContainer dlgMsgBox dlgMsgBoxHover dijitHover dlgMsgBoxFocused dlgMsgBoxHoverFocused dijitHoverFocused dijitFocused']");
			break;  
		case CHECK_LIST:
			this.mapArchive.put("CHECK_LIST", "//div[@class='dijitReset dijitMenu dijitComboBoxMenu']");
			break;
		case TESTPLAN_SLATELAYOUT:
			this.mapArchive.put("TESTPLAN_SLATELAYOUT", "//div[@class='SlateLayoutContainerClass']");
			break;
        case TESTPLAN_TAG_LIST:
			this.mapArchive.put("TESTPLAN_TAG_LIST", "//div[@class='dijitTreeNodeContainer']");
	     	break;
		case DASHBORAD_RUNTIMEINFO :
			this.mapArchive.put("DASHBORAD_RUNTIMEINFO", "//div[@data-dojo-attach-point='runtimeInfoTab']");
			break;
		case DASHBORAD_DATABASE :
			this.mapArchive.put("DASHBORAD_DATABASE", "//div[@data-dojo-attach-point='databaseTab']");
			break; 
		case BATONHEALTH_TASK :
			this.mapArchive.put("BATONHEALTH_TASK", "//table[@data-dojo-attach-point='Task']");
			break; 
		case BATONHEALTH_SYSTEMALERT :
			this.mapArchive.put("BATONHEALTH_SYSTEMALERT", "//div[@data-dojo-attach-point='System Alerts']");
			break; 
		case PROFILESELECTORFORM :
			this.mapArchive.put("PROFILESELECTORFORM", "//div[@data-dojo-attach-point='profileSelectorForm']");
			break; 
		case DASHBORAD_LICENSE :
			this.mapArchive.put("DASHBORAD_LICENSE", "//div[@data-dojo-attach-point='licenseTab']");
			break; 
		case CONF_LEFTBAR:
			this.mapArchive.put("CONF_LEFTBAR", "//nav[@data-dojo-attach-point='leftBar']");
			break;
		case RESCHEDULE_WITH:
			this.mapArchive.put("RESCHEDULE_WITH", "//ul[@data-dojo-attach-point='RescheduleddButtonsPanel']");
			break;
       	case SCHEDULE_FILTERTAG:
			this.mapArchive.put("SCHEDULE_FILTERTAG", "//div[@data-dojo-attach-point='taglisting']");
       		break;
       	case AUDIOTRACKLAYOUTGROUP:
			this.mapArchive.put("AUDIOTRACKLAYOUTGROUP", "//ul[@class='AudioTrackLayoutGroup']");
			break;
		case BODY_MAIN:
			this.mapArchive.put("BODY_MAIN","//body[@role='main']");
			break;
		case TESTPLANTOCOMPARISIONNODE:
			this.mapArchive.put("TESTPLANTOCOMPARISIONNODE", "//div[@dojoattachpoint='cwrapper']");
			break;
		case PAGE_LOADING:
			this.mapArchive.put("PAGE_LOADING", "//div[@class='loading']");
			break;
		case VR_SUMMARY_PANE: 
			this.mapArchive.put("VR_SUMMARY_PANE", "//div[@data-dojo-attach-point = 'summaryPane']");
			break;
		case SPEECH_CONTENT:
			this.mapArchive.put("SPEECH_CONTENT", "//tr[@nameofnode='PLSpeechContent']");
			break;
		case REPORT_COMPARISON_PAGE:
			this.mapArchive.put("REPORT_COMPARISON_PAGE", "//div[@class='reportcomparisonPage']");
		case HEALTH_SMART_FOLDER:
			this.mapArchive.put("HEALTH_SMART_FOLDER", "//tr[@class='toberefreshed healthSummaryRow error']");
			break;
		case CONFROMANCE_PAGE_BOTTOM_BUTTON:
			this.mapArchive.put("CONFROMANCE_PAGE_BOTTOM_BUTTON", "//div[@data-dojo-attach-point='buttons']");
			break;
		case LICENSEDATATABLE:
			this.mapArchive.put("LICENSEDATATABLE", "//table[@data-dojo-attach-point='licenseDataTable']");
			break;
		default:
        
		}
	}
	
	public String getXPath() {
		return this.mapArchive.get(this.xPathLogicalName);
		
	}
	

}
