code profile.html ở bên trong folder views
Phân tích lỗi (trace Data Binding)
1. Vì sao name bị null?

Spring Data Binding hoạt động theo nguyên tắc:

name của input HTML phải trùng với tên field trong POJO

Trong code hiện tại:

<input type="text" name="restaurantName" />

Trong khi POJO:

private String name;

Không khớp:

HTML gửi lên: restaurantName
POJO cần: name

→ Spring không map được → profile.name = null

2. Vì sao checkbox active bị sai?
   <input type="checkbox" name="active" value="MỞ_CỬA" />

Trong POJO:

private boolean active;
Vấn đề:
boolean chỉ nhận: true / false
Nhưng HTML gửi: "MỞ_CỬA" (string)

Spring không convert "MỞ_CỬA" - boolean - lỗi hoặc sai logic

Ngoài ra:
Checkbox nếu không tick - không gửi param nào
Nếu không xử lý - backend không biết là false