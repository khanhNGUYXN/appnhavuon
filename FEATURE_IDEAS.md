# 💡 Ý tưởng Tính năng cho Smart Garden

## 🌟 Tính năng Ưu tiên Cao

### 1. **Nhắc nhở Tưới nước** ⏰
- **Mô tả**: Thông báo tự động dựa trên thời gian tưới cuối cùng
- **Chi tiết**:
  - Tính toán thời gian tưới tiếp theo dựa trên loại cây
  - Notification khi đến giờ tưới
  - Có thể cấu hình tần suất tưới cho từng cây
- **Tech**: WorkManager + Notification API

### 2. **Lịch sử Chăm sóc** 📅
- **Mô tả**: Ghi lại lịch sử tưới nước, bón phân, cắt tỉa
- **Chi tiết**:
  - Timeline view hiển thị các hoạt động đã thực hiện
  - Thống kê tần suất chăm sóc
  - Ảnh trước/sau khi chăm sóc
- **Tech**: Room Database (thêm bảng History)

### 3. **Theo dõi Sức khỏe Cây** 📊
- **Mô tả**: Tự động cập nhật trạng thái sức khỏe dựa trên dữ liệu
- **Chi tiết**:
  - Cảnh báo nếu quá lâu chưa tưới
  - Đề xuất chăm sóc dựa trên loại cây
  - Biểu đồ theo dõi sức khỏe theo thời gian
- **Tech**: ViewModel + Flow

### 4. **Tìm kiếm & Lọc** 🔍
- **Mô tả**: Tìm kiếm và lọc cây theo nhiều tiêu chí
- **Chi tiết**:
  - Tìm theo tên, loại cây
  - Lọc theo trạng thái sức khỏe
  - Sắp xếp theo tên, ngày thêm, trạng thái
- **Tech**: SearchBar + Filter UI

## 🎨 Tính năng UI/UX

### 5. **Swipe Actions** 👆
- **Mô tả**: Vuốt card để thực hiện hành động nhanh
- **Chi tiết**:
  - Swipe right: Đánh dấu đã tưới
  - Swipe left: Xóa cây
  - Swipe up: Xem chi tiết
- **Tech**: Accompanist Swipe

### 6. **Dark Mode** 🌙
- **Mô tả**: Hỗ trợ chế độ tối
- **Chi tiết**:
  - Tự động theo hệ thống
  - Toggle trong settings
- **Tech**: Material 3 Dark Theme

### 7. **Statistics Dashboard** 📈
- **Mô tả**: Màn hình thống kê tổng quan
- **Chi tiết**:
  - Tổng số cây
  - Số cây cần chăm sóc
  - Biểu đồ phân bố theo loại
  - Tỷ lệ sức khỏe
- **Tech**: Charts library (MPAndroidChart hoặc Compose Charts)

## 🔧 Tính năng Nâng cao

### 8. **Chụp ảnh Cây** 📸
- **Mô tả**: Lưu ảnh cây để theo dõi sự phát triển
- **Chi tiết**:
  - Camera integration
  - Gallery view
  - So sánh ảnh trước/sau
- **Tech**: CameraX + Room (lưu URI)

### 9. **Chia sẻ & Export** 📤
- **Mô tả**: Chia sẻ thông tin cây hoặc export dữ liệu
- **Chi tiết**:
  - Export danh sách cây ra CSV/JSON
  - Chia sẻ thông tin cây qua social media
  - Backup/Restore dữ liệu
- **Tech**: File API + Share Intent

### 10. **Nhóm Cây** 🏷️
- **Mô tả**: Tổ chức cây theo nhóm/tag
- **Chi tiết**:
  - Tạo nhóm: "Rau trong nhà", "Cây ngoài vườn"
  - Lọc theo nhóm
  - Quản lý theo khu vực
- **Tech**: Room (thêm field category/tag)

### 11. **Widget Home Screen** 🏠
- **Mô tả**: Widget hiển thị trên màn hình chính
- **Chi tiết**:
  - Hiển thị số cây cần chăm sóc
  - Quick action: Đánh dấu đã tưới
  - Mini dashboard
- **Tech**: App Widget API

### 12. **Gợi ý Chăm sóc** 💡
- **Mô tả**: AI/ML gợi ý cách chăm sóc
- **Chi tiết**:
  - Gợi ý dựa trên loại cây
  - Cảnh báo thời tiết (nếu có API)
  - Tips chăm sóc theo mùa
- **Tech**: Local rules engine hoặc API integration

## 📱 Tính năng Tiện ích

### 13. **QR Code** 📱
- **Mô tả**: Tạo QR code cho mỗi cây
- **Chi tiết**:
  - In QR code và dán vào chậu cây
  - Scan để xem thông tin nhanh
- **Tech**: ZXing library

### 14. **Voice Notes** 🎤
- **Mô tả**: Ghi âm ghi chú về cây
- **Chi tiết**:
  - Ghi âm khi chăm sóc
  - Playback lại
  - Chuyển đổi text (speech-to-text)
- **Tech**: MediaRecorder + Speech API

### 15. **Weather Integration** 🌤️
- **Mô tả**: Tích hợp thời tiết để gợi ý chăm sóc
- **Chi tiết**:
  - Hiển thị nhiệt độ, độ ẩm
  - Gợi ý tưới nước dựa trên thời tiết
  - Cảnh báo thời tiết xấu
- **Tech**: Weather API (OpenWeatherMap)

## 🎯 Roadmap Đề xuất

### Phase 1 (Ưu tiên cao - 2-3 tuần)
1. ✅ Cải thiện màu sắc UI
2. Nhắc nhở Tưới nước
3. Tìm kiếm & Lọc
4. Swipe Actions

### Phase 2 (Trung bình - 1 tháng)
5. Lịch sử Chăm sóc
6. Statistics Dashboard
7. Dark Mode
8. Theo dõi Sức khỏe Cây

### Phase 3 (Nâng cao - 2-3 tháng)
9. Chụp ảnh Cây
10. Widget Home Screen
11. Nhóm Cây
12. Chia sẻ & Export

## 💻 Tech Stack Gợi ý

- **WorkManager**: Cho background tasks (nhắc nhở)
- **Accompanist Swipe**: Cho swipe actions
- **CameraX**: Cho chụp ảnh
- **Charts Library**: Cho statistics
- **ZXing**: Cho QR code
- **Weather API**: Cho tích hợp thời tiết
