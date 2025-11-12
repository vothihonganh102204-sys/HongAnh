# Hướng dẫn Triển khai - Ứng dụng Quản lý File Android

## Tổng quan

Ứng dụng quản lý file Android được xây dựng hoàn chỉnh theo mô hình **MVC (Model-View-Controller)** với ngôn ngữ **Java**.

## Kiến trúc MVC

### 1. MODEL (Mô hình dữ liệu)

#### FileItem.java
- Đại diện cho một file trong hệ thống
- Thuộc tính:
  - `fileName`: Tên file
  - `filePath`: Đường dẫn đầy đủ
  - `fileSize`: Kích thước file (bytes)
  - `lastModified`: Thời gian sửa đổi cuối
  - `fileType`: Loại file
- Phương thức:
  - `getFormattedSize()`: Định dạng kích thước (KB, MB, GB)
  - `getFormattedDate()`: Định dạng ngày tháng
  - `getFile()`: Lấy đối tượng File

#### FileCategory.java
- Enum định nghĩa 6 loại file:
  1. **IMAGES** (Hình ảnh): jpg, jpeg, png, gif, bmp, webp, svg
  2. **VIDEOS** (Video): mp4, avi, mkv, mov, wmv, flv, 3gp
  3. **MUSIC** (Âm nhạc): mp3, wav, flac, aac, ogg, m4a, wma
  4. **DOCUMENTS** (Tài liệu): pdf, doc, docx, xls, xlsx, ppt, pptx, txt
  5. **ARCHIVES** (Nén): zip, rar, 7z, tar, gz, apk
  6. **APPS** (Ứng dụng): apk
- Phương thức:
  - `matchesFile()`: Kiểm tra file có thuộc loại này không
  - `fromFileName()`: Xác định loại file từ tên

### 2. VIEW (Giao diện người dùng)

#### MainActivity.java
- **Màn hình chính** với 6 CardView lớn
- Mỗi CardView đại diện cho một loại file
- Xử lý sự kiện click để chuyển sang FileListActivity
- Kiểm tra và yêu cầu quyền truy cập storage

**Tính năng:**
- Giao diện đẹp với Material Design
- GridLayout 2 cột x 3 hàng
- Mỗi card có màu sắc và icon riêng
- Hiệu ứng ripple khi nhấn

#### FileListActivity.java
- **Màn hình danh sách file** theo loại đã chọn
- Sử dụng RecyclerView để hiển thị
- Toolbar với nút back
- ProgressBar khi đang tải
- TextView hiển thị khi không có file
- Dialog xác nhận khi xóa file

**Tính năng:**
- Tải file bất đồng bộ (background thread)
- Xóa file với xác nhận
- Cập nhật UI sau khi xóa
- Hiển thị thông báo Toast

#### FileAdapter.java
- **Adapter cho RecyclerView**
- Hiển thị thông tin file:
  - Icon theo loại file
  - Tên file
  - Kích thước
  - Ngày sửa đổi
  - Nút xóa
- Interface `OnFileActionListener` cho callback

### 3. CONTROLLER (Xử lý logic)

#### FileController.java
- **Xử lý tất cả logic nghiệp vụ**
- Phương thức chính:

```java
// Lấy danh sách file theo loại
public List<FileItem> getFilesByCategory(FileCategory category)

// Xóa file
public boolean deleteFile(FileItem fileItem)

// Đếm số file theo loại
public int getFileCountByCategory(FileCategory category)
```

**Chức năng:**
- Quét thư mục Download
- Quét các thư mục external storage
- Quét đệ quy các thư mục con
- Lọc file theo phần mở rộng
- Xóa file an toàn với try-catch

## Luồng hoạt động

### 1. Khởi động ứng dụng
```
MainActivity onCreate()
  ↓
Kiểm tra quyền truy cập
  ↓
Hiển thị 6 nút phân loại
```

### 2. Nhấn vào một nút
```
onClick() được gọi
  ↓
Xác định FileCategory
  ↓
Tạo Intent với category
  ↓
startActivity(FileListActivity)
```

### 3. Hiển thị danh sách file
```
FileListActivity onCreate()
  ↓
Nhận category từ Intent
  ↓
Hiển thị ProgressBar
  ↓
Tạo background thread
  ↓
FileController.getFilesByCategory()
  ↓
Quét thư mục và lọc file
  ↓
Trả về List<FileItem>
  ↓
Cập nhật UI trên main thread
  ↓
Tạo FileAdapter
  ↓
Hiển thị RecyclerView
```

### 4. Xóa file
```
Nhấn nút xóa
  ↓
onDeleteClick() callback
  ↓
Hiển thị AlertDialog xác nhận
  ↓
Người dùng nhấn "Xóa"
  ↓
FileController.deleteFile()
  ↓
File.delete()
  ↓
Xóa item khỏi adapter
  ↓
notifyItemRemoved()
  ↓
Hiển thị Toast thông báo
```

## Giao diện

### activity_main.xml
- LinearLayout chính với background #F5F5F5
- TextView tiêu đề "Quản lý File"
- GridLayout 2x3 chứa 6 CardView
- Mỗi CardView:
  - Kích thước: 160dp height
  - Border radius: 12dp
  - Elevation: 4dp
  - Màu nền riêng cho mỗi loại
  - ImageView 64x64dp
  - TextView tên loại

### activity_file_list.xml
- AppBarLayout với Toolbar
- FrameLayout chứa:
  - RecyclerView (danh sách file)
  - ProgressBar (đang tải)
  - TextView (không có file)

### item_file.xml
- CardView cho mỗi file
- LinearLayout horizontal:
  - ImageView icon (48x48dp)
  - LinearLayout vertical (thông tin file):
    - TextView tên file (bold, 16sp)
    - LinearLayout horizontal:
      - TextView kích thước
      - Dấu chấm phân cách
      - TextView ngày tháng
  - ImageButton xóa (40x40dp, màu đỏ)

## Quyền truy cập

### AndroidManifest.xml
```xml
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.MANAGE_EXTERNAL_STORAGE" />
```

### Xử lý quyền
- Android 11+ (API 30+): Yêu cầu MANAGE_EXTERNAL_STORAGE
- Android 10 và thấp hơn: Yêu cầu READ/WRITE_EXTERNAL_STORAGE
- Sử dụng requestLegacyExternalStorage=true

## Dependencies

```gradle
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.11.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'
```

## Tính năng nổi bật

### 1. Phân loại thông minh
- Tự động phân loại file dựa trên phần mở rộng
- Hỗ trợ nhiều định dạng phổ biến
- Dễ dàng thêm loại file mới

### 2. Giao diện đẹp
- Material Design
- Màu sắc phân biệt rõ ràng
- Icon vector cho mỗi loại file
- Hiệu ứng ripple và elevation

### 3. Hiệu suất tốt
- Tải file bất đồng bộ
- RecyclerView tái sử dụng view
- Không block UI thread

### 4. An toàn
- Xác nhận trước khi xóa
- Try-catch xử lý lỗi
- Kiểm tra file tồn tại

### 5. Thân thiện người dùng
- Hiển thị kích thước file dễ đọc
- Định dạng ngày tháng
- Thông báo Toast
- Empty state khi không có file

## Cách build và chạy

### 1. Mở project trong Android Studio
```bash
File > Open > Chọn thư mục /vercel/sandbox
```

### 2. Sync Gradle
```bash
File > Sync Project with Gradle Files
```

### 3. Build APK
```bash
Build > Build Bundle(s) / APK(s) > Build APK(s)
```

### 4. Chạy trên thiết bị/emulator
```bash
Run > Run 'app'
```

### 5. Hoặc dùng command line
```bash
# Build debug APK
./gradlew assembleDebug

# Install
./gradlew installDebug

# Build và chạy
./gradlew installDebug && adb shell am start -n com.honganh.filemanager/.view.MainActivity
```

## Mở rộng

### Thêm loại file mới
1. Thêm vào enum `FileCategory.java`
2. Thêm CardView trong `activity_main.xml`
3. Thêm case trong `MainActivity.onClick()`
4. Tạo icon drawable mới

### Thêm tính năng
- Mở file với ứng dụng mặc định
- Chia sẻ file
- Đổi tên file
- Di chuyển file
- Sao chép file
- Tìm kiếm file
- Sắp xếp (tên, kích thước, ngày)
- Chế độ xem lưới/danh sách

## Lưu ý quan trọng

1. **Quyền truy cập**: Phải cấp quyền trước khi sử dụng
2. **Android 11+**: Cần MANAGE_EXTERNAL_STORAGE
3. **Scoped Storage**: Android 10+ có hạn chế truy cập
4. **Background thread**: Luôn quét file trên background
5. **Memory**: Cẩn thận với thư mục có nhiều file

## Kết luận

Ứng dụng đã được code hoàn chỉnh theo mô hình MVC với:
- ✅ Model: FileItem, FileCategory
- ✅ View: MainActivity, FileListActivity, FileAdapter
- ✅ Controller: FileController
- ✅ 6 nút phân loại file
- ✅ RecyclerView hiển thị danh sách
- ✅ Chức năng xóa file
- ✅ Giao diện đẹp Material Design
- ✅ Xử lý quyền truy cập
- ✅ Code Java hoàn chỉnh

Ứng dụng sẵn sàng để build và chạy trên Android!
