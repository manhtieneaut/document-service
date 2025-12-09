# Logic Nghiệp vụ Cốt lõi: Nhập liệu Động và Xem trước

Mục tiêu chính của tính năng này là cho phép người dùng **tương tác trực tiếp** với mẫu tài liệu, tự động hiển thị các trường nhập liệu tương ứng với các biến **(@value)** được định nghĩa trong mẫu.

## 1. Mô hình Dữ liệu (Data Model)

Chúng ta sử dụng Entity `ContractTemplate` và cấu trúc JSON `placeholders` để lưu trữ siêu dữ liệu (metadata) của các biến cần điền.

### Entity: `ContractTemplate`

| Trường | Kiểu dữ liệu | Mô tả |
| :--- | :--- | :--- |
| `id` | Long | Khóa chính. |
| `name` | String | Tên mẫu (ví dụ: Hợp đồng Thuê Nhà). |
| `templateContent` | String | Nội dung mẫu thô (HTML/Markdown) chứa các placeholder. |
| **`placeholders`** | **String (JSON)** | Danh sách các biến cần điền. **Đây là nguồn dữ liệu chính để sinh Form.** |

### Cấu trúc JSON cho `placeholders`

JSON này giúp Frontend biết cần tạo loại ô nhập liệu nào.

```json
[
  {
    "key": "customer_name",
    "label": "Tên Khách hàng",
    "type": "text",
    "required": true
  },
  {
    "key": "contract_date",
    "label": "Ngày Ký kết",
    "type": "date",
    "required": true
  }
]