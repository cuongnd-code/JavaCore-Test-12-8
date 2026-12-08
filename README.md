# Java Core - ArrayList & String Processing

Bài tập thực hành xử lý danh sách chuỗi (`ArrayList<String>`) theo mô hình phân tầng `Interface` - `Service Implementation` trong Java Core.

## Mô tả bài toán
Cho một danh sách các chuỗi (`ArrayList<String>`):
1. Lọc ra các phần tử có chứa ký tự `@`.
2. Giữ lại ký tự `@` cuối cùng, loại bỏ tất cả các ký tự `@` dư thừa đứng phía trước.
3. Thay thế phần tên miền phía sau ký tự `@` cuối cùng bằng `...` (định dạng `<prefix>@...`).

## Cấu trúc thư mục
```text
src/
├── MainApplication.java                  # Điểm chạy chương trình và hiển thị kết quả
└── service/
    ├── IEmailMaskingService.java         # Interface khai báo nghiệp vụ xử lý
    └── impl/
        └── EmailMaskingServiceImpl.java  # Cài đặt chi tiết logic lọc và định dạng chuỗi
```

## Hướng dẫn biên dịch và chạy

Mở Terminal tại thư mục gốc của dự án và chạy:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/MainApplication.java
java -Dfile.encoding=UTF-8 -cp out MainApplication
```

*(Trên Windows PowerShell, đặt dấu ngoặc kép quanh tham số `-D` để tránh lỗi cú pháp):*
```powershell
javac -encoding UTF-8 -d out -sourcepath src src/MainApplication.java
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp out MainApplication
```
