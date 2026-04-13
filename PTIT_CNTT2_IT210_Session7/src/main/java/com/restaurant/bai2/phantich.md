Vi phạm nguyên tắc gì?
Đoạn code này bị lặp lại ở cả 3 method:

java
List<String> categories = Arrays.asList(...);
model.addAttribute("categories", categories);
Vi phạm nguyên tắc:
DRY (Don't Repeat Yourself)
Một logic (danh sách categories) bị copy-paste nhiều nơi
Không có sự tái sử dụng
Rủi ro khi mở rộng (rất thực tế)
Giả sử sau này có 20 trang dùng dropdown này:
Khó bảo trì
Đổi "Topping" → "Ăn thêm"
Phải sửa 20 chỗ
Dễ sai sót
Quên sửa 1-2 chỗ → UI không đồng bộ
Controller phình to
Code nghiệp vụ bị lẫn với code dữ liệu dùng chung
Vi phạm Clean Code
Không tách biệt data dùng chung và logic riêng từng API