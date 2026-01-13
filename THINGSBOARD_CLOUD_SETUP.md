# Hướng dẫn Setup ThingsBoard Cloud

## ThingsBoard Cloud là gì?

**ThingsBoard Cloud** là dịch vụ managed của ThingsBoard, cho phép bạn sử dụng ThingsBoard mà không cần tự host server. URL: https://thingsboard.cloud/

## Ưu điểm của ThingsBoard Cloud

- ✅ Không cần setup server
- ✅ Tự động backup và update
- ✅ Dễ dàng scale
- ✅ Free tier có sẵn để test

## Các bước Setup

### 1. Đăng ký tài khoản ThingsBoard Cloud

1. Truy cập: https://thingsboard.cloud/
2. Click **Sign Up** hoặc **Get Started**
3. Điền thông tin đăng ký
4. Xác nhận email

### 2. Tạo Device trong ThingsBoard Cloud

1. Đăng nhập vào ThingsBoard Cloud dashboard
2. Vào **Devices** (menu bên trái)
3. Click **+** để tạo device mới
4. Điền thông tin:
   - **Name**: Tên device (ví dụ: "Plant Sensor 1")
   - **Type**: Loại device (ví dụ: "Plant Sensor")
   - **Label**: Nhãn (tùy chọn)
5. Click **Add**

### 3. Lấy Access Token

1. Click vào device vừa tạo
2. Vào tab **Security**
3. Copy **Access Token** (dạng: `xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx`)
4. Lưu lại token này

### 4. Cấu hình trong App

1. Mở ứng dụng **Smart Garden**
2. Vào **Settings** (icon bánh răng trên Dashboard)
3. Scroll xuống phần **ThingsBoard Integration**
4. Nhập:
   - **ThingsBoard URL**: `https://thingsboard.cloud`
   - **Access Token**: Token đã copy ở bước 3
5. Click **Lưu cấu hình**

### 5. Kiểm tra kết nối

1. Quay lại Dashboard
2. Click icon **Cloud** (icon mây) trên TopBar
3. Nếu thấy danh sách devices → Kết nối thành công! ✅
4. Nếu có lỗi → Kiểm tra lại URL và Token

## Sử dụng API

### Gửi dữ liệu Telemetry

```kotlin
// Ví dụ: Gửi dữ liệu cảm biến
val telemetry = TelemetryRequest(
    temperature = 25.5,  // Nhiệt độ (°C)
    humidity = 60.0,     // Độ ẩm không khí (%)
    moisture = 45.0      // Độ ẩm đất (%)
)
postTelemetryUseCase(deviceId, telemetry)
```

### Gửi Attributes (thông tin cây)

```kotlin
val attributes = AttributesRequest(
    plantName = "Cà chua",
    plantType = "Rau",
    healthStatus = "Tốt",
    moistureThreshold = 50
)
postAttributesUseCase(deviceId, attributes)
```

## Xem dữ liệu trên ThingsBoard Dashboard

1. Đăng nhập vào https://thingsboard.cloud/
2. Vào **Devices** → Chọn device
3. Tab **Latest Telemetry**: Xem dữ liệu cảm biến mới nhất
4. Tab **Attributes**: Xem thông tin cây
5. Tab **Dashboards**: Tạo dashboard để visualize dữ liệu

## Troubleshooting

### Lỗi "ThingsBoard chưa được cấu hình"
- ✅ Kiểm tra Settings → ThingsBoard Integration
- ✅ Đảm bảo đã nhập URL và Token
- ✅ Nhấn "Lưu cấu hình" sau khi nhập

### Lỗi 401 Unauthorized
- ✅ Token không đúng hoặc đã hết hạn
- ✅ Copy lại token từ ThingsBoard Cloud
- ✅ Đảm bảo token có quyền truy cập device

### Lỗi Network
- ✅ Kiểm tra kết nối internet
- ✅ Kiểm tra URL: `https://thingsboard.cloud` (không có `/` ở cuối)
- ✅ Thử truy cập https://thingsboard.cloud/ trên browser

### Không thấy devices
- ✅ Đảm bảo đã tạo device trong ThingsBoard Cloud
- ✅ Đảm bảo token đúng với device đó
- ✅ Thử làm mới (icon Refresh)

## Tài liệu tham khảo

- ThingsBoard Cloud: https://thingsboard.cloud/
- ThingsBoard Documentation: https://thingsboard.io/docs/
- ThingsBoard REST API: https://thingsboard.io/docs/reference/rest-api/
