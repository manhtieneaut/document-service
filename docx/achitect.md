# Kiến trúc Dự án: Dịch vụ Tạo Tài liệu Động (`ContractService`)

## 1. Mục tiêu Dự án

Dịch vụ này được thiết kế như một **Microservice** độc lập, chuyên trách việc quản lý các mẫu hợp đồng, cho phép người dùng **điền giá trị động (@value) thông qua giao diện web**, và xuất ra tài liệu cuối cùng (Word/PDF).

Dự án ưu tiên tính **trực quan**, cho phép người dùng **xem trước kết quả ngay lập tức** mà không cần gọi API xuất file nặng.

***

## 2. Công nghệ Cốt lõi (Technology Stack)

| Hạng mục | Công nghệ                                     | Mục đích |
| :--- |:----------------------------------------------| :--- |
| **Nền tảng** | **Java 21+**                                  | Ngôn ngữ lập trình chính. |
| **Backend** | **Spring Boot 3**                             | Khung phát triển ứng dụng microservice, dễ triển khai và cấu hình. |
| **Web/API** | **Spring Web (RESTful API)**                  | Cung cấp các endpoint để quản lý mẫu và xử lý dữ liệu đầu vào. |
| **Bảo mật** | **Spring Security**                           | Xác thực người dùng và phân quyền truy cập các endpoint. |
| **CSDL** | **Spring Data JPA & PostgreSQL/MySql**        | Lưu trữ mẫu, siêu dữ liệu biến, và các hợp đồng đã tạo. |
| **Giao diện** | **Thymeleaf / HTML/CSS/JavaScript**           | Xây dựng giao diện Web cho việc quản lý mẫu và form nhập liệu động. |
| **Tạo File** | **Apache POI** (Word/Excel) / **iText** (PDF) | Thư viện chuyên dụng để thao tác và xuất file tài liệu nháp. |

***

## 3. Cấu trúc Lớp (Layered Architecture)

Dự án áp dụng kiến trúc phân lớp tiêu chuẩn của Spring Boot để **tách biệt rõ ràng các trách nhiệm** (Separation of Concerns):

| Lớp | Trách nhiệm | Mô tả |
| :--- | :--- | :--- |
| **`Controller`** | Xử lý yêu cầu HTTP. | Nhận yêu cầu từ Frontend (GET, POST), gọi lớp `Service` tương ứng, và trả về Response. |
| **`Service`** | **Logic nghiệp vụ chính.** | Chứa logic phức tạp như phân tích cú pháp biến, xem trước tài liệu, và điều phối quá trình tạo file. |
| **`Repository`** | Truy cập dữ liệu. | Giao tiếp với PostgreSQL thông qua Spring Data JPA (CRUD). |
| **`Entity/Model`** | Đại diện dữ liệu. | Ánh xạ cấu trúc bảng CSDL (ví dụ: `ContractTemplate`, `Contract`). |
| **`Util/Helper`** | Chức năng hỗ trợ. | Chứa các lớp tiện ích, ví dụ: `DocumentParser` (phân tích biến), `FileExporter` (xử lý Apache POI/iText). |

***

## 4. Tách Tác vụ (Task Separation)

Dự án được thiết kế để phân chia rõ ràng các tác vụ phức tạp nhằm tối ưu hóa hiệu suất và khả năng mở rộng:

| Tác vụ | Vị trí Xử lý | Lợi ích |
| :--- | :--- | :--- |
| **Quản lý Mẫu** | `TemplateService` | Lưu và truy xuất siêu dữ liệu mẫu (`placeholders` JSON). |
| **Phân tích Biến (Parsing)** | **Frontend (JavaScript)** / `DocumentParser` Utility | Frontend quét nội dung mẫu thô để tự động sinh Form nhập liệu và Live Preview cục bộ (giảm tải Backend). |
| **Xem trước (Preview)** | `DocumentService` + Thymeleaf | API xem trước nhận dữ liệu và sử dụng **Thymeleaf** để *render* nội dung HTML/văn bản đã điền, **không tạo file nhị phân** (Word/PDF). |
| **Tạo File Chính thức** | `FileExporter` Utility (sử dụng POI/iText) | Chỉ thực hiện khi người dùng xác nhận. **Tác vụ này tốn kém tài nguyên nên được tách biệt để không ảnh hưởng đến API khác.** |