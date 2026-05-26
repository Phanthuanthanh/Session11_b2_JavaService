# Phần 1 - Phân tích logic

**1. Lỗi không lưu dữ liệu (Chưa tương tác với DB):**
* **Nguyên nhân:** Dòng lệnh `productRepository.save(product)` đã bị comment (vô hiệu hóa) trong mã nguồn.
* **Hậu quả:** Hệ thống tính toán xong số lượng tồn kho mới nhưng không lưu xuống cơ sở dữ liệu. Dữ liệu trên RAM và Database bị bất đồng bộ, gây ra lỗi bán thiếu hàng hoặc hụt số lượng nhập kho.

**2. Ném sai loại ngoại lệ (Exception):**
* **Nguyên nhân:** Khi phát hiện tồn kho mới bị âm (`newStock < 0`), code ném ra lỗi `IllegalStateException`.
* **Hậu quả:** Vi phạm quy tắc nghiệp vụ về xác thực dữ liệu đầu vào. Cần đổi thành `IllegalArgumentException` để đồng nhất với các lỗi nghiệp vụ khác và giúp hệ thống dễ dàng báo lỗi 400 cho người dùng.