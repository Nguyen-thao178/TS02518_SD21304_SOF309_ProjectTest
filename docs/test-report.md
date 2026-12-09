# Báo cáo kiểm thử — Mini Shop

Ngày chạy 09/12/2026 trên Windows, Maven 3.10.0, JDK 27 biên dịch với `--release 17`, Edge headless. Maven đóng gói thành công `target/mini-shop-servlet-1.0-SNAPSHOT.war`. Embedded Tomcat phục vụ được `/login` và các luồng đăng ký, đăng nhập, đăng xuất, thêm, đọc/tìm kiếm và xóa sản phẩm theo kết quả dưới đây.

## Bảng bảo vệ

| Hạng mục | JUnit 5 | TestNG servlet | Selenium |
| --- | --- | --- | --- |
| Nhóm case theo mã | JU01–JU17 | TN01–TN15 | SE01–SE11 |
| Class | AuthServiceTest, ProductServiceTest, DiscountServiceTest, DataStoreAndModelTest, DiscountRuleTest | LoginServletTestNG, RegisterServletTestNG, ProductServletTestNG, ProductAuthorizationTestNG | AuthSeleniumTest, ProductsSeleniumTest, ProductUpdateSeleniumTest; LoginPage, RegisterPage, ProductsPage |
| Suite chính | 48/48 Pass | 15/15 Pass | 13/13 Pass |
| Smoke | — | 3/3 Pass, chạy lại TN01/TN05/TN08 | SE01/SE03/SE06 có tag smoke |
| Suite xác nhận lỗi | 2 Fail trên JU14 | 1 Fail trên TN15 | 1 Fail trên SE11 |
| Minh chứng | [Surefire](reports/junit/) và [JU14](reports/junit-fail/) | [TestNG HTML](reports/testng/emailable-report.html), [Smoke](reports/smoke/emailable-report.html), [TN15](reports/testng-fail/emailable-report.html) | [TestNG HTML](reports/selenium/emailable-report.html), [SE11](reports/selenium-fail/emailable-report.html), [ảnh thêm](reports/screenshots/create.png), [ảnh lỗi sửa](reports/screenshots/update-failure.png) |

Có **43 mã test case**, **76 lượt Pass**, **4 lượt Fail** trong các suite chính và suite xác nhận lỗi. Ba lượt smoke là lượt chạy lại và không tính vào tổng. Một số case dùng nhiều dòng dữ liệu nên số mã nhỏ hơn số lượt chạy.

## Sai lệch nghiệp vụ

| Mã | Kỳ vọng từ đặc tả | Quan sát |
| --- | --- | --- |
| JU14 | Sau giảm theo số lượng còn 475.000đ, dưới ngưỡng 500.000đ nên không áp mã | SALE10 trả 427.500đ, VIP50K trả 425.000đ. Điều kiện hiện tại xét tổng trước giảm |
| TN15 | POST khi chưa đăng nhập phải redirect và bỏ qua thao tác ghi | Mockito ghi nhận lời gọi ghi khi không có phiên xác thực |
| SE11 | Lưu nội dung sửa giữ nguyên mã sản phẩm | Bảng vẫn hiển thị tên cũ. Trường ẩn của form là `productId` trong khi servlet đọc `id` |

Chi tiết thao tác, dữ liệu, kỳ vọng và trạng thái từng mã nằm trong [testcase.md](../testcase.md). Bản ghi prompt, nháp và debug ở [Y6](../ai-logs/Y6_ai_log_actions.md). `AppServer` được kiểm tra qua build và chạy ứng dụng, còn JUnit kiểm tra các lớp service, kho dữ liệu và model. Các servlet có test với mock và các luồng trang JSP có test Selenium.

JUnit, TestNG regression, smoke và Selenium đã chạy thành công trên runner Ubuntu với Java 17 và Chrome headless. Workflow đã tải lên artifact mini-shop-test-reports. [Lần chạy CI đã xác minh](https://github.com/Nguyen-thao178/TS02518_SD21304_SOF309_ProjectTest/actions/runs/48262507946).
