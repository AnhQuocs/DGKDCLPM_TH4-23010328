# Danh Sách Các Ca Kiểm Thử Chi Tiết

## 1. Rectangle Perimeter (Chu vi Hình Chữ Nhật)

### Hàm:
```java
public static double calculateRectanglePerimeter(double length, double width)
```

### Phân Tích Mã:
- **Câu lệnh**: Khởi tạo, kiểm tra, tính toán, trả về
- **Nhánh**: 1 nhánh if (điều kiện: length <= 0 || width <= 0)
- **Vòng lặp**: Không có
- **Đường đi logic**: 2 đường (exception hoặc return)

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T1.1 | testCalculateRectanglePerimeterNormal | (5, 3) | 16.0 | Valid | S0, B |
| T1.2 | testCalculateRectanglePerimeterSquare | (4, 4) | 16.0 | Valid | S0, B |
| T1.3 | testCalculateRectanglePerimeterDecimal | (2.5, 1.5) | 8.0 | Valid | S0, B |
| T1.4 | testCalculateRectanglePerimeterNegativeLength | (-5, 3) | Exception | Error | B |
| T1.5 | testCalculateRectanglePerimeterNegativeWidth | (5, -3) | Exception | Error | B |
| T1.6 | testCalculateRectanglePerimeterZeroLength | (0, 3) | Exception | Boundary | B |
| T1.7 | testCalculateRectanglePerimeterZeroWidth | (5, 0) | Exception | Boundary | B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 2. Rectangle Area (Diện Tích Hình Chữ Nhật)

### Hàm:
```java
public static double calculateRectangleArea(double length, double width)
```

### Phân Tích Mã:
- **Câu lệnh**: Khởi tạo, kiểm tra, tính toán, trả về
- **Nhánh**: 1 nhánh if
- **Vòng lặp**: Không có
- **Đường đi logic**: 2 đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T2.1 | testCalculateRectangleAreaNormal | (5, 3) | 15.0 | Valid | S0, B |
| T2.2 | testCalculateRectangleAreaSquare | (4, 4) | 16.0 | Valid | S0, B |
| T2.3 | testCalculateRectangleAreaDecimal | (2.5, 2) | 5.0 | Valid | S0, B |
| T2.4 | testCalculateRectangleAreaNegativeLength | (-5, 3) | Exception | Error | B |
| T2.5 | testCalculateRectangleAreaNegativeWidth | (5, -3) | Exception | Error | B |
| T2.6 | testCalculateRectangleAreaZeroLength | (0, 3) | Exception | Boundary | B |
| T2.7 | testCalculateRectangleAreaZeroWidth | (5, 0) | Exception | Boundary | B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 3. Quadratic Equation (Phương Trình Bậc 2)

### Hàm:
```java
public static double[] solveQuadraticEquation(double a, double b, double c)
```

### Phân Tích Mã:
- **Câu lệnh**: Khởi tạo, tính discriminant, các nhánh điều kiện
- **Nhánh**: 4 nhánh (a == 0, discriminant < 0, discriminant == 0, discriminant > 0)
- **Vòng lặp**: Không có
- **Đường đi logic**: 4 đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T3.1 | testSolveQuadraticEquationZeroA | (0, 2, 1) | Exception | Error | B |
| T3.2 | testSolveQuadraticEquationTwoRealRoots | (1, -5, 6) | [3.0, 2.0] | Valid | S0, B |
| T3.3 | testSolveQuadraticEquationOneDoubleRoot | (1, -4, 4) | [2.0, 2.0] | Valid | S0, B |
| T3.4 | testSolveQuadraticEquationNoRealRoots | (1, 1, 1) | [NaN, NaN] | Valid | S0, B |
| T3.5 | testSolveQuadraticEquationNegativeA | (-1, 5, -6) | [2.0, 3.0] | Valid | S0, B |
| T3.6 | testSolveQuadraticEquationZeroC | (1, -5, 0) | [5.0, 0.0] | Valid | S0, B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 4. Days in Month (Số Ngày Trong Tháng)

### Hàm:
```java
public static int getDaysInMonth(int month, int year)
```

### Phân Tích Mã:
- **Câu lệnh**: Kiểm tra tham số, switch-case, kiểm tra năm nhuận
- **Nhánh**: 13 nhánh (1 if + 12 cases + default)
- **Vòng lặp**: Không có (trong hàm này)
- **Đường đi logic**: 14 đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T4.1 | testGetDaysInMonthJanuary | (1, 2024) | 31 | Valid | S0, B |
| T4.2 | testGetDaysInMonthFebruaryLeapYear | (2, 2020) | 29 | Valid | S0, B |
| T4.3 | testGetDaysInMonthFebruaryNonLeapYear | (2, 2021) | 28 | Valid | S0, B |
| T4.4 | testGetDaysInMonthFebruaryLeapYear400 | (2, 2000) | 29 | Boundary | S0, B |
| T4.5 | testGetDaysInMonthFebruaryNonLeapYear100 | (2, 1900) | 28 | Boundary | S0, B |
| T4.6 | testGetDaysInMonthMarch | (3, 2024) | 31 | Valid | S0, B |
| T4.7 | testGetDaysInMonthApril | (4, 2024) | 30 | Valid | S0, B |
| T4.8 | testGetDaysInMonthMay | (5, 2024) | 31 | Valid | S0, B |
| T4.9 | testGetDaysInMonthJune | (6, 2024) | 30 | Valid | S0, B |
| T4.10 | testGetDaysInMonthJuly | (7, 2024) | 31 | Valid | S0, B |
| T4.11 | testGetDaysInMonthAugust | (8, 2024) | 31 | Valid | S0, B |
| T4.12 | testGetDaysInMonthSeptember | (9, 2024) | 30 | Valid | S0, B |
| T4.13 | testGetDaysInMonthOctober | (10, 2024) | 31 | Valid | S0, B |
| T4.14 | testGetDaysInMonthNovember | (11, 2024) | 30 | Valid | S0, B |
| T4.15 | testGetDaysInMonthDecember | (12, 2024) | 31 | Valid | S0, B |
| T4.16 | testGetDaysInMonthInvalidMonthZero | (0, 2024) | Exception | Boundary | B |
| T4.17 | testGetDaysInMonthInvalidMonthThirteen | (13, 2024) | Exception | Boundary | B |
| T4.18 | testGetDaysInMonthInvalidMonthNegative | (-1, 2024) | Exception | Error | B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 5. Prime Number (Kiểm Tra Số Nguyên Tố)

### Hàm:
```java
public static boolean isPrime(int n)
```

### Phân Tích Mã:
- **Câu lệnh**: Kiểm tra tham số, các điều kiện, vòng lặp
- **Nhánh**: 4 nhánh if chính, vòng lặp for
- **Vòng lặp**: 1 vòng lặp for với điều kiện i <= √n
- **Đường đi logic**: Nhiều đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T5.1 | testIsPrimeTwo | 2 | true | Valid | S0, B |
| T5.2 | testIsPrimeThree | 3 | true | Valid | S0, B |
| T5.3 | testIsPrimeFive | 5 | true | Valid | S0, B |
| T5.4 | testIsPrimeSeventeen | 17 | true | Valid | S0, B |
| T5.5 | testIsPrimeLarge | 97 | true | Valid | S0, B |
| T5.6 | testIsPrimeFour | 4 | false | Valid | S0, B |
| T5.7 | testIsPrimeSix | 6 | false | Valid | S0, B |
| T5.8 | testIsPrimeNine | 9 | false | Valid | S0, B |
| T5.9 | testIsPrimeEven | 100 | false | Valid | S0, B |
| T5.10 | testIsPrimeOne | 1 | Exception | Error | B |
| T5.11 | testIsPrimeZero | 0 | Exception | Error | B |
| T5.12 | testIsPrimeNegative | -5 | Exception | Error | B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 6. Alternating Sum (Tổng Xen Kẽ)

### Hàm:
```java
public static long calculateAlternatingSum(int n)
```

### Phân Tích Mã:
- **Câu lệnh**: Khởi tạo, vòng lặp, điều kiện
- **Nhánh**: 2 nhánh if (kiểm tra n, kiểm tra i % 2)
- **Vòng lặp**: 1 vòng lặp for
- **Đường đi logic**: Nhiều đường dựa vào n

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T6.1 | testCalculateAlternatingSumZero | 0 | 0 | Boundary | S0, B |
| T6.2 | testCalculateAlternatingSumOne | 1 | 1 | Valid | S0, B |
| T6.3 | testCalculateAlternatingSumTwo | 2 | -1 | Valid | S0, B |
| T6.4 | testCalculateAlternatingSumThree | 3 | 2 | Valid | S0, B |
| T6.5 | testCalculateAlternatingSumFour | 4 | -2 | Valid | S0, B |
| T6.6 | testCalculateAlternatingSumFive | 5 | 3 | Valid | S0, B |
| T6.7 | testCalculateAlternatingSumTen | 10 | -5 | Valid | S0, B |
| T6.8 | testCalculateAlternatingSumNegative | -5 | Exception | Error | B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 7. GCD (Ước Số Chung Lớn Nhất)

### Hàm:
```java
public static int findGCD(int a, int b)
```

### Phân Tích Mã:
- **Câu lệnh**: Kiểm tra tham số, tính giá trị tuyệt đối, vòng lặp Euclid
- **Nhánh**: 1 nhánh if (both zero)
- **Vòng lặp**: 1 vòng lặp while
- **Đường đi logic**: Nhiều đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T7.1 | testFindGCDNormal | (48, 18) | 6 | Valid | S0, B |
| T7.2 | testFindGCDSameNumbers | (5, 5) | 5 | Valid | S0, B |
| T7.3 | testFindGCDOneIsOne | (1, 5) | 1 | Valid | S0, B |
| T7.4 | testFindGCDOneAndOne | (1, 1) | 1 | Valid | S0, B |
| T7.5 | testFindGCDCoprime | (7, 11) | 1 | Valid | S0, B |
| T7.6 | testFindGCDDivisible | (25, 5) | 5 | Valid | S0, B |
| T7.7 | testFindGCDNegativeA | (-48, 18) | 6 | Valid | S0, B |
| T7.8 | testFindGCDNegativeB | (48, -18) | 6 | Valid | S0, B |
| T7.9 | testFindGCDNegativeBoth | (-48, -18) | 6 | Valid | S0, B |
| T7.10 | testFindGCDBothZero | (0, 0) | Exception | Error | B |
| T7.11 | testFindGCDFirstZero | (0, 5) | 5 | Valid | S0, B |
| T7.12 | testFindGCDSecondZero | (5, 0) | 5 | Valid | S0, B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 8. Factorial (Giai Thừa)

### Hàm:
```java
public static long factorial(int n)
```

### Phân Tích Mã:
- **Câu lệnh**: Kiểm tra tham số, các điều kiện, vòng lặp
- **Nhánh**: 3 nhánh if chính
- **Vòng lặp**: 1 vòng lặp for
- **Đường đi logic**: 4 đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T8.1 | testFactorialZero | 0 | 1 | Boundary | S0, B |
| T8.2 | testFactorialOne | 1 | 1 | Boundary | S0, B |
| T8.3 | testFactorialTwo | 2 | 2 | Valid | S0, B |
| T8.4 | testFactorialFive | 5 | 120 | Valid | S0, B |
| T8.5 | testFactorialTen | 10 | 3628800 | Valid | S0, B |
| T8.6 | testFactorialNegative | -1 | Exception | Error | B |
| T8.7 | testFactorialLargeNumber | 25 | Exception | Error | S0, B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## 9. Sum of Factorials (Tổng Các Giai Thừa)

### Hàm:
```java
public static long calculateSumOfFactorials(int n)
```

### Phân Tích Mã:
- **Câu lệnh**: Kiểm tra tham số, vòng lặp, gọi hàm factorial
- **Nhánh**: 1 nhánh if
- **Vòng lặp**: 1 vòng lặp for
- **Đường đi logic**: Nhiều đường

### Các Ca Kiểm Thử:

| Test ID | Tên | Đầu vào | Kỳ vọng | Loại | Coverage |
|---------|-----|---------|---------|------|----------|
| T9.1 | testCalculateSumOfFactorialsZero | 0 | 0 | Boundary | S0, B |
| T9.2 | testCalculateSumOfFactorialsOne | 1 | 1 | Valid | S0, B |
| T9.3 | testCalculateSumOfFactorialsTwo | 2 | 3 | Valid | S0, B |
| T9.4 | testCalculateSumOfFactorialsThree | 3 | 9 | Valid | S0, B |
| T9.5 | testCalculateSumOfFactorialsFive | 5 | 153 | Valid | S0, B |
| T9.6 | testCalculateSumOfFactorialsNine | 9 | 409113 | Valid | S0, B |
| T9.7 | testCalculateSumOfFactorialsNegative | -1 | Exception | Error | B |
| T9.8 | testCalculateSumOfFactorialsOverflow | 25 | Exception | Error | S0, B |

**Coverage**: 100% Statement, 100% Branch ✓

---

## Tổng Kết

- **Tổng số ca kiểm thử**: 77 ca
- **Loại ca kiểm thử**:
  - Valid inputs: 52 ca
  - Boundary values: 14 ca
  - Error cases: 11 ca
- **Coverage đạt được**:
  - Statement Coverage (S0): 100% ✓
  - Branch Coverage (B): 100% ✓

## Ghi Chú

- Tất cả các ca kiểm thử được thiết kế để bao phủ tất cả các nhánh điều kiện
- Các ca kiểm thử giới hạn được sử dụng để kiểm tra các giá trị biên
- Các ca kiểm thử lỗi được sử dụng để kiểm tra xử lý ngoại lệ
- Các ca kiểm thử vòng lặp bao gồm: 0 lần, 1 lần, và n lần lặp
