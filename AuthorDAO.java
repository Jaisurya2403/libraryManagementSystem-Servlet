package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	Connection con=DBUtil.getConnection();
	public AuthorBean getAuthor(int authorCode) {
		AuthorBean author=null;
		try {
			PreparedStatement ps=con.prepareStatement("select * from author_tbl where author_code=?");
			ps.setInt(1, authorCode);
			ResultSet rs=ps.executeQuery();
			author=new AuthorBean();
			if(rs.next()) {
				author.setAuthorCode(rs.getInt(1));
				author.setAuthorName(rs.getString(2));
				author.setContactNo(rs.getLong(3));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return author;
	}
	public AuthorBean getAuthor(String authorName) {
		AuthorBean author=null;
		try {
			PreparedStatement ps=con.prepareStatement("select * from author_tbl where author_name=?");
			ps.setString(1, authorName);
			author=new AuthorBean();
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				author.setAuthorCode(rs.getInt(1));
				author.setAuthorName(rs.getString(2));
				author.setContactNo(rs.getLong(3));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return author;
	}

}
