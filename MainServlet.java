package com.wipro.book.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.dao.BookDAO;
import com.wipro.book.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator admin=new Administrator();
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("operation");
		if(action.equals("AddBooks")) {
			String result=addBook(request);
			if(result.equals("SUCCESS")) {
				RequestDispatcher rd=request.getRequestDispatcher("Menu.html");
				rd.forward(request, response);
			}
			else if(result.equals("FAILURE")) {
				RequestDispatcher rd=request.getRequestDispatcher("Failure.html");
				rd.forward(request, response);
			}
			else if(result.equals("INVALID")) {
				RequestDispatcher rd=request.getRequestDispatcher("Invalid.html");
				rd.forward(request, response);
			}
			
		
		}
		else if(action.equals("Search")){
			BookBean _book=viewBook(request.getParameter("isbn"));
			if(_book==null) {
				RequestDispatcher rd=request.getRequestDispatcher("Invalid.html");
				rd.forward(request, response);
			}
			else {
				request.setAttribute("bookBean", _book);
				RequestDispatcher rd=request.getRequestDispatcher("view.jsp");
				rd.forward(request, response);
			}
		}
		
	}
	public String addBook(HttpServletRequest request) {
		BookBean book=new BookBean();
		AuthorDAO _adao=new AuthorDAO();
		book.setIsbn(request.getParameter("isbn"));
		book.setBookName(request.getParameter("bookName"));
		book.setBookType(request.getParameter("bookType").charAt(0));
		book.setAuthor(_adao.getAuthor(request.getParameter("authorName")));
		String costStr = request.getParameter("cost");
		System.out.println("Cost = [" + costStr + "]");
		if(costStr == null || costStr.trim().isEmpty()) {
		    return "INVALID";
		}
		book.setCost(Float.parseFloat(costStr));
		String result=admin.addBook(book);		
		return result;
	}
	public BookBean viewBook(String isbn) {
		if(isbn.equals("")) {
			return null;
		}
		return admin.viewBook(isbn);
	}

}
