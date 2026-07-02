<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.wipro.book.bean.BookBean" %>
    <% BookBean book=(BookBean)request.getAttribute("bookBean");%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%if(book!=null){ %>
<table border="1">
<tr>
<th>ISBN</th>
<th>Book Name</th>
<th>Book Type</th>
<th>Author</th>
<th>Cost</th>
</tr>
<tr>
    <td><%= book.getIsbn() %></td>
    <td><%= book.getBookName() %></td>
    <td><%= book.getBookType() %></td>
    <td><%= book.getAuthor().getAuthorName() %></td>
    <td><%= book.getCost() %></td>
</tr>
</table>
<%
}else{
%>
<h3>Book not found</h3>
<%
}
%>

</body>
</html>