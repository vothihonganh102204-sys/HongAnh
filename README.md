# HongAnh - Ứng dụng Quản lý File Android

Ứng dụng quản lý file Android được xây dựng theo mô hình MVC (Model-View-Controller) với Java.

## Tính năng

### Màn hình chính (MainActivity)
- Hiển thị 6 nút lớn để phân loại file:
  - **Hình ảnh**: .jpg, .jpeg, .png, .gif, .bmp, .webp, .svg
  - **Video**: .mp4, .avi, .mkv, .mov, .wmv, .flv, .3gp
  - **Âm nhạc**: .mp3, .wav, .flac, .aac, .ogg, .m4a, .wma
  - **Tài liệu**: .pdf, .doc, .docx, .xls, .xlsx, .ppt, .pptx, .txt
  - **Nén**: .zip, .rar, .7z, .tar, .gz
  - **Ứng dụng**: .apk

### Màn hình danh sách file (FileListActivity)
- Hiển thị tất cả file đã tải theo phân loại
- Sử dụng RecyclerView để hiển thị danh sách
- Mỗi item hiển thị:
  - Icon file
  - Tên file
  - Kích thước file
  - Ngày sửa đổi
  - Nút xóa file
- Cho phép xóa file với dialog xác nhận

## Kiến trúc MVC

### Model
- `FileItem.java`: Đại diện cho một file với các thuộc tính (tên, đường dẫn, kích thước, ngày sửa đổi)
- `FileCategory.java`: Enum định nghĩa các loại file và phần mở rộng tương ứng

### View
- `MainActivity.java`: Màn hình chính với 6 nút phân loại
- `FileListActivity.java`: Màn hình hiển thị danh sách file
- `FileAdapter.java`: Adapter cho RecyclerView
- Layout files: XML layouts cho các màn hình

### Controller
- `FileController.java`: Xử lý logic nghiệp vụ
  - Quét và lấy danh sách file theo loại
  - Xóa file
  - Đếm số lượng file

## Cấu trúc thư mục

```
app/
├── src/
│   └── main/
│       ├── java/com/honganh/filemanager/
│       │   ├── model/
│       │   │   ├── FileItem.java
│       │   │   └── FileCategory.java
│       │   ├── view/
│       │   │   ├── MainActivity.java
│       │   │   ├── FileListActivity.java
│       │   │   └── adapter/
│       │   │       └── FileAdapter.java
│       │   └── controller/
│       │       └── FileController.java
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_main.xml
│       │   │   ├── activity_file_list.xml
│       │   │   └── item_file.xml
│       │   ├── drawable/
│       │   │   ├── ic_image.xml
│       │   │   ├── ic_video.xml
│       │   │   ├── ic_music.xml
│       │   │   ├── ic_document.xml
│       │   │   ├── ic_archive.xml
│       │   │   ├── ic_app.xml
│       │   │   ├── ic_file.xml
│       │   │   └── ic_delete.xml
│       │   └── values/
│       │       ├── strings.xml
│       │       ├── colors.xml
│       │       └── themes.xml
│       └── AndroidManifest.xml
└── build.gradle
```

## Quyền truy cập

Ứng dụng yêu cầu các quyền sau:
- `READ_EXTERNAL_STORAGE`: Đọc file từ bộ nhớ
- `WRITE_EXTERNAL_STORAGE`: Xóa file
- `MANAGE_EXTERNAL_STORAGE`: Quản lý file (Android 11+)

## Cách sử dụng

1. Mở ứng dụng và cấp quyền truy cập bộ nhớ
2. Chọn một trong 6 loại file trên màn hình chính
3. Xem danh sách file đã tải theo loại đã chọn
4. Nhấn nút xóa để xóa file (có dialog xác nhận)

## Yêu cầu

- Android SDK 21+ (Android 5.0 Lollipop trở lên)
- Target SDK 34 (Android 14)
- Java 8+
- Gradle 8.2.0

## Build và chạy

```bash
# Build debug APK
./gradlew assembleDebug

# Install và chạy
./gradlew installDebug
```

## Ghi chú

- Ứng dụng quét thư mục Download và các thư mục external storage
- File được phân loại dựa trên phần mở rộng
- Hỗ trợ xóa file với xác nhận
- Giao diện Material Design với CardView và RecyclerView
