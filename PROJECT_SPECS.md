# Smart Garden - Thông số Kỹ thuật Dự án

## Yêu cầu Hệ thống & Môi trường Phát triển

### Android Studio
- **Phiên bản**: Ladybug hoặc Koala (mới nhất)
- **Hỗ trợ**: Kotlin DSL (.kts)

### JDK
- **Phiên bản**: JDK 17 (Bắt buộc)
- **Lý do**: Tương thích với Target SDK 34, tránh lỗi androidJdkImage
- **Cấu hình**: Trong Android Studio Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK: Chọn JDK 17

### Kotlin
- **Phiên bản**: 1.9.20 hoặc cao hơn

### Gradle
- **Phiên bản**: 8.2.0
- **Wrapper**: Gradle 8.2

## Cấu hình SDK

```kotlin
minSdk = 24        // Android 7.0
targetSdk = 34     // Android 14
compileSdk = 34
jvmTarget = "17"
```

## Plugin & Dependencies

### Build Plugins (build.gradle.kts)
```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")           // KSP thay vì kapt
    id("com.google.dagger.hilt.android")
}
```

### Core Dependencies

#### Jetpack Compose
- **BOM**: `androidx.compose:compose-bom:2023.10.01`
- **Components**: ui, ui-graphics, ui-tooling-preview, material3, material-icons-extended

#### Room Database
- **Version**: 2.6.1
- **Dependencies**:
  - `androidx.room:room-runtime:2.6.1`
  - `androidx.room:room-ktx:2.6.1`
  - `androidx.room:room-compiler:2.6.1` (sử dụng **ksp** thay vì kapt)

#### Dagger Hilt
- **Version**: 2.48
- **Dependencies**:
  - `com.google.dagger:hilt-android:2.48`
  - `com.google.dagger:hilt-android-compiler:2.48` (sử dụng **ksp** thay vì kapt)
  - `androidx.hilt:hilt-navigation-compose:1.1.0`

#### Kotlin Coroutines & Flow
- `org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3`

#### Navigation
- `androidx.navigation:navigation-compose:2.7.5`

#### Lifecycle & ViewModel
- `androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2`
- `androidx.lifecycle:lifecycle-runtime-compose:2.6.2`

## KSP vs KAPT

### Tại sao sử dụng KSP?
1. **Hiệu suất tốt hơn**: KSP nhanh hơn kapt 2-3 lần
2. **Tương thích tốt hơn**: Không cần JVM arguments phức tạp cho Java 17+
3. **Hỗ trợ Kotlin tốt hơn**: Được thiết kế đặc biệt cho Kotlin
4. **Tránh lỗi**: Không gặp lỗi `IllegalAccessError` với Java module system

### Migration từ kapt sang KSP
- ✅ Đã thay `id("kotlin-kapt")` → `id("com.google.devtools.ksp")`
- ✅ Đã thay `kapt(...)` → `ksp(...)` cho Room và Hilt
- ✅ Đã loại bỏ `kapt { correctErrorTypes = true }`
- ✅ Đã loại bỏ các JVM `--add-opens` arguments không cần thiết

## Permissions (AndroidManifest.xml)

### Quyền đã cấu hình:
- **SCHEDULE_EXACT_ALARM**: Lên lịch nhắc nhở tưới cây chính xác
- **POST_NOTIFICATIONS**: Hiển thị thông báo trên Android 13+
- **RECEIVE_BOOT_COMPLETED**: Khôi phục lịch hẹn sau khi khởi động lại

## Cấu trúc Project

```
SmartGarden/
├── app/
│   ├── build.gradle.kts          # KSP configuration
│   └── src/main/
│       ├── java/com/smartgarden/app/
│       │   ├── data/              # Data Layer
│       │   ├── domain/             # Domain Layer
│       │   └── ui/                 # UI Layer
│       └── AndroidManifest.xml
├── build.gradle.kts                # Root build file
├── settings.gradle.kts            # Project settings
└── gradle.properties              # Gradle properties
```

## Lưu ý Quan trọng

1. **JDK 17 là bắt buộc**: Không sử dụng JDK 11 hoặc JDK 21
2. **KSP version**: Phải khớp với Kotlin version (1.9.20-1.0.14)
3. **Gradle JDK**: Phải trỏ về JDK 17 trong Android Studio settings
4. **Format**: Tất cả file build đều sử dụng `.kts` (Kotlin DSL)

## Build Commands

```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease
```

## Troubleshooting

### Nếu gặp lỗi KSP:
1. Đảm bảo KSP version khớp với Kotlin version
2. Sync project với Gradle files
3. Invalidate caches và restart Android Studio

### Nếu gặp lỗi JDK:
1. Kiểm tra Gradle JDK trong Android Studio settings
2. Đảm bảo đang sử dụng JDK 17
3. Kiểm tra JAVA_HOME environment variable
