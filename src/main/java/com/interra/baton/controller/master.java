package com.interra.baton.controller;

//import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.swing.AbstractListModel;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.Position.Bias;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class master extends JFrame {

	// static varaibles
	public static int mode = 1;
	public static int priority = 4;
	private static String runBrowser = "chrome";
	private static String versionIP = "IPv4";
	public static String suiteName = "testcaseSuite";
	public static int autoRun = 0;
	public static int stopFlag = 0;
	public static boolean updateviamail = true;
	// Default Langauage
	private String language = "English";
	String SelectedFeature = null;
	// swing variablers
	private JPanel contentPane;
	public static JTextField textField;
	public static JTextField textField_1;
	public static JTextField checkers_textField;
	private JTextField textField_2;
	private JRadioButton rButtonP0;
	private JRadioButton rButtonP1;
	private JRadioButton rButtonP2;
	private JRadioButton rButtonP3;
	private JRadioButton rButtonAll;
	private JList testcases_list;
	private JList feature_list;
	private JList version_list;
	private JList versionFeature_list;
	// Browser
	private JRadioButton rRadioButtonchrome;
	private JRadioButton rRadioButtonfirefox;
	private JRadioButton rRadioButtonEdge;
	// Versipn IP
	private JRadioButton rRadioButtonIPv4;
	private JRadioButton rRadioButtonIPv6;
	// pause image
	private JButton btnPlay;
	private ImageIcon pauseImage;
	// search button
	private JButton btnSearchButton;
	// Suite Navigation
	private JRadioButtonMenuItem rdTestSuiteItem;
	private JRadioButtonMenuItem rdRestItem;
	private JRadioButtonMenuItem AutoUnistallationItem;
	ArrayList<String> failLog = new ArrayList<String>();
	ArrayList<String> Array = new ArrayList<String>();
	// Model for feature and testcases and sequences dumping
	DefaultListModel<HashMap<Object, Object>> sequenceModel = new DefaultListModel();
	// scroll pane
	JScrollPane Feature_scrollPane = new JScrollPane();
	JScrollPane testcases_scrollPane = new JScrollPane();
	JScrollPane runseq_scrollPane = new JScrollPane();
	JScrollPane Version_scrollPane = new JScrollPane();
	// combo box
	private JComboBox comboBoxLanguage;
	// TRM Object
	TRM BatonTRMObject;
	public String logPath;
	String Feature1 = null;
	// update Wamp
	boolean updateWampServer = true;
	// lock two process
	private static final Object lock = new Object();
	public static String UI_REST = "REST";
	// File chooser
	final JFileChooser fc = new JFileChooser();
	boolean lockFlag;
	int rerun = 0;

	private JMenu mainItem[];
	private JMenuItem subItems[];

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					master frame = new master();
					frame.setTitle("Baton Regression Tool");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	// Search Version from testCaseSuite
	private static File[] Searchversion() {
		String Path = master.class.getClassLoader().getResource("Version/").getPath();
		File directory = new File(Path);
		// get all the files from a directory
		File[] fList = directory.listFiles();
		return fList;
	}

	// Search features from testCaseSuite
	private static File[] SearchFeature() {
		String Path = master.class.getClassLoader().getResource("com/interra/baton/testcaseSuite").getPath();
		File directory = new File(Path);

		// get all the files from a directory
		File[] fList = directory.listFiles();
		Arrays.sort(fList);
		return fList;
	}

	public static ArrayList<String> readSheetTestCaseListOfSelectedModule(String workbookName, String featureName) {
		ArrayList<String> list = new ArrayList<String>();
		try {
			String Path = SuiteUtility.accessSuiteUtility().getLocalResourcePath() + File.separator +"doc"+ File.separator +workbookName;
			;
			System.out.println(Path);
			try {

				FileInputStream fileInputStream = new FileInputStream(Path);
				Workbook workbook = WorkbookFactory.create(fileInputStream);

				int flag = 0;
				int numberOfSheets = workbook.getNumberOfSheets();
				Sheet sheet = null;
				for (int i = 0; i < numberOfSheets; i++) {
					sheet = workbook.getSheetAt(i);
					String sheetName = sheet.getSheetName().trim();
					if (sheetName.equalsIgnoreCase(featureName)) {
						flag = 1;
						break;
					}
				}
				if (flag == 1) {
					int count = 0;
					for (Row row : sheet) {
						count++;
						if (count == 1) {
							continue;
						} else {
							for (Cell cell : row) {
								String testCaseID = cell.getStringCellValue();
								list.add(testCaseID.trim());
								break;
							}
						}

					}

					if (!list.isEmpty()) {
						Collections.sort(list);
					}
				}

				System.out.println("to be removed list of module " + featureName + " = " + list);

			} catch (Exception e) {
				System.out.println(e);
			}
		} catch (Exception e) {
		}
		return list;
	}

	private static File[] serchVersionFeature() {
//		String Path = master.class.getClassLoader().getResource("com/interra/baton/backwardSuite").getPath();
//		File directory = new File(Path);
//		// get all the files from a directory
//		File[] fList = directory.listFiles();
//		return fList;

		String Path = master.class.getClassLoader().getResource("com/interra/baton/BackwardCompatibilitySuite")
				.getPath();
//		String FeaturePath = Path + "/AutomatedBatonSuite/src/com/interra/baton_automation/" + suiteName + "/";
		File directory = new File(Path);

		// get all the files from a directory
		File[] fList = directory.listFiles();
		return fList;

	}

	@SuppressWarnings("unused")
	private static File[] serchTestCases(String FeatureName) {
		String FeaturePath = null;
		if (suiteName.equals("BackwardCompatibilitySuite")) {
			FeaturePath = master.class.getClassLoader().getResource("com/interra/baton/BackwardCompatibilitySuite")
					.getPath() + "/" + FeatureName;
		} else {
			FeaturePath = master.class.getClassLoader().getResource("com/interra/baton/testcaseSuite").getPath() + "/"
					+ FeatureName;
		}
		File directory = new File(FeaturePath);
		// get all the files from a directory
		File[] TCList = directory.listFiles();
		Arrays.asList(TCList);
		Arrays.sort(TCList);
		return TCList;

	}

	/**
	 * Create the frame.
	 */
	public master() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(90, 100, 564, 590);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.activeCaption);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		// Pause Image
		System.out.println(master.class.getResource("/"));
		pauseImage = new ImageIcon(master.class.getResource("/ICONS/Pause-icon.png"));

		// crateing object of action listner class
		RButtonActionListener rButtonActionListener = new RButtonActionListener();
		CheckBoxListener myListener = new CheckBoxListener();

		JPanel panel = new JPanel();
		panel.setBounds(302, 10, 0, 0);
		contentPane.add(panel);
		panel.setLayout(new GridLayout(1, 0, 0, 0));

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 595, 21);
		contentPane.add(menuBar);

		JMenu mnMode = new JMenu("Mode");
		mnMode.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnMode);

		JRadioButtonMenuItem mntmNormalMode = new JRadioButtonMenuItem("Normal Mode");
		mntmNormalMode.setFont(new Font("Arial", Font.PLAIN, 11));
		mnMode.add(mntmNormalMode);
		mntmNormalMode.addActionListener(rButtonActionListener);
		// mntmNormalMode.setSelected(true);

		JRadioButtonMenuItem mntmRerunMode = new JRadioButtonMenuItem("Module Rerun");
		mntmRerunMode.setFont(new Font("Arial", Font.PLAIN, 11));
		mnMode.add(mntmRerunMode);
		mntmRerunMode.addActionListener(rButtonActionListener);
		mntmRerunMode.setSelected(true);

		JRadioButtonMenuItem entireRerunMode = new JRadioButtonMenuItem("Entire Module Rerun");
		entireRerunMode.setFont(new Font("Arial", Font.PLAIN, 11));
		mnMode.add(entireRerunMode);
		entireRerunMode.addActionListener(rButtonActionListener);

		JRadioButtonMenuItem singleRunMode = new JRadioButtonMenuItem("Single Run");
		singleRunMode.setFont(new Font("Arial", Font.PLAIN, 11));
		mnMode.add(singleRunMode);
		singleRunMode.addActionListener(rButtonActionListener);

		ButtonGroup Runtypegroup = new ButtonGroup();
		Runtypegroup.add(mntmNormalMode);
		Runtypegroup.add(mntmRerunMode);
		Runtypegroup.add(entireRerunMode);
		Runtypegroup.add(singleRunMode);

		JMenu mnEdit = new JMenu("Edit");
		mnEdit.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnEdit);

		JMenuItem mntmLoad = new JMenuItem("Load");
		mntmLoad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				fc.setCurrentDirectory(new File(System.getProperty("user.dir")));
				fc.showOpenDialog(null);
				try {
					String streamListFilePath = fc.getSelectedFile().getAbsolutePath();
					BufferedReader reader = new BufferedReader(new FileReader(new File(streamListFilePath)));
					String line = null;
					Map<Integer, String> map = new HashMap<Integer, String>();
					String firstOption = null;
					String secondOption = null;
					while ((line = reader.readLine()) != null) {
						if (line.contains("->")) {
							String[] strings = line.split("->");
							Pattern pattern = Pattern.compile("(.*)\\, CASE=\\[(.+)\\](.+)");
							Matcher matcher = pattern.matcher(strings[1]);
							if (matcher.matches()) {
								firstOption = matcher.group(1).toString();
								secondOption = matcher.group(2).toString();
							}
							String[] fstArrValue = firstOption.split(", ");
							String[] secArrValue = secondOption.split(", ");
							List testcasesList = new ArrayList<String>(Arrays.asList(secArrValue));
							HashMap valueMap = new HashMap();
							for (String string : fstArrValue) {
								string = string.replace("{", "");
								string = string.replace("}", "");
								String[] mapPair = string.split("=");
								valueMap.put(mapPair[0], mapPair[1]);
							}
							valueMap.put("CASE", testcasesList);
							sequenceModel.addElement(valueMap);
						}
					}

				} catch (NullPointerException e1) {
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (NumberFormatException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
				} catch (IOException e3) {
					// TODO Auto-generated catch block
					e3.printStackTrace();
				}

			}
		});
		mntmLoad.setFont(new Font("Arial", Font.PLAIN, 11));
		// rButtonP1.addActionListener(rButtonActionListener);
		mnEdit.add(mntmLoad);

		JMenuItem mntmSave = new JMenuItem("Save");
		mntmSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				fc.setCurrentDirectory(new File(System.getProperty("user.dir")));
				fc.showSaveDialog(null);
				try {
					File fileOne = new File(fc.getSelectedFile() + ".java");
					BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne));
					for (int count = 0; count < sequenceModel.getSize(); count++) {
						bw.write(count + "->" + sequenceModel.getElementAt(count));
						bw.newLine();
					}
					bw.flush();
					bw.close();
				} catch (Exception e1) {
				}
			}
		});
		mntmSave.setFont(new Font("Arial", Font.PLAIN, 11));
		mnEdit.add(mntmSave);

		JMenuItem mntmClear = new JMenuItem("Clear");
		mntmClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				sequenceModel.clear();
			}
		});
		mntmClear.setFont(new Font("Arial", Font.PLAIN, 11));
		mnEdit.add(mntmClear);

		ButtonGroup Editgroup = new ButtonGroup();
		Editgroup.add(mntmLoad);
		Editgroup.add(mntmSave);
		Editgroup.add(mntmClear);

		JMenu mnExtraOption = new JMenu("Extra Option");
		mnExtraOption.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnExtraOption);

		JMenuItem mntmDumpLog = new JMenuItem("Dump Log");
		mntmDumpLog.setFont(new Font("Arial", Font.PLAIN, 11));
		mnExtraOption.add(mntmDumpLog);
		mntmDumpLog.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				try {
					String log = "";
					String readLine;
					String line = null;
					int TraceFlag = 0;
					String TestCaseID = null;
					failLog = new ArrayList<String>();
					fc.setCurrentDirectory(new File(System.getProperty("user.dir") + "/log_area"));
					fc.setDialogTitle("DUMP LOG FILE");
					fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
					fc.setAcceptAllFileFilterUsed(false);
					if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
						File FillePath = fc.getSelectedFile();
						Feature1 = fc.getSelectedFile().getName().replace("REGR_LOG_", "");
						Feature1 = Feature1.replace(".txt", "");
						BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile().getAbsolutePath()));
						while ((readLine = br.readLine()) != null) {
							Pattern pattern = Pattern
									.compile("EXECUTION STATUS OF TESTCASE ID \\[ (.*)\\ ] : \\[(.*)\\](.*)");
							Matcher matcher = pattern.matcher(readLine);
							if (matcher.matches()) {
								TestCaseID = matcher.group(1).toString();
								String status = matcher.group(2).toString();
								if (status.equalsIgnoreCase("FAILED") || status.equalsIgnoreCase("EXCEPTION")) {
									failLog.add(matcher.group(1).toString());
								}
							}
						}
					}
				} catch (IOException e) {
				}
			}

		});
		JMenuItem mntmRerunFailedLog = new JMenuItem("ReRun Failed Log");
		mntmRerunFailedLog.addMouseListener(new SearchListener("Config"));
		mntmRerunFailedLog.setFont(new Font("Arial", Font.PLAIN, 11));
		mnExtraOption.add(mntmRerunFailedLog);
		mntmRerunFailedLog.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				try {
					String Val = null;
					Array = new ArrayList<String>();
					String Filepath = System.getProperty("user.dir") + "/RerunLog.txt";
					String readLine;
					String fstream = System.getProperty("user.dir") + "/RerunLog.txt";
					BufferedWriter br = new BufferedWriter(new FileWriter(Filepath));
					for (String Val1 : failLog) {
						br.newLine();
						br.write('[');
						br.write(Val1);
						br.write(']');
					}
					if (failLog != null) {
						rerun = 1;
					}
					br.close();
					BufferedReader br1 = new BufferedReader(new FileReader(Filepath));
					while ((readLine = br1.readLine()) != null) {
						Pattern pattern = Pattern.compile("\\[(.*)\\]");
						Matcher matcher = pattern.matcher(readLine);
						if (matcher.matches()) {
							Array.add(matcher.group(1).toString());
						}
					}
					br1.close();
				} catch (IOException e) {
				}

			}
		});

		JMenuItem mntmSnmpSettings = new JMenuItem("SNMP Settings");
		mntmSnmpSettings.setFont(new Font("Arial", Font.PLAIN, 11));
		mntmSnmpSettings.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				final JDialog frame = new JDialog();
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.pack();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);

				frame.setBounds(50, 50, 300, 150);

				JPanel contentPane1 = new JPanel();
				contentPane1.setBorder(new EmptyBorder(5, 5, 5, 5));

				JLabel lblNewLabel = new JLabel("IP Address :");
				lblNewLabel.setBounds(45, 32, 71, 14);
				contentPane1.add(lblNewLabel);

				final JTextField textField = new JTextField();
				textField.setBounds(126, 29, 86, 20);
				contentPane1.add(textField);
				textField.setColumns(10);

				JLabel lblNewLabel_1 = new JLabel("Port :");
				lblNewLabel_1.setBounds(55, 32, 71, 14);
				contentPane1.add(lblNewLabel_1);

				final JTextField textField_1 = new JTextField();
				textField_1.setBounds(86, 30, 46, 20);
				contentPane1.add(textField_1);
				textField_1.setColumns(10);

				JLabel lblNewLabel_2 = new JLabel("Community :");
				lblNewLabel_1.setBounds(55, 32, 71, 14);
				contentPane1.add(lblNewLabel_2);

				final JTextField textField_2 = new JTextField();
				textField_2.setBounds(126, 160, 106, 20);
				contentPane1.add(textField_2);
				textField_2.setColumns(10);

				JButton btnSubmit = new JButton("Submit");
				btnSubmit.setBounds(165, 101, 79, 20);
				contentPane1.add(btnSubmit);
				frame.getContentPane().add(contentPane1);
				frame.pack();
				frame.setVisible(true);
				btnSubmit.addActionListener(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent arg0) {
						HashMap<String, String> snmpMap = new HashMap<String, String>();
						// snmpMap.put("NAME", SNMP_name.getText());
						snmpMap.put("IP", textField.getText());
						snmpMap.put("Port", textField_1.getText());
						// String L =
						// SNMP_name.getText()+","+textField.getText()+","+textField_1.getText()+","+textField_2.getText();
						String L = textField.getText() + "," + textField_1.getText() + "," + textField_2.getText();
						System.out.println(snmpMap);
						try {
							// Get Orion Suite Path
							String Path = System.getProperty("user.dir") + "/snmp.txt";
							File fileOne = new File(Path);// Path+"/AutomatedOrionSuite/src/com/interra/orion_automation/doc/snmp.txt");
							BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne, true));
							bw.write(L);
							bw.write("\n");
							bw.flush();
							bw.close();
						} catch (Exception e1) {
						}
						frame.dispose();
					}
				});
			}
		});
		mnExtraOption.add(mntmSnmpSettings);

//		JMenuItem mntmStorageSettings = new JMenuItem("Storage Settings");
		mainItem = new JMenu[1];

		mainItem[0] = new JMenu("Storage Settings");
		mainItem[0].setFont(new Font("Arial", Font.PLAIN, 11));
		mnExtraOption.add(mainItem[0]);
		// Constructing JMenuItem "subItems" as a Sub Menu to the main JMenu
		subItems = new JMenuItem[5];

		subItems[0] = new JMenuItem("Shared Storage Location");
		subItems[1] = new JMenuItem("FTP Storage Location");
		mainItem[0].add(subItems[0]);
		mainItem[0].add(subItems[1]);

		subItems[0].setFont(new Font("Arial", Font.PLAIN, 11));
		subItems[0].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				final JDialog frame = new JDialog();
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.pack();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);

				frame.setBounds(50, 50, 300, 150);

				JPanel contentPane1 = new JPanel();
				contentPane1.setBorder(new EmptyBorder(5, 5, 5, 5));

				JLabel lblNewLabel = new JLabel("Shared Location :");
				lblNewLabel.setBounds(45, 32, 71, 14);
				contentPane1.add(lblNewLabel);

				final JComboBox comboBox = new JComboBox();
				comboBox.setModel(new DefaultComboBoxModel(new String[] {
						"\\\\192.168.5.132\\BatonGuiAutomation_SHARED", "\\\\192.168.4.101\\BatonGuiAutomation_SHARED",
						"\\\\192.168.5.90\\BatonGuiAutomation_SHARED", "\\\\192.168.4.137\\BatonGuiAutomation_SHARED",
						"\\\\192.168.4.52\\BatonGuiAutomation_SHARED", "\\\\192.168.5.32\\BatonGuiAutomation_SHARED,",
						"\\\\192.168.4.126\\BatonGuiAutomation_SHARED",
						"\\\\192.168.4.98\\BatonGuiAutomation_SHARED" }));
				comboBox.setBounds(277, 38, 128, 25);
				comboBox.setFont(new Font("Arial", Font.PLAIN, 11));
				contentPane1.add(comboBox);

				JButton btnSubmit = new JButton("Submit");
				btnSubmit.setBounds(185, 101, 89, 23);
				contentPane1.add(btnSubmit);
				frame.getContentPane().add(contentPane1);
				frame.pack();
				frame.setVisible(true);
				btnSubmit.addActionListener(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent arg0) {
						try {
							// Get Orion Suite Path
							String Path = Browser.getBrowserInstance().getQuadPath();
							File fileOne = new File(System.getProperty("user.dir") + "/SharedSetting.txt");
							BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne, true));
							bw.write(comboBox.getSelectedItem().toString());
							bw.write("\n");

							bw.flush();
							bw.close();
						} catch (Exception e1) {
						}
						frame.dispose();
					}
				});
			}
		});
		mnExtraOption.add(mainItem[0]);

		// FTP LOcation
		subItems[1].setFont(new Font("Arial", Font.PLAIN, 11));
		subItems[1].addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				final JDialog frame = new JDialog();
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.pack();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);

				frame.setBounds(50, 50, 300, 150);

				JPanel contentPane1 = new JPanel();
				contentPane1.setBorder(new EmptyBorder(5, 5, 5, 5));

				JLabel lblNewLabel = new JLabel("FTP Location :");
				lblNewLabel.setBounds(45, 32, 71, 14);
				contentPane1.add(lblNewLabel);

				final JComboBox comboBox = new JComboBox();
				comboBox.setModel(new DefaultComboBoxModel(new String[] { "192.168.5.132", "192.168.4.101",
						"192.168.5.90", "192.168.4.137", "192.168.4.52", "192.168.4.98", "192.168.4.126", }));
				comboBox.setBounds(277, 38, 128, 20);
				comboBox.setFont(new Font("Arial", Font.PLAIN, 11));
				contentPane1.add(comboBox);

				JButton btnSubmit = new JButton("Submit");
				btnSubmit.setBounds(185, 101, 89, 23);
				contentPane1.add(btnSubmit);
				frame.add(contentPane1);
				frame.pack();
				frame.setVisible(true);
				btnSubmit.addActionListener(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent arg0) {
						try {
							// Get Orion Suite Path
							String Path = Browser.getBrowserInstance().getQuadPath();

							File fileOne = new File(
									Path + "/AutomatedBatonSuite/src/com/interra/baton_automation/doc/FTPSetting.txt");
							FileUtils.write(fileOne, "");
							BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne, true));
							bw.write(comboBox.getSelectedItem().toString());
							bw.write("\n");

							bw.flush();
							bw.close();
						} catch (Exception e1) {
						}
						frame.dispose();
					}
				});
			}
		});
		mnExtraOption.add(mainItem[0]);

		JMenu mnNavigate = new JMenu("Navigate");
		mnNavigate.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNavigate);

		rdTestSuiteItem = new JRadioButtonMenuItem("Testcase Suite");
		rdTestSuiteItem.setFont(new Font("Arial", Font.PLAIN, 11));
		mnNavigate.add(rdTestSuiteItem);
		rdTestSuiteItem.addActionListener(rButtonActionListener);
		rdTestSuiteItem.setSelected(true);
		rdTestSuiteItem.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent arg0) {
				rdRestItem.setSelected(false);
				suiteName = "testcaseSuite";
				version_list = new JList();
				version_list.removeAll();
				Version_scrollPane.setViewportView(version_list);
				// scrollPane.setViewportView(null);
				testcases_scrollPane.setViewportView(null);
				feature_list = new JList();

				feature_list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				feature_list.setModel(new AbstractListModel() {
					File[] values = SearchFeature();

					public int getSize() {
						return values.length;
					}

					public Object getElementAt(int index) {
						return values[index].getName();
					}
				});
				Feature_scrollPane.setViewportView(feature_list);
			}
		});

		rdRestItem = new JRadioButtonMenuItem("Backward Compatibility Suite");
		rdRestItem.setFont(new Font("Arial", Font.PLAIN, 11));
		rdRestItem.addActionListener(rButtonActionListener);
		mnNavigate.add(rdRestItem);

		/**/
		/* Backward verion panel */
		rdRestItem.addActionListener(rButtonActionListener);
		rdRestItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String directoryPath = "\\\\192.168.4.88\\Baton_Automation\\UI_Upgrade_Data";
				File directory = new File(directoryPath);
				List<String> listOfBaton = listBatonAvailable(directoryPath);

				rdTestSuiteItem.setSelected(false);
				rdRestItem.setSelected(true);
				suiteName = "BackwardCompatibilitySuite";
				version_list = new JList();
				version_list.setFont(new Font("Segoe UI", Font.PLAIN, 11));
				// feature_list.setModel(new AbstractListModel() {

				version_list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				version_list.setModel(new AbstractListModel() {

					String[] values = listOfBaton.toArray(new String[0]);
//				String[] values = { "Baton 7.7", "Baton 8.0.1", "Baton 8.1", "Baton 8.2", "Baton 8.3", "Baton 8.4", "Baton 9.0.1", "Baton 9.0.2", "Baton 9.1", "Baton 9.1.1", "Baton 9.2"};

					public int getSize() {
						return values.length;
					}

					public Object getElementAt(int index) {
						return values[index].toString();
					}
				});

//				version_list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//				version_list.setModel(new AbstractListModel() {
//				File[] values = Searchversion();
//					
//					public int getSize() {
//						return values.length;
//					}
//					
//					public Object getElementAt(int index) {
//						return values[index].getName();
//					}
//				});
				Version_scrollPane.setViewportView(version_list);
				feature_list.removeAll();
				feature_list.setModel(new AbstractListModel() {
					File[] features = serchVersionFeature();

					public int getSize() {
						return features.length;
					}

					public Object getElementAt(int index) {
						return features[index].getName();
					}
				});
			}
		});

//		rdTestSuiteItem = new JRadioButtonMenuItem("WatchFolder Suite");
//		rdTestSuiteItem.setFont(new Font("Arial", Font.PLAIN, 11));
//		mnNavigate.add(rdTestSuiteItem);
//		rdTestSuiteItem.addActionListener(rButtonActionListener);
//		rdTestSuiteItem.setSelected(true);
//		rdTestSuiteItem.addActionListener(new ActionListener() {
//
//			public void actionPerformed(ActionEvent arg0) {
//				suiteName = "WatchFolderSuite";
//				version_list = new JList();
//				version_list.removeAll();
//				Version_scrollPane.setViewportView(version_list);
//				// scrollPane.setViewportView(null);
//				testcases_scrollPane.setViewportView(null);
//				feature_list = new JList();
//
//				feature_list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//				feature_list.setModel(new AbstractListModel() {
//					File[] values = SearchFeature();
//
//					public int getSize() {
//						return values.length;
//					}
//
//					public Object getElementAt(int index) {
//						return values[index].getName();
//					}
//				});
//				Feature_scrollPane.setViewportView(feature_list);
//			}
//		});
//		

		/**/

		JMenu mnextraopt = new JMenu("Add");
		mnextraopt.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnextraopt);

//		AutoUnistallationItem = new JRadioButtonMenuItem("Auto Installation");
//		AutoUnistallationItem.setFont(new Font("Arial", Font.PLAIN, 11));
//		AutoUnistallationItem.addActionListener(rButtonActionListener);
//		mnextraopt.add(AutoUnistallationItem);
//		ButtonGroup exgroup = new ButtonGroup();
//		exgroup.add(AutoUnistallationItem);

		JMenuItem CheckersItem = new JMenuItem("Add Checkers");
		CheckersItem.setFont(new Font("Arial", Font.PLAIN, 11));
		mnextraopt.add(CheckersItem);

		CheckersItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				final JDialog frame = new JDialog();
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.pack();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);

				frame.setBounds(50, 50, 300, 150);

				JPanel contentPane1 = new JPanel();
				contentPane1.setBorder(new EmptyBorder(5, 5, 5, 5));

				JLabel lblNewLabel = new JLabel("CHECKERS :");
				lblNewLabel.setBounds(45, 32, 71, 14);
				contentPane1.add(lblNewLabel);

				checkers_textField = new JTextField();
				checkers_textField.setBounds(126, 29, 86, 20);
				contentPane1.add(checkers_textField);
				checkers_textField.setColumns(10);

				JButton btnSubmit = new JButton("Submit");
				btnSubmit.setBounds(165, 101, 79, 20);
				contentPane1.add(btnSubmit);
				frame.getContentPane().add(contentPane1);
				frame.pack();
				frame.setVisible(true);
				btnSubmit.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent arg0) {
						// Return the text from the edit box if OK was clicked, else return null
						String L = checkers_textField.getText().isEmpty() ? null : checkers_textField.getText();
						System.out.println(L);
						try {
							// Get Orion Suite Path
							String Path = System.getProperty("user.dir") + "/checkers.txt";
							File fileOne = new File(Path);
							BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne));
							bw.write(L);
							bw.write("\n");
							bw.flush();
							bw.close();
						} catch (Exception e1) {
						}
						frame.dispose();
					}
				});
			}
		});

//		/* Backward verion panel */
//		AutoUnistallationItem.addActionListener(rButtonActionListener);
//		AutoUnistallationItem.addActionListener(new ActionListener() {
//			public void actionPerformed(ActionEvent arg0) {
//				autoRun = 1;
//			}
//		});

		JPanel PriorityPanel1 = new JPanel();
		PriorityPanel1.setBackground(SystemColor.inactiveCaption);
		PriorityPanel1.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Priority",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) PriorityPanel1.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		PriorityPanel1.setBounds(10, 21, 536, 47);
		contentPane.add(PriorityPanel1);

		rButtonP0 = new JRadioButton("Priority0");
		rButtonP0.setFont(new Font("Arial", Font.PLAIN, 11));
		rButtonP0.setForeground(new Color(0, 0, 128));
		rButtonP0.setBackground(SystemColor.inactiveCaption);
		rButtonP0.addActionListener(rButtonActionListener);
		PriorityPanel1.add(rButtonP0);

		rButtonP1 = new JRadioButton("Priority1");
		rButtonP1.setFont(new Font("Arial", Font.PLAIN, 11));
		rButtonP1.setForeground(new Color(0, 0, 128));
		rButtonP1.setBackground(SystemColor.inactiveCaption);
		rButtonP1.addActionListener(rButtonActionListener);
		PriorityPanel1.add(rButtonP1);

		rButtonP2 = new JRadioButton("Priority2");
		rButtonP2.setFont(new Font("Arial", Font.PLAIN, 11));
		rButtonP2.setForeground(new Color(0, 0, 128));
		rButtonP2.setBackground(SystemColor.inactiveCaption);
		rButtonP2.addActionListener(rButtonActionListener);
		PriorityPanel1.add(rButtonP2);

		rButtonP3 = new JRadioButton("Priority3");
		rButtonP3.setFont(new Font("Arial", Font.PLAIN, 11));
		rButtonP3.setForeground(new Color(0, 0, 128));
		rButtonP3.setBackground(SystemColor.inactiveCaption);
		rButtonP3.addActionListener(rButtonActionListener);
		PriorityPanel1.add(rButtonP3);

		rButtonAll = new JRadioButton("ALL");
		rButtonAll.setFont(new Font("Arial", Font.PLAIN, 11));
		rButtonAll.setForeground(new Color(0, 0, 128));
		rButtonAll.setBackground(SystemColor.inactiveCaption);
		rButtonAll.addActionListener(rButtonActionListener);
		rButtonAll.setSelected(true);
		PriorityPanel1.add(rButtonAll);

		ButtonGroup group = new ButtonGroup();
		group.add(rButtonP0);
		group.add(rButtonP1);
		group.add(rButtonP2);
		group.add(rButtonP3);
		group.add(rButtonAll);

		JPanel Browserpanel2 = new JPanel();
		JPanel UIpanel2 = new JPanel();
		Browserpanel2.setBackground(SystemColor.inactiveCaption);
		Browserpanel2.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Browser/Suite Run",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) Browserpanel2.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		Browserpanel2.setBounds(10, 66, 536, 47);
		contentPane.add(Browserpanel2);

		rRadioButtonchrome = new JRadioButton("Google Chrome");
		rRadioButtonchrome.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonchrome.setForeground(new Color(0, 0, 128));
		rRadioButtonchrome.setBackground(SystemColor.inactiveCaption);
		rRadioButtonchrome.addActionListener(rButtonActionListener);
		rRadioButtonchrome.setSelected(true);
		Browserpanel2.add(rRadioButtonchrome);

		rRadioButtonfirefox = new JRadioButton("Firefox");
		rRadioButtonfirefox.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonfirefox.setForeground(new Color(0, 0, 128));
		rRadioButtonfirefox.setBackground(SystemColor.inactiveCaption);
		rRadioButtonfirefox.addActionListener(rButtonActionListener);
		Browserpanel2.add(rRadioButtonfirefox);

		rRadioButtonEdge = new JRadioButton("Edge                       |       ");
		rRadioButtonEdge.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonEdge.setForeground(new Color(0, 0, 128));
		rRadioButtonEdge.setBackground(SystemColor.inactiveCaption);
		rRadioButtonEdge.addActionListener(rButtonActionListener);
		Browserpanel2.add(rRadioButtonEdge);

		ButtonGroup browsergroup = new ButtonGroup();
		browsergroup.add(rRadioButtonchrome);
		browsergroup.add(rRadioButtonfirefox);
		browsergroup.add(rRadioButtonEdge);
		
		JRadioButton rRadioButtonUI = new JRadioButton("UI");
		rRadioButtonUI.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonUI.setForeground(new Color(0, 0, 128));
		rRadioButtonUI.setBackground(SystemColor.inactiveCaption);
		rRadioButtonUI.addActionListener(rButtonActionListener);
		Browserpanel2.add(rRadioButtonUI);

		JRadioButton rRadioButtonREST = new JRadioButton("REST");
		rRadioButtonREST.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonREST.setForeground(new Color(0, 0, 128));
		rRadioButtonREST.addActionListener(rButtonActionListener);
		rRadioButtonREST.setBackground(SystemColor.inactiveCaption);
		rRadioButtonREST.setSelected(true);
		Browserpanel2.add(rRadioButtonREST);

		ButtonGroup RUNTypegroup = new ButtonGroup();
		RUNTypegroup.add(rRadioButtonUI);
		RUNTypegroup.add(rRadioButtonREST);
		
		
		JPanel Browserpanel3 = new JPanel();
		Browserpanel3.setBackground(SystemColor.inactiveCaption);
		Browserpanel3.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Version(IP)/ Language",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) Browserpanel3.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		Browserpanel3.setBounds(10, 111, 536, 47);
		contentPane.add(Browserpanel3);

		rRadioButtonIPv4 = new JRadioButton("IPv4");
		rRadioButtonIPv4.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonIPv4.setForeground(new Color(0, 0, 128));
		rRadioButtonIPv4.setBackground(SystemColor.inactiveCaption);
		rRadioButtonIPv4.addActionListener(rButtonActionListener);
		rRadioButtonIPv4.setSelected(true);
		Browserpanel3.add(rRadioButtonIPv4);

		rRadioButtonIPv6 = new JRadioButton("IPv6");
		rRadioButtonIPv6.setFont(new Font("Arial", Font.PLAIN, 11));
		rRadioButtonIPv6.setForeground(new Color(0, 0, 128));
		rRadioButtonIPv6.addActionListener(rButtonActionListener);
		rRadioButtonIPv6.setBackground(SystemColor.inactiveCaption);
		Browserpanel3.add(rRadioButtonIPv6);

		ButtonGroup versionIPgroup = new ButtonGroup();
		versionIPgroup.add(rRadioButtonIPv4);
		versionIPgroup.add(rRadioButtonIPv6);

		JLabel txtlanguage = new JLabel(
				"                       |			              	   Select Language:        ");
		txtlanguage.setForeground(new Color(0, 0, 139));
		txtlanguage.setFont(new Font("Arial", Font.PLAIN, 11));
		txtlanguage.setBackground(new Color(0, 0, 139));
		txtlanguage.setBounds(10, 13, 37, 14);
		Browserpanel3.add(txtlanguage);

		comboBoxLanguage = new JComboBox();
		comboBoxLanguage.setModel(new DefaultComboBoxModel(
				new String[] { "English", "Japanese", "Spanish", "Portuguese", "French", "Chinese" }));
		comboBoxLanguage.setFont(new Font("Arial", Font.PLAIN, 10));
//		GridBagConstraints gbc_Language = new GridBagConstraints();
//		gbc_Language.insets = new Insets(0, 0, 3, 3);
//		gbc_Language.fill = GridBagConstraints.HORIZONTAL;
//		gbc_Language.gridx = 6;
//		gbc_Language.gridy = 2;
//		contentPane.add(comboBoxLanguage, gbc_Language);
		Browserpanel3.add(comboBoxLanguage);

		JPanel URL_panel = new JPanel();
		URL_panel.setBorder(new LineBorder(new Color(255, 255, 255)));
		URL_panel.setBackground(SystemColor.inactiveCaption);
		URL_panel.setBounds(10, 160, 535, 38);
		contentPane.add(URL_panel);
		URL_panel.setLayout(null);

		JLabel lblUrl = new JLabel("URL :");
		lblUrl.setForeground(new Color(0, 0, 139));
		lblUrl.setFont(new Font("Arial", Font.PLAIN, 10));
		lblUrl.setBackground(new Color(0, 0, 139));
		lblUrl.setBounds(10, 13, 37, 14);
		URL_panel.add(lblUrl);

		textField = new JTextField();
		textField.setBounds(41, 11, 232, 20);
		if (RootUtility.accessRootUtility().getMachinePlatform().equals("Win")) {
			textField.setText("http://localhost:8080");
		} else {
			textField.setText("http://localhost:2020");
		}
//		textField.setText("http://localhost:2029/");
		URL_panel.add(textField);
		textField.setColumns(10);

		JLabel lblSearchTc = new JLabel("Search TestCase :");
		lblSearchTc.setForeground(new Color(0, 0, 139));
		lblSearchTc.setFont(new Font("Arial", Font.PLAIN, 10));
		lblSearchTc.setBounds(297, 14, 86, 14);
		URL_panel.add(lblSearchTc);

		textField_2 = new JTextField();
		textField_2.setBounds(393, 11, 108, 20);
		URL_panel.add(textField_2);
		textField_2.setColumns(10);

		btnSearchButton = new JButton("");
		btnSearchButton.setBackground(SystemColor.inactiveCaption);
		btnSearchButton.setIcon(new ImageIcon(master.class.getResource("/ICONS/search.png")));
		btnSearchButton.setBounds(503, 9, 23, 23);
		btnSearchButton.addMouseListener(new SearchListener("Finder"));
		URL_panel.add(btnSearchButton);

		/**/
		/* Backward Compatibility pane */
		JPanel version_panel = new JPanel();
		version_panel.setBackground(SystemColor.inactiveCaption);
		version_panel.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Version",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 205)));
		((javax.swing.border.TitledBorder) version_panel.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		version_panel.setBounds(10, 198, 119, 202);
		contentPane.add(version_panel);
		version_panel.setLayout(null);

		Version_scrollPane = new JScrollPane();
		Version_scrollPane.setBounds(10, 11, 89, 191);
		version_panel.add(Version_scrollPane);
		/**/

		JPanel feature_panel = new JPanel();
		feature_panel.setBackground(SystemColor.inactiveCaption);
		feature_panel.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Features",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 205)));
		((javax.swing.border.TitledBorder) feature_panel.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		feature_panel.setBounds(120, 198, 159, 202);
		contentPane.add(feature_panel);
		feature_panel.setLayout(null);

		Feature_scrollPane = new JScrollPane();
		Feature_scrollPane.setBounds(10, 11, 139, 191);
		feature_panel.add(Feature_scrollPane);

		feature_list = new JList();
		feature_list.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		// feature_list.setModel(new AbstractListModel() {

		feature_list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		feature_list.setModel(new AbstractListModel() {
			File[] values = SearchFeature();

			public int getSize() {
				return values.length;
			}

			public Object getElementAt(int index) {
				return values[index].getName();
			}
		});
		Feature_scrollPane.setViewportView(feature_list);

		JPanel Control_panel = new JPanel();
		Control_panel.setBackground(SystemColor.inactiveCaption);
		Control_panel.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Control Panel",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) Control_panel.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		Control_panel.setBounds(10, 400, 536, 65);
		contentPane.add(Control_panel);

		btnPlay = new JButton("");
		btnPlay.setBackground(SystemColor.inactiveCaption);
		btnPlay.setIcon(new ImageIcon(master.class.getResource("/ICONS/Play-icon.png")));
		btnPlay.setToolTipText("Play");
		btnPlay.addMouseListener(new SearchListener("Play"));
		Control_panel.add(btnPlay);

		JButton btnStop = new JButton("");
		btnStop.setBackground(SystemColor.inactiveCaption);
		btnStop.setIcon(new ImageIcon(master.class.getResource("/ICONS/stop-icon.png")));
		btnStop.setToolTipText("Stop");
		btnStop.addMouseListener(new SearchListener("Stop"));
		Control_panel.add(btnStop);

		JButton btnConfig = new JButton("");
		btnConfig.setBackground(SystemColor.inactiveCaption);
		btnConfig.setIcon(new ImageIcon(master.class.getResource("/ICONS/Settings-icon.png")));
		btnConfig.setToolTipText("Config");
		btnConfig.addMouseListener(new SearchListener("Config"));
		Control_panel.add(btnConfig);

		JButton btnReportAn = new JButton("");
		btnReportAn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					String url = "http://192.168.4.98:8099/batonGuiHomePage.php";
					Desktop dt = Desktop.getDesktop();
					URI uri = new URI(url);
					dt.browse(uri.resolve(uri));
				} catch (URISyntaxException ex) {
				} catch (IOException ex) {
				}
			}
		});
		btnReportAn.setBackground(SystemColor.inactiveCaption);
		btnReportAn.setIcon(new ImageIcon(master.class.getResource("/ICONS/reportanalyzer.png")));
		Control_panel.add(btnReportAn);

		JPanel sequenceInfo_panel = new JPanel();
		sequenceInfo_panel.setBackground(SystemColor.inactiveCaption);
		sequenceInfo_panel.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Run Sequence",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) sequenceInfo_panel.getBorder())
				.setTitleFont(new Font("Arial", Font.PLAIN, 10));
		sequenceInfo_panel.setBounds(10, 462, 536, 65);
		contentPane.add(sequenceInfo_panel);
		sequenceInfo_panel.setLayout(null);

		runseq_scrollPane = new JScrollPane();
		runseq_scrollPane.setBounds(9, 15, 522, 48);
		sequenceInfo_panel.add(runseq_scrollPane);

		JList list_runSequence = new JList(sequenceModel);
		list_runSequence.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		runseq_scrollPane.setViewportView(list_runSequence);

		JPanel RunStatus_panel = new JPanel();
		RunStatus_panel.setBackground(SystemColor.inactiveCaption);
		RunStatus_panel.setBounds(10, 527, 536, 21);
		contentPane.add(RunStatus_panel);
		RunStatus_panel.setLayout(null);

		textField_1 = new JTextField();
		textField_1.setBackground(SystemColor.menu);
		textField_1.setForeground(new Color(165, 42, 42));
		textField_1.setBounds(0, 0, 546, 20);
		RunStatus_panel.add(textField_1);
		textField_1.setColumns(10);

		JPanel testcases_panel = new JPanel();
		testcases_panel.setBackground(SystemColor.inactiveCaption);
		testcases_panel.setBorder(new TitledBorder(new LineBorder(new Color(255, 255, 255)), "Testcases",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 139)));
		((javax.swing.border.TitledBorder) testcases_panel.getBorder()).setTitleFont(new Font("Arial", Font.PLAIN, 10));
		testcases_panel.setBounds(312, 198, 234, 202);
		contentPane.add(testcases_panel);
		testcases_panel.setLayout(null);

		testcases_scrollPane = new JScrollPane();
		testcases_scrollPane.setBounds(10, 11, 216, 190);
		testcases_panel.add(testcases_scrollPane);

		testcases_list = new JList();
		testcases_list.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		testcases_scrollPane.setRowHeaderView(testcases_list);
		testcases_list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

		testcases_list.setModel(new AbstractListModel() {
			String[] values = new String[] {};

			public int getSize() {
				return values.length;
			}

			public Object getElementAt(int index) {
				return values[index];
			}
		});
		testcases_scrollPane.setViewportView(testcases_list);

		JCheckBox checkBox = new JCheckBox("");
		checkBox.setHorizontalAlignment(SwingConstants.CENTER);
		checkBox.setToolTipText("Select Feature");
		checkBox.setBackground(SystemColor.activeCaption);
		checkBox.setBounds(275, 206, 42, 13);
		checkBox.addItemListener(myListener);
		contentPane.add(checkBox);
	}

	enum MyActionCommand {
		PRIORITY_P0("Priority0"), PRIORITY_P1("Priority1"), PRIORITY_P2("Priority2"), PRIORITY_P3("Priority3"),
		PRIORITY_NONE("ALL"), CLEAR_DATA("Clear"), SAVE_DATA("Save"), LOAD_DATA("Load"),
		NAVIGATION_GUI("Testcase Suite"), NAVIGATION_BACK("RestAPI Suite"), CHROME_BROWSER("Google Chrome"),
		FIREFOX_BROWSER("Firefox"), EDGE_BROWSER("Edge"), RUN_TYPE_REST("REST"),RUN_TYPE_UI("UI"),VERSION_IPV4("IPv4"), VERSION_IPV6("IPv6"),
		NORMAL_MODE("Normal Mode"), MODULE_RERUN("Module Rerun"), ENTIRE_MODULE_RERUN("Entire Module Rerun"),
		SINGLE_RUN("Single Run");

		private String command;

		private MyActionCommand(String command) {
			this.command = command;
		}

		public String Command() {
			return command;
		}

		public static MyActionCommand getEnumByCommand(String command) {
			for (MyActionCommand myActionCommand : MyActionCommand.values()) {
				if (myActionCommand.command.equalsIgnoreCase(command))
					return myActionCommand;
			}
			return null;
		}
	}

	// check box selection
	class CheckBoxListener implements ItemListener {
		String Feature = null;

		public void itemStateChanged(ItemEvent e) {
			try {
				if (suiteName.equals("testcaseSuite")) {
					SelectedFeature = feature_list.getSelectedValue().toString();
				}
				if (suiteName.equals("BackwardCompatibilitySuite")) {
					SelectedFeature = feature_list.getSelectedValue().toString();
				}

				if (e.getStateChange() == ItemEvent.SELECTED) {
					testcases_list.setModel(new DefaultListModel() {
						File[] TestCases = serchTestCases(SelectedFeature);

						public int getSize() {
							if (TestCases != null) {
								return TestCases.length;
							}
							return 0;
						}

						public Object getElementAt(int index) {
							String TestCaseName = TestCases[index].getName();
							TestCaseName = TestCaseName.replace(".class", "");
							return TestCaseName;
						}
					});
				}
			} catch (Exception e1) {
				JOptionPane.showMessageDialog(null, "Please select Feature before.");
			}
		}

	}

	public class RButtonActionListener implements ActionListener {

		public void actionPerformed(ActionEvent e) {
			String actionCommand = e.getActionCommand();
			MyActionCommand actionCommandEnum = MyActionCommand.getEnumByCommand(actionCommand);
			if (actionCommandEnum == MyActionCommand.PRIORITY_P0) {
				priority = 0;
			} else if (actionCommandEnum == MyActionCommand.PRIORITY_P1) {
				priority = 1;
			} else if (actionCommandEnum == MyActionCommand.PRIORITY_P2) {
				priority = 2;
			} else if (actionCommandEnum == MyActionCommand.PRIORITY_P3) {
				priority = 3;
			} else if (actionCommandEnum == MyActionCommand.PRIORITY_NONE) {
				priority = 4;
			} else if (actionCommandEnum == MyActionCommand.CHROME_BROWSER) {
				runBrowser = "chrome";
			} else if (actionCommandEnum == MyActionCommand.FIREFOX_BROWSER) {
				runBrowser = "firefox";
			} else if (actionCommandEnum == MyActionCommand.EDGE_BROWSER) {
				runBrowser = "edge";
			} else if (actionCommandEnum == MyActionCommand.RUN_TYPE_REST) {
				UI_REST = "REST";
			} else if (actionCommandEnum == MyActionCommand.RUN_TYPE_UI) {
				UI_REST = "UI";
			} else if (actionCommandEnum == MyActionCommand.VERSION_IPV4) {
				versionIP = "IPv4";
			} else if (actionCommandEnum == MyActionCommand.VERSION_IPV6) {
				versionIP = "IPv6";
			} else if (actionCommandEnum == MyActionCommand.CLEAR_DATA) {
				sequenceModel.clear();
			} else if (actionCommandEnum == MyActionCommand.LOAD_DATA) {

			}

			else if (actionCommandEnum == MyActionCommand.SAVE_DATA) {

			} else if (actionCommandEnum == MyActionCommand.NAVIGATION_GUI) {
				suiteName = "testcaseSuite";
			} else if (actionCommandEnum == MyActionCommand.NAVIGATION_BACK) {
				suiteName = "BackwardCompatibilitySuite";
			} else if (actionCommandEnum == MyActionCommand.NORMAL_MODE) {
				mode = 0;
			} else if (actionCommandEnum == MyActionCommand.MODULE_RERUN) {
				mode = 1;
			} else if (actionCommandEnum == MyActionCommand.ENTIRE_MODULE_RERUN) {
				mode = 2;
			} else if (actionCommandEnum == MyActionCommand.SINGLE_RUN) {
				mode = 3;
			}

		}
	}

	class SearchListener implements MouseListener {
		private String text;

		public SearchListener(String text) {
			this.text = text;
		}

		public void mouseClicked(MouseEvent e) {
			if (text == "Config") {
				try {
					// checkBox.setSelected(false);
					String Url = textField.getText();
					String Browser = runBrowser;
					String versionIp = versionIP;
					String Feature = null;
					String tmpFeature = null;
					String batonVersionToUpgradeFrom = null;

					language = (String) comboBoxLanguage.getSelectedItem();
					List<String> Testcases = new ArrayList<String>();
					HashMap<Object, Object> hm = new HashMap<Object, Object>();
					if (rerun == 1) {
						Testcases = new ArrayList<String>();
						Testcases = Array;
						tmpFeature = Feature1;
						if (tmpFeature.contains("__")) {
							Feature = tmpFeature.split("__")[0];
						} else {
							Feature = Feature1;
						}
						rerun = 0;
					} else if (!suiteName.equals("testcaseSuite")) {
//						Feature = feature_list.getSelectedValue().toString();
//						Testcases = testcases_list.getSelectedValuesList();
						batonVersionToUpgradeFrom = version_list.getSelectedValue().toString();
						tmpFeature = feature_list.getSelectedValue().toString();
						Testcases = testcases_list.getSelectedValuesList();
						if (tmpFeature.contains("__")) {
							Feature = tmpFeature.split("__")[0];
						} else {
							Feature = tmpFeature;
						}
						ArrayList<String> list = new ArrayList<String>(readSheetTestCaseListOfSelectedModule("ToBeRemoveTestCases.xls", Feature));
						if (Testcases.size() == 0) {
							Testcases = new ArrayList<String>();
							String[] testcaseList = new File(master.class.getClassLoader()
									.getResource("com/interra/baton/BackwardCompatibilitySuite").getPath() + "/"
									+ Feature).list();
							outer: for (String testcase : testcaseList) {
								if (testcase.equals("Base_State.class")) {
									continue;
								}
								testcase = testcase.replace(".class", "").trim();
								if (!list.isEmpty()) {
									for (String tc : list) {
										if (testcase.equals(tc.trim())) {
											continue outer;
										}
									}
								}
								Testcases.add(testcase);
							}
							hm.put("CASE", Testcases);
						} else {
							ArrayList<String> testCaseList = new ArrayList<String>();
							if (!list.isEmpty()) {
								for (String testCase : Testcases) {
									if (!list.contains(testCase.trim())) {
										testCaseList.add(testCase);
									}
								}
								Testcases.clear();
								if (!testCaseList.isEmpty()) {
									for (String testCase : testCaseList) {
										Testcases.add(testCase);
									}
								}
							}
							hm.put("CASE", Testcases);
						}

//						String version = version_list.getSelectedValue().toString();
//						hm.put("VERSION", version);
//						if (Testcases.size() == 0) {
//							Testcases = new ArrayList<String>();
//							String[] testcaseList = new File(
//									master.class.getClassLoader().getResource("com/interra/baton/backwardSuite").getPath()
//											+ "/" + Feature).list();
//							for (String testcase : testcaseList) {
//								if (testcase.equals("_Base_State.class")) {
//									continue;
//								}
//								Testcases.add(testcase.replace(".class", ""));
//							}
//						}
//						hm.put("CASE", Testcases);
					} else {
						tmpFeature = feature_list.getSelectedValue().toString();
						Testcases = testcases_list.getSelectedValuesList();
						if (tmpFeature.contains("__")) {
							Feature = tmpFeature.split("__")[0];
						} else {
							Feature = tmpFeature;
						}
						// creating the table in the DB
//						String createFeatureTab = "CREATE TABLE if not exists \"" + Feature
//								+ "\" ( guisectionid  SERIAL PRIMARY KEY,statusid SERIAL,guiregid SERIAL,testcaseid text,status text,verifiedbuildno text,verifiedjiraid text, uid text, ts timestamp without time zone)";
//						System.out.println(createFeatureTab);
//						DBConnector.executeUpdate(createFeatureTab);
						ArrayList<String> list = new ArrayList<String>(readSheetTestCaseListOfSelectedModule("ToBeRemoveTestCases.xls", Feature));
						if (Testcases.size() == 0) {
							Testcases = new ArrayList<String>();
							String[] testcaseList = new File(master.class.getClassLoader()
									.getResource("com/interra/baton/testcaseSuite").getPath() + "/" + Feature).list();
							outer: for (String testcase : testcaseList) {
								if (testcase.equals("Base_State.class")) {
									continue;
								}
								testcase = testcase.replace(".class", "").trim();
								if (!list.isEmpty()) {
									for (String tc : list) {
										if (testcase.equals(tc.trim())) {
											continue outer;
										}
									}
								}
								Testcases.add(testcase);
							}
							hm.put("CASE", Testcases);
						} else {
							ArrayList<String> testCaseList = new ArrayList<String>();
							if (!list.isEmpty()) {
								for (String testCase : Testcases) {
									if (!list.contains(testCase.trim())) {
										testCaseList.add(testCase);
									}
								}
								Testcases.clear();
								if (!testCaseList.isEmpty()) {
									for (String testCase : testCaseList) {
										Testcases.add(testCase);
									}
								}
							}
							hm.put("CASE", Testcases);
						}

					}
					hm.put("URL", Url);
					hm.put("BROWSER", Browser);
					hm.put("Version(IP)", versionIp);
					hm.put("FEATURE", Feature);
					hm.put("CASE", Testcases);
					hm.put("UPGRADE_FROM", batonVersionToUpgradeFrom);

					hm.put("PRIORITY", priority);
					
					System.out.println(UI_REST);
					sequenceModel.addElement(hm);
					testcases_list.clearSelection();
				} catch (NullPointerException e1) {
					System.out.println(e1);
					JOptionPane.showMessageDialog(null, "select TestCases or feature before configuration");
				}
			}
			// if (text.equals("Report")) {
			// ReportAnalyzer report = new ReportAnalyzer();
			// report.setVisible(true);
			// report.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
			// }
			if (text.equals("Finder")) {
				String textBoxValue = textField_2.getText();
				int num = testcases_list.getNextMatch(textBoxValue, 0, Bias.Forward);
				testcases_list.setSelectedIndex(num);
			}
			if (text == "open") {

			}
			if (text.equals("Play")) {
				if (checkers_textField == null) {
					JOptionPane.showMessageDialog(null,
							"Please insert Checker Information before run Suite. \n Menu -> Add -> Add Checkers");
					return;
				}
				if (mode != 3)
					RunRegression();
				if (mode == 2) {
					new Thread(new Runnable() {
						public void run() {
							try {
								synchronized (lock) {
									while (!lockFlag) {
										try {
											lock.wait();
											Thread.sleep(2000);
										} catch (InterruptedException e1) {
											e1.printStackTrace();
										}
									}
									TLM.accessTLM().addReport(
											"[RE-RUN MODE]:RE-RUN mode started with failed and exception test cases",
											1);
									sequenceModel.clear();
									System.out.println("in");
									String ReadLogForEntireMode = logPath + "_" + TRM.edition_Version_Build;
									readLog(ReadLogForEntireMode);
									RunRegression();
									TLM.accessTLM().addReport("[RE-RUN MODE]:RE-RUN mode execution completed.........",
											1);
								}

							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
						}
					}).start();

				}
				if (mode == 3) {
					new Thread(new Runnable() {
						@SuppressWarnings({ "rawtypes", "unchecked" })
						public void run() {
							synchronized (lock) {
								btnPlay.setIcon(pauseImage);
								btnPlay.setToolTipText("Pause");
								btnPlay.repaint();
								// Log Directory Path
								Date date = new Date();
								SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss");
								String timeStamp = dateFormat.format(date);
								String dirname = "LOG_" + timeStamp;
								logPath = System.getProperty("user.dir") + "/log_area/" + dirname;
								String currentPath = System.getProperty("user.dir");
								String tmpPath = currentPath + File.separator + "ChromeTemp";
								if (new File(tmpPath).exists()) {
									RootUtility.accessRootUtility().grantPermissionLinux(tmpPath);
									RootUtility.accessRootUtility().deleteDir(new File(tmpPath));
								}
								ArrayList<String> ranfeatureList = new ArrayList<String>();
								int flag_Upgrade = 0;
								for (int index = 0; index < sequenceModel.getSize(); index++) {
									@SuppressWarnings("rawtypes")
									HashMap hashmap = new HashMap();
									hashmap = (HashMap) sequenceModel.getElementAt(index);
									TRM.chromePath = RootUtility.accessRootUtility().getTempLocationPath();
									if (!suiteName.equals("BackwardCompatibilitySuite")) {
										for (String testcase : (ArrayList<String>) hashmap.get("CASE")) {
											if (testcase.equals("Base_State")) {
												continue;
											} else {
												System.out.println("Running testcase: " + testcase);
												BatonTRMObject = new TRM((String) hashmap.get("BROWSER"),
														(String) hashmap.get("URL"),
														(String) hashmap.get("Version(IP)"),
														hashmap.get("FEATURE").toString(), testcase.trim(), suiteName,
														updateWampServer, language, null);
												try {
													BatonTRMObject.runTestcase();
												} catch (Exception e) {
													e.printStackTrace();
												} finally {
													long memoryused = Runtime.getRuntime().freeMemory();
//													TLM.accessTLM().addReport("Memory before release ::: " + memoryused, 1);
//													TLM.accessTLM().addReport("Running garabage collection at Package level", 1);
													System.gc();

													long memoryleft = Runtime.getRuntime().freeMemory();
//													TLM.accessTLM().addReport("Memory Release after a package finished :::: " + memoryleft,
//															1);
												}
											}
										}
									}
								}
								if (stopFlag == 1) {
									textField_1.setText("Test run has been Stopped.......");
									stopFlag = 0;
								} else {
									System.out.println("Test Case execution completed......");
									textField_1.setText("Test Case execution completed..........");
								}
								lockFlag = true;
								synchronized (lock) {
									lock.notify(); // ✅ Safe
								}
							}
						}
					}).start();
				}
			}
			if (text.equals("Stop")) {
				stopFlag = 1;
				// //System.out.println("Stop Flag ="+stopFlag);

			}
			if (text.equals("Wait")) {
				final JDialog frame = new JDialog();
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.pack();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);
				frame.setBounds(50, 50, 300, 150);
				// JPanel contentPane1 = new JPanel();
				// contentPane1.setBorder(new EmptyBorder(5, 5, 5, 5));
				// JLabel lblNewLabel = new JLabel("Time:");
				// lblNewLabel.setBounds(45, 32, 71, 14);
				// contentPane1.add(lblNewLabel);

				//
			}
		}

		public void mouseEntered(MouseEvent arg0) {
			// TODO Auto-generated method stub

		}

		public void mouseExited(MouseEvent arg0) {
			// TODO Auto-generated method stub

		}

		public void mousePressed(MouseEvent arg0) {
			// TODO Auto-generated method stub

		}

		public void mouseReleased(MouseEvent arg0) {
			// TODO Auto-generated method stub

		}
	}

	// Run complete testcases
	public void RunRegression() {

		new Thread(new Runnable() {

			@SuppressWarnings({ "rawtypes", "unchecked" })

			public void run() {
				synchronized (lock) {
					btnPlay.setIcon(pauseImage);
					btnPlay.setToolTipText("Pause");
					btnPlay.repaint();
					// Log Directory Path
					Date date = new Date();
					SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss");
					String timeStamp = dateFormat.format(date);
					String dirname = "LOG_" + timeStamp;
					logPath = System.getProperty("user.dir") + "/log_area/" + dirname;
					String currentPath = System.getProperty("user.dir");
					String tmpPath = currentPath + File.separator + "ChromeTemp";
					if (new File(tmpPath).exists()) {
						RootUtility.accessRootUtility().grantPermissionLinux(tmpPath);
						RootUtility.accessRootUtility().deleteDir(new File(tmpPath));
					}
					ArrayList<String> ranfeatureList = new ArrayList<String>();
					int flag_Upgrade = 0;
					for (int index = 0; index < sequenceModel.getSize(); index++) {
						@SuppressWarnings("rawtypes")
						HashMap hashmap = new HashMap();
						hashmap = (HashMap) sequenceModel.getElementAt(index);
						TRM.chromePath = RootUtility.accessRootUtility().getTempLocationPath();
						if (!suiteName.equals("BackwardCompatibilitySuite")) {
							BatonTRMObject = new TRM((String) hashmap.get("BROWSER"), (String) hashmap.get("URL"),
									(String) hashmap.get("Version(IP)"), hashmap.get("PRIORITY").toString(),
									hashmap.get("FEATURE").toString(), (ArrayList<String>) hashmap.get("CASE"), logPath,
									suiteName, updateWampServer, language, (String) hashmap.get("BROWSER"));
							try {
								BatonTRMObject.runTestcase();
							} catch (Exception e) {
								e.printStackTrace();
							} finally {
								long memoryused = Runtime.getRuntime().freeMemory();
								TLM.accessTLM().addReport("Memory before release ::: " + memoryused, 1);
								TLM.accessTLM().addReport("Running garabage collection at Package level", 1);
								System.gc();

								long memoryleft = Runtime.getRuntime().freeMemory();
								TLM.accessTLM().addReport("Memory Release after a package finished :::: " + memoryleft,
										1);
							}
							if (mode == 1) {
								TLM.accessTLM().addReport("[RE-RUN MODE]: RE-RUN mode execution Started .........", 1);
								ArrayList<String> TC = null;
								String read_logPath = logPath + "_" + TRM.edition_Version_Build;
								try {
									TC = readOnlyTCInLog(read_logPath, hashmap.get("FEATURE").toString());
								} catch (IOException e) {
									e.printStackTrace();
								}
								BatonTRMObject = new TRM((String) hashmap.get("BROWSER"), (String) hashmap.get("URL"),
										(String) hashmap.get("Version(IP)"), hashmap.get("PRIORITY").toString(),
										hashmap.get("FEATURE").toString(), TC, logPath, suiteName, updateWampServer,
										language, (String) hashmap.get("UPGRADE_FROM"));
								try {
									BatonTRMObject.runTestcase();
								} catch (Exception e) {
									e.printStackTrace();
								} finally {
									long memoryused = Runtime.getRuntime().freeMemory();
									TLM.accessTLM().addReport("Memory before release ::: " + memoryused, 1);
									TLM.accessTLM().addReport("Running garabage collection at Package level", 1);
									System.gc();

									long memoryleft = Runtime.getRuntime().freeMemory();
									TLM.accessTLM()
											.addReport("Memory Release after a package finished :::: " + memoryleft, 1);
								}
							}
						} else {
							String toInstallBaton = Configuration.accessConfiguration().toInstallLatestBaton();
							/*
							 * Two Flow Needs to Handle // Flow 1 - Machine is Fresh And we need to create a
							 * Upgrade Setup from 7x/8x to 9x // Python file is available which can do this
							 * need to update that code according to our needs // Run the Regression
							 * 
							 * Once Regression is completed, restore the DB and Failures Should be run
							 * again.
							 */
							if (toInstallBaton.equals("true") && flag_Upgrade == 0) {
								flag_Upgrade += 1;
								String upgradeFrom = (String) hashmap.get("UPGRADE_FROM");

								Map<String, List<String>> result = SuiteUtility.accessSuiteUtility()
										.getPathOfItemsForUpgrade(upgradeFrom);
								System.out.println("Final Installer Paths: " + result.get("MsiInstallerPaths"));
								System.out.println("Final Prerequisite Paths: " + result.get("PrerequisitePaths"));
								System.out.println("Final Database Paths: " + result.get("DBPaths"));

								String pathof_UpgradeFrom_installer_Folder = Configuration.accessConfiguration()
										.pathToCopyInstallersFrom88Location();
								String pathof_UpgradeTo_installer_Folder = Configuration.accessConfiguration()
										.getFinalBatonFolderPath();
								String pathofBaton_DB_To_Restore = result.get("DBPaths").get(0);
								String machineIP = SuiteUtility.accessSuiteUtility().getSystemIP();
								String drive = Configuration.accessConfiguration().getInstallationDrive().replace("\\",
										"");
								String batonUpgradedFrom = upgradeFrom.split(" ")[1];
								String pathOfLogs = Configuration.accessConfiguration().db_BackUp_Path_AfterUpgrade();
								String pythonExePath = Configuration.accessConfiguration().getpythonEXEPath();
								String licensePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
										+ "doc//interrad.lic";
								/*
								 * Following code only run the python file which will install , restore the DB
								 * from 8x to 9x
								 */
								if (upgradeFrom.contains("7.") || upgradeFrom.contains("8.")) {
									try {
										/*
										 * Have to pass all three paths prerequisitePath, entorStdPath, FinalDBPath to
										 * the pyhon script which can setup the Baton // Create the ProcessBuilder
										 * object
										 */
										pathofBaton_DB_To_Restore = Configuration.accessConfiguration()
												.pathToCopyDatabaseFrom88Location();
										String script_Path = SuiteUtility.accessSuiteUtility().getLocalResourcePath()
												+ File.separator + "batonDump" + File.separator + "pythonScripts"
												+ File.separator + "8x_to_9x" + File.separator + "7x8x_to_9x.py";
										ProcessBuilder pb = new ProcessBuilder(pythonExePath, script_Path,
												pathof_UpgradeFrom_installer_Folder, pathof_UpgradeTo_installer_Folder,
												pathofBaton_DB_To_Restore, machineIP, drive, batonUpgradedFrom,
												pathOfLogs, licensePath, pythonExePath);
										pb.redirectErrorStream(true);

										// Start the process
										Process process = pb.start();

										// Read output
										BufferedReader reader = new BufferedReader(
												new InputStreamReader(process.getInputStream()));
										String line;
										while ((line = reader.readLine()) != null) {
											System.out.println(line);
										}
										int exitCode = process.waitFor();
									} catch (IOException | InterruptedException e) {
										e.printStackTrace();
									}
								}
								//////// Following code only run the python file which will install , restore
								//////// the DB from 9x to 9y////////
								if (upgradeFrom.contains("9.")) {
									try {
										////// Have to pass all three paths prerequisitePath, entorStdPath, FinalDBPath
										////// to the pyhon script which can setup the Baton/////
										// Create the ProcessBuilder object
										String script_Path = SuiteUtility.accessSuiteUtility().getLocalResourcePath()
												+ File.separator + "batonDump" + File.separator + "pythonScripts"
												+ File.separator + "9x_to_9y" + File.separator + "9xTo9y.py";
										ProcessBuilder pb = new ProcessBuilder(pythonExePath, script_Path,
												pathof_UpgradeFrom_installer_Folder, pathof_UpgradeTo_installer_Folder,
												pathofBaton_DB_To_Restore, machineIP, drive, batonUpgradedFrom,
												pathOfLogs, licensePath, pythonExePath);
										pb.redirectErrorStream(true);
										// Start the process
										Process process = pb.start();
										// Read output
										BufferedReader reader = new BufferedReader(
												new InputStreamReader(process.getInputStream()));
										String line;
										while ((line = reader.readLine()) != null) {
											System.out.println(line);
										}
										int exitCode = process.waitFor();
									} catch (IOException | InterruptedException e) {
										e.printStackTrace();
									}
								}
							}
							BatonTRMObject = new TRM((String) hashmap.get("BROWSER"), (String) hashmap.get("URL"),
									(String) hashmap.get("Version(IP)"), hashmap.get("PRIORITY").toString(),
									hashmap.get("FEATURE").toString(), (ArrayList<String>) hashmap.get("CASE"), logPath,
									suiteName, updateWampServer, language, (String) hashmap.get("UPGRADE_FROM"));

							try {
								BatonTRMObject.runTestcase();
							} catch (Exception e) {
								e.printStackTrace();
							} finally {
								long memoryused = Runtime.getRuntime().freeMemory();
								TLM.accessTLM().addReport("Memory before release ::: " + memoryused, 1);
								TLM.accessTLM().addReport("Running garabage collection at Package level", 1);
								System.gc();

								long memoryleft = Runtime.getRuntime().freeMemory();
								TLM.accessTLM().addReport("Memory Release after a package finished :::: " + memoryleft,
										1);
							}
//							if (mode == 1) {
//								TLM.accessTLM().addReport("[RE-RUN MODE]: RE-RUN mode execution Started .........", 1);
//								ArrayList<String> TC = null;
//								String read_logPath = logPath +"_"+ TRM.edition_Version_Build;
//								try {
//									TC = readOnlyTCInLog(read_logPath, hashmap.get("FEATURE").toString());
//								} catch (IOException e) {
//									e.printStackTrace();
//								}
//								BatonTRMObject = new TRM((String) hashmap.get("BROWSER"), (String) hashmap.get("URL"),
//										(String) hashmap.get("Version(IP)"), hashmap.get("PRIORITY").toString(),
//										hashmap.get("FEATURE").toString(), TC, logPath, suiteName, updateWampServer,
//										language, (String) hashmap.get("UPGRADE_FROM"));
//								try {
//									BatonTRMObject.runTestcase();
//								} catch (Exception e) {
//									e.printStackTrace();
//								} finally {
//									long memoryused = Runtime.getRuntime().freeMemory();
//									TLM.accessTLM().addReport("Memory before release ::: " + memoryused, 1);
//									TLM.accessTLM().addReport("Running garabage collection at Package level", 1);
//									System.gc();
//
//									long memoryleft = Runtime.getRuntime().freeMemory();
//									TLM.accessTLM()
//											.addReport("Memory Release after a package finished :::: " + memoryleft, 1);
//								}
//							}
						}
					}
					if (stopFlag == 1) {
						textField_1.setText("Test run has been Stopped.......");
						stopFlag = 0;
					} else {
						System.out.println("Test Case execution completed......");
						textField_1.setText("Test Case execution completed..........");
					}
					lockFlag = true;
					synchronized (lock) {
						lock.notify(); // ✅ Safe
					}
				}
			}
		}).start();
	}

	public HashMap<Object, Object> readLog(String logPath) throws IOException {
		HashMap<Object, Object> reRunHm = new HashMap<Object, Object>();
		String Url = textField.getText();
		String Browser = runBrowser;
		String versionIp = versionIP;
		if (suiteName.equals("testcaseSuite")) {
			System.out.println(logPath);
			String pattern = "REGR_LOG_(.*).txt";
			File directory = new File(logPath);
			// get all the files from a directory
			File[] fList = directory.listFiles();
			String readLine;
			for (File file : fList) {
				List<String> Testcases = new ArrayList<String>();
				if (file.isFile()) {
					// read log file and get failed data
					String TestCaseID = null;
					BufferedReader br = new BufferedReader(new FileReader(file.getAbsolutePath()));
					while ((readLine = br.readLine()) != null) {
						Pattern linePattern = Pattern
								.compile("EXECUTION STATUS OF TESTCASE ID \\[ (.*)\\ ] : \\[(.*)\\](.*)");
						Matcher matcher = linePattern.matcher(readLine);
						if (matcher.matches()) {
							TestCaseID = matcher.group(1).toString();
							String status = matcher.group(2).toString();
							if (status.equalsIgnoreCase("FAILED") || status.equalsIgnoreCase("EXCEPTION")) {
								Testcases.add(matcher.group(1).toString());
							}
						}
					}
					reRunHm.put("URL", Url);
					reRunHm.put("BROWSER", Browser);
					reRunHm.put("Version(IP)", versionIp);
					reRunHm.put("PRIORITY", 4);
					reRunHm.put("CASE", Testcases);
					// Create a Pattern object
					Pattern r = Pattern.compile(pattern);
					// Now create matcher object.
					Matcher m = r.matcher(file.getName());
					if (m.find()) {
						String feature = null;
						if (m.group(1).contains("__")) {
							feature = m.group(1).split("__")[0];
							reRunHm.put("FEATURE", feature);
						} else {
							reRunHm.put("FEATURE", m.group(1));
						}
					}
					if (Testcases.size() != 0) {
						sequenceModel.addElement(reRunHm);
					}
					reRunHm = new HashMap<Object, Object>();
				}

			}
		}
		return reRunHm;
	}

	public ArrayList<String> readOnlyTCInLog(String logPath, String feature) throws IOException {
		ArrayList<String> Testcases = new ArrayList<String>();
		String Url = textField.getText();
		String Browser = runBrowser;
		String versionIp = versionIP;
		if (suiteName.equals("testcaseSuite")) {
			System.out.println(logPath);
			String pattern = "REGR_LOG_" + feature.toString() + ".txt";
			File directory = new File(logPath);
			// get all the files from a directory
			File[] fList = directory.listFiles();
			String readLine;
			for (File file : fList) {
				// Create a Pattern object
				Pattern r = Pattern.compile(pattern);
				// Now create matcher object.
				Matcher m = r.matcher(file.getName());
				if (m.find()) {
					if (file.isFile()) {
						// read log file and get failed data
						String TestCaseID = null;
						BufferedReader br = new BufferedReader(new FileReader(file.getAbsolutePath()));
						while ((readLine = br.readLine()) != null) {
							Pattern linePattern = Pattern
									.compile("EXECUTION STATUS OF TESTCASE ID \\[ (.*)\\ ] : \\[(.*)\\](.*)");
							Matcher matcher = linePattern.matcher(readLine);
							if (matcher.matches()) {
								TestCaseID = matcher.group(1).toString();
								String status = matcher.group(2).toString();
								if (status.equalsIgnoreCase("FAILED") || status.equalsIgnoreCase("EXCEPTION")) {
									Testcases.add(matcher.group(1).toString());
								}
							}
						}
					}
				}
			}
		}
		return Testcases;
	}

	public List<String> listBatonAvailable(String directoryPath) {
		File directory = new File(directoryPath);

		// Check if the directory exists and is actually a directory
		if (directory.exists() && directory.isDirectory()) {
			return Arrays.stream(directory.listFiles(File::isDirectory)).map(File::getName)
					.collect(Collectors.toList());
		} else {
			System.out.println("Invalid directory path or no folders found!");
			return Arrays.asList(); // return an empty list
		}
	}
}
