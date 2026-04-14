1) Thiết kế kiến trúc và logic validation
Quy tắc nghiệp vụ và công cụ/annotation sử dụng

- Mã Tour (`tourCode`)**
    - `@NotBlank` (chuẩn Bean Validation): bắt buộc nhập.
    - `@TourCode` (custom field-level): kiểm tra định dạng `VN_` hoặc `INT_` + 5 chữ số.

- Giá tiền (`adultPrice`, `childPrice`)**
    - `@NotNull`, `@DecimalMin(value = "0.0", inclusive = false)` (chuẩn Bean Validation): giá phải > 0.
    - `@TourDatePrice` (custom class-level): kiểm tra `childPrice <= adultPrice`.

- Lịch trình (`startDate`, `endDate`)**
    - `@NotNull` cho cả hai ngày.
    - `@FutureOrPresent` cho `startDate`: ngày khởi hành từ hôm nay trở đi.
    - `@TourDatePrice` (custom class-level): kiểm tra `endDate` phải sau `startDate`.

- Form Thymeleaf giữ dữ liệu cũ và hiển thị lỗi đỏ**
    - Dùng `th:object`, `th:field` để bind dữ liệu.
    - Dùng `th:errors` và `#fields.hasErrors(...)` để hiện lỗi dưới từng ô.

2) Flow xử lý dữ liệu

1. User mở trang `GET /tours/create`.
2. `TourController#showCreateForm` trả view `create-tour.html` với model `tourDto` rỗng.
3. User nhập dữ liệu và bấm Submit (`POST /tours/create`).
4. Spring bind request vào `TourDto` rồi chạy `@Valid`:
    - Annotation chuẩn (`@NotBlank`, `@DecimalMin`, `@FutureOrPresent`, ...).
    - Custom validator `TourCodeValidator` và `TourDatePriceValidator`.
5. Nếu có lỗi, lỗi được gom vào `BindingResult` và controller trả lại `create-tour`.
6. Thymeleaf render lại form với dữ liệu user vừa nhập + thông báo lỗi đỏ theo từng field.
7. Nếu hợp lệ, controller giả lập lưu thành công và `redirect:/tours/create` kèm flash message.

3) Kịch bản test rủi ro (dữ liệu độc hại)
Case 1: Mã tour sai chuẩn
- Input:
    - `tourCode = "abc_12"`
    - `adultPrice = 1000000`
    - `childPrice = 500000`
    - `startDate = hôm nay + 2 ngày`
    - `endDate = hôm nay + 5 ngày`
- Kết quả:
    - Bị chặn bởi `@TourCode`.
    - Trả về form với lỗi đỏ dưới ô mã tour.
    - Không phát sinh 500.

Case 2: Lịch trình đảo ngược thời gian
- Input:
    - `tourCode = "VN_12345"`
    - `adultPrice = 1000000`
    - `childPrice = 500000`
    - `startDate = 2026-05-20`
    - `endDate = 2026-05-18`
- Kết quả:
    - Bị chặn bởi `@TourDatePrice` (check `endDate.isAfter(startDate)`).
    - Lỗi hiển thị ngay dưới `endDate`.
    - Không phát sinh 500.

Case 3: Giá trẻ em cao hơn giá người lớn + ngày khởi hành quá khứ
- Input:
    - `tourCode = "INT_54321"`
    - `adultPrice = 700000`
    - `childPrice = 900000`
    - `startDate = hôm qua`
    - `endDate = hôm nay + 3 ngày`
- Kết quả:
    - `startDate` bị chặn bởi `@FutureOrPresent`.
    - `childPrice` bị chặn bởi `@TourDatePrice`.
    - Trả về form, hiển thị đồng thời nhiều lỗi, không crash server.

