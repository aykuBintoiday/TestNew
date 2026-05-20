<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!doctype html>
<html>
  <head>
    <meta charset="UTF-8" />
    <title>Sửa học viên</title>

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

      input {
        width: 100%;
        padding: 9px;
        margin-top: 6px;
        margin-bottom: 14px;
        border: 1px solid #cbd5e1;
        border-radius: 6px;
        box-sizing: border-box;
      }

      input[readonly] {
        background: #f3f4f6;
        cursor: not-allowed;
      }

      button {
        width: 100%;
        background: #2563eb;
        color: white;
        padding: 11px;
        border: none;
        border-radius: 6px;
        font-size: 16px;
      }

      button:hover {
        background: #1d4ed8;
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
      <h2>Sửa thông tin học viên</h2>

      <form
        action="${pageContext.request.contextPath}/capnhat/${hocVien.soCCCD}"
        method="post"
      >
        <label>Số CCCD:</label>
        <input type="text" name="soCCCD" value="${hocVien.soCCCD}" readonly />

        <label>Họ tên:</label>
        <input type="text" name="hoTen" value="${hocVien.hoTen}" required />

        <label>Email:</label>
        <input type="email" name="email" value="${hocVien.email}" />

        <label>Số điện thoại:</label>
        <input type="text" name="soDT" value="${hocVien.soDT}" />

        <label>Địa chỉ:</label>
        <input type="text" name="diaChi" value="${hocVien.diaChi}" />

        <button type="submit">Cập nhật</button>
      </form>

      <a href="${pageContext.request.contextPath}/" class="back"
        >← Quay lại danh sách</a
      >
    </div>
  </body>
</html>
