<%@ page language="java" import="java.util.List,com.demo.beans.Product,com.demo.dao.ProductDao,com.demo.dao.ProductDaoImpl" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
 <%@page import="java.util.ArrayList"%>

<%@page import="com.demo.dao.ProductDaoImpl" %>
<%@page import="com.demo.beans.Product" %>
<html>
<head>

<title>Orders</title>
</head>
<body>

<%
ProductDao daoObj = new ProductDaoImpl();
ArrayList<Product> tempList =daoObj.getProductList() ;
pageContext.setAttribute("plis",tempList);

%>
<h1>Product List</h1>
<br>
<form method="post" action="CalculateShippingCost">
<table border=1>
<tr bgcolor="00FF7F">
			<th><b>Product Id</b></th>
			<th><b>Price</b></th>
			<th><b>Category</b></th>
			<th><b>Quantity</b></th>
			<th><b>Total Price</b></th>
			<th><b>Action</b></th>
		</tr>

<c:forEach items="${plis}" var="product">
		<tr>
			<td>${product.pid}</td>
			<td>${product.pprice }</td>
			<td>${product.category }</td>
			<td><input type="number" name="quantity" ></td>
			<c:set var="qty" value="${param.quantity}"/>
			<td><c:out value="${(product.pprice)*param.qty}"/></td>
			<%-- addProduct/${plis.pid} --%>
			<!-- <td><a href="#">AddProduct</a></td> -->
			<td><input type="checkbox" name="checkedProducts" value=${product.pid }></td>
		</tr>
		</c:forEach>
</table>
<br><br>
<button type="submit" name="btn" onclick="/CalculateShippingCost">Add Products</button>
<input type="submit" value="Calculate Shipping Cost">
</form>

</body>
</html>