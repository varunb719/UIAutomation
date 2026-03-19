package com.interra.baton.controller;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.SystemColor;

import com.interra.baton.library.sustainableLib.Browser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JFileChooser;
import javax.swing.border.EmptyBorder;

//import org.omg.Messaging.SyncScopeHelper;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.ListCellRenderer;

import javax.swing.AbstractListModel;

public class ReportAnalyzer extends JFrame {
	
	String Path1 = Browser.getBrowserInstance().getQuadPath();
	private JPanel contentPane;
	private JTextField textField;
	private JList list;
	private JList loglist;
	private JCheckBox chckbxNewCheckBox_1;
	private JList list_1;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JCheckBox chckbxNewCheckBox;
	private JComboBox comboBox;
	HashMap<String,String> TRACE = new HashMap<String,String>();
	HashMap<String, HashMap<String,String>> INFO = new HashMap<String, HashMap<String,String>>();
	final DefaultListModel model = new DefaultListModel();
	final DefaultListModel model_1 = new DefaultListModel();
	final DefaultListModel model_2 = new DefaultListModel();
	CheckBoxListener myListener = new CheckBoxListener();
	ArrayList<String> failArr = new ArrayList <String>() ;
	ArrayList<String> exceptionArr = new ArrayList <String>() ;
	CheckBoxFeatureListener myListener_1 = new CheckBoxFeatureListener();
	HashMap <String, String> mapPath = new HashMap <String, String>();
	HashMap <String, ArrayList> mapLog = new HashMap <String, ArrayList>();
	ImageIcon filter = new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/filter.png");
	ImageIcon filter_error = new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/filter_delete.png");
	ImageIcon filter_add = new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/filter_add.png");
	JFileChooser fc = new JFileChooser();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReportAnalyzer frame = new ReportAnalyzer();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ReportAnalyzer() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(120,120, 500, 330);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(200, 211, 216));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		chckbxNewCheckBox = new JCheckBox("          Select Report Module");
		chckbxNewCheckBox.setBounds(13, 60, 212, 25);
		contentPane.add(chckbxNewCheckBox);
		chckbxNewCheckBox.addItemListener(myListener_1);
		
		JCheckBox chckbxNewCheckBox_1 = new JCheckBox("Analyze Rport Module");
		chckbxNewCheckBox_1.setBounds(253, 60, 219, 25);
		contentPane.add(chckbxNewCheckBox_1);
		chckbxNewCheckBox_1.addItemListener(myListener);
		
		JLabel lblNewLabel = new JLabel("                                                   Register Log Folder   ");
		lblNewLabel.setBackground(Color.blue);
		lblNewLabel.setBounds(12, 30, 444, 24);
		contentPane.add(lblNewLabel);
		
		

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(11, 85, 214, 178);//.setBounds(1, 25, 203, 152);
		
		contentPane.add(scrollPane_1);
		
		list = new JList(model);		
		scrollPane_1.setViewportView(list);
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(250, 85, 224, 178);
		contentPane.add(scrollPane);
		
		list_1 = new JList(model_1);		
		scrollPane.setViewportView(list_1);

		
		lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/folder.png"));
		lblNewLabel_1.addMouseListener(new SearchListener("open"));
		lblNewLabel_1.setBounds(10, 0, 32, 32);
		contentPane.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(filter);
		lblNewLabel_2.addMouseListener(new SearchListener("log"));
		lblNewLabel_2.setBounds(41, 0, 46, 32);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/zoomer.png"));
		lblNewLabel_3.addMouseListener(new SearchListener("zoom"));
		lblNewLabel_3.setBounds(77, 0, 46, 32);
		contentPane.add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setBackground(SystemColor.activeCaption);
		textField.setBounds(10, 265, 470, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
	}
	public class SearchListener implements MouseListener{
		private String text;
		public SearchListener(String text){
			this.text = text;
		}
		@SuppressWarnings("deprecation")
		@Override
		 public void mouseClicked(MouseEvent e){			
			model.clear();
			if(text.equals("open")){				
				fc.setCurrentDirectory(new File(System.getProperty("user.dir")+"\\src\\com\\interra\\baton_automation\\log_area"));
				fc.setDialogTitle("Fail LOG");
				fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
				fc.setAcceptAllFileFilterUsed(false);

			    if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			      File FillePath = fc.getSelectedFile();
			      final File listDir[] = FillePath.listFiles();
			      for (int i = 0, n = listDir.length; i < n; i++) {
			    	  Pattern pattern = Pattern.compile("(.*).txt");
			    	  Matcher matcher = pattern.matcher(listDir[i].getName());
			    	  if(matcher.matches()){
			    		  model.addElement(matcher.group(1).toString());
			    		  mapPath.put(matcher.group(1).toString(), listDir[i].getAbsolutePath());
			    		  chckbxNewCheckBox.setSelected(true);
			    		  if(chckbxNewCheckBox.isSelected()){
			    			  list.enable(true);
			    		  }
			    		  else{
			    			  list.enable(false);
			    		  }
			    			  
			    	  }
			        }			      
			    } else {
			      System.out.println("No Selection ");
			    }
				}
			if(text.equals("log")){				
				model_1.clear();
				if(lblNewLabel_2.getIcon().equals(filter)){
					lblNewLabel_2.setIcon(filter_error);
					
					for(int index=0; index<mapLog.get("FAILED").size(); index++){	            	
		            	model_1.addElement(mapLog.get("FAILED").get(index));
		            }
				}
				else if(lblNewLabel_2.getIcon().equals(filter_error)){
					lblNewLabel_2.setIcon(filter_add);
					for(int index=0; index<mapLog.get("PASSED").size(); index++){	            	
		            	model_1.addElement(mapLog.get("PASSED").get(index));
		            }
				}
				else if(lblNewLabel_2.getIcon().equals(filter_add)){
					lblNewLabel_2.setIcon(filter);
					for(int index=0; index<mapLog.get("TOTAL").size(); index++){	            	
		            	model_1.addElement(mapLog.get("TOTAL").get(index));
		            }
				}
			 }
		   if(text.equals("zoom")){
			   
			   EventQueue.invokeLater(new Runnable() {
					public void run() {
						try {
							DetailedLog frame = new DetailedLog();
							frame.setVisible(true);
							frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				});
		   }		  
		}
				
		
		@Override
		public void mouseEntered(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
	}
	class CheckBoxFeatureListener implements ItemListener {
        public void itemStateChanged(ItemEvent e) { 
        	
        	if (e.getStateChange() == ItemEvent.DESELECTED)  {
        		list.setEnabled(false);        		
        	}
        	try{
        	if (e.getStateChange() == ItemEvent.SELECTED) {
        		list.setEnabled(true);        		
        	}
        	}
        	catch(Exception e1){
        		JOptionPane.showMessageDialog(null, "Please select Feature before.");
        	}        		   	        	
        }
	}
	class CheckBoxListener implements ItemListener {
        public void itemStateChanged(ItemEvent e) { 
        	
        	if (e.getStateChange() == ItemEvent.DESELECTED)  {
        		chckbxNewCheckBox.setSelected(true);
        		chckbxNewCheckBox.setEnabled(true);
        		list.setEnabled(true);        		
        		list_1.setModel(new DefaultListModel());
        	}
        	try{
        	if (e.getStateChange() == ItemEvent.SELECTED) {
        		chckbxNewCheckBox.setEnabled(false);
        		model_1.clear();
        		logParser l = new logParser();
        		l.log();
        		list_1.setModel(model_1);
        		
        	}
        	}
        	catch(Exception e1){
        		JOptionPane.showMessageDialog(null, "Please select Feature before.");
        	}        		   	        	
        }
	}
	class logParser{
		public String log(){
			System.out.println(mapPath.get(list.getSelectedValue().toString()));
			HashMap<String,String> STATUS = new HashMap<String,String>();
			HashMap<String,String> INFOinternal = new HashMap<String,String>();			
			ArrayList<String> failLog = new ArrayList <String>();
			ArrayList<String> passLog = new ArrayList <String>();
			ArrayList<String> Log = new ArrayList <String>();
			try {
				String log = "";
	            String readLine;
	            String line = null;
	            int TraceFlag = 0;
	            String TestCaseID = null;
	            BufferedReader br = new BufferedReader(new FileReader(mapPath.get(list.getSelectedValue().toString())));	            
	            while((readLine = br.readLine()) != null){
	            	Pattern pattern = Pattern.compile("EXECUTION STATUS OF TESTCASE ID \\[ (.*)\\ ] : \\[(.*)\\](.*)");		            									   
		    	    Matcher matcher = pattern.matcher(readLine);		    	    
		    	    if(matcher.matches()){		    		    	    			    	    	
		    	    	TestCaseID = matcher.group(1).toString();
		    	    	String status = matcher.group(2).toString();
		    	    	if(status.equalsIgnoreCase("FAILED")){
		    	    		failLog.add(matcher.group(1).toString());
		    	    	}
		    	    	else{
		    	    		passLog.add(matcher.group(1).toString());
		    	    	}
		    	    	STATUS.put(TestCaseID, status);
		    	    	line = "";
		    	    	TraceFlag = 0;
		    	    	continue;
		    	    }
		    	    if(TraceFlag == 0){
		    	    	// get Info for test case # 		    	    	
		    	    	Pattern pattern1 = Pattern.compile("[\\s]*(\\S*)[\\s]*:[\\s]*(.*)$");
		    	    	Matcher matcher1 = pattern1.matcher(readLine);		    	    	
		    	    	if (matcher1.matches()){                    		                	
		                	INFOinternal.put(matcher1.group(1),matcher1.group(2)+"\n");		                	
		                }
		                INFO.put(TestCaseID, INFOinternal);
		    	    }
		    	    else{
		    	    	line += readLine + "\n";
		    	    	TRACE.put(TestCaseID, line);		    	    	
		    	    }		    	    
	    	    	Pattern pattern2 = Pattern.compile("[\\s]*STACK TRACE");
	    	    	Matcher matcher2 = pattern2.matcher(readLine);
		    	    if(matcher2.matches()){
		    	    	TraceFlag = 1;
		    	    	}		    	    		    	   		            
	            	}
	            System.out.println("This Info :::"+INFO);
	            br.close();	                	       
	            mapLog.put("FAILED", failLog);
	            mapLog.put("PASSED", passLog);
	            Log.addAll(passLog);
	            Log.addAll(failLog);
	            mapLog.put("TOTAL", Log);
	            for(int index=0; index<Log.size(); index++){	            	
	            	model_1.addElement(Log.get(index));
	            }
	            System.out.println(mapLog);
	            chckbxNewCheckBox.setSelected(false);
	            list.setEnabled(false); 	            
	            textField.setText("MODILE : ["+list.getSelectedValue().toString()+"]     TOTAL : ["+Log.size()+"]     FAILED : ["+ failLog.size() +"]     PASSED : ["+passLog.size()+"]");
	            textField.setFont(new Font("Verdana", Font.PLAIN, 10));
	            textField.setForeground(Color.blue);
			}	          
	        catch (IOException e) {}
			return list.getSelectedValue().toString();
		}
	}
	class DetailedLog extends JFrame{
		int currIndex = -1;
		public DetailedLog(){	
						
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			setBounds(200, 200, 939, 757);
			getContentPane().setLayout(null);
			
			JLabel lblNewLabel = new JLabel("TestCase ID ");
			lblNewLabel.setBounds(199, 40, 104, 17);
			getContentPane().add(lblNewLabel);
			
			comboBox = new JComboBox();
			
			comboBox.setModel(new DefaultComboBoxModel(list_1.getSelectedValues()));
			comboBox.setBounds(290, 38, 160, 20);
			comboBox.addActionListener(new combolistner());
			getContentPane().add(comboBox);
			
			JLabel lblNewLabel_1 = new JLabel("");
			lblNewLabel_1.setIcon(new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/back.png"));
			lblNewLabel_1.addMouseListener(new ForwardListner("Backward", this.currIndex));
			lblNewLabel_1.setBounds(450, 11, 64, 64);
			getContentPane().add(lblNewLabel_1);
			
			JLabel lblNewLabel_2 = new JLabel("");
			lblNewLabel_2.setIcon(new ImageIcon(Path1+"/AutomatedBatonSuite/src/com/interra/baton_automation/ICONS/forward.png"));
			lblNewLabel_2.addMouseListener(new ForwardListner("Forward", this.currIndex));
			lblNewLabel_2.setBounds(505, 11, 64, 64);
			getContentPane().add(lblNewLabel_2);
			
			
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(21, 86, 892, 622);
			getContentPane().add(scrollPane);
			
			loglist = new JList(model_2);
			
			loglist.setBackground(SystemColor.inactiveCaption);
			loglist.setFont(new Font("Verdana", Font.PLAIN, 11));
			scrollPane.setViewportView(loglist);
			
			
			//Default opening
			String traceMsg = TRACE.get(comboBox.getSelectedItem().toString());
			System.out.println("traceMsg : "+traceMsg); 
			try{
				HashMap<String,String> info = INFO.get(comboBox.getSelectedItem().toString());						
				String msgInfo = info.toString();			
				msgInfo = msgInfo.replace("{","");
				msgInfo = msgInfo.replace("}","");
				msgInfo = msgInfo.replace(", ","");
				System.out.println("After :::::"+msgInfo);
				String msg = msgInfo+"\n\n -----STACK TRACE----- \n"+traceMsg;
				String[] lineList = msg.split("\\n");
				Pattern failpattern = Pattern.compile("(.*)\\[(.*)FAIL\\](.*)");
				Pattern exception = Pattern.compile("(.*)Exception(.*)");
				Matcher failmatcher = null;
				String line = null;
				Matcher exceptionmatcher = null;
				for(int i = 0; i < lineList.length; ++i){
					line = lineList[i];
					failmatcher = failpattern.matcher(line);
					exceptionmatcher = exception.matcher(line);
					if(exceptionmatcher.matches()){									
						exceptionArr.add(line);
					}
					if(failmatcher.matches()){
						failArr.add(line);
					}
					model_2.addElement(line);
				}
			}
			catch(Exception e1) {				
				JOptionPane.showMessageDialog(null, "This testcases has been passed successfully.");
				model_2.clear();
				model_2.addElement("TEST ID = "+comboBox.getSelectedItem().toString());
				
	        }
		}
	}
	public class combolistner implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			model_2.clear();
			System.out.println(comboBox.getSelectedItem().toString());
			String traceMsg = TRACE.get(comboBox.getSelectedItem().toString());
			HashMap<String,String> info = INFO.get(comboBox.getSelectedItem().toString());
			String msgInfo = info.toString();
			System.out.println("befor ::::"+msgInfo);
			msgInfo = msgInfo.replace("{","");
			msgInfo = msgInfo.replace("}","");
			msgInfo = msgInfo.replace(", ","");
			System.out.println("After :::::"+msgInfo);
			String msg = msgInfo+"\n\n -----STACK TRACE----- \n"+traceMsg;
			String[] lineList = msg.split("\\n");
			Pattern failpattern = Pattern.compile("(.*)\\[(.*)FAIL\\](.*)");
			Pattern exception = Pattern.compile("(.*)Exception(.*)");
			Matcher failmatcher = null;
			String line = null;
			Matcher exceptionmatcher = null;
			for(int i = 0; i < lineList.length; ++i){
				line = lineList[i];
				failmatcher = failpattern.matcher(line);
				exceptionmatcher = exception.matcher(line);
				if(exceptionmatcher.matches()){									
					exceptionArr.add(line);
				}
				if(failmatcher.matches()){
					failArr.add(line);
				}
				model_2.addElement(line);
			}
			loglist.setCellRenderer(new MyListRenderer());		
		}		
	}


	private class MyListRenderer extends DefaultListCellRenderer 
    {  	     
		boolean failerror;
		int index;
		MyListRenderer(){
			this.failerror = false;
		}
		MyListRenderer(boolean failerror, int index){
			this.index = index;
			this.failerror = failerror;
		}
        public Component getListCellRendererComponent( JList list,  
                Object value, int index, boolean isSelected,  
                boolean cellHasFocus )  
        {  
            super.getListCellRendererComponent( list, value, index,  
                    isSelected, cellHasFocus );  
            if( exceptionArr.contains( value ) )  
            {  
                setForeground( Color.blue );  
            } 
            if(this.failerror) {
            	if( failArr.get(this.index).equals(value)) 
	            {  
	                setForeground( Color.red );  
	            } 	            
            }
            return( this );  
        }  
    }  
	private class ForwardListner implements MouseListener{
		private String text;	
		private int index;
		int changeIndex;
		public ForwardListner(String text, int index) {
			// TODO Auto-generated constructor stub
			this.text = text;
			this.index = index;
		}

		@Override
		 public void mouseClicked(MouseEvent e){	
			
			if(this.text.equals("Forward")){
				if(this.index < failArr.size() - 1) {
					this.index++;
					changeIndex = this.index;
					loglist.setCellRenderer(new MyListRenderer(true, this.index));
					System.out.println("changeIndex ::"+changeIndex);
				}
			}
			
			else if(this.text.equals("Backward")){
				changeIndex = failArr.size() - 1;
				if(changeIndex > -1) {					
					changeIndex--;
					
					loglist.setCellRenderer(new MyListRenderer(true, changeIndex));
				}
			}
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
	}

}
