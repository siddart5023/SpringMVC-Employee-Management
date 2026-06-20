<%@page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color:red;text-align:center">Report Page by pagination no::${pageData.getNumber()+1}/${pageData.getTotalPages()}</h1>

<c:choose>
<c:when test="${!empty pageData}">
  <table border="1" bgcolor="cyan" align="center">
  <tr bgcolor="yellow">
  <th>aid</th>
  <th>aname</th>
  <th>addrs</th>
  <th>category</th>
  <th>fee</th>
  <th>Operations</th>
  </tr>
  <c:forEach var="vo" items="${pageData.getContent()}">
  <tr>
  <td>${vo.aid}</td>
  <td>${vo.aname}</td>
  <td>${vo.addrs}</td>
  <td>${vo.category}</td>
  <td>${vo.fee}</td>
  <td><a href="edit?no=${vo.aid}"><img src="images/edit.jpg" width="30" height="30"></a>
      &nbsp;&nbsp;&nbsp;&nbsp;
      <a href="remove?no=${vo.aid}" onclick="return confirm('Do u want to delete ?')"><img src="images/delete.jpg" width="30" height="30">
      </a></td>
  </tr>
  </c:forEach>
  </table>
  <center>
   <c:if test="${!pageData.isFirst()}">
  <a href="page_report?page=0">First</a>
  </c:if>
  &nbsp;&nbsp;
  <c:if test="${pageData.hasNext()}">
  <a href="page_report?page=${pageData.getNumber()+1 }">next</a>
  </c:if>
  &nbsp;&nbsp;
  <c:forEach var="i" begin="0" end="${pageData.getTotalPages()-1}">
  [<a href="page_report?page=${i}">${i+1}</a>]      &nbsp;&nbsp;&nbsp;&nbsp;
  </c:forEach>
 &nbsp;&nbsp;
  <c:if test="${pageData.hasPrevious()}">
  <a href="page_report?page=${pageData.getNumber()-1 }">Previous</a>
  </c:if>
  &nbsp;&nbsp;
  <c:if test="${!pageData.isLast()}">
  <a href="page_report?page=${pageData.getTotalPages()-1 }">Last</a>
  </c:if>
  </center>
</c:when>
<c:otherwise>
<h1 style="color:red;text-align:center">Records not found</h1>
</c:otherwise>
</c:choose>
<br><h1 style="color:green;text-align:center;text-decoration:blink">${resultMsg}</h1>
<br><br>
<h1 style="color:red;text-align:center"><a href="register"><img src="images/add.jpg" width="50" height="50" >Add Actor</a></h1>
<br>
<br>
<h1 style="color:red;text-align:center"><a href="./" ><img src="images/home.jpg" width="80" height="80">Home page</a></h1>

 