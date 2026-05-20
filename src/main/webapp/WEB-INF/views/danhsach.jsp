<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!doctype html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách học viên</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 40px;
        }

        .container {
            max-width: 1100px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 14px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #1f2937;
        }

        .btn-add {
            display: inline-block;
            background: #2563eb;
            color: white;
            padding: 10px 16px;
            border-radius: 6px;
            text-decoration: none;
            margin-bottom: 20px;
            margin-right: 5px;
        }

        .btn-add:hover {
            background: #1d4ed8;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: #2563eb;
            color: white;
            padding: 12px;
        }

        td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
            text-align: center;
        }

        tr:hover {
            background: #f1f5f9;
        }

        .btn-edit {
            background: #f59e0b;
            color: white;
            padding: 6px 10px;
            border-radius: 5px;
            text-decoration: none;
        }

        .btn-delete {
            background: #dc2626;
            color: white;
            padding: 6px 10px;
            border-radius: 5px;
            text-decoration: none;
            margin-left: 5px;
        }

        .btn-edit:hover {
            background: #d97706;
        }

        .btn-delete:hover {
            background: #b91c1c;
        }

        .empty {
            text-align: center;
            color: #6b7280;
            padding: 20px;
        }
    </style>
</head>

<body>
<div class="container">
    <h2>Danh sách học viên</h2>

    <a href="${pageContext.request.contextPath}/them" class="btn-add">+ Thêm học viên tốt nghiệp</a>
    <a href="${pageContext.request.contextPath}/timkiem-coban" class="btn-add">Tìm kiếm cơ bản</a>
    <a href="${pageContext.request.contextPath}/timkiem-totnghiep-vieclam" class="btn-add">
        Tìm kiếm thông tin khóa học và việc làm
    </a>

    <table>
        <tr>
            <th>Số CCCD</th>
            <th>Họ tên</th>
            <th>Email</th>
            <th>Số điện thoại</th>
            <th>Địa chỉ</th>
            <th>Thao tác</th>
        </tr>

        <c:if test="${empty hocviens}">
            <tr>
                <td colspan="6" class="empty">Chưa có dữ liệu sinh viên.</td>
            </tr>
        </c:if>

        <c:forEach var="sv" items="${hocviens}">
            <tr>
                <td>${sv.soCCCD}</td>
                <td>${sv.hoTen}</td>
                <td>${sv.email}</td>
                <td>${sv.soDT}</td>
                <td>${sv.diaChi}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/sua/${sv.soCCCD}" class="btn-edit">Sửa</a>

                    <a href="${pageContext.request.contextPath}/xoa/${sv.soCCCD}"
                       class="btn-delete"
                       onclick="return confirm('Bạn có chắc muốn xóa học viên này không?');">
                        Xóa
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>