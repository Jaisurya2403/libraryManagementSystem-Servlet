package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {
	Connection con=DBUtil.getConnection();
	AuthorDAO a_dao=new AuthorDAO();
	public BookBean fetchBook(String isbn) {
		BookBean book=null;
		try {
			PreparedStatement ps=con.prepareStatement("select * from book_tbl where isbn=?");
			ps.setString(1, isbn);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				book=new BookBean();
				book.setIsbn(rs.getString(1));
				book.setBookName(rs.getString(2));
				book.setBookType(rs.getString(3).charAt(0));
				book.setAuthor(a_dao.getAuthor(rs.getInt(4)));
				book.setCost(rs.getFloat(5));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return book;
	}
	public int createBook(BookBean bookBean) {
		int result=0;
		try {
			PreparedStatement ps=con.prepareStatement("insert into book_tbl values(?,?,?,?,?)");
			ps.setString(1,bookBean.getIsbn());
			ps.setString(2,bookBean.getBookName());
			ps.setString(3,String.valueOf(bookBean.getBookType()));
			ps.setInt(4,bookBean.getAuthor().getAuthorCode());
			ps.setFloat(5,bookBean.getCost());
			result=ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			return result;
		}
		return result;
		
	}

}
