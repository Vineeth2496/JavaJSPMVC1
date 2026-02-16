package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class DAO {
	public static Connection myCon() {
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/nnrg", "root", "vine96");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public static int insert(Data d) {
		int res=0;
		try {
			Connection con=DAO.myCon();
			PreparedStatement pst=con.prepareStatement("insert into javajspmvc values(?,?,?,?,?,?)");
			pst.setLong(1, d.getUserId());
			pst.setString(2, d.getPassword());
			pst.setString(3, d.getFullName());
			pst.setString(4, d.getEmail());
			pst.setString(5, d.getCountry());
			pst.setString(6, d.getGender());
			
			res=pst.executeUpdate();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public static List validate(Data d) {
		List li=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			RowSetFactory rsf=RowSetProvider.newFactory();
			JdbcRowSet jrs=rsf.createJdbcRowSet();
			jrs.setUrl("jdbc:mysql://localhost:3306/nnrg");
			jrs.setUsername("root");
			jrs.setPassword("vine96");
			jrs.setCommand("select userid, password from javajspmvc where userid=?");
			jrs.setLong(1, d.getUserId());
			jrs.execute();			
			
			while(jrs.next()) {
				li.add( jrs.getLong("userid"));
				li.add( jrs.getString("password"));
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return li;
	
	}
	
	public static List<Data> fetch(Data d){
		List<Data> li=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			RowSetFactory rsf=RowSetProvider.newFactory();
			JdbcRowSet jrs=rsf.createJdbcRowSet();
			jrs.setUrl("jdbc:mysql://localhost:3306/nnrg");
			jrs.setUsername("root");
			jrs.setPassword("vine96");
			jrs.setCommand("select * from javajspmvc where userid=?");
			jrs.setLong(1, d.getUserId());
			jrs.execute();
			
			Data d2=new Data();
			
			while(jrs.next()) {
				d2.setUserId(jrs.getLong("userid"));
				d2.setPassword(jrs.getString("password"));
				d2.setFullName(jrs.getString("fullname"));
				d2.setEmail(jrs.getString("email"));
				d2.setCountry(jrs.getString("country"));
				d2.setGender(jrs.getString("gender"));
				li.add(d2);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return li;
	} 
	
	public static int update(Data d) {
		int res=0;
		try {
			Connection con=DAO.myCon();
			String query1="update javajspmvc set password=?, fullname=?, email=?,"
					+ "country=?, gender=? where userid=?";
			PreparedStatement pst=con.prepareStatement(query1);
			pst.setString(1, d.getPassword());
			pst.setString(2, d.getFullName());
			pst.setString(3, d.getEmail());
			pst.setString(4, d.getCountry());
			pst.setString(5, d.getGender());
			pst.setLong(6, d.getUserId());
			
			res=pst.executeUpdate();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	
}
