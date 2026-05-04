# White Box Testing - DGKDCLPM TH4

## Mô tả Dự án
Đây là một bài thực hành về **Kiểm thử Hộp Trắng (White-Box Testing)** sử dụng Java và JUnit. Dự án bao gồm các hàm toán học khác nhau và các ca kiểm thử toàn diện được thiết kế để đạt mức bao phủ cao nhất có thể.

## Các Hàm Được Triển khai

1. **calculateRectanglePerimeter** - Tính chu vi hình chữ nhật
2. **calculateRectangleArea** - Tính diện tích hình chữ nhật
3. **solveQuadraticEquation** - Giải phương trình bậc 2 (ax² + bx + c = 0)
4. **getDaysInMonth** - Tính số ngày trong một tháng (có xét năm nhuận)
5. **isPrime** - Kiểm tra số n có phải là số nguyên tố không
6. **calculateAlternatingSum** - Tính tổng S = 1 - 2 + 3 - 4 + ... ± n
7. **findGCD** - Tìm ước số chung lớn nhất (UCLN) của a và b
8. **factorial** - Tính giai thừa của n (n!)
9. **calculateSumOfFactorials** - Tính tổng S = 1! + 2! + 3! + ... + n!

## Yêu cầu Kỹ thuật

- Java 11 trở lên
- Maven 3.6+
- JUnit 4.13.2

## Cấu trúc Dự án

```
DGKDCLPM_TH4-23010328/
├── pom.xml
├── README.md
├── TEST_CASES.md
├── src/
│   ├── main/java/com/whiteboxtesting/
│   │   └── MathUtils.java
│   └── test/java/com/whiteboxtesting/
│       └── MathUtilsTest.java
└── test-results/
    └── test-results.log
```

## Cách Chạy Các Test

### 1. Compile và chạy tất cả các test:
```bash
mvn clean test
```

### 2. Chạy một test class cụ thể:
```bash
mvn test -Dtest=MathUtilsTest
```

### 3. Chạy một test method cụ thể:
```bash
mvn test -Dtest=MathUtilsTest#testCalculateRectanglePerimeterNormal
```

## Phân Tích Mã Nguồn

Mỗi hàm được phân tích chi tiết:

### 1. Câu lệnh (Statements)
- Các câu lệnh khởi tạo biến
- Các câu lệnh gán giá trị
- Các lệnh trả về

### 2. Nhánh Điều kiện (Branches)
- Điều kiện if-else
- Switch-case
- Toán tử ba ngôi (ternary operator)

### 3. Vòng Lặp (Loops)
- Vòng lặp for
- Vòng lặp while

### 4. Đường Đi Logic (Logical Paths)
- Các đường thực thi khác nhau qua hàm
- Các giá trị đầu vào đặc biệt

## Coverage Metrics

### Mục Tiêu Coverage:
- **Statement Coverage (S0)**: 100%
- **Branch Coverage (B)**: 100%

### Các Ca Kiểm Thử Bao Gồm:

1. **Luồng Hợp Lệ (Valid Paths)**:
   - Giá trị bình thường
   - Giá trị biên (boundary values)
   - Giá trị đặc biệt (special values)

2. **Luồng Lỗi (Error Paths)**:
   - Giá trị âm (negative values)
   - Giá trị không hợp lệ (invalid values)
   - Giá trị ranh giới (boundary values)
   - Exception handling

3. **Các Nhánh Điều Kiện**:
   - Kiểm tra từng nhánh điều kiện
   - Kiểm tra các điều kiện kết hợp

4. **Vòng Lặp**:
   - Kiểm tra vòng lặp 0 lần
   - Kiểm tra vòng lặp 1 lần
   - Kiểm tra vòng lặp n lần

## Các Ca Kiểm Thử Chi Tiết

Xem file [TEST_CASES.md](TEST_CASES.md) để danh sách chi tiết tất cả các ca kiểm thử.

## Kết Quả Kiểm Thử

Mỗi hàm được kiểm thử với:
- Các giá trị đầu vào bình thường
- Các giá trị biên
- Các trường hợp ngoại lệ
- Các điều kiện lỗi

## GitHub Issues

### Issue 1: Viết test JUnit kiểm thử hộp trắng cho các luồng xử lý hợp lệ
- Các ca kiểm thử cho giá trị đầu vào hợp lệ
- Kiểm tra kết quả đúng đắn
- Kiểm tra độ chính xác của các phép tính

### Issue 2: Viết test JUnit kiểm thử hộp trắng cho các nhánh lỗi, điều kiện biên, vòng lặp và ngoại lệ
- Kiểm tra xử lý Exception
- Kiểm tra các điều kiện biên
- Kiểm tra các nhánh điều kiện khác nhau
- Kiểm tra các trường hợp vòng lặp

## Cách Sử Dụng

### Import vào IDE:
1. Clone repository
2. Mở IDE (Eclipse, IntelliJ IDEA, VS Code)
3. Import Maven project
4. Maven sẽ tự động tải các dependency

### Chạy từ dòng lệnh:
```bash
# Clone repository
git clone https://github.com/AnhQuocs/DGKDCLPM_TH4-23010328.git

# Vào thư mục dự án
cd DGKDCLPM_TH4-23010328

# Chạy tất cả các test
mvn clean test

# Xem kết quả
```

## Kết Luận

Bài thực hành này minh họa:
- Cách thiết kế các test case có bao phủ cao
- Cách sử dụng JUnit để viết và chạy test tự động
- Cách phân tích mã nguồn để xác định các ca kiểm thử cần thiết
- Cách kiểm thử các nhánh điều kiện, vòng lặp, và exception handling

## Tác Giả
- Mã sinh viên: 23010328

## Liên Hệ
- Email: [anhquocb435@gmail.com]
- GitHub: https://github.com/AnhQuocs
