Phần 1 - Phân tích logic:
Hãy phân tích sự khác biệt cơ bản giữa cơ chế bảo vệ CSRF dành cho ứng dụng web truyền thống
(session-based) và ứng dụng REST API (stateless/token-based).
Giải thích tại sao việc vô hiệu hóa CSRF một cách mù quáng (ví dụ: áp dụng cho cả ứng dụng web
truyền thống) có thể dẫn đến những lỗ hổng bảo mật nghiêm trọng.

Phần 1 - Phân tích logic
Sự khác biệt giữa CSRF trong Web và REST API
Ứng dụng Web truyền thống (Session-Based)
Người dùng đăng nhập.
Server tạo Session.
Trình duyệt tự động gửi Cookie Session trong mỗi request.
Hacker có thể lợi dụng trình duyệt nạn nhân gửi request giả mạo.

Ví dụ:

User đã đăng nhập ngân hàng.

Hacker nhúng:

<form action="https://bank.com/transfer" method="POST">

Trình duyệt sẽ tự gửi Cookie Session.

=> Chuyển tiền trái phép.

Vì vậy cần CSRF Token để xác minh request hợp lệ.

REST API (Token-Based / Stateless)

Ứng dụng Mobile thường:

Authorization: Bearer eyJhbGciOi...

Token được gửi trong Header.

Trình duyệt không tự động gửi Header Authorization.

=> Hacker không thể ép trình duyệt gửi token.

=> Nguy cơ CSRF gần như không tồn tại.

Do đó nhiều REST API:

csrf.disable()
Tại sao không được tắt CSRF bừa bãi?

Nếu ứng dụng Web truyền thống dùng:

http.csrf(csrf -> csrf.disable());

thì hacker có thể:

Tạo form giả
Gửi request POST
Trình duyệt tự gửi Cookie Session

=> Người dùng bị thực hiện hành động ngoài ý muốn.

Ví dụ:

Đổi mật khẩu
Chuyển tiền
Xóa dữ liệu

mà không biết.

Vì vậy chỉ nên tắt CSRF với REST API Stateless.