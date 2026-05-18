# Phân tích logic

## 1. Vai trò của HTTP Status Codes

HTTP Status Codes giúp client biết kết quả xử lý request của server.
Ví dụ:
- 200 OK: Xử lý thành công
- 201 Created: Tạo mới dữ liệu thành công
- 204 No Content: Xóa dữ liệu thành công
- 404 Not Found: Không tìm thấy dữ liệu

Việc sử dụng đúng mã trạng thái giúp API rõ ràng, client dễ xử lý lỗi, dễ kiểm tra và tích hợp hệ thống.

## 2. Ảnh hưởng của việc trả về null thay vì ResponseEntity

Nếu API trả về `null` khi không tìm thấy dữ liệu, client sẽ khó xác định nguyên nhân lỗi vì không biết request thất bại hay dữ liệu rỗng.

Sử dụng `ResponseEntity` với `HttpStatus.NOT_FOUND` giúp client biết chính xác rằng tài nguyên không tồn tại và xử lý phù hợp.

## 3. Vai trò của Jackson Dataformat XML

Jackson Dataformat XML giúp Spring Boot chuyển đổi dữ liệu Java sang định dạng XML.

Nhờ đó API có thể hỗ trợ Content Negotiation để trả về JSON hoặc XML dựa trên header `Accept` của request, giúp tương thích với nhiều hệ thống khác nhau.
