# Test case — Mini Shop

Tiền điều kiện dùng CSV mẫu cho JUnit, mock mới cho mỗi TestNG và một phiên trình duyệt mới cho mỗi lượt Selenium. Các ca ngoài smoke thuộc regression của TestNG/Selenium. Số trong ngoặc là số lượt chạy theo bộ dữ liệu. Xem [Test Plan](docs/test-plan.md) và [báo cáo](docs/test-report.md).

## JUnit 5 — service, kho dữ liệu và model

| Mã | Quy tắc | Kỹ thuật | Điểm kiểm thử | Dữ liệu và thao tác | Kỳ vọng | Kết quả |
| --- | --- | --- | --- | --- | --- | --- |
| JU01 | BR-AUTH-01 | Tương đương | AuthService.login | Gọi `login(admin, Admin@123)` | Trả user `admin` | Pass (1) |
| JU02 | BR-AUTH-01 | Âm | AuthService.login | Gọi với `lockeduser / Lock@123` | Ném IllegalStateException | Pass (1) |
| JU03 | BR-AUTH-01 | Âm | AuthService.login | Admin sai hoa/thường của mật khẩu, thiếu tài khoản, null username, null password | Ném IllegalArgumentException cho từng dòng | Pass (4) |
| JU04 | BR-AUTH-02 | Biên | AuthService.register | Đăng ký username dài 4 hoặc 20, email mới, `Pass01` và xác nhận giống nhau | USER active, đăng nhập được bằng tài khoản vừa tạo | Pass (2) |
| JU05 | BR-AUTH-02 | Biên, âm | AuthService.register | Username dài 3 hoặc 21, ký tự `!`, `ADMIN`, email sai hoặc trùng, mật khẩu xác nhận khác | Ném IllegalArgumentException, vẫn có 3 user mẫu | Pass (7) |
| JU06 | BR-AUTH-02 | Biên, âm | AuthService.isValidPassword | Chuỗi dài 5, 6, 20, 21; thiếu hoa; thiếu số | Lần lượt false, true, true, false, false, false | Pass (6) |
| JU07 | BR-PROD-02 | Biên | ProductService.create / findById | Mã ` ui001 `, tên dài 3 hoặc 100, cặp giá/tồn 0,01/0 hoặc 1 tỷ/10.000 | Tạo được, mã `UI001`, các biên lưu nguyên và tìm được theo ID | Pass (2) |
| JU08 | BR-PROD-02 | Biên, âm | ProductService.create | Mã trùng hoặc null, tên 2/101, giá 0/1 tỷ + 1, tồn −1/10.001 hoặc danh mục null | Từ chối từng mẫu, 4 sản phẩm mẫu còn nguyên | Pass (9) |
| JU09 | BR-PROD-02 | Tương đương, âm | ProductService.update | Sửa ID 1 giữ mã `sp001`, sau đó thử đổi sang `SP002` | Đổi tên khi giữ mã, từ chối mã sản phẩm khác | Pass (1) |
| JU10 | BR-PROD-03 | Tương đương | ProductService.search / delete | Thêm TEST / Unique widget / Tools rồi tìm theo từng trường và tìm với khoảng trắng. Xóa cùng ID hai lần | Tìm đúng không phân biệt hoa thường. Từ khóa trắng trả tất cả. Xóa trả true rồi false | Pass (1) |
| JU11 | BR-DISC-02 | Biên | DiscountService.calculateFinalPrice | 100.000đ, số lượng 4/5/9/10, coupon null | 400.000 / 475.000 / 855.000 / 900.000đ | Pass (4) |
| JU12 | BR-DISC-03 | Biên | DiscountService.calculateFinalPrice | SL 1; giá 499.999 với SALE10, 500.000 với hai coupon, 1.200.000 với SALE10 | 499.999 / 450.000 / 450.000 / 1.100.000đ | Pass (4) |
| JU13 | BR-DISC-01, BR-DISC-03 | Âm | DiscountService.calculateFinalPrice | Giá 0, SL 0 hoặc coupon UNKNOWN | Ném IllegalArgumentException | Pass (3) |
| JU14 | BR-DISC-03 | Biên | DiscountService.calculateFinalPrice | 100.000đ × 5. Chạy riêng với SALE10 và VIP50K | 475.000đ ở cả hai lượt | Fail (2). 427.500 / 425.000đ |
| JU15 | README §2 | Trạng thái | DataStore.reset | Xóa ID 1 khỏi kho rồi reset, tìm ID 1 và username có khoảng trắng | 4 sản phẩm, ID 1 trở lại, tìm được admin | Pass (1) |
| JU16 | Model | Round-trip | Product | Gán ID, mã, tên, giá, tồn, danh mục rồi đọc lại | Đọc đúng sáu trường đã gán | Pass (1) |
| JU17 | Model | Round-trip | User | Gán ID, tên, mật khẩu, email, role, active rồi đọc lại | Đọc đúng sáu trường đã gán | Pass (1) |

## TestNG — controller

| Mã | Quy tắc | Kỹ thuật | Điểm kiểm thử | Dữ liệu và thao tác | Kỳ vọng | Kết quả |
| --- | --- | --- | --- | --- | --- | --- |
| TN01 | BR-AUTH-01 | Tương đương, smoke | LoginServlet.doPost | Mock AuthService trả User cho admin và session có sẵn | Lưu currentUser và redirect `/shop/products` | Pass (1) |
| TN02 | BR-AUTH-01 | Âm | LoginServlet.doPost | Mock đăng nhập lockeduser ném lỗi khóa | Gắn lỗi, không tạo session, forward login.jsp | Pass (1) |
| TN03 | BR-AUTH-02 | Tương đương | LoginServlet.doGet | Mock `registered=true` | Gắn banner thành công, forward login.jsp | Pass (1) |
| TN04 | Phiên đăng nhập | Chuyển trạng thái | LogoutServlet.doGet | Mock session hiện có | Invalidate session, redirect `/shop/login` | Pass (1) |
| TN05 | BR-AUTH-02 | Tương đương, smoke | RegisterServlet.doPost | Gửi `new_user`, email mới và `Pass01` hai lần | Gọi register đúng đối số, redirect `/shop/login?registered=true` | Pass (1) |
| TN06 | BR-AUTH-02 | Âm | RegisterServlet.doPost | Mock từ chối khi xác nhận `Pass02` | Gắn lỗi, giữ username/email và forward | Pass (1) |
| TN07 | Luồng đăng ký | Tương đương | RegisterServlet.doGet | Gọi GET trang đăng ký | Forward register.jsp | Pass (1) |
| TN08 | BR-PROD-01 | Âm, smoke | ProductServlet.doGet | Mock GET chưa đăng nhập | Redirect `/shop/login`, service không được gọi | Pass (1) |
| TN09 | BR-PROD-03 | Tương đương | ProductServlet.doGet | Mock đã đăng nhập, keyword `sp001` có một kết quả | Gắn danh sách và forward products.jsp | Pass (1) |
| TN10 | BR-PROD-02 | Tương đương | ProductServlet.doPost | Đã đăng nhập, ID rỗng và biểu mẫu hợp lệ | Gọi create, gắn thành công và forward | Pass (1) |
| TN11 | BR-PROD-02 | Tương đương | ProductServlet.doPost | Đã đăng nhập, ID = 1 và biểu mẫu hợp lệ | Gọi update ID 1 và gắn thành công | Pass (1) |
| TN12 | BR-PROD-02 | Âm | ProductServlet.doPost | Đã đăng nhập, giá `abc` | Gắn lỗi số và không gọi create | Pass (1) |
| TN13 | BR-PROD-02 | Tương đương | ProductServlet.doGet | Đã đăng nhập, `action=edit`, ID 1 tồn tại | Gắn editingProduct và forward | Pass (1) |
| TN14 | BR-PROD-03 | Bảng quyết định | ProductServlet.doGet | Đã đăng nhập, mock delete trả true hoặc false | Gắn success khi true và error khi false | Pass (2) |
| TN15 | BR-PROD-01 | Âm | ProductServlet.doPost | Mock request với session vắng mặt | Không gọi thao tác ghi, redirect `/shop/login` | Fail (1). Verify Mockito phát hiện gọi service ghi |

## Selenium — giao diện

| Mã | Quy tắc | Kỹ thuật | Điểm kiểm thử | Dữ liệu và thao tác | Kỳ vọng | Kết quả |
| --- | --- | --- | --- | --- | --- | --- |
| SE01 | BR-AUTH-02 | Tương đương, smoke | RegisterPage, LoginPage | Đăng ký username/email ngẫu nhiên với Pass01 rồi đăng nhập từ trang đích | Đến /login có banner, đăng nhập thấy username mới | Pass (1) |
| SE02 | BR-AUTH-02 | Biên, âm | RegisterPage | Thử username `bad`, email sai, xác nhận khác với các trường còn lại hợp lệ | Ở /register, hiện lỗi đúng trường | Pass (3) |
| SE03 | BR-AUTH-01 | Tương đương, smoke | LoginPage | Đăng nhập admin hợp lệ | Đến /products và thấy lời chào admin | Pass (1) |
| SE04 | BR-AUTH-01 | Âm | LoginPage | Thử admin sai mật khẩu và lockeduser đúng mật khẩu | Ở /login, thông báo tương ứng | Pass (2) |
| SE05 | BR-PROD-01 | Chuyển trạng thái | ProductsPage | Sau smoke đăng nhập, mở phiên riêng. Đăng xuất và mở /products | Cả hai bước dẫn về /login | Pass (1) |
| SE06 | BR-PROD-02 | Tương đương, smoke | ProductsPage | Đăng nhập, thêm mã mới với tên New widget, giá 2000, tồn 1 | Tên xuất hiện trong bảng và hiện thông báo thêm thành công | Pass (1) |
| SE07 | BR-PROD-03 | Tương đương | ProductsPage | Đăng nhập, tìm `sp001` | Bảng chỉ còn SP001 | Pass (1) |
| SE08 | BR-PROD-03 | Chuyển trạng thái | ProductsPage | Đăng nhập, tạo sản phẩm riêng rồi bấm Xóa đúng dòng | Dòng biến mất, hiện thông báo xóa | Pass (1) |
| SE09 | BR-PROD-02 | Tương đương | ProductsPage | Đăng nhập và bấm Sửa dòng SP001 | Form nạp mã SP001 | Pass (1) |
| SE10 | BR-PROD-02 | Âm | ProductsPage | Đăng nhập, thử lưu sản phẩm mới với mã SP001 | Hiện lỗi mã trùng | Pass (1) |
| SE11 | BR-PROD-02 | Chuyển trạng thái | ProductsPage | Tạo Original widget, mở Sửa, giữ mã, đổi tên thành Updated widget rồi lưu | Dòng cũ có tên Updated widget | Fail (1). Tên vẫn là Original widget |
