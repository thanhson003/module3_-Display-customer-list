<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Danh sách khách hàng</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="container">
  <h2>Danh sách khách hàng</h2>

  <table class="customer-table">
    <thead>
    <tr>
      <th class="col-name">Tên</th>
      <th class="col-dob">Ngày sinh</th>
      <th class="col-addr">Địa chỉ</th>
      <th class="col-img">Ảnh</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="customer" items="${customers}">
      <tr>
        <td><c:out value="${customer.name}"/></td>
        <td><c:out value="${customer.dob}"/></td>
        <td><c:out value="${customer.address}"/></td>
        <td class="col-img">
          <img src="${pageContext.request.contextPath}/${customer.imagePath}" alt="${customer.name}" class="customer-img">
        </td>
      </tr>
    </c:forEach>
    </tbody>
  </table>
</div>

</body>
</html>