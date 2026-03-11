# Teacher Solution - 線上購物城後端

這是教師版完整解答，對應課程需求：
- 會員註冊 / 登入
- BCrypt 密碼加鹽
- JWT 驗證
- 管理員 / 一般使用者角色區分
- 商品 CRUD
- 商品分類功能
- 商品圖片上傳
- 訂單建立與查詢

## 開發環境
- Java 21
- Spring Boot 3.3.x
- MySQL 8+
- Eclipse（後端）
- VS Code（前端）

## 執行步驟
1. 建立 MySQL 資料庫：`shop_db`
2. 修改 `src/main/resources/application.properties` 的帳號密碼
3. Eclipse 匯入 Maven 專案
4. 執行 `ShopApplication`

## 預設帳號
- 管理員：`admin@shop.com` / `admin1234`
- 或：`admin` / `admin1234`

## API 摘要
### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`

### Products
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/products`（ADMIN）
- `PUT /api/products/{id}`（ADMIN）
- `DELETE /api/products/{id}`（ADMIN）

### Categories
- `GET /api/categories`
- `POST /api/categories`（ADMIN）
- `DELETE /api/categories/{id}`（ADMIN）

### Uploads
- `POST /api/uploads/products`（ADMIN）

### Orders
- `POST /api/orders`（登入後）
- `GET /api/orders/me`（登入後）
- `GET /api/orders`（ADMIN）
