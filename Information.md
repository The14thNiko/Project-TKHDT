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
















Case 2: Tìm Kiếm Sách
Tiêu Đề
Nội Dung
Tên Use Case
Tìm kiếm sách
Mô Tả
Use case cho phép người dùng tìm kiếm sách hiện có tại thư viện.
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng tìm kiếm từ trang chủ của hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hiển thị thông tin sách thành công thông qua từ khóa tìm kiếm của người dùng.
Luồng Sự Kiện Chính
Hệ thống cung cấp thanh tìm kiếm cho phép nhập từ khóa tìm kiếm về thông tin sách kèm chức năng lọc theo tên sách, tên nhà xuất bản, hoặc danh mục sách.
Người dùng nhập từ khóa và nhấn tìm kiếm.
Hệ thống tiếp nhận từ khóa người dùng cung cấp và tiến hành truy xuất thông tin sách hiện có trong hệ thống thư viện.
Hệ thống hiển thị thông tin gồm: “ Tên sách, tên tác giả, nhà xuất bản, số lượng, vị trí danh mục sách trong thư viện và trạng thái của sách.
A1 – Thêm sách vào giỏ sách: Khi người dùng sau khi tìm kiếm có nhu cầu mượn sách trực tuyến.
Người dùng chọn chức năng thêm để thêm sách vào giỏ sách.
Hệ thống lưu ID sách vào giỏ sách người dùng và hiển thị thông báo: “Thêm sách thành công”.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Sách không tồn tại: Khi hệ thống không truy xuất được thông tin sách liên quan thông qua từ khóa tìm kiếm mà người dùng cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy sách phù hợp với từ khóa “…” trong hệ thống thư viện”.
Quay lại bước 1 trong luồng sự kiện chính.
A2 – Không nhập tiêu chí tìm kiếm: Khi người dùng không nhập từ khóa vào thanh tìm kiếm.
Hệ thống hiển thị thông báo: “Vui lòng nhập thông tin sách bạn cần tìm”.
Quay lại bước 1 trong luồng sự kiện chính.



Case 3: Quản Lý Thông Tin Cá Nhân
Tiêu Đề
Nội Dung
Tên Use Case
Quản lý thông tin cá nhân
Mô Tả
Use case cho phép người dùng xem, cập nhật thông tin cá nhân và thay đổi mật khẩu tài khoản người dùng. 
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng thông tin cá nhân từ mục thông tin trên menu trang chủ của hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị thông tin cá nhân thành công dưới dạng biểu mẫu.
Hệ thống cập nhật thông tin cá nhân và lưu trữ thông tin mới trên hệ thống thành công.
Luồng Sự Kiện Chính
Hệ thống truy xuất thông tin người dùng trên cơ sở dữ liệu và hiển thị thông tin dưới dạng biểu mẫu.
A1: Chỉnh sửa thông tin cá nhân: Người dùng chọn chức năng cập nhật thông tin trên biểu mẫu thông tin cá nhân.
Hệ thống hiển thị biểu mẫu thông tin hiện tại ở dạng có thể chỉnh sửa.
Người dùng chọn thông tin cần cập nhật, nhập thông tin mới vào ô tương ứng và chọn Lưu.
Hệ thống kiểm tra tính hợp lệ của thông tin mới.
Hệ thống lưu thông tin mới vào cơ sở dữ liệu, thông báo cập nhật thành công.
Hiển thị biểu mẫu thông tin cá nhân theo thông tin mới vừa cập nhật.
A2: Đổi mật khẩu: Người dùng chọn chức năng thay đổi mật khẩu trên biểu mẫu thông tin cá nhân.
Hệ thống hiển thị biểu mẫu thay đổi mật khẩu yêu cầu nhập gồm: mật khẩu hiện tại, mật khẩu mới và xác nhận mật khẩu mới.
Người dùng nhập mật khẩu hiện tại, mật khẩu mới, xác nhận mật khẩu mới và chọn Lưu.
Hệ thống kiểm tra mật khẩu hiện tại đúng, mật khẩu mới hợp lệ và khớp với phần xác nhận mật khẩu mới.
Hệ thống cập nhật mật khẩu mới vào cơ sở dữ liệu và thông báo đổi mật khẩu thành công.
Hệ thống đăng xuất và chuyển sang giao diện đăng nhập yêu cầu người dùng đăng nhập lại bằng mật khẩu mới.
Luồng Sự Kiện Phụ
A1 – Thông tin không hợp lệ: Khi người dùng nhập thông tin sai định dạng ban đầu của hệ thống trong quá trình chỉnh sửa thông tin cá nhân.
Hệ thống xác định lỗi sai và hiển thị thông báo lỗi cụ thể và xóa dữ liệu thông tin sai đã nhập.
Quay lại bước A1.2 của luồng sự kiện chính.
A2 – Mật khẩu không hợp lệ: Khi người dùng nhập sai mật khẩu hiện tại trên biểu mẫu thay đổi mật khẩu.
Hệ thống hiển thị thông báo mật khẩu hiện tại bị sai và yêu cầu nhập lại.
Quay lại bước A2.2 của luồng sự kiện chính.
A3 – Mật khẩu mới không hợp lệ: Khi người dùng nhập mật khẩu mới không đáp ứng đủ yêu cầu định dạng mật khẩu.
Hệ thống hiển thị thông báo yêu cầu định dạng mật khẩu và xóa mật khẩu mới đã nhập.
Quay lại bước A2.2 của luồng sự kiện chính.















	Case 4: Xem Lịch Sử Mượn - Trả

Tiêu Đề
Nội Dung
Tên Use Case
Xem lịch sử mượn - trả
Mô Tả
Use case cho phép người dùng xem lịch sử mượn trả của bản thân.
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng lịch sử mượn - trả từ mục mượn - trả trên menu trang chủ của hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị danh sách 10 thông tin phiếu mượn sách gần nhất cùng tình trạng phiếu mượn của người dùng.
Luồng Sự Kiện Chính
Hệ thống truy xuất danh sách thông tin phiếu mượn sách và trạng thái phiếu mượn, được liệt kê theo mốc thời gian của phiếu mượn từ mới nhất đến cũ nhất.
A1 – Xem chi tiết thông tin phiếu mượn: Khi người dùng chọn chức năng chi tiết tại phiếu mượn muốn xem trên danh sách.
Hệ thống hiển thị đầy đủ thông tin của phiếu mượn bao gồm: “ID phiếu mượn, ID và tên sách mượn, ID và họ tên người mượn, thời gian lập phiếu mượn và trạng thái phiếu mượn, thông tin tiền phạt (nếu có)”.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Chưa từng mượn, trả sách: Khi hệ thống không kiểm tra thấy lịch sử mượn trả của người dùng
Hệ thống hiển thị thông báo: “Lịch sử trống”.
Kết thúc Use case.



Case 5: Xem Thông Tin Sách Cần Trả
Tiêu Đề
Nội Dung
Tên Use Case
Xem thông tin sách cần trả
Mô Tả
Use case cho phép người dùng xem thông tin các sách cần trả kèm thông tin phiếu mượn ở trạng thái đang mượn tương ứng.
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng thông tin sách cần trả từ mục mượn - trả trên menu trang chủ hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị đầy thông tin các sách cần trả và thông tin phiếu mượn ở trạng thái đang mượn tương ứng.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách thông tin sách cần trả, thông tin phiếu mượn tương ứng với danh sách, thời gian mượn và thông tin phạt (nếu có).
A1 – Phát sinh tiền phạt: Khi hệ thống ghi nhận quá hạn mượn sách trên thông tin phiếu mượn ở trạng thái đang mượn và người dùng chọn thanh toán trực tuyến.
Hệ thống hiển thị ở phần thông tin phạt với lý do quá hạn, kèm số tiền mà người dùng cần thanh toán.
Người dùng chọn chức năng thanh toán trên phần thông tin phạt.
Chuyển người dùng đến chức năng thanh toán tiền phạt.
Hệ thống hiển thị thông báo: “Yêu cầu người dùng giữ biên lai giao dịch thành công và thực hiện trả sách trước 18h cùng ngày”.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Không có sách cần trả: Khi hệ thống không truy xuất được danh sách sách cần trả
Hệ thống hiển thị thông báo: “Không có sách cần trả”.
Kết thúc Use case.














Case 6: Xem Thông Báo Thư Viện
Tiêu Đề
Nội Dung
Tên Use Case
Xem thông báo thư viện
Mô Tả
Use case cho phép người dùng xem các thông báo được đăng tải trên hệ thống thư viện
Actors
Hội viên và Thủ thư
Sự Kiện Kích Hoạt
Khi người dùng chọn thông báo muốn xem chi tiết từ trang chủ hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị đầy đủ bài viết về thông báo thư viện mà người dùng chọn
Luồng Sự Kiện Chính
Thông báo hiển thị thông báo dưới dạng thẻ, bao gồm hình ảnh, tên thông báo, thời gian đăng thông báo.
A1 – Xem chi tiết thông báo: Người dùng chọn thông báo muốn xem chi tiết, hệ thống hiển thị đầy đủ thông tin thông báo.
Hệ thống truy xuất đầy đủ thông tin bài viết và hiển thị lên màn hình.
Kết thúc Use case.















Đặc tả Use Case - Actor Hội Viên:

Case 1: Mượn Sách
Tiêu Đề
Nội Dung
Tên Use Case
Mượn sách
Mô Tả
Use case cho phép hội viên đăng ký mượn sách trực tuyến thông qua hệ thống thư viện.
Actors
Hội viên
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng mượn sách trong giỏ sách trên trang chủ hệ thống.
Tiền Điều Kiện
Người dùng đã đăng nhập thành công vào hệ thống.
Người dùng không có sách cần trả và phí phạt cần thanh toán.
Sách cần mượn ở trạng thái trực tuyến.
Hậu Điều Kiện
Lập phiếu mượn online thành công.
Luồng Sự Kiện Chính
Hội viên thông qua chức năng tìm kiếm sách để tìm và chọn sách cần mượn và thêm vào giỏ.
Hội viên chọn chức năng giỏ sách trên thanh công cụ.
Hệ thống hiển thị danh sách sách trong giỏ và trạng thái, số lượng sách còn tại thư viện.
Hội viên chọn 3 sách muốn mượn và bấm mượn sách.
Hệ thống hiển thị biểu mẫu thông tin mượn sách gồm: danh sách thông tin sách mượn và thông tin hội viên.
Hội viên bấm xác nhận trên biểu mẫu thông tin mượn sách.
Hệ thống thông báo: “Yêu cầu mượn sách thành công, vui lòng làm thủ tục mượn trong vòng 3 ngày”.
Cập nhật số lượng của trạng thái sách, lưu thông tin phiếu mượn vào danh sách yêu cầu mượn sách và lịch sử mượn trả của người dùng.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Lập phiếu mượn thất bại: Hệ thống phát hiện tài khoản người dùng còn sách chưa trả hoặc còn phí cần thanh toán.
Hệ thống hiển thị thông báo: “Mượn thất bại vì lý do … yêu cầu hoàn thành trước khi lập phiếu mượn sách”.
Kết thúc Use case.
A3 – Quá thời hạn không đến nhận sách:  Hệ thống phát hiện trong danh sách yêu cầu mượn sách có phiếu mượn ở trạng thái chờ duyệt quá hạn 3 ngày.
Hệ thống xoá phiếu mượn khỏi danh sách yêu cầu mượn sách, cập nhật số lượng của trạng thái của sách từ "Chờ" về lại trạng thái "Trực tuyến".
Use-case kết thúc.



Case 2: Đăng Ký Hội Viên
Tiêu Đề
Nội Dung
Tên Use Case
Đăng ký hội viên
Mô Tả
Use case cho phép người dùng đăng ký trở thành hội viên của thư viện bằng cách cung cấp thông tin cá nhân cần thiết.
Actors
Hội viên
Sự Kiện Kích Hoạt
Khi người dùng chọn chức năng đăng ký từ màn hình chính của hệ thống.
Tiền Điều Kiện
Người dùng chưa có tài khoản hội viên trên hệ thống.
Hậu Điều Kiện
Thông tin đăng ký hội viên được lưu vào danh sách duyệt hội viên.
Luồng Sự Kiện Chính
Hệ thống hiển thị biểu mẫu đăng ký hội viên.
Người dùng nhập các thông tin cá nhân cần thiết và tài khoản, mật khẩu vào biểu mẫu.
Hệ thống kiểm tra tính hợp lệ của các thông tin cá nhân và tài khoản, mật khẩu người dùng nhập.
Người dùng xác nhận đăng ký.
Hệ thống lưu thông tin đăng ký vào danh sách duyệt hội viên và hiển thị thông báo:  “đăng ký hội viên thành công và chờ duyệt”.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Thông tin không hợp lệ: Khi người dùng nhập thông tin sai định dạng ban đầu của hệ thống trong quá trình nhập thông tin cá nhân.
Hệ thống xác định lỗi sai và hiển thị thông báo lỗi cụ thể và xóa dữ liệu đã nhập.
Quay lại bước 2 của luồng sự kiện chính.
A2 - Tài khoản không hợp lệ: Khi tên tài khoản người dùng đăng ký bị trùng với tài khoản khác trong danh sách hội viên.
Hệ thống hiển thị thông báo: “tài khoản đã tồn tại”, giữ nguyên dữ liệu tài khoản đã nhập.
Quay lại bước 2 trong luồng sự kiện chính.
A3 – Thông tin không hợp lệ: Khi người dùng nhập mật khẩu sai định dạng ban đầu của hệ thống trong quá trình nhập thông tin cá nhân.
Hệ thống hiển thị yêu cầu cụ thể định dạng mật khẩu đề xuất và xóa dữ liệu mật khẩu đã nhập
Quay lại bước 2 trong luồng sự kiện chính.






Đặc tả Use Case - Actor Thủ Thư:

Case 1: Duyệt Hội Viên
Tiêu Đề
Nội Dung
Tên Use Case
Duyệt hội viên
Mô Tả
Use case cho phép thủ thư xem danh sách duyệt hội viên và duyệt yêu cầu đăng ký hội viên của người dùng.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng danh sách duyệt hội viên từ mục danh sách trên trang chủ hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Duyệt yêu cầu đăng ký hội viên và cập nhật vào danh sách hội viên trên hệ thống.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách duyệt hội viên.
Thủ thư chọn yêu cầu đăng ký hội viên cần duyệt.
Hệ thống hiển thị đầy đủ thông tin đăng ký của hội viên.
Thủ thư xác nhận duyệt hội viên.
Hệ thống thông báo: “duyệt hội viên thành công” và cập nhật hội viên mới vào danh sách hội viên.
Kết thúc Use-Case.
Luồng Sự Kiện Phụ
A1 – Không có yêu cầu đăng ký cần duyệt: Hệ thống kiểm tra danh sách duyệt hội viên trống. 
Hệ thống thông báo “Không có yêu cầu đăng ký cần duyệt”.
Kết thúc Use Case.




Case 2: Đăng Tin Thư Viện
Tiêu Đề
Nội Dung
Tên Use Case
Đăng tin thư viện
Mô Tả
Use case cho phép thủ thư đăng các thông báo, thông tin, bài viết cần thiết lên hệ thống thư viện.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng đăng tin từ mục quản lý trên menu trang chủ hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Thông tin được đăng thành công và hiển thị trên trang chủ hệ thống thư viện.
Luồng Sự Kiện Chính
Hệ thống hiển thị biểu mẫu đăng tin.
Thủ thư nhập tiêu đề và nội dung bài viết kèm hình ảnh hoặc video.
Thủ thư xác nhận đăng tin.
Hệ thống lưu thông tin bài đăng và hiển thị thông báo đăng tin thành công.
Kết thúc Use-Case.
Luồng Sự Kiện Phụ
A1 – Huỷ thao tác đăng tin: Khi thủ thư chọn chức năng huỷ trong biểu mẫu đăng tin.
Hệ thống yêu cầu xác nhận hủy.
Thủ thư xác nhận hủy.
Hệ thống hủy thao tác đăng tin và trở về trang chủ hệ thống.
Kết thúc Use Case.










Case 3: Xem Danh Sách Mượn - Trả
Tiêu Đề
Nội Dung
Tên Use Case
Xem danh sách mượn - trả
Mô Tả
Use case cho phép thủ thư xem danh sách thông tin mượn - trả sách tại thư viện.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng danh sách mượn - trả từ mục danh sách trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hiển thị danh sách thông tin sách đang mượn và danh sách thông tin sách đã trả trong thư viện.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách gồm: “ID phiếu mượn, ID và họ tên người mượn, cùng trạng thái phiếu mượn”, danh sách được liệt kê từ mới nhất đến cũ nhất theo mốc thời gian.
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin phiếu mượn tuỳ thuộc vào danh sách mượn hay danh sách trả thông qua ID phiếu mượn do thủ thư nhập.
Thủ thư nhập ID phiếu mượn cần tìm kiếm.
Hệ thống truy xuất thông tin phiếu mượn thông qua ID phiếu mượn do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Xem chi tiết thông tin phiếu mượn: Khi thủ thư chọn chức năng xem chi tiết trên bảng danh sách mượn hoặc danh sách trả.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin phiếu mượn mà thủ thư muốn xem chi tiết.
Hệ thống hiển thị đầy đủ thông tin bao gồm: ID phiếu mượn, danh sách thông tin sách mượn, ID và họ tên người mượn, thời gian mượn, số ngày trễ (nếu có).
Kết thúc Use-case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID phiếu mượn do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại ”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Danh sách trống: Khi hệ thống không kiểm tra thấy lịch sử mượn trả được lưu trữ.
Hệ thống hiển thị thông báo: “Danh sách trống”.
Kết thúc Use-case.


Case 4: Xem Danh Sách Sách Mượn Quá Hạn
Tiêu Đề
Nội Dung
Tên Use Case
Xem danh sách sách mượn quá hạn
Mô Tả
Use case cho phép thủ thư xem danh sách thông tin sách mượn quá hạn đối chiếu theo quy định của thư viện.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng danh sách thông tin sách mượn quá hạn từ mục danh sách trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hiển thị danh sách thông tin sách quá hạn mượn chưa được thu hồi về thư viện.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách ID và tên sách, ID phiếu mượn tương ứng và thời gian quá hạn, danh sách liệt kê từ cũ nhất đến mới nhất theo mốc thời gian quá hạn. 
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin sách thông qua ID sách do thủ thư nhập.
Thủ thư nhập ID sách cần tìm kiếm.
Hệ thống truy xuất thông tin sách thông qua ID sách do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Xem chi tiết thông tin sách: Khi thủ thư chọn chức năng xem chi tiết trên bảng danh sách thông tin quá hạn.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin sách mà thủ thư muốn xem chi tiết.
Hệ thống hiển thị danh sách thông tin bao gồm: ID và tên sách, ID phiếu mượn tương ứng,  ID, họ tên người mượn và thông tin liên hệ, thời gian mượn, số ngày trễ và phí phạt cần thanh toán.
Kết thúc Use-case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID sách do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại ”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Danh sách trống: Khi hệ thống không kiểm tra thấy lịch sử mượn trả được lưu trữ.
Hệ thống hiển thị thông báo: “Danh sách trống”.
Kết thúc Use-case.










Case 5: Xử Lý Mượn Sách
Tiêu Đề
Nội Dung
Tên Use Case
Xử lý mượn sách
Mô Tả
Use case cho phép thủ thư xử lý các yêu cầu mượn sách trực tuyến trong danh sách yêu cầu mượn sách hoặc lập phiếu mượn sách.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng danh sách yêu cầu mượn sách từ mục danh sách trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Xử lý yêu cầu mượn sách thành công, lưu thông tin phiếu mượn và lưu vào danh sách mượn và cập nhật trạng thái số lượng sách.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách phiếu mượn online cần duyệt. 
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin phiếu mượn thông qua ID do thủ thư nhập.
Thủ thư nhập ID phiếu mượn trực tuyến cần tìm kiếm.
Hệ thống truy xuất thông tin phiếu mượn trực tuyến thông qua ID do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Duyệt yêu cầu mượn sách: Khi thủ thư chọn chức năng chi tiết trên bảng danh sách yêu cầu mượn sách.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin phiếu mượn mà thủ thư muốn xem chi tiết.
Hệ thống hiển thị thông tin bao gồm: ID phiếu mượn, danh sách thông tin sách mượn, ID và họ tên người mượn và thông tin liên hệ, thời gian mượn.
Thủ thư xác nhận duyệt.
Hệ thống thống báo: “Đã duyệt thành công”, cập nhật và lưu thông tin phiếu mượn vào danh sách mượn, cập nhật trạng thái phiếu mượn trong lịch sử mượn - trả cá nhân, cập nhật trạng thái số lượng sách trong thư viện.
Kết thúc Use-case.
A3 – Thêm phiếu mượn sách: Khi thủ thư chọn chức năng thêm trong danh sách yêu cầu mượn sách.
Hệ thống hiển thị biểu mẫu thông tin mượn sách.
Thủ thư nhập danh sách thông tin sách muốn mượn, thông tin người mượn và nhấn kiểm tra.
Hệ thống kiểm tra tài khoản người mượn không có sách cần trả, phí cần thanh toán và trạng thái số lượng của sách cho phép mượn.
Thủ thư xác nhận duyệt.
Hệ thống thống báo: “Đã duyệt thành công”, lưu thông tin phiếu mượn vào danh sách mượn, cập nhật trạng thái phiếu mượn trong lịch sử mượn - trả cá nhân, cập nhật trạng thái số lượng sách trong thư viện.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID phiếu mượn do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại ”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Lập phiếu mượn thất bại do tài khoản người dùng: Hệ thống phát hiện tài khoản người dùng còn sách chưa trả hoặc còn phí cần thanh toán. 
Hệ thống hiển thị thông báo: “Mượn thất bại vì lý do … yêu cầu hoàn thành trước khi lập phiếu mượn sách”.
Kết thúc Use case.
A3 – Lập phiếu mượn thất bại do sách: Khi hệ thống kiểm tra trạng thái sách đã được đặt trước.
Hệ thống hiển thị thông báo: “Sách … đã được đặt trước”.
Hệ thống hiển thị biểu mẫu thông tin mượn sách giữ nguyên toàn bộ thông tin và xoá sách đã được đặt khỏi danh sách thông tin sách mượn.
Quay lại bước A3.2 trong luồng sự kiện chính.
A4 – Danh sách trống: Khi hệ thống không kiểm tra thấy yêu cầu mượn sách nào được lưu trữ.
Hệ thống hiển thị thông báo: “Danh sách trống”.
Kết thúc Use-case.










Case 6: Xử Lý Trả Sách
Tiêu Đề
Nội Dung
Tên Use Case
Xử lý trả sách
Mô Tả
Use case cho phép thủ thư tiếp nhận sách mượn, cập nhật dữ liệu mượn - trả, trạng thái số lượng sách và thanh toán tiền phạt (nếu có).
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng trả sách trong danh sách mượn sách từ mục danh sách trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Xử lý trả sách thành công, cập nhật thông tin phiếu mượn và lưu vào danh sách đã trả và cập nhật trạng thái số lượng sách.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách mượn.
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin phiếu mượn thông qua ID do thủ thư nhập.
Thủ thư nhập ID phiếu mượn cần tìm kiếm.
Hệ thống truy xuất thông tin phiếu mượn thông qua ID do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Chức năng trả sách: Khi thủ thư chọn chức năng trả sách trên bảng danh sách mượn.
Thủ thư chọn phiếu mượn cần xử lý.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin phiếu mượn và hiển thị thông tin bao gồm: ID phiếu mượn, danh sách thông tin sách mượn, ID và họ tên người mượn và thông tin liên hệ, thời gian mượn, phí phạt (nếu có).
Thủ thư xác nhận duyệt.
Hệ thống thống báo: “Đã trả thành công”, cập nhật và lưu thông tin phiếu mượn vào danh sách đã trả, cập nhật trạng thái phiếu mượn trong lịch sử mượn - trả cá nhân, cập nhật trạng thái số lượng sách trong thư viện.
Kết thúc Use-case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID phiếu mượn do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại ”.
Quay lại bước A1.1 trong  luồng sự kiện chính.








Case 7: Quản Lý Thông Tin Hội Viên
Tiêu Đề
Nội Dung
Tên Use Case
Quản lý thông tin hội viên
Mô Tả
Use case cho phép thủ thư xem danh sách hội viên, tìm kiếm, xem chi tiết, cập nhật và xóa hội viên trong thư viện.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng hội viên từ mục quản lý trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị thông tin hội viên dưới dạng bảng gồm: ID, Họ và Tên, trạng thái tài khoản.
Hệ thống cung cấp chức năng tìm kiếm  thông tin hội viên.
Hệ thống cung cấp chức năng xem chi tiết thông tin hội viên từ bảng kèm chức năng cập nhập và xóa thông tin hội viên.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách thông tin hội viên.
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin hội viên thông qua ID hội viên do thủ thư nhập.
Thủ thư nhập ID hội viên cần tìm kiếm.
Hệ thống truy xuất thông tin hội viên thông qua ID do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Xem chi tiết thông tin hội viên: Khi thủ thư chọn chức năng xem chi tiết trên bảng danh sách thông tin hội viên.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin hội viên mà thủ thư muốn xem chi tiết.
Hệ thống hiển thị thông tin dưới dạng biểu mẫu bao gồm: ID hội viên, họ và tên hội viên, ngày tháng năm sinh, địa chỉ, thông tin liên hệ, thông tin tài khoản.
Kết thúc Use-case.
A3 –  Cập nhật thông tin hội viên: Khi thủ thư chọn chọn chức năng cập nhật thông tin trên biểu mẫu thông tin cá nhân.
Hệ thống hiển thị biểu mẫu thông tin hiện tại ở dạng có thể chỉnh sửa.
Thủ thư chọn thông tin cần cập nhật, nhập thông tin mới vào ô tương ứng                   và chọn Lưu.
Hệ thống kiểm tra tính hợp lệ của thông tin mới.
Hệ thống lưu thông tin mới vào cơ sở dữ liệu và thông báo: “cập nhật thành công”.
Hiển thị biểu mẫu thông tin cá nhân theo thông tin mới vừa cập nhật.
Kết thúc Use case.


A4 – Đổi mật khẩu: Thủ thư chọn chức năng thay đổi mật khẩu trên biểu mẫu thông tin cá nhân.
Hệ thống cập nhật mật khẩu của hội viên thành mật khẩu tạm thời và gửi thông tin mật khẩu tạm thời vào thông tin liên hệ của hội viên.
Kết thúc Use case.
A5 – Xóa hội viên: Khi thủ thư chọn chức năng xóa hội viên trên biểu mẫu thông tin cá nhân.
Hệ thống hiển thị hộp thoại xác nhận xóa hội viên.
Thủ thư chọn xác nhận.
Hệ thống thông báo: “Xóa hội viên thành công” và cập nhật danh sách hội viên.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID hội viên phù hợp với ID do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại ”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Thông tin không hợp lệ: Khi thủ thư nhập thông tin sai định dạng ban đầu của hệ thống trong quá trình chỉnh sửa thông tin hội viên.
Hệ thống xác định lỗi sai và hiển thị thông báo lỗi cụ thể và xóa dữ liệu thông tin sai đã nhập.
Quay lại bước A3.2 của luồng sự kiện chính.
A3 – Xóa hội viên thất bại: Khi hệ thống phát hiện tài khoản hội viên còn sách chưa trả hoặc phí cần thanh toán.
Hệ thống thông báo lý do: “Xóa hội viên thất bại vì … ”.
Quay lại bước A2.2 của luồng sự kiện chính.
















Case 8: Quản Lý Sách
Tiêu Đề
Nội Dung
Tên Use Case
Quản lý sách
Mô Tả
Use case cho phép thủ thư xem danh sách thông tin sách, tìm kiếm, xem chi tiết, thêm, cập nhật và xóa sách trong thư viện.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng sách từ mục quản lý trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị thông tin sách dưới dạng bảng gồm: ID sách, tên sách, danh mục và số lượng sách có trong thư viện.
Hệ thống cung cấp chức năng tìm kiếm và thêm thông tin sách.
Hệ thống cung cấp chức năng xem chi tiết thông tin sách từ bảng kèm chức năng cập nhập và xóa thông tin sách.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách thông tin sách.
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin sách thông qua ID sách do thủ thư nhập.
Thủ thư nhập ID sách cần tìm kiếm.
Hệ thống truy xuất thông tin sách thông qua ID do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Thêm sách: Khi thủ thư chọn chức năng thêm trên bảng danh sách thông tin sách.
Hệ thống hiển thị biểu mẫu thêm sách vào thư viện.
Thủ thư nhập thông tin sách theo biểu mẫu bao gồm: ID sách, tên sách, tên tác giả, nhà xuất bản, danh mục, số lượng sách nhập.
Hệ thống kiểm tra tính hợp lệ của thông tin sách.
Hệ thống lưu thông tin sách mới vào danh sách thông tin sách và thông báo: “cập nhật thành công”.
Hệ thống cập nhật danh sách thông tin sách.
Kết thúc Use-case.
A3 –  Xem chi tiết thông tin sách: Khi thủ thư chọn chức năng xem chi tiết trên bảng danh sách thông tin sách.
Hệ thống truy vấn cơ sở dữ liệu lấy thông tin sách mà thủ thư muốn xem chi tiết.
Hệ thống hiển thị thông tin dưới dạng biểu mẫu bao gồm: ID sách, tên sách, tên tác giả, nhà xuất bản, danh mục,  trạng thái số lượng sách.
Kết thúc Use-case.
A4 –  Cập nhật thông tin sách: Khi thủ thư chọn chọn chức năng cập nhật thông tin trên biểu mẫu thông tin sách.
Hệ thống hiển thị biểu mẫu thông tin hiện tại ở dạng có thể chỉnh sửa.
Thủ thư chọn thông tin cần cập nhật, nhập thông tin mới vào ô tương ứng                   và chọn Lưu.
Hệ thống kiểm tra tính hợp lệ của thông tin mới.
Hệ thống lưu thông tin mới vào cơ sở dữ liệu và thông báo “cập nhật thành công”.
Hiển thị biểu mẫu thông tin sách theo thông tin mới vừa cập nhật.
Kết thúc Use case.
A5 – Xóa sách: Khi thủ thư chọn chức năng xóa sách trên biểu mẫu thông tin sách.
Hệ thống hiển thị hộp thoại xác nhận xóa sách.
Thủ thư chọn xác nhận.
Hệ thống thông báo: “Xóa sách thành công”, cập nhật danh sách thông tin sách và danh sách danh mục sách.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy ID sách phù hợp với ID do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Thông tin không hợp lệ: Khi thủ thư nhập thông tin sai định dạng ban đầu của hệ thống trong quá trình thêm và cập nhật thông tin sách.
Hệ thống xác định lỗi sai và hiển thị thông báo lỗi cụ thể và xóa dữ liệu thông tin sai đã nhập.
Quay lại bước nhập thông tin.
A3 – Xóa sách thất bại: Khi hệ thống phát hiện sách chưa được thu hồi toàn bộ về thư viện.
Hệ thống thông báo lý do: “Chưa thu hồi toàn bộ sách về thư viện ”.
Quay lại bước A3.2 của luồng sự kiện chính.


















Case 9: Quản Lý Danh Mục Sách
Tiêu Đề
Nội Dung
Tên Use Case
Quản lý mục sách
Mô Tả
Use case cho phép thủ thư xem danh sách danh mục sách có trong thư viện, tìm kiếm, xem chi tiết, thêm, cập nhật và xóa danh mục sách.
Actors
Thủ thư
Sự Kiện Kích Hoạt
Khi thủ thư chọn chức năng danh mục từ mục quản lý trên trang chủ của hệ thống.
Tiền Điều Kiện
Thủ thư đã đăng nhập thành công vào hệ thống.
Hậu Điều Kiện
Hệ thống hiển thị thông tin danh mục sách dưới dạng bảng gồm: ID danh mục, tên danh mục, vị trí và số lượng sách có trong danh mục.
Hệ thống cung cấp chức năng tìm kiếm, thêm, cập nhật và xoá thông tin danh mục sách.
Luồng Sự Kiện Chính
Hệ thống hiển thị danh sách thông tin danh mục sách.
A1 – Chức năng tìm kiếm: Hệ thống truy vấn danh sách thông tin danh mục thông qua ID hoặc tên danh mục do thủ thư nhập.
Thủ thư nhập ID hoặc tên danh mục cần tìm kiếm.
Hệ thống truy xuất thông tin danh mục thông qua từ khoá do thủ thư cung cấp.
Kết thúc Use case.
A2 –  Thêm danh mục sách: Khi thủ thư chọn chức năng thêm trên bảng danh sách thông tin danh mục sách.
Hệ thống hiển thị biểu mẫu thêm danh mục sách vào thư viện.
Thủ thư nhập thông tin sách theo biểu mẫu bao gồm: ID danh mục, tên danh mục, số lượng sách dự kiến và chọn vị trí danh mục trong thư viện.
Hệ thống kiểm tra tính hợp lệ của thông tin danh mục sách.
Hệ thống lưu thông tin danh mục sách mới vào danh sách thông tin danh mục sách và thông báo: “cập nhật thành công”.
Hệ thống cập nhật danh sách thông tin danh mục sách.
Kết thúc Use-case.
A3 –  Cập nhật thông tin danh mục sách: Khi thủ thư chọn chọn chức năng cập nhật thông tin trên bảng danh sách thông tin danh mục sách.
Hệ thống hiển thị biểu mẫu thông tin hiện tại ở dạng có thể chỉnh sửa.
Thủ thư chọn thông tin cần cập nhật, nhập thông tin mới vào ô tương ứng                   và chọn Lưu.
Hệ thống kiểm tra tính hợp lệ của thông tin mới.
Hệ thống lưu thông tin mới vào cơ sở dữ liệu và thông báo “cập nhật thành công”.
Hiển thị danh sách thông tin danh mục sách theo thông tin mới vừa cập nhật.
Kết thúc Use case.
A4 – Xóa danh mục sách: Khi thủ thư chọn chức năng xóa sách trên danh sách thông tin danh mục sách.
Hệ thống hiển thị hộp thoại xác nhận xóa sách.
Thủ thư chọn xác nhận.
Hệ thống thông báo: “Xóa danh mục sách thành công”, cập nhật danh sách thông tin danh mục sách.
Kết thúc Use case.
Luồng Sự Kiện Phụ
A1 – Không tìm thấy thông tin phù hợp: Khi hệ thống không tìm thấy thông tin phù hợp với từ khoá do thủ thư cung cấp.
Hệ thống hiển thị thông báo: “Không tìm thấy dữ liệu phù hợp với từ khóa “…” vui lòng kiểm tra lại”.
Quay lại bước A1.1 trong  luồng sự kiện chính.
A2 – Thông tin không hợp lệ: Khi thủ thư nhập thông tin sai định dạng ban đầu của hệ thống trong quá trình thêm và cập nhật thông tin danh mục sách.
Hệ thống xác định lỗi sai và hiển thị thông báo lỗi cụ thể và xóa dữ liệu thông tin sai đã nhập.
Quay lại bước nhập thông tin.
A3 – Xóa danh mục sách thất bại: Khi hệ thống phát hiện còn sách trong danh mục sách.
Hệ thống thông báo lý do: “Còn sách chưa chuyển ra khỏi danh mục”.
Quay lại bước 1 của luồng sự kiện chính.
A4 – Thêm danh mục sách thất bại: Khi hệ thống phát hiện vị trí được chọn không đủ chỗ đáp ứng với số lượng sách dự kiến.
Hệ thống thông báo: “Cần chọn vị trí khác cho danh mục”.
Quay lại bước A2.2 và giữ nguyên toàn bộ thông tin trên biểu mẫu nhập thêm danh mục sách và để trống vị trí danh mục.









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


