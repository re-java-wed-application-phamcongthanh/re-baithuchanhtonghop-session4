<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Quản lý Bàn ăn</title></head>
<body>
<h2>Danh sách Bàn phục vụ</h2>
<c:if test="${not empty error}">
  <p style="color: red;"><b>${error}</b></p>
</c:if>

<form action="/admin/tables" method="GET">
  <label>Lọc sức chứa tối thiểu:</label>
  <input type="number" name="capacity" value="${searchedCapacity}">
  <button type="submit">Tìm</button>
</form>
<hr/>

<table border="1" cellpadding="10">
  <tr>
    <th>ID</th><th>Tên Bàn</th><th>Sức chứa</th><th>Trạng thái</th><th>Hành động</th>
  </tr>
  <c:forEach var="t" items="${tables}">
    <tr>
      <td>${t.id}</td>
      <td><a href="/admin/tables/view/${t.id}">${t.name}</a></td>
      <td>${t.capacity} khách</td>
      <td>${t.occupied ? 'Đang sử dụng' : 'Trống'}</td>
      <td>
        <form action="/admin/tables/status" method="POST" style="display:inline;">
          <input type="hidden" name="id" value="${t.id}">
          <button type="submit">${t.occupied ? 'Trả bàn' : 'Nhận bàn'}</button>
        </form>
        <form action="/admin/tables/delete" method="POST" style="display:inline;">
          <input type="hidden" name="id" value="${t.id}">
          <button type="submit" onclick="return confirm('Xác nhận xóa?');">Xóa</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table>
</body>
</html>