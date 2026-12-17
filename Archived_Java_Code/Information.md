ĐẶC TẢ USE CASE LIBRARY SYSTEM
Đặc tả Use Case - Actor Người Dùng bao gồm hội viên và thủ thư:

Case 1: Đăng Nhập
Tiêu Đề
Nội Dung
Tên Use Case
Đăng nhập
Mô Tả
Use case cho phép người dùng đăng nhập vào hệ thống và sử dụng được các chức năng mà hệ thống cung cấp theo từng loại người dùng.
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng đăng nhập từ màn hình chính của hệ thống.
Tiền Điều Kiện
Người dùng đã có tài khoản của hệ thống.
Hậu Điều Kiện
Người dùng đăng nhập thành công vào hệ thống.
Luồng Sự Kiện Chính
Hệ thống hiển thị màn hình đăng nhập.
Người dùng nhập tên tài khoản và mật khẩu cá nhân.
Hệ thống kiểm tra thông tin đăng nhập hợp lệ.
Hệ thống hiển thị trang chủ thư viện.
Kết thúc Use-Case.
Luồng Sự Kiện Phụ
A1 - Dữ liệu nhập không hợp lệ: Khi người dùng nhập sai tên tài khoản hoặc mật khẩu.
Hệ thống hiển thị màn hình đăng nhập lại cùng với thông báo người dùng đã nhập sai tên tài khoản hoặc mật khẩu.
Quay lại bước 2 trong luồng sự kiện chính.
A2. - Quên mật khẩu: Khi người dùng chọn chức năng quên mật khẩu trên màn hình đăng nhập.
Hệ thống hiển thị biểu mẫu quên mật khẩu.
Người dùng chọn email hoặc số điện cá nhân đã liên kết với tài khoản và nhấn xác nhận.
Màn hình sẽ hiển thị thông báo đã gửi mã 6 chữ số về email hoặc số điện thoại người dùng và chuyển màn hình sang đăng nhập bằng mã 6 chữ số.
Người dùng nhập mã xác nhận. 
Hệ thống kiểm tra mã xác nhận.
Hệ thống hiển thị thông báo đăng nhập thành công.
Hệ thống chuyển người dùng đến chức năng đổi mật khẩu và cho phép bỏ qua xác nhận mật khẩu hiện tại.
Kết thúc Use case.



















Đặc tả Use Case - Actor Hệ Thống Ngân Hàng:

Case 1: Thanh Toán Phí Phạt
Tiêu Đề
Nội Dung
Tên Use Case
Thanh toán phí phạt
Mô Tả
Use case cho phép người dùng thanh toán các phí phát sinh trong thư viện trực tuyến thông qua hệ thống ngân hàng
Actors
Hệ thống ngân hàng
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng thanh toán trên phần thông tin tiền phạt.
Tiền Điều Kiện
Ngân hàng đã liên kết thành công vào hệ thống thư viện.
Hậu Điều Kiện
Hệ thống hiển thị biên nhận thanh toán thành công
Luồng Sự Kiện Chính
Hệ thống hiển thị biểu mẫu thanh toán bao gồm: ID phiếu mượn, danh sách thông tin sách mượn, lý do thanh toán và phí thanh toán cần trả.
Người dùng chọn xác nhận thông tin.
Hệ thống hiển thị mã thanh toán của thư viện cùng thông tin thanh toán.
Hệ thống kiểm tra giao dịch ngân hàng của thư viện.
A1 – Giao dịch thành công: Hệ thống kiểm tra được phát sinh giao dịch ngân hàng tương ứng.
Hệ thống thông báo: “Giao dịch thành công” và cập nhật thông tin phiếu mượn. 
Quay lại trang chủ thư viện.
A2 – Giao dịch thất bại: Hệ thống kiểm tra thấy không phát sinh giao dịch ngân hàng tương ứng hoặc thời gian chờ xác định giao dịch quá lâu.
Hệ thống thông báo: “Giao dịch thất bại”.
Quay lại danh sách thông tin sách cần trả .


