# Demo App

App Android nhỏ nhất có thể (một màn hình, không thư viện) để demo luồng phát hành qua
GitHub Actions và ReleasePass.

## Luồng

1. Developer sửa code, push lên nhánh `main`.
2. GitHub Actions (`.github/workflows/release.yml`) build bản release, ký bằng keystore của
   đội và để lại artifact `releasepass-apk`. `versionCode` tự tăng theo số lần chạy.
3. ReleasePass tự lên GitHub lấy APK về Kho APK của developer, kèm commit và link lần chạy.
4. Developer tạo yêu cầu phát hành, ký bằng thẻ; Approver so sánh commit và duyệt.

## Cài đặt một lần

### 1. Tạo keystore release (giữ kín, không commit)

```bash
keytool -genkeypair -v -keystore release.jks -alias demo -keyalg RSA -keysize 2048 -validity 10000
```

### 2. Thêm Secrets cho repo

Vào **Settings → Secrets and variables → Actions → New repository secret**:

| Tên | Giá trị |
|---|---|
| `RELEASE_KEYSTORE_BASE64` | nội dung `base64 -w0 release.jks` |
| `RELEASE_KEYSTORE_PASSWORD` | mật khẩu keystore |
| `RELEASE_KEY_ALIAS` | `demo` |
| `RELEASE_KEY_PASSWORD` | mật khẩu khóa |

### 3. Tạo token cho ReleasePass

GitHub → **Settings → Developer settings → Fine-grained tokens**: chọn đúng repo này,
quyền **Actions: Read-only** (không cần quyền nào khác).

### 4. Kết nối trên ReleasePass

- Admin: dự án → **Chính sách APK** → **Lấy từ APK** với một APK do CI build ra
  (tải ở trang lần chạy trên GitHub), rồi Lưu. Package là `com.releasepass.demoapp`.
- Developer: **Kho APK** → **Cài đặt GitHub** → nhập repo, token và tài khoản GitHub.

## Build trên máy

```bash
./gradlew assembleDebug                      # bản debug, cài thử
./gradlew assembleRelease -Pdemo.versionCode=105   # bản release chưa ký
```
