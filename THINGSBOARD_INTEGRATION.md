# ThingsBoard Integration Guide

## Tổng quan

Ứng dụng Smart Garden đã được tích hợp với ThingsBoard để quản lý thiết bị IoT và dữ liệu từ xa.

## Cấu hình ThingsBoard

### Option 1: ThingsBoard Cloud (Khuyến nghị)

**ThingsBoard Cloud**: https://thingsboard.cloud/

1. Đăng ký tài khoản tại https://thingsboard.cloud/
2. Đăng nhập vào ThingsBoard Cloud dashboard
3. Vào **Devices** → Chọn device hoặc tạo device mới
4. Vào tab **Security** → Copy **Access Token**
5. Trong app Smart Garden:
   - Vào **Settings** → **ThingsBoard Integration**
   - **ThingsBoard URL**: `https://thingsboard.cloud`
   - **Access Token**: Token đã copy
   - Nhấn **Lưu cấu hình**

### Option 2: Self-hosted ThingsBoard

1. Đăng nhập vào ThingsBoard server của bạn
2. Vào **Devices** → Chọn device hoặc tạo device mới
3. Vào tab **Security** → Copy **Access Token**
4. Hoặc sử dụng **Tenant Admin Token** từ **Settings** → **API usage**
5. Trong app Smart Garden:
   - Vào **Settings** → **ThingsBoard Integration**
   - **ThingsBoard URL**: URL của server (ví dụ: `https://demo.thingsboard.io`)
   - **Access Token**: Token đã copy
   - Nhấn **Lưu cấu hình**

## Tính năng đã triển khai

### 1. Quản lý Devices
- **Xem danh sách devices**: Vào màn hình ThingsBoard (icon Cloud trên Dashboard)
- **Xóa device**: Nhấn icon Delete trên card device
- **Làm mới**: Nhấn icon Refresh trên TopBar

### 2. API Endpoints đã hỗ trợ

#### Device Management
- `GET /api/tenant/devices` - Lấy danh sách devices
- `GET /api/device/{deviceId}` - Lấy thông tin device theo ID
- `POST /api/device` - Tạo device mới
- `POST /api/device` - Cập nhật device (với ID)
- `DELETE /api/device/{deviceId}` - Xóa device

#### Telemetry Data
- `POST /api/plugins/telemetry/{deviceId}/timeseries/ANY` - Gửi dữ liệu telemetry
- `GET /api/plugins/telemetry/{deviceId}/values/timeseries` - Lấy dữ liệu telemetry

#### Attributes
- `POST /api/plugins/telemetry/{deviceId}/attributes/SERVER_SCOPE` - Gửi attributes
- `GET /api/plugins/telemetry/{deviceId}/values/attributes` - Lấy attributes

## Cấu trúc Code

### Data Layer
- `ThingsBoardApiService.kt` - Retrofit interface cho API calls
- `ThingsBoardApiModule.kt` - Tạo Retrofit instance
- `ThingsBoardRepository.kt` - Repository implementation
- Models: `ThingsBoardDevice.kt`, `TelemetryData.kt`, `AttributesData.kt`

### Domain Layer
- `ThingsBoardRepository.kt` (interface)
- UseCases trong `domain/usecase/thingsboard/`

### UI Layer
- `ThingsBoardScreen.kt` - Màn hình quản lý devices
- `ThingsBoardViewModel.kt` - ViewModel quản lý state
- Settings Screen - Cấu hình URL và Token

## Sử dụng trong Code

### Gửi Telemetry Data
```kotlin
val telemetry = TelemetryRequest(
    temperature = 25.5,
    humidity = 60.0,
    moisture = 45.0
)
postTelemetryUseCase(deviceId, telemetry)
```

### Gửi Attributes
```kotlin
val attributes = AttributesRequest(
    plantName = "Cây cà chua",
    plantType = "Rau",
    healthStatus = "Tốt",
    moistureThreshold = 50
)
postAttributesUseCase(deviceId, attributes)
```

### Tạo Device mới
```kotlin
val device = ThingsBoardDevice(
    name = "Plant Sensor 1",
    type = "Plant Sensor",
    label = "Cây cà chua"
)
createDeviceUseCase(device)
```

## Lưu ý

1. **URL phải đúng format**: Phải có `http://` hoặc `https://`
2. **Token phải hợp lệ**: Token phải có quyền truy cập vào ThingsBoard
3. **Network permissions**: Đảm bảo app có quyền INTERNET trong AndroidManifest
4. **Error handling**: Tất cả API calls đều trả về `Result<T>` để xử lý lỗi

## Troubleshooting

### Lỗi "ThingsBoard chưa được cấu hình"
- Kiểm tra Settings → ThingsBoard Integration
- Đảm bảo URL và Token đã được nhập và lưu

### Lỗi 401 Unauthorized
- Token không hợp lệ hoặc đã hết hạn
- Kiểm tra lại token trong ThingsBoard

### Lỗi 404 Not Found
- URL không đúng hoặc device không tồn tại
- Kiểm tra URL có đúng format không

### Lỗi Network
- Kiểm tra kết nối internet
- Kiểm tra URL có thể truy cập được không
