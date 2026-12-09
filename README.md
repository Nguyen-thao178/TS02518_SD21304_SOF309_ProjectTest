# Mini Shop — Đề bài Kiểm thử Tự động (SOF309)

Dự án mẫu môn **SOF309 — Kiểm thử nâng cao cùng AI (Java)** sử dụng kiến trúc **Servlet – JSP + Embedded Tomcat + dữ liệu file CSV** (không cần cài đặt Tomcat ngoài hay Database).

> **Nguyên tắc làm bài:** Sinh viên clone repository này về, **chỉ viết phần Test và Tài liệu** (tuyệt đối **không tự ý sửa code phần DEV** trong `src/main/`). Các test case phải được thiết kế bám sát đặc tả nghiệp vụ chuẩn trong `BUSINESS_RULES.md` và ghi nhận trung thực kết quả thực thi thực tế.

---

## 1. Yêu cầu bài kiểm tra (Sinh viên phải hoàn thành)

### Yêu cầu 1: Thiết kế Test Case (`testcase.md`)

* Sử dụng **Gen AI + kỹ thuật RAG** (nạp `BUSINESS_RULES.md` làm ngữ cảnh) để thiết kế Test Case (áp dụng phân vùng tương đương, giá trị biên, negative test).
* Ghi đầy đủ vào file `testcase.md`, **chia rõ từng test case thuộc phần nào**:
  1. **JUnit 5** (Unit Test tầng `Service`)
  2. **TestNG** (Servlet Test & Group `smoke`)
  3. **Selenium** (E2E UI Test)
* **Số lượng tối thiểu: 28 Test Cases** (JUnit ≥ 12 TC, TestNG ≥ 8 TC, Selenium ≥ 8 TC).
* Cập nhật kết quả `Pass` / `Fail` thực tế sau khi chạy code test.

### Yêu cầu 2: Viết code kiểm thử cho 3 công cụ (`src/test/java/com/demo/`)

1. **JUnit 5** (`src/test/java/com/demo/success/junit/` — **tối thiểu 12 Test Cases**):
   * Viết Unit Test cho cả 3 class `AuthService`, `ProductService`, `DiscountService` (bao gồm case hợp lệ, không hợp lệ và giá trị biên).
   * Khuyến khích dùng `@ParameterizedTest`, `@BeforeEach` (gọi `DataStore.getInstance().reset()`), `Assertions` và Mockito khi cần.
2. **TestNG** (`src/test/java/com/demo/success/testng/` + `testng.xml` — **tối thiểu 8 Test Cases**):
   * Viết test cho tầng `Servlet` (`LoginServlet`, `RegisterServlet`, `ProductServlet`) bằng cách mock `HttpServletRequest`, `HttpServletResponse`, `HttpSession`, `RequestDispatcher`.
   * Phân nhóm test rõ ràng với `groups = {"smoke", "regression"}` (ít nhất **3 Test Cases** thuộc group `smoke`) và cấu hình `testng.xml` để chạy được riêng group `smoke`.
3. **Selenium WebDriver** (`src/test/java/com/demo/success/selenium/` — **tối thiểu 8 Test Cases**):
   * Áp dụng mô hình **Page Object Model (POM)** (`pages/` và `tests/`).
   * Kiểm thử tự động đầy đủ 3 luồng giao diện: **Đăng ký** (`/register` — ≥ 2 TC), **Đăng nhập** (`/login` — ≥ 2 TC), và **CRUD + Tìm kiếm Sản phẩm** (`/products` — ≥ 4 TC).

### Yêu cầu 3: Xuất Test Report (Báo cáo kiểm thử)

Sinh viên phải cấu hình và xuất đầy đủ **Test Report** cho các bộ test đã chạy:

* **JUnit 5:** Báo cáo Maven Surefire (`target/surefire-reports/`).
* **TestNG:** Xuất **TestNG HTML Report** (`target/surefire-reports/emailable-report.html` hoặc `index.html`) và/hoặc **Extent Report** (thư viện `extentreports` đã được khai báo sẵn trong `pom.xml`).
* **Selenium:** Xuất báo cáo kết quả chạy UI (Extent Report / Surefire Report) kèm **ảnh chụp màn hình (screenshot)** cho các bước/case kiểm thử quan trọng hoặc khi test thất bại.
* *(Khi tích hợp CI/CD GitHub Actions theo Y5 của Assignment, workflow cần tự động upload các file Test Report này lên **Artifacts**).*

### Yêu cầu 4: Chuẩn bị bảng trình bày / bảo vệ

Khi bảo vệ trước giảng viên, sinh viên trình bày kết quả theo cấu trúc bảng sau:

| Báo cáo / Trình bày        | JUnit                                                  | TestNG                                                                   | Selenium                                                      |
| :----------------------------- | :----------------------------------------------------- | :----------------------------------------------------------------------- | :------------------------------------------------------------ |
| **Testcase**             | Danh sách/số lượng TC trong `testcase.md`        | Danh sách/số lượng TC (có tag `smoke`)                            | Danh sách/số lượng TC UI (Register, Login, CRUD)          |
| **Các class đã code** | `*ServiceTest.java`                                  | `*ServletTestNG.java` + `testng.xml`                                 | `*Page.java` + `*SeleniumTest.java`                       |
| **Kết quả & Report**   | Kết quả chạy `mvn test -Pjunit` + Surefire Report | Kết quả chạy `mvn test -Ptestng` (`smoke`) + TestNG/Extent Report | Kết quả chạy `mvn test -Pselenium` + Report & Screenshot |

*(Nếu dùng AI để sinh Test Case, viết Page Object/Test Script, debug lỗi hoặc review code: lưu lại minh chứng Prompt + bản chỉnh sửa theo yêu cầu Y6 của Assignment.)*

---

## 2. Tài khoản & Dữ liệu mẫu (trong `src/main/resources/data/`)

* **Tài khoản active:** `admin` / `Admin@123` và `sinhvien` / `Sv@12345`
* **Tài khoản bị khóa:** `lockeduser` / `Lock@123`
* **Sản phẩm mẫu:** 4 sản phẩm (`SP001` – `SP004`)

---

## 3. Cách chạy ứng dụng Web (DEV)

```bash
mvn compile exec:java
```

Hoặc chạy trực tiếp hàm `main` trong `src/main/java/com/demo/AppServer.java`.
Sau khi chạy, mở trình duyệt tại: `http://localhost:8080`

---

## 4. Chạy kiểm thử

Dùng JDK 17 và Maven. Selenium dùng Chrome headless mặc định. Có thể dùng Edge với `'-Dshop.browser=edge'`. Nếu đã cài driver tương ứng, truyền đường dẫn bằng `'-Dwebdriver.edge.driver=đường-dẫn'` hoặc `'-Dwebdriver.chrome.driver=đường-dẫn'`. Khởi động ứng dụng ở terminal riêng trước khi chạy Selenium.

```bash
mvn package -Pjunit '-Dshop.reports=target/reports/junit'
mvn test -Ptestng '-Dshop.reports=target/reports/testng'
mvn test -Ptestng '-Dshop.suite=testng-smoke.xml' '-Dshop.reports=target/reports/smoke'
mvn test -Pselenium '-Dshop.reports=target/reports/selenium'
```

Các test nguồn nằm dưới `src/test/java/com/demo/success` và `src/test/java/com/demo/fail`, theo từng framework. Bộ `fail` kiểm chứng sai lệch nghiệp vụ đang tồn tại nên Maven trả mã lỗi sau khi chạy các lệnh sau.

```bash
mvn test -Pjunit '-Djunit.includes=**/fail/junit/*Test.java' '-Dshop.reports=target/reports/junit-fail'
mvn test -Ptestng '-Dshop.suite=testng-fail.xml' '-Dshop.reports=target/reports/testng-fail'
mvn test -Pselenium '-Dshop.suite=selenium-fail.xml' '-Dshop.reports=target/reports/selenium-fail'
```

Maven mặc định xuất báo cáo tại `target/surefire-reports/`. Tham số trong ví dụ giúp lưu riêng từng lượt. Selenium ghi PNG vào `target/screenshots/`. Trên GitHub Actions, push và pull request chạy bộ chính. Chọn **Run workflow → smoke** để chỉ chạy smoke. Report và ảnh nằm trong artifact **mini-shop-test-reports**.

## 5. Tài liệu nộp

- [Test Plan](docs/test-plan.md) và [Test Case](testcase.md)
- [Báo cáo và bảng bảo vệ](docs/test-report.md)
- [Nhật ký Gen AI Y6](ai-logs/Y6_ai_log_actions.md)
