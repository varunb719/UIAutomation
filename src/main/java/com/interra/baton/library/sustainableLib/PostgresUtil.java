package com.interra.baton.library.sustainableLib;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Configuration;

public class PostgresUtil {
	// Local Variables Declaration
	private String url;
	private String username;
	private String password;
	private Connection conn;
	private static PostgresUtil objPostgresUtil = null;

	private PostgresUtil() {
		String machineIP = Configuration.accessConfiguration().get_DB_IP();
		String port = Configuration.accessConfiguration().get_DB_PORT();
		this.url = "jdbc:postgresql://" + machineIP + ":" + port + "/baton";
		this.username = Configuration.accessConfiguration().get_DB_USERNAME();
		this.password = Configuration.accessConfiguration().get_DB_PASSWORD();
		connect();
	}

	public static PostgresUtil accessPostgresUtil() {
		if (objPostgresUtil == null) {
			synchronized (Checkers.class) {
				if (objPostgresUtil == null) {
					objPostgresUtil = new PostgresUtil();
				}
			}
		}
		return objPostgresUtil;
	}

	/** Connect to the PostgreSQL database */
	public void connect() {
		try {
			// Load driver (optional for modern JDBC)
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(url, username, password);
			TLM.accessTLM().addReport("Postgres JDBC Driver found and connected successfully.", 1, "EQ", 1, 1);
		} catch (ClassNotFoundException e) {
			System.out.println("Postgres JDBC Driver not found.");
			TLM.accessTLM().addReport("Postgres JDBC Driver not found.", 1, "EX", 1, 0);
		} catch (SQLException e) {
			System.err.println("Failed to connect to database: " + e.getMessage());
			TLM.accessTLM().addReport("Failed to connect to database: " + e.getMessage(), 1, "EX", 1, 0);
		}
	}
	
	/**Get List of Tables in DB*/
	public ArrayList<String> getTableList() {
		ArrayList<String> TableList = new ArrayList<>();
		try {
	        DatabaseMetaData meta = conn.getMetaData();
	
	        // Get tables - filter by schema "public"
	        try (ResultSet tables = meta.getTables(null, "public", "%", new String[]{"TABLE"})) {
	            while (tables.next()) {
	                String tableName = tables.getString("TABLE_NAME");
	                TableList.add(tableName);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		return TableList;
	}

	/**
	 * Retrieves all rows from the specified database table.
	 * <p>
	 * This method queries the database to select all columns and rows from the
	 * provided {@code tableName}. Each row is represented as a {@code List<Object>}
	 * containing values in column order as defined by the table schema. The method
	 * returns a list where each entry corresponds to a table row.
	 * </p>
	 *
	 * @param tableName the name of the table from which to fetch all rows (e.g.,
	 *                  "tasks_task")
	 * @return a {@code List<List<Object>>} where each inner list represents a table
	 *         row with column values; if the table is empty, an empty list is
	 *         returned
	 * @SQLException if a database access error occurs, or the SQL query execution
	 *               fails
	 */
	public List<List<Object>> fetchAllRows(String tableName) {
		List<List<Object>> rows = new ArrayList<>();
		String sql = "SELECT * FROM " + tableName;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
			int cols = rs.getMetaData().getColumnCount();
			while (rs.next()) {
				List<Object> row = new ArrayList<>();
				for (int i = 1; i <= cols; i++) {
					row.add(rs.getObject(i));
				}
				rows.add(row);
			}
		} catch (SQLException e) {
			System.err.println("Error fetching all rows: " + e.getMessage());
			TLM.accessTLM().addReport("Error fetching all rows: " + e.getMessage(), 1, "EX", 1, 0);
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
			} catch (SQLException e) {
				System.err.println("Failed to close resources: " + e.getMessage());
				TLM.accessTLM().addReport("Failed to close resources: " + e.getMessage(), 1, "EX", 1, 0);
			}
		}
		return rows;
	}

	/**
	 * Fetches all values from the specified column in the given table.
	 * <p>
	 * This method executes a SQL query that selects all entries from
	 * {@code columnName} in the {@code tableName} table. The returned list contains
	 * the values in the order they appear in the database.
	 * </p>
	 * 
	 * @param tableName  the name of the database table from which to fetch the
	 *                   column values (e.g., "tasks_task")
	 * @param columnName the name of the column whose values are to be retrieved
	 *                   (e.g., "priority")
	 * @return a {@code List<Object>} containing all values for the specified
	 *         column; each element corresponds to one row's column value
	 * @SQLException if a database access error occurs, or the SQL query fails
	 */
	public List<Object> fetchColumn(String tableName, String columnName) {
		List<Object> values = new ArrayList<>();
		String sql = "SELECT " + columnName + " FROM " + tableName;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				values.add(rs.getObject(1));
			}
		} catch (SQLException e) {
			System.err.println("Error fetching column values: " + e.getMessage());
			TLM.accessTLM().addReport("Error fetching column values: " + e.getMessage(), 1, "EX", 1, 0);
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
			} catch (SQLException e) {
				System.err.println("Failed to close resources: " + e.getMessage());
				TLM.accessTLM().addReport("Failed to close resources: " + e.getMessage(), 1, "EX", 1, 0);
			}
		}
		return values;
	}

	/** Fetch a row */
	/**
	 * Retrieves a row from the specified table using the given primary key.
	 * <p>
	 * This method executes a SQL query to fetch all columns for the row where
	 * {@code idColumn} matches the provided {@code idValue}. The method is suitable
	 * when the primary key is of type {@code String}, such as
	 * {@code character varying} or {@code varchar}.
	 * </p>
	 *
	 * @param tableName the name of the database table (e.g., "tasks_deletedtask")
	 * @param idColumn  the primary key column name (e.g., "task_id")
	 * @param idValue   the primary key value to search for (use String for varchar
	 *                  columns)
	 * @return a {@code List<Object>} containing the row's column values (ordered by
	 *         table definition), or {@code null} if no matching row is found
	 * @SQLException if a database access error occurs
	 */
	public List<Object> fetchRowById(String tableName, String idColumn, String idValue) {
		List<Object> row = null;
		String sql = "SELECT * FROM " + tableName + " WHERE " + idColumn + " = ?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, idValue);
			rs = pstmt.executeQuery();
			int cols = rs.getMetaData().getColumnCount();
			if (rs.next()) {
				row = new ArrayList<>();
				for (int i = 1; i <= cols; i++) {
					row.add(rs.getObject(i));
				}
			}
		} catch (SQLException e) {
			System.err.println("Error fetching row by ID: " + e.getMessage());
			TLM.accessTLM().addReport("Error fetching row by ID: " + e.getMessage(), 1, "EX", 1, 0);
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
			} catch (SQLException e) {
				System.err.println("Failed to close resources: " + e.getMessage());
				TLM.accessTLM().addReport("Failed to close resources: " + e.getMessage(), 1, "EX", 1, 0);
			}
		}
		return row;
	}

	/**
	 * Fetches all values from the given column in the specified table.
	 *
	 * @param tableName  the name of the table (e.g., "testplans_testplan")
	 * @param columnName the column to get values from (e.g., "name")
	 * @return a List<Object> of all the values in the specified column
	 * @throws SQLException if a database access error occurs
	 */
	public List<Object> fetchAllColumnValues(String tableName, String columnName) {
	    Statement stmt = null;
	    ResultSet rs = null;
	    List<Object> values = new ArrayList<>();
	    String sql = "SELECT " + columnName + " FROM " + tableName;
	    try {
	        stmt = conn.createStatement();
	        rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            values.add(rs.getObject(1)); // returns as Object, can be cast to String, Integer, etc. as needed
	        }
	    } catch (SQLException e) {
	        System.err.println("Error fetching column values: " + e.getMessage());
	        TLM.accessTLM().addReport("Error fetching column values: " + e.getMessage(), 1, "EX", 1, 0);
	    } finally {
	        try {
	            if (rs != null)
	                rs.close();
	            if (stmt != null)
	                stmt.close();
	        } catch (SQLException e) {
	            System.err.println("Failed to close resources: " + e.getMessage());
	            TLM.accessTLM().addReport("Failed to close resources: " + e.getMessage(), 1, "EX", 1, 0);
	        }
	    }
	    return values;
	}


	/**
	 * Executes the specified SQL query and returns all rows and columns from the result set.
	 * Each row is represented as a List<Object> (one entry per column), and all rows are collected
	 * in a List<List<Object>>.
	 *	
	 * 	@param sql the SQL query to execute (e.g., "SELECT * FROM myT and "delete")
	 * 	@return a List of rows, with each row being a List<Object> of column values
	 * 	@SQLException if a database access error occurs or the query is invalid
	 */
	public Object runQuery(String sql) {
		sql = sql.trim();
		boolean isSelect = sql.toLowerCase().startsWith("select");
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = conn.createStatement();
			if (isSelect) {
				List<List<Object>> results = new ArrayList<>();
				rs = stmt.executeQuery(sql);
				int cols = rs.getMetaData().getColumnCount();
				while (rs.next()) {
					List<Object> row = new ArrayList<>();
					for (int i = 1; i <= cols; i++) {
						row.add(rs.getObject(i));
					}
					results.add(row);
				}
				return results;
			} else {
				int affectedRows = stmt.executeUpdate(sql);
				return affectedRows;
			}
		} catch (SQLException e) {
			System.err.println("Error running query: " + e.getMessage());
			TLM.accessTLM().addReport("Error running query: " + e.getMessage(), 1, "EX", 1, 0);
			return null; // or throw RuntimeException if preferred
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
			} catch (SQLException e) {
				System.err.println("Failed to close resources: " + e.getMessage());
				TLM.accessTLM().addReport("Error running query: " + e.getMessage(), 1, "EX", 1, 0);
			}
		}
	}

	/**
	 * Closes the active connection to the PostgreSQL database.
	 * <p>
	 * This method explicitly closes the underlying {@code Connection} object,
	 * releasing all associated database and JDBC resources. If the connection is
	 * already closed, calling this method has no effect. <br>
	 * It is recommended to close the connection when all database operations are
	 * complete to prevent resource leaks.
	 * </p>
	 *
	 * @SQLException if a database access error occurs during the closing
	 *                      process
	 */
	public void close_Connection() {
		if (conn != null) {
			try {
				if (!conn.isClosed()) {
					conn.close();
				}
			} catch (SQLException e) {
				System.err.println("Error closing connection: " + e.getMessage());
				TLM.accessTLM().addReport("Error closing connection: " + e.getMessage(), 1, "EX", 1, 0);
			}
		}
	}

}
