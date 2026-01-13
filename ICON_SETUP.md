# Hướng dẫn tạo Icon Launcher

Ứng dụng đã được cấu hình với adaptive icon cho Android 8.0+. Tuy nhiên, để đảm bảo hoạt động tốt trên tất cả các phiên bản Android, bạn cần tạo các file PNG icon.

## Cách 1: Sử dụng Android Studio (Khuyến nghị)

1. Mở Android Studio
2. Right-click vào thư mục `app/src/main/res`
3. Chọn **New > Image Asset**
4. Chọn **Launcher Icons (Adaptive and Legacy)**
5. Chọn icon hoặc upload hình ảnh của bạn
6. Click **Next** và **Finish**

Android Studio sẽ tự động tạo tất cả các file icon cần thiết.

## Cách 2: Sử dụng công cụ online

1. Truy cập: https://romannurik.github.io/AndroidAssetStudio/icons-launcher.html
2. Upload icon của bạn hoặc chọn từ thư viện
3. Download file ZIP
4. Giải nén và copy các file vào thư mục `app/src/main/res/`

## Cách 3: Sử dụng icon hiện có

Nếu bạn muốn sử dụng icon đơn giản, bạn có thể:
- Giữ nguyên cấu hình adaptive icon hiện tại (đã hoạt động cho Android 8.0+)
- Hoặc tạo các file PNG đơn giản với kích thước:
  - mdpi: 48x48px
  - hdpi: 72x72px
  - xhdpi: 96x96px
  - xxhdpi: 144x144px
  - xxxhdpi: 192x192px

## Lưu ý

- Adaptive icon (mipmap-anydpi-v26) đã được cấu hình và sẽ hoạt động trên Android 8.0+
- Các file XML trong mipmap-*dpi có thể không được Android chấp nhận, bạn cần thay thế bằng file PNG
