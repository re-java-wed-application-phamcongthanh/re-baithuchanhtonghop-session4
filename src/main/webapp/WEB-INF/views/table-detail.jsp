<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<body>
<h2>Chi tiết bàn: ${table.name}</h2>
<ul>
    <li>ID: ${table.id}</li>
    <li>Sức chứa: ${table.capacity}</li>
    <li>Trạng thái hiện tại: ${table.occupied ? 'Đang có khách' : 'Bàn trống'}</li>
</ul>
<a href="/admin/tables">Quay lại danh sách</a>
</body>
</html>