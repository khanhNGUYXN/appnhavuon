# Smart Garden - Ứng dụng Quản lý Nhà vườn

Ứng dụng Android được xây dựng bằng Kotlin và Jetpack Compose để quản lý thông tin các cây trồng trong nhà vườn.

## Kiến trúc

Ứng dụng được xây dựng theo **Clean Architecture** với 3 lớp chính:

- **Data Layer**: Quản lý dữ liệu cục bộ bằng Room Database
- **Domain Layer**: Chứa business logic và UseCases
- **UI Layer**: Giao diện người dùng với Jetpack Compose và Material Design 3

## Công nghệ sử dụng

- **Kotlin**: Ngôn ngữ lập trình chính
- **Jetpack Compose**: UI Framework
- **Material Design 3**: Design system
- **Hilt**: Dependency Injection
- **Room**: Local Database (SQLite)
- **Flow & StateFlow**: Reactive programming
- **ViewModel**: MVVM pattern
- **Navigation Compose**: Điều hướng giữa các màn hình

## Cấu trúc dự án

```
app/
├── src/main/java/com/smartgarden/app/
│   ├── data/
│   │   ├── local/
│   │   │   ├── entity/          # PlantEntity
│   │   │   ├── dao/              # PlantDao
│   │   │   └── database/         # SmartGardenDatabase
│   │   ├── mapper/               # PlantMapper
│   │   └── repository/           # PlantRepositoryImpl
│   ├── domain/
│   │   ├── model/                # Plant (Domain Model)
│   │   ├── repository/           # PlantRepository (Interface)
│   │   └── usecase/              # UseCases
│   ├── ui/
│   │   ├── components/           # Reusable Components
│   │   ├── navigation/           # Navigation Graph
│   │   ├── screen/               # Screens (Dashboard, Add/Edit, Detail)
│   │   ├── theme/                # Material Theme
│   │   └── viewmodel/            # PlantViewModel
│   ├── MainActivity.kt
│   └── SmartGardenApplication.kt
```

## Tính năng

### 1. Dashboard Screen
- Hiển thị danh sách tất cả các cây trồng dạng Card
- Mỗi card hiển thị: Tên cây, Loại cây, Độ ẩm lý tưởng, Trạng thái sức khỏe
- Nút FloatingActionButton để thêm cây mới
- Empty state khi chưa có cây nào

### 2. Add/Edit Plant Screen
- Form nhập thông tin cây trồng:
  - Tên cây
  - Loại cây (Rau, Hoa, Cây cảnh...)
  - Độ ẩm lý tưởng (%)
  - Trạng thái sức khỏe (Tốt, Cần chăm sóc, Cảnh báo)
- Hỗ trợ cả thêm mới và chỉnh sửa

### 3. Plant Detail Screen
- Hiển thị chi tiết đầy đủ thông tin cây trồng
- Nút chỉnh sửa và xóa
- Dialog xác nhận khi xóa

### 4. Chức năng Xóa
- Xóa từ màn hình chi tiết
- Có thể mở rộng thêm swipe-to-delete trên Dashboard

## Model Plant

```kotlin
data class Plant(
    val id: Int = 0,                    // Primary Key, auto-generate
    val name: String,                   // Tên cây
    val type: String,                   // Loại cây
    val moistureThreshold: Int,         // Độ ẩm lý tưởng (%)
    val lastWatered: Long,              // Timestamp thời gian tưới cuối
    val healthStatus: String            // Trạng thái sức khỏe
)
```

## Cài đặt và chạy

1. Clone repository
2. Mở project trong Android Studio
3. Sync Gradle files
4. Chạy ứng dụng trên thiết bị hoặc emulator (API 24+)

## Yêu cầu hệ thống

- Android Studio Hedgehog | 2023.1.1 hoặc mới hơn
- JDK 17
- Min SDK: 24
- Target SDK: 34
- Kotlin: 1.9.20+

## License

MIT License
