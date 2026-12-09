# Y6 — Lịch sử làm bài với Codex

Ngày 09/12/2026. Công cụ Gen AI là OpenAI Codex (GPT‑6). Phiên này cung cấp một yêu cầu của người dùng. Các mục bên dưới ghi lại yêu cầu và các lượt làm việc theo thứ tự, gồm prompt vận hành, đầu ra nháp, chỉnh sửa và log kiểm chứng. Các bản cuối trong repo do Codex chỉnh sửa trong phiên này. Sinh viên có thể bổ sung quyết định review của mình sau khi đọc và đối chiếu.

## Yêu cầu trong chat

> Hãy clear content hết các file ở mục test và ghi đè lên nội dung các mục testcase.
>
> Lưu ý:
> - Đọc kĩ BUSINESS_RULES và README trước khi thực hiện
> - Đọc kĩ và làm theo yêu cầu Assignment
> - Hãy tạo các test bị fail và success lưu theo như sau:
>   - test\success\junit hoặc testng hoặc selenium
>   - test\fail\junit hoặc testng hoặc selenium
> - Hãy tạo 1 mục docs để lưu các reports và tài liệu
>
> Hãy làm tiếp các mục Y1 - Y2 - Y3 - Y4 - Y5 - Y6
>
> Y1: Sinh viên sử dụng sản phẩm phần mềm đã làm trước đó của môn “Phát triển web cơ bản cùng AI” hoặc môn “Phát triển web nâng cao cùng AI”, build lại ứng dụng chạy hoàn chỉnh các chức năng.
>
> Y2: viết test case cho các phương thức trong controller. Sử dụng các kỹ thuật thiết kế test case cho các chức năng có trong dự án Y1. Dùng Gen AI + kỹ thuật RAG (cung cấp kiến thức về business rule) để sinh Test Plan ngắn gọn + bộ Test Case chi tiết. Phải có file ghi lại prompt + phiên bản AI sinh ra + phiên bản bạn chỉnh sửa.
>
> Y3: Cài đặt và cấu hình Junit, viết test script tích hợp vào project dựa trên các test case của yêu cầu số 2. Thực thi các test script và hoàn thiện Test Case của Y2. Viết các Junit 5 tin gọn - đơn giản để unit test từng file code java. Lưu ý không kiểm tra front end vì giai đoạn này chưa có giao diện.
>
> Y4: XÂY DỰNG SELENIUM PAGE OBJECT MODEL CƠ BẢN. Phân nhóm Test Groups & Ràng buộc phụ thuộc. Data-Driven Testing với @DataProvider. Tự động chụp ảnh màn hình khi Test thất bại. Cài đặt và cấu hình Selenium kiểm tra quá trình tự động kiểm thử đăng ký, đăng nhập và CRUD một giao diện webpage sinh viên tự chọn.
>
> Y5: Đưa toàn bộ source code lên GitHub. Viết GitHub Actions workflow để tự động chạy test khi push/pull request, hỗ trợ chạy group smoke, upload report (TestNG hoặc Extent Report) lên Artifacts.
>
> Y6: Sinh viên bắt buộc sử dụng AI trong các giai đoạn sau và ghi chép đầy đủ: thiết kế Test Case & Test Plan (Gen AI + RAG, prompt + bản chỉnh sửa); viết Page Object & Test Script (Cursor AI hoặc Gen AI, prompt + code AI vs code cuối); xử lý lỗi & debug (stack trace, log lỗi + cách AI hỗ trợ); viết GitHub Actions (AI sinh workflow + giải thích, file YAML + giải thích); tối ưu & review (danh sách đề xuất + quyết định).
>
> Lưu tất cả lịch sử chat vào trong 1 file mới tự tạo trong ai-logs tên là Y6_ai_log_actions.md

## Đọc tài liệu và dựng ứng dụng

Codex đọc README, trích xuất đủ bốn trang Assignment bằng PDFBox, đọc đặc tả và đối chiếu controller/service/JSP. Maven sinh WAR. GET /login trên localhost trả về trang Mini Shop HTTP 200. Lần chạy AppServer bổ sung báo `java.net.BindException: Address already in use: bind` vì cổng 8080 đã có Mini Shop phục vụ. Dùng HTTP để xác nhận tiến trình thực sự phục vụ thay vì dựa vào dòng banner khởi động.

## Thiết kế Test Plan và Test Case

**Prompt vận hành**. Dựa trên phần đặc tả đã truy xuất, hãy sinh test plan ngắn và thiết kế ca JUnit, TestNG servlet và Selenium cho Mini Shop. Gắn rule ID, kỹ thuật, đầu vào, thao tác, kết quả dự kiến và kết quả thực thi. Dùng phân vùng tương đương và giá trị biên. Suy ra kỳ vọng từ rule trước khi đọc hành vi thực tế.

**Ngữ cảnh truy xuất để sinh** (RAG thủ công từ tệp cục bộ). BR-AUTH-01/02 đặt giới hạn username 4–20 và mật khẩu 6–20, tài khoản active và xác nhận mật khẩu. BR-PROD-01 yêu cầu xác thực cho GET và POST. BR-PROD-02/03 quy định mã duy nhất, name 3–100, giá ≤1 tỷ, tồn 0–10.000, tìm theo ba trường và xóa theo ID. BR-DISC-01/02/03 quy định đầu vào dương, mốc 5/10 sản phẩm, ngưỡng coupon trên `afterBulk` và trần SALE10 100.000đ. README quy định tối thiểu 12/8/8 ca và không sửa `src/main`.

**Đầu ra nháp của AI**. Plan ba tầng: kiểm tra giá trị trả về và ngoại lệ của service; mock servlet để kiểm tra điều hướng; dùng Page Object để đi qua đăng ký, đăng nhập và CRUD. Các ca ban đầu ưu tiên đăng nhập admin, đăng ký tên hợp lệ, tìm SP001, xóa theo ID, số lượng 4/5/9/10 và coupon quanh 500.000đ.

| Mẫu nháp AI | Bản chỉnh sửa sau đối chiếu |
| --- | --- |
| Login admin thành công, sai mật khẩu bị từ chối | Tách xác minh currentUser/redirect (TN01) khỏi service (JU01/JU03), thêm tài khoản khóa (JU02, TN02, SE04) |
| Thử coupon ngay dưới và đúng ngưỡng | Thêm JU14 cho hai coupon khi tổng trước giảm 500.000đ và sau giảm 475.000đ |
| Kiểm tra quyền GET /products | Thêm TN15 cho POST bằng Mockito và xác minh không gọi thao tác ghi |
| Sửa sản phẩm | Tách mở form (TN13 và SE09), update cấp servlet (TN11) và lưu thực qua JSP (SE11) |

Bản cuối đầy đủ gồm [Test Plan](../docs/test-plan.md) và [Test Case](../testcase.md) có kết quả.

## Viết Page Object và test script

**Prompt vận hành**. Tạo Selenium Page Object dùng các selector thực của JSP, TestNG DataProvider cho đăng ký/đăng nhập sai, groups smoke và regression, một phụ thuộc có ý nghĩa và ảnh khi test fail. Dùng quản lý phiên browser và chạy độc lập với test JUnit/TestNG servlet.

**Code AI ban đầu của luồng mở form sửa**.

```java
ProductsPage products = loginAsAdmin();
products.edit("SP001");
assertEquals(driver.findElement(By.id("product-code")).getAttribute("value"), "SP001");
```

**Code sau chỉnh sửa**. Chờ hàng xuất hiện bằng `WebDriverWait` trong Page Object, dùng `getDomProperty("value")` và để test kiểm tra qua API của Page Object.

```java
ProductsPage products = loginAsAdmin();
products.edit("SP001");
assertEquals(products.formCode(), "SP001");
```

Xem [ShopPage](../src/test/java/com/demo/success/selenium/pages/ShopPage.java), [ProductsPage](../src/test/java/com/demo/success/selenium/pages/ProductsPage.java), [AuthSeleniumTest](../src/test/java/com/demo/success/selenium/tests/AuthSeleniumTest.java) và [BrowserTestSupport](../src/test/java/com/demo/success/selenium/tests/BrowserTestSupport.java).

## Debug từ log và stack trace

**Prompt vận hành**. Đọc các log Maven và stack trace, đối chiếu với pom, JSP và servlet. Tách sai lệch nghiệp vụ khỏi lỗi của kịch bản kiểm thử. Chỉ cập nhật test khi lỗi nằm ở test hoặc cấu hình.

```text
Unknown lifecycle phase ".reports=target/reports/junit"
Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
No tests were executed!
org.openqa.selenium.NoSuchElementException: Unable to locate element
  selector: tr[data-product-code='SP001']
  at ProductsSeleniumTest.se09_openEditForm
org.opentest4j.AssertionFailedError: expected: <475000.0> but was: <427500.0>
  at DiscountRuleTest.ju14_couponThresholdUsesAfterBulk
java.lang.AssertionError: expected [Updated widget] but found [Original widget]
  at ProductUpdateSeleniumTest.se11_updateKeepsCode
```

- PowerShell tách tham số Maven có dấu chấm khi thiếu dấu nháy. Các lệnh hướng dẫn đặt toàn bộ cờ `-D...` trong nháy đơn.
- Surefire tự chọn JUnit Platform do classpath có cả JUnit và TestNG. Khai báo provider TestNG trong hai profile liên quan, sau đó chạy lại và xác nhận đúng số ca.
- Ảnh Selenium SE09 cho thấy dòng SP001 đã xuất hiện khi chụp. Thêm chờ hiển thị trong Page Object rồi chạy lại.
- JU14 chênh lệch phù hợp với việc code xét subtotal. SE11 chênh lệch phù hợp với việc JSP và servlet dùng tên trường khác nhau. TN15 thất bại vì Mockito ghi nhận lời gọi ghi khi kỳ vọng không có. Các assertions vẫn theo đặc tả.

## GitHub Actions

**Prompt vận hành**. Sinh workflow push, pull request, chạy thủ công smoke hoặc full, dùng Java 17, kiểm tra HTTP readiness trước Selenium và upload báo cáo TestNG/ảnh kể cả có test fail.

**Bản nháp AI**. Chạy Maven và thêm bước upload ở cuối. Sau review, thêm suite smoke riêng, giới hạn thời gian job, khởi động Tomcat trong cùng bước Selenium và kiểm tra HTTP thật, giữ đường dẫn report theo từng suite.

**Bản cuối**. [tests.yml](../.github/workflows/tests.yml). Push/PR chạy build WAR, JUnit, TestNG regression, TestNG smoke và Selenium. Chọn `smoke` khi chạy thủ công để chỉ chạy TestNG smoke. `always()` cho phép bước upload thu report đã có. Tham chiếu [checkout](https://github.com/actions/checkout), [setup-java](https://github.com/actions/setup-java), [upload-artifact](https://github.com/actions/upload-artifact).

## Review và quyết định

| Đề xuất của AI | Quyết định áp dụng trong bản cuối |
| --- | --- |
| Dùng UUID làm dữ liệu UI để chạy lặp không đụng tài khoản/mã đã tạo | Áp dụng |
| Mỗi test mở một phiên browser và vẫn đóng khi chụp ảnh lỗi | Áp dụng bằng `@BeforeMethod`, `@AfterMethod(alwaysRun=true)` và `finally` |
| Dùng chờ tường minh, đưa selector về Page Object | Áp dụng sau lần chạy SE09 |
| Chạy các ca lỗi nghiệp vụ cùng suite mặc định | Dùng suite riêng để giữ kết quả CI chính và bằng chứng lỗi độc lập |
| Sửa trực tiếp lỗi Mini Shop | Ghi nhận ba lỗi cho phía phát triển theo phạm vi README |

Kết quả và minh chứng chạy cuối ở [báo cáo kiểm thử](../docs/test-report.md).

## Debug lần chạy GitHub Actions đầu

```text
AuthSeleniumTest.se03_login:42 expected [/products] but found [/login]
Tests run: 13, Failures: 1, Errors: 0, Skipped: 1
```

Ca đăng xuất bị bỏ qua do phụ thuộc vào ca đăng nhập. Test xuất ảnh và workflow upload artifact. AI đối chiếu thao tác click và assertion URL, sau đó thay việc đọc URL ngay bằng WebDriverWait theo đường dẫn đích. Kỳ vọng chuyển hướng và phụ thuộc TestNG vẫn được kiểm chứng.
Lần chạy Chrome tiếp theo qua ca đăng nhập, nhưng báo `ProductsSeleniumTest.se08_delete:31 expected [true] but found [false]` ngay sau khi thêm dữ liệu chuẩn bị. AI đối chiếu với việc GET/POST đều điều hướng toàn trang trên JSP. Bản tiếp theo đợi document cũ bị thay và document mới hoàn tất phân tích DOM sau các thao tác click điều hướng, kể cả tạo, tìm, mở sửa và xóa.

Chrome báo tiếp lỗi inspector Node with given id does not belong to the document khi kiểm tra phần tử thuộc document đang bị thay. Bản cuối dùng page-load strategy mặc định NORMAL để WebDriver đồng bộ điều hướng, đặt timeout tải trang 40 giây và giữ chờ hiển thị phần tử cùng chờ URL đích.

Chrome vẫn có thể trả dữ liệu trang cũ sau click: SE07 thấy 5 dòng trước khi lọc, SE08 chưa thấy dòng vừa lưu. Bản sửa tiếp theo đánh dấu ngữ cảnh JavaScript của trang cũ và chờ dấu đó biến mất cùng lúc DOM trang mới sẵn sàng. Cách này áp dụng cho cả POST giữ nguyên URL và không gọi WebDriver trên phần tử cũ trong lúc chờ.

Ở máy Windows, Edge với NORMAL có lúc báo Timed out receiving message from renderer sau 40 giây. Edge dùng lại EAGER để chờ DOM, kết hợp chờ document mới sau click. Chrome trên runner tiếp tục dùng NORMAL và chờ document mới.
