package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.dao.BookDAO;

public class Administrator {
BookDAO book=new BookDAO();
AuthorDAO author=new AuthorDAO();
public String addBook(BookBean bookBean) {
	if(bookBean!=null && !bookBean.getBookName().isEmpty() && !bookBean.getIsbn().isEmpty() 
			&& bookBean.getBookType()!=' ' && (bookBean.getBookType()=='T' || bookBean.getBookType()=='G')
			&& bookBean.getCost()!=0 && !bookBean.getAuthor().getAuthorName().isEmpty()) {
		int result=book.createBook(bookBean);
		if(result==1) {
			return "SUCCESS";
		}
		else {
			return "FAILURE";
		}
	}else {
		return "INVALID";
	}
}
public BookBean viewBook(String isbn) {
	if(isbn==null) {
		return null;
	}
	BookBean _book=book.fetchBook(isbn);
	return _book;
	
}

}
