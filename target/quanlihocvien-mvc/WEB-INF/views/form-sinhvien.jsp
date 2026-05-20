<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!doctype html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm học viên</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #eef2f7;
            margin: 0;
            padding: 40px;
        }

        .form-box {
            width: 550px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 14px rgba(0, 0, 0, 0.12);
        }

        h2 {
            text-align: center;
            color: #1f2937;
        }

        label {
            font-weight: bold;
            color: #374151;
        }

        input,
        select {
            width: 100%;
            padding: 9px;
            margin-top: 6px;
            margin-bottom: 6px;
            border: 1px solid #cbd5e1;
            border-radius: 6px;
            box-sizing: border-box;
        }

        .field {
            margin-bottom: 12px;
        }

        .error {
            color: #dc2626;
            font-size: 14px;
            margin-bottom: 8px;
            display: block;
        }

        .date-row {
            display: flex;
            gap: 10px;
        }

        .date-row select {
            flex: 1;
        }

        button {
            width: 100%;
            background: #16a34a;
            color: white;
            padding: 11px;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            margin-top: 8px;
        }

        button:hover {
            background: #15803d;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 15px;
            color: #2563eb;
            text-decoration: none;
        }
    </style>
</head>

<body>
<div class="form-box">
    <h2>Thêm học viên hoàn thành</h2>

    <form:form action="${pageContext.request.contextPath}/luu"
               method="post"
               modelAttribute="hocVienForm">

        <div class="field">
            <label>Số CCCD:</label>
            <form:input path="soCCCD"/>
            <form:errors path="soCCCD" cssClass="error"/>
        </div>

        <div class="field">
            <label>Họ tên:</label>
            <form:input path="hoTen"/>
        </div>

        <div class="field">
            <label>Email:</label>
            <form:input path="email" type="email"/>
        </div>

        <div class="field">
            <label>Số điện thoại:</label>
            <form:input path="soDT"/>
        </div>

        <div class="field">
            <label>Địa chỉ:</label>
            <form:input path="diaChi"/>
        </div>

        <div class="field">
            <label>Khóa Học:</label>
            <form:select path="maKhoaHoc">
                <form:option value="">-- Chọn khóa học --</form:option>

                <c:forEach var="kh" items="${khoaHocs}">
                    <form:option value="${kh.maKhoaHoc}">
                        ${kh.tenKhoaHoc}
                    </form:option>
                </c:forEach>
            </form:select>
            <form:errors path="maKhoaHoc" cssClass="error"/>
        </div>

        <div class="field">
            <label>Ngày Hoàn Thành:</label>

            <div class="date-row">
                <form:select path="ngay">
                    <form:option value="">Ngày</form:option>
                    <c:forEach begin="1" end="31" var="d">
                        <c:choose>
                            <c:when test="${d < 10}">
                                <form:option value="0${d}">0${d}</form:option>
                            </c:when>
                            <c:otherwise>
                                <form:option value="${d}">${d}</form:option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </form:select>

                <form:select path="thang">
                    <form:option value="">Tháng</form:option>
                    <c:forEach begin="1" end="12" var="m">
                        <c:choose>
                            <c:when test="${m < 10}">
                                <form:option value="0${m}">0${m}</form:option>
                            </c:when>
                            <c:otherwise>
                                <form:option value="${m}">${m}</form:option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </form:select>

                <form:select path="nam">
                    <form:option value="">Năm</form:option>
                    <c:forEach begin="2020" end="2035" var="y">
                        <form:option value="${y}">${y}</form:option>
                    </c:forEach>
                </form:select>
            </div>

            <form:errors path="ngay" cssClass="error"/>
            <form:errors path="thang" cssClass="error"/>
            <form:errors path="nam" cssClass="error"/>
        </div>

        <div class="field">
            <label>Kết Quả:</label>
            <form:input path="ketQua"/>
        </div>

        <div class="field">
            <label>Chứng chỉ:</label>
            <form:input path="chungChi"/>
        </div>

        <button type="submit">Lưu thông tin</button>

    </form:form>

    <a href="${pageContext.request.contextPath}/" class="back">← Quay lại danh sách</a>
</div>
</body>
</html>