package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.Cell;

public class ModuleExcel {

	public ModuleExcel(File file) {
		try {
			this.curFile = file;
			this.locFile = new FileInputStream(file);
			// this.workbook = new HSSFWorkbook(this.locFile);
			this.workbook = new HSSFWorkbook();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.arrCell = new ArrayList<String>();
	}

	public final ArrayList<String> getListOfSheetNamesFromWorkbook() {
		int sheetCount = 0;
		ArrayList<String> listOfSheetNames = new ArrayList<String>();
		while (sheetCount < this.workbook.getNumberOfSheets()) {
			listOfSheetNames.add(this.workbook.getSheetName(sheetCount));
			sheetCount = sheetCount + 1;
		}
		return listOfSheetNames;
	}

	public final int getNumberOfSheetNamesFromWorkbook() {
		int sheetCount = 0;
		ArrayList<String> listOfSheetNames = new ArrayList<String>();
		while (sheetCount < this.workbook.getNumberOfSheets()) {
			sheetCount = sheetCount + 1;
		}
		return sheetCount;
	}

	public final HSSFSheet createSheetInstance(String sheetName) {
		// this.arrCell.clear();
		HSSFSheet sheet = this.workbook.createSheet(sheetName);
		// return this.workbook.getSheet(sheetName);
		return sheet;
	}

	public final HSSFSheet createSheetInstance() {
		// this.arrCell.clear();
		HSSFSheet sheet = this.workbook.createSheet();
		// return this.workbook.getSheet(sheetName);
		return sheet;
	}

	public final int getStartRowCount(HSSFSheet unitSheet) {
		return unitSheet.getFirstRowNum();
	}

	public final int getEndRowCount(HSSFSheet unitSheet) {
		/*
		 * For Baton it has been started from index 2,so addition has been done,to
		 * nullify the effect. It can be changed further.
		 */
		return unitSheet.getLastRowNum() + unitSheet.getFirstRowNum();
	}

	public final short getTotalColNumber(HSSFSheet unitSheet, int countRow) {
		if (unitSheet.getRow(countRow) != null)
			return unitSheet.getRow(countRow).getLastCellNum();
		return -1;

	}

	public final HSSFCell getCellInstance(HSSFSheet unitSheet, int row, int col) {
		if (unitSheet.getRow(row) != null) {
			return unitSheet.getRow(row).getCell(col);
		}
		return null;
	}

	public final String readCellTextOfExcel(HSSFCell cell) {
		String retString = null;
		if (cell != null) {
			switch (cell.getCellType()) {
			case NUMERIC:
				retString = String.valueOf(cell.getNumericCellValue());
				if (!this.arrCell.contains(retString)) {
					this.arrCell.add(retString);
				}
				break;

			case STRING:
				retString = cell.getStringCellValue();
				if (!this.arrCell.contains(retString)) {
					this.arrCell.add(retString);
				}
				break;

			case BLANK:
				// DO SOMETHING
				break;

			case BOOLEAN:
				retString = String.valueOf(cell.getBooleanCellValue());
				if (!this.arrCell.contains(retString)) {
					this.arrCell.add(retString);
				}
				break;

			case ERROR:
				retString = "ERROR_" + cell.getErrorCellValue();
				break;

			case FORMULA:
				// Evaluate the formula if you need the computed value
				retString = cell.getCellFormula();
				break;

			default:
				break;
			}
			return retString;
		}
		return null;
	}

	public void dumpData(HSSFSheet sh, int rowIdx, int colIdx, String cellText) {

		try {
			if (sh.getRow(rowIdx) == null) {
				sh.createRow(rowIdx);
			}

			HSSFRow row = sh.getRow(rowIdx);
			Cell cell = row.createCell(colIdx);
			cell.setCellValue(cellText);
		} catch (Exception e) {

		}

	}

	// final void closeExcel(HSSFWorkbook wb, File handleExcel) {
	public final void closeExcel() {
		FileOutputStream outFile;
		try {
			outFile = new FileOutputStream(this.curFile);
			this.workbook.write(outFile);
			outFile.flush();
			outFile.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public final void closeExcel(HSSFWorkbook wb, File handleExcel) {
		FileOutputStream outFile;
		try {
			outFile = new FileOutputStream(handleExcel);
			wb.write(outFile);
			outFile.flush();
			outFile.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public final ArrayList<String> getArrayOfCell() {
		return this.arrCell;
	}

	public final int getFontColourID(HSSFCell cell) {
		if (cell != null) {
			return cell.getCellStyle().getFont(this.workbook).getColor();
		}
		return -1;
	}

	public final int getCellRowVal(HSSFCell cell) {
		if (cell != null)
			return cell.getRowIndex();
		return -1;
	}

	public final int getCellColVal(HSSFCell cell) {
		if (cell != null)
			return cell.getColumnIndex();
		return -1;
	}

	private ArrayList<String> arrReleaseCell = null;
	private FileInputStream locFile = null;
	private File curFile = null;

	// golden class
	// private Golden objGolden = null;

	// release class
	// private Release objRelease = null;

	HSSFWorkbook workbook = null;
	ArrayList<String> arrCell = null;
}
