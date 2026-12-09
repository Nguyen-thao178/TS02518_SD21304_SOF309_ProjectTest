# Test Plan — Mini Shop

## Mục tiêu

Đối chiếu xác thực, phân quyền, quản lý sản phẩm và tính tiền với [BUSINESS_RULES](../BUSINESS_RULES.md). Phạm vi bài kiểm thử lấy từ [README](../README.md) và [Assignment](../Assignment.pdf).

| Tầng | Phương pháp | Dữ liệu và điều kiện |
| --- | --- | --- |
| JUnit 5 | Phân vùng tương đương, giá trị biên và đầu vào sai cho service, kiểm tra dữ liệu mẫu và model | Reset kho CSV trước từng ca có trạng thái |
| TestNG | Giả lập request, response, session, dispatcher và service. Xác minh điều hướng, thuộc tính và lời gọi service | Mock mới mỗi lần thực thi. Smoke gồm đăng nhập, đăng ký và chuyển hướng GET khi chưa đăng nhập |
| Selenium | Kiểm thử hành vi trên JSP bằng Page Object, DataProvider và ca đăng xuất phụ thuộc kết quả đăng nhập | Mini Shop chạy localhost, trình duyệt headless mới cho mỗi ca, mã dữ liệu phát sinh riêng |

Ưu tiên luồng đăng nhập, phân quyền và cập nhật dữ liệu. Với coupon, chọn cả đơn hàng có tổng trước giảm và sau giảm nằm hai phía của ngưỡng. Tiêu chí hoàn thành kiểm thử là suite chính chạy hết, các sai lệch nghiệp vụ có ca độc lập, và lưu report cùng ảnh Selenium. Kết quả từng ca và phương pháp thiết kế nằm trong [testcase.md](../testcase.md).
