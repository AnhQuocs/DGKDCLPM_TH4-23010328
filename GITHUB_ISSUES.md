# GitHub Issues Template

This document contains the content for two GitHub issues that should be created on the repository.

---

## Issue 1: Viết test JUnit kiểm thử hộp trắng cho các luồng xử lý hợp lệ

**Type**: Task  
**Label**: testing, whitebox-testing, junit  
**Priority**: High

### Mô tả

Viết các ca kiểm thử JUnit để kiểm thử hộp trắng cho các luồng xử lý hợp lệ (valid inputs) của tất cả các hàm toán học.

### Chi Tiết

Các ca kiểm thử này tập trung vào:
- Kiểm tra các đầu vào hợp lệ (valid inputs)
- Kiểm tra kết quả chính xác của các phép tính
- Kiểm tra các giá trị bình thường
- Kiểm tra các giá trị đặc biệt nhưng hợp lệ

### Hàm Cần Kiểm Thử

1. **calculateRectanglePerimeter** - Tính chu vi hình chữ nhật
   - ✅ Test với giá trị bình thường: (5, 3) → 16
   - ✅ Test với hình vuông: (4, 4) → 16
   - ✅ Test với số thập phân: (2.5, 1.5) → 8

2. **calculateRectangleArea** - Tính diện tích hình chữ nhật
   - ✅ Test với giá trị bình thường: (5, 3) → 15
   - ✅ Test với hình vuông: (4, 4) → 16
   - ✅ Test với số thập phân: (2.5, 2) → 5

3. **solveQuadraticEquation** - Giải phương trình bậc 2
   - ✅ Test với 2 nghiệm thực: x² - 5x + 6 = 0 → [3, 2]
   - ✅ Test với 1 nghiệm kép: x² - 4x + 4 = 0 → [2, 2]
   - ✅ Test với vô nghiệm thực: x² + x + 1 = 0 → [NaN, NaN]
   - ✅ Test với hệ số a âm

4. **getDaysInMonth** - Tính số ngày trong tháng
   - ✅ Test tất cả 12 tháng
   - ✅ Test tháng 2 năm nhuận: 29 ngày
   - ✅ Test tháng 2 năm không nhuận: 28 ngày
   - ✅ Test quy luật năm nhuận 400: 29 ngày
   - ✅ Test quy luật năm nhuận 100: 28 ngày

5. **isPrime** - Kiểm tra số nguyên tố
   - ✅ Test các số nguyên tố: 2, 3, 5, 17, 97
   - ✅ Test các số không nguyên tố: 4, 6, 9, 100

6. **calculateAlternatingSum** - Tính tổng S = 1 - 2 + 3 - 4 + ... ± n
   - ✅ Test n = 0 → 0
   - ✅ Test n = 1 → 1
   - ✅ Test n = 2 → -1
   - ✅ Test n = 5 → 3
   - ✅ Test n = 10 → -5

7. **findGCD** - Tìm ước số chung lớn nhất
   - ✅ Test trường hợp bình thường: GCD(48, 18) = 6
   - ✅ Test hai số bằng nhau: GCD(5, 5) = 5
   - ✅ Test nguyên tố cùng nhau: GCD(7, 11) = 1
   - ✅ Test một số chia hết cho số kia: GCD(25, 5) = 5

8. **factorial** - Tính giai thừa n!
   - ✅ Test 0! = 1
   - ✅ Test 1! = 1
   - ✅ Test 5! = 120
   - ✅ Test 10! = 3628800

9. **calculateSumOfFactorials** - Tính S = 1! + 2! + 3! + ... + n!
   - ✅ Test n = 0 → 0
   - ✅ Test n = 1 → 1
   - ✅ Test n = 3 → 9 (1! + 2! + 3!)
   - ✅ Test n = 5 → 153
   - ✅ Test n = 9 → 409113

### Tiêu Chí Chấp Nhận

- [ ] Tất cả 52 ca kiểm thử cho đầu vào hợp lệ đã được viết
- [ ] Tất cả ca kiểm thử đều pass
- [ ] Statement Coverage cho các đầu vào hợp lệ: 100%
- [ ] Có tài liệu về từng ca kiểm thử

### Ghi Chú

Xem file [TEST_CASES.md](TEST_CASES.md) cho danh sách chi tiết các ca kiểm thử.

### Link Liên Quan

- [README.md](README.md)
- [MathUtils.java](src/main/java/com/whiteboxtesting/MathUtils.java)
- [MathUtilsTest.java](src/test/java/com/whiteboxtesting/MathUtilsTest.java)

---

## Issue 2: Viết test JUnit kiểm thử hộp trắng cho các nhánh lỗi, điều kiện biên, vòng lặp và ngoại lệ

**Type**: Task  
**Label**: testing, whitebox-testing, junit, edge-cases, exception-handling  
**Priority**: High

### Mô tả

Viết các ca kiểm thử JUnit để kiểm thử hộp trắng cho các nhánh lỗi, điều kiện biên (boundary conditions), vòng lặp (loops), và xử lý ngoại lệ (exception handling) của tất cả các hàm toán học.

### Chi Tiết

Các ca kiểm thử này tập trung vào:
- Kiểm tra xử lý các giá trị đầu vào không hợp lệ
- Kiểm tra các điều kiện biên (boundary values)
- Kiểm tra tất cả các nhánh điều kiện
- Kiểm tra xử lý vòng lặp (0 lần, 1 lần, n lần)
- Kiểm tra xử lý ngoại lệ và exception handling
- Kiểm tra các trường hợp overflow

### Hàm Cần Kiểm Thử

1. **calculateRectanglePerimeter** - Tính chu vi hình chữ nhật
   - ❌ Chiều dài âm: (-5, 3) → IllegalArgumentException
   - ❌ Rộng âm: (5, -3) → IllegalArgumentException
   - ❌ Chiều dài = 0: (0, 3) → IllegalArgumentException
   - ❌ Rộng = 0: (5, 0) → IllegalArgumentException

2. **calculateRectangleArea** - Tính diện tích hình chữ nhật
   - ❌ Chiều dài âm: (-5, 3) → IllegalArgumentException
   - ❌ Rộng âm: (5, -3) → IllegalArgumentException
   - ❌ Chiều dài = 0: (0, 3) → IllegalArgumentException
   - ❌ Rộng = 0: (5, 0) → IllegalArgumentException

3. **solveQuadraticEquation** - Giải phương trình bậc 2
   - ❌ Hệ số a = 0: (0, 2, 1) → IllegalArgumentException
   - **Branch Coverage**: Kiểm tra discriminant < 0, = 0, > 0

4. **getDaysInMonth** - Tính số ngày trong tháng
   - ❌ Tháng 0: (0, 2024) → IllegalArgumentException
   - ❌ Tháng 13: (13, 2024) → IllegalArgumentException
   - ❌ Tháng âm: (-1, 2024) → IllegalArgumentException
   - **Branch Coverage**: Test tất cả 12 cases trong switch
   - **Leap Year**: Test điều kiện % 400, % 100, % 4

5. **isPrime** - Kiểm tra số nguyên tố
   - ❌ Số 1: isPrime(1) → IllegalArgumentException
   - ❌ Số 0: isPrime(0) → IllegalArgumentException
   - ❌ Số âm: isPrime(-5) → IllegalArgumentException
   - **Loop Coverage**: Test vòng lặp với √n iterations

6. **calculateAlternatingSum** - Tính tổng S = 1 - 2 + 3 - 4 + ... ± n
   - ❌ n âm: calculateAlternatingSum(-5) → IllegalArgumentException
   - **Loop Coverage**: Test điều kiện lẻ/chẵn trong vòng lặp

7. **findGCD** - Tìm ước số chung lớn nhất
   - ❌ Cả hai = 0: GCD(0, 0) → IllegalArgumentException
   - ✓ Một trong hai = 0: GCD(0, 5) = 5
   - **Loop Coverage**: Vòng lặp Euclidean với nhiều iterations

8. **factorial** - Tính giai thừa n!
   - ❌ n âm: factorial(-1) → IllegalArgumentException
   - ❌ n lớn (overflow): factorial(25) → ArithmeticException
   - **Boundary**: n = 0, n = 1

9. **calculateSumOfFactorials** - Tính S = 1! + 2! + 3! + ... + n!
   - ❌ n âm: → IllegalArgumentException
   - ❌ n lớn (overflow): → ArithmeticException
   - **Loop Coverage**: Vòng lặp for với n iterations

### Coverage Mục Tiêu

- [ ] **Statement Coverage**: 100% - Tất cả các câu lệnh được thực thi
- [ ] **Branch Coverage**: 100% - Tất cả các nhánh điều kiện được kiểm tra
- [ ] **Loop Coverage**: 
  - [ ] Loop 0 lần
  - [ ] Loop 1 lần
  - [ ] Loop n lần
- [ ] **Exception Coverage**: Tất cả các ngoại lệ được kiểm tra

### Tiêu Chí Chấp Nhận

- [ ] Tất cả 33 ca kiểm thử cho error/boundary được viết
- [ ] Tất cả ca kiểm thử đều pass
- [ ] Branch Coverage: 100%
- [ ] Exception handling được kiểm tra đầy đủ
- [ ] Có tài liệu về từng ca kiểm thử

### Test Naming Convention

```
testFunctionName[Scenario][Result]
  - testIsPrimeOne → IllegalArgumentException
  - testCalculateRectanglePerimeterNegativeLength → IllegalArgumentException
  - testGetDaysInMonthInvalidMonthZero → IllegalArgumentException
  - testAlternatingSumNegative → IllegalArgumentException
```

### Ghi Chú

- Xem file [TEST_CASES.md](TEST_CASES.md) cho danh sách chi tiết
- Sử dụng `@Test(expected = ExceptionClass.class)` để kiểm tra exception
- Đảm bảo tất cả các branch của if-else, switch, loops được cover

### Link Liên Quan

- [README.md](README.md)
- [MathUtils.java](src/main/java/com/whiteboxtesting/MathUtils.java)
- [MathUtilsTest.java](src/test/java/com/whiteboxtesting/MathUtilsTest.java)
- [TEST_CASES.md](TEST_CASES.md)

---

## Hướng Dẫn Tạo Issue Trên GitHub

1. Đi đến: https://github.com/AnhQuocs/DGKDCLPM_TH4-23010328/issues
2. Click nút "New Issue"
3. Copy tiêu đề từ "## Issue X: ..." ở trên
4. Copy nội dung từ section "Mô tả" cho đến hết
5. Click "Submit new issue"
6. Repeat cho Issue 2

## Các File Cần Để Cập Nhật

Khi hoàn thành các issues này:
- [ ] Cập nhật [MathUtilsTest.java](src/test/java/com/whiteboxtesting/MathUtilsTest.java) (đã hoàn thành)
- [ ] Cập nhật [TEST_CASES.md](TEST_CASES.md) với chi tiết về branch coverage
- [ ] Cập nhật [test-results.log](test-results.log) với kết quả mới nhất
- [ ] Merge pull request (nếu sử dụng branches)
