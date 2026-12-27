# BÁO CÁO TIỂU LUẬN: XÂY DỰNG HỆ THỐNG WEBSITE BÁN PHỤ KIỆN GAMING TÍCH HỢP CHATBOT AI TƯ VẤN SẢN PHẨM (GEARSHOP)

---

## DANH MỤC CÁC KÝ HIỆU VÀ CHỮ VIẾT TẮT

| Từ viết tắt | Diễn giải đầy đủ | Ý nghĩa trong hệ thống |
| :--- | :--- | :--- |
| **API** | Application Programming Interface | Giao diện lập trình ứng dụng dùng để giao tiếp giữa Frontend và Backend |
| **BCE** | Boundary – Control – Entity | Mô hình phân tích lớp gồm Biên – Điều khiển – Thực thể |
| **BCrypt** | Blowfish Crypt | Thuật toán băm mật khẩu một chiều an toàn dùng trong Spring Security |
| **CRUD** | Create – Read – Update – Delete | 4 thao tác cơ bản trên dữ liệu: Thêm, Đọc, Sửa, Xóa |
| **CSDL** | Cơ sở dữ liệu | Hệ thống lưu trữ dữ liệu có cấu trúc (MySQL) |
| **CSS** | Cascading Style Sheets | Ngôn ngữ định dạng giao diện hiển thị của trang web |
| **DTO** | Data Transfer Object | Đối tượng truyền tải dữ liệu giữa Controller, Service và Client |
| **ERD** | Entity Relationship Diagram | Sơ đồ thực thể kết hợp biểu diễn cấu trúc cơ sở dữ liệu quan hệ |
| **HTML** | HyperText Markup Language | Ngôn ngữ đánh dấu siêu văn bản xây dựng khung trang web |
| **HTTP** | HyperText Transfer Protocol | Giao thức truyền tải siêu văn bản trên nền web (GET, POST, PUT, DELETE) |
| **JPA** | Jakarta Persistence API | Đặc tả ánh xạ đối tượng – quan hệ (ORM) trong hệ sinh thái Java/Spring |
| **JS** | JavaScript | Ngôn ngữ lập trình phía Client xử lý tương tác và gọi API bất đồng bộ |
| **JSON** | JavaScript Object Notation | Định dạng trao đổi dữ liệu nhẹ giữa Client và RESTful API |
| **JWT** | JSON Web Token | Chuỗi mã hóa dùng để xác thực người dùng phi trạng thái (Stateless) |
| **MVC** | Model – View – Controller | Mô hình kiến trúc tách biệt dữ liệu, giao diện và luồng điều khiển |
| **NLP** | Natural Language Processing | Xử lý ngôn ngữ tự nhiên (chuẩn hóa tiếng Việt, bóc tách ý định) |
| **ORM** | Object-Relational Mapping | Kỹ thuật ánh xạ giữa đối tượng Java (Entity) và bảng trong MySQL |
| **REST** | Representational State Transfer | Kiến trúc thiết kế API chuẩn hóa dựa trên giao thức HTTP |
| **SQL** | Structured Query Language | Ngôn ngữ truy vấn có cấu trúc dùng để thao tác với MySQL |
| **UI/UX** | User Interface / User Experience | Giao diện người dùng và Trải nghiệm người dùng |

---

## CHƯƠNG 1: KHẢO SÁT HỆ THỐNG

### 1.1. Mục tiêu và phương pháp khảo sát

**Mục tiêu khảo sát:**
- Tìm hiểu nhu cầu thực tế của khách hàng khi mua sắm các thiết bị, phụ kiện công nghệ và gaming gear (chuột gaming, bàn phím cơ, ghế công thái học, ghế gaming, bàn nâng hạ, màn hình) trên nền tảng trực tuyến.
- Khảo sát quy trình quản lý kho hàng, danh mục đa cấp, chương trình khuyến mãi (voucher), xử lý đơn hàng và hỗ trợ tư vấn khách hàng tại các cửa hàng bán lẻ thiết bị máy tính.
- Xác định các điểm nghẽn khi tư vấn thủ công và đề xuất giải pháp xây dựng website thương mại điện tử **GEARSHOP** tích hợp trợ lý ảo **GEARBOT** hỗ trợ tìm kiếm, lọc giá và gợi ý sản phẩm theo thời gian thực.

**Phương pháp khảo sát:**
- **Khảo sát trực quan các nền tảng thương mại điện tử chuyên về Gaming Gear** (như GearVN, các website bán linh kiện/phụ kiện công nghệ): nghiên cứu cách phân loại danh mục cha – con, bố cục hiển thị sản phẩm, quy trình đặt hàng (giỏ hàng, áp mã giảm giá, thanh toán COD/chuyển khoản VietQR) và trải nghiệm widget chatbot nổi ở góc màn hình.
- **Phân tích nghiệp vụ quản trị bán hàng:** xác định các vai trò người dùng, vòng đời trạng thái đơn hàng (`PENDING` → `CONFIRMED` → `SHIPPING` → `COMPLETED` hoặc `CANCELLED`), cơ chế trừ và hoàn trả tồn kho khi đặt hoặc hủy đơn.

### 1.2. Tổng quan về cơ cấu tổ chức và đơn vị liên quan

Hệ thống **GEARSHOP** phục vụ hoạt động kinh doanh bán lẻ phụ kiện máy tính & gaming gear trực tuyến với các nhóm đối tượng (tác nhân) chính:

1. **Khách hàng / Người mua (`USER`):**
   - Duyệt danh mục sản phẩm theo nhóm (Gaming Gear, Office Gear, sản phẩm theo loại), tìm kiếm sản phẩm theo từ khóa.
   - Tương tác với trợ lý ảo **GEARBOT** để hỏi thông tin chính sách (bảo hành, giao hàng, thanh toán, voucher) hoặc tìm sản phẩm theo nhu cầu, thương hiệu và mức giá.
   - Đăng ký tài khoản, đăng nhập, quản lý hồ sơ cá nhân, thêm sản phẩm vào giỏ hàng, áp dụng mã giảm giá và theo dõi/hủy đơn hàng.
2. **Quản trị viên (`ADMIN`):**
   - Quản lý toàn bộ danh mục cha – con, danh sách sản phẩm (giá bán, số lượng tồn kho, mô tả, hình ảnh).
   - Quản lý đơn hàng và cập nhật trạng thái xử lý đơn hàng.
   - Quản lý tài khoản người dùng (khóa/mở khóa tài khoản, phân quyền `USER`/`ADMIN`, đổi mật khẩu).
   - Quản lý mã giảm giá (`Voucher`: phần trăm hoặc số tiền cố định, giá trị đơn tối thiểu, thời hạn).
3. **Hệ thống Thanh toán & Giao vận (bên liên quan gián tiếp):**
   - Hỗ trợ thanh toán tiền mặt khi nhận hàng (COD) và chuyển khoản ngân hàng qua mã QR (VietQR Techcombank).

### 1.3. Mô tả chi tiết quy trình nghiệp vụ hiện tại

#### 1.3.1. Bước 1: Lập kế hoạch danh mục và cập nhật thông tin sản phẩm
Quản trị viên phân chia sản phẩm theo cấu trúc danh mục phân cấp (ví dụ: danh mục cha `Gaming Gear` gồm `Chuột Logitech`, `Bàn phím`, `Màn hình`; danh mục cha `Office Gear` gồm `Ghế`, `Bàn`). Mỗi sản phẩm được gắn với một danh mục con cụ thể cùng giá bán, số lượng tồn kho (`stock_quantity`), đường dẫn ảnh và mô tả chi tiết thông số. Đồng thời, Admin tạo các mã khuyến mãi (`GEAR10`, `FREESHIP`, `VIP100K`) với thời hạn sử dụng và điều kiện giá trị đơn tối thiểu.

#### 1.3.2. Bước 2: Tổ chức trưng bày, tìm kiếm và tư vấn sản phẩm cho khách hàng
Khách hàng truy cập website, duyệt sản phẩm trên trang chủ hoặc trang cửa hàng, lọc theo danh mục hoặc nhập từ khóa tìm kiếm. Khi khách hàng phân vân chọn chuột/bàn phím/ghế theo ngân sách (ví dụ *"chuột Logitech dưới 1 triệu"*), nếu chỉ dùng tìm kiếm từ khóa truyền thống sẽ khó đáp ứng đúng ý định. Hệ thống tích hợp **GEARBOT** tiếp nhận câu hỏi tiếng Việt (có dấu hoặc không dấu), phân tích khoảng giá, thương hiệu, danh mục và trả về ngay các sản phẩm phù hợp nhất kèm sản phẩm gợi ý cùng loại.

#### 1.3.3. Bước 3: Thu thập đơn hàng, kiểm tra tồn kho và thanh toán
Khách hàng thêm sản phẩm vào giỏ hàng (trên trang chi tiết hoặc bấm nút **"Thêm giỏ"** ngay trong khung chat). Hệ thống kiểm tra tồn kho ngay lúc thêm vào giỏ và kiểm tra lại một lần nữa khi bấm **Thanh toán (Checkout)**. Tại bước thanh toán, hệ thống tính tổng tiền, kiểm tra tính hợp lệ của mã voucher (còn hiệu lực, đang kích hoạt, đạt giá trị đơn tối thiểu), khấu trừ số lượng tồn kho trong CSDL, tạo hóa đơn với mã đơn tự động (`ORD-...`) ở trạng thái `PENDING` và làm trống giỏ hàng.

#### 1.3.4. Bước 4: Xử lý đơn hàng, theo dõi lịch sử và ra quyết định kinh doanh
Quản trị viên theo dõi danh sách đơn hàng trên trang quản trị, cập nhật trạng thái từ `PENDING` sang `CONFIRMED`, `SHIPPING` và `COMPLETED`. Nếu khách hàng hủy đơn khi đơn còn ở trạng thái `PENDING` (hoặc Admin xóa đơn chưa hủy), hệ thống tự động cộng hoàn trả số lượng sản phẩm vào lại tồn kho (`stock_quantity`) để đảm bảo số liệu kho luôn chính xác.

### 1.4. Đánh giá ưu điểm và nhược điểm của hiện trạng

#### 1.4.1. Ưu điểm
- **Quy trình bán hàng rõ ràng:** Từ khâu quản lý danh mục, sản phẩm đến giỏ hàng và thanh toán đều tuân theo luồng dữ liệu nhất quán.
- **Dữ liệu tập trung:** Thông tin sản phẩm, đơn hàng và người dùng được lưu trữ có cấu trúc trong cơ sở dữ liệu quan hệ MySQL, thuận tiện cho việc truy xuất và đối soát.

#### 1.4.2. Nhược điểm và thách thức tồn đọng
- **Tìm kiếm truyền thống thiếu linh hoạt:** Nếu chỉ tìm theo tên sản phẩm bằng `LIKE`, khách hàng nhập câu hỏi tự nhiên như *"tư vấn bàn phím cơ giá rẻ"* hoặc *"chuột chơi game dưới 1 triệu"* sẽ không trả về kết quả.
- **Tốn nhân lực trực chat tư vấn:** Các câu hỏi lặp đi lặp lại về phí vận chuyển, bảo hành, mã giảm giá đang có hoặc thông tin sản phẩm còn hàng hay không đòi hỏi nhân viên phải trả lời thủ công, dễ quá tải ngoài giờ hành chính.
- **Nguy cơ sai lệch tồn kho và dữ liệu:** Nếu thiếu kiểm tra đồng bộ giữa giỏ hàng, thanh toán và hủy đơn, số lượng tồn kho dễ bị âm hoặc thất thoát khi có nhiều khách đặt hàng cùng lúc.

### 1.5. Đề xuất giải pháp và định hướng xây dựng hệ thống mới

Để giải quyết các hạn chế trên, đề tài tập trung xây dựng hệ thống **GEARSHOP** theo kiến trúc Client–Server kết hợp SSR (Thymeleaf) và RESTful API (Spring Boot) với các định hướng trọng tâm:
1. **Xây dựng kiến trúc Backend chuẩn phân tầng bằng Java 21 & Spring Boot 4.0.6:** Tách biệt rõ `Controller` – `Service` – `Repository` – `Entity` – `DTO`, sử dụng `GlobalExceptionHandler` xử lý ngoại lệ tập trung.
2. **Bảo mật và xác thực người dùng:** Mã hóa mật khẩu bằng `BCryptPasswordEncoder` và cấp phát token xác thực `JWT` (thuật toán HS256, thời hạn 24 giờ).
3. **Tích hợp Chatbot AI tư vấn thông minh (GEARBOT):** Truy vấn trực tiếp dữ liệu thời gian thực từ MySQL (sản phẩm, danh mục, voucher), sử dụng kỹ thuật chuẩn hóa tiếng Việt không dấu, trích xuất điều kiện giá bằng Regex, chấm điểm độ khớp đa tiêu chí và gợi ý sản phẩm cùng loại, cho phép thêm vào giỏ hàng ngay trong khung chat.
4. **Đảm bảo toàn vẹn giao dịch kho hàng:** Sử dụng `@Transactional` trong xử lý đặt hàng, hủy đơn và xóa đơn để đảm bảo trừ/hoàn tồn kho chính xác.

---

## CHƯƠNG 2: CƠ SỞ LÝ THUYẾT

### 2.1. Tổng quan về Thương mại điện tử và Hệ thống Trợ lý ảo Tư vấn Sản phẩm

#### 2.1.1. Sự cần thiết của trải nghiệm mua sắm thông minh trong Thương mại điện tử
Trong lĩnh vực bán lẻ thiết bị công nghệ và phụ kiện gaming, khách hàng thường phải cân nhắc nhiều yếu tố cùng lúc như loại thiết bị (chuột, bàn phím, ghế, bàn), thương hiệu (Logitech, Asus, Razer,...), đặc tính kỹ thuật (cơ/switch, công thái học) và ngân sách. Việc cung cấp một giao diện trực quan kết hợp khả năng hỏi – đáp tự nhiên giúp rút ngắn thời gian tìm kiếm và tăng tỷ lệ chuyển đổi đơn hàng.

#### 2.1.2. Mô hình Chatbot tư vấn bán hàng gắn với CSDL thời gian thực
Khác với các chatbot trả lời kịch bản tĩnh, chatbot trong hệ thống bán hàng cần kết nối trực tiếp với cơ sở dữ liệu sản phẩm và khuyến mãi. Nhờ đó, mọi thông tin phản hồi về **giá bán**, **tình trạng còn hàng/tạm hết**, và **mã giảm giá đang hoạt động** đều phản ánh đúng trạng thái thực tế của cửa hàng tại thời điểm khách hàng hỏi.

#### 2.1.3. Vai trò của Các chỉ số vận hành & Giao diện quản trị (Dashboard)
Hệ thống cung cấp bảng điều khiển quản trị (`/admin/dashboard`) giúp người quản trị nắm bắt nhanh số lượng sản phẩm, danh mục, đơn hàng, người dùng và trạng thái vận hành toàn cửa hàng trên một màn hình thống nhất.

### 2.2. Các phương pháp phân tích thông tin phản hồi và xử lý ngôn ngữ tự nhiên trong Chatbot

#### 2.2.1. Phương pháp chuẩn hóa văn bản tiếng Việt và nhận diện ý định (Intent Recognition)
Người dùng khi nhắn tin thường gõ tiếng Việt có dấu hoặc không dấu, viết hoa hoặc viết thường xen lẫn. Để xử lý đồng nhất, hệ thống áp dụng chuẩn hóa Unicode NFD (`Normalizer.Form.NFD`), loại bỏ các dấu thanh (`\p{InCombiningDiacriticalMarks}+`) và quy đổi ký tự `đ`/`Đ` thành `d`/`D`. Sau đó, thông điệp được đối chiếu với tập từ khóa nhận diện ý định theo thứ tự ưu tiên:
- Ý định hỏi mã giảm giá (`VOUCHER`)
- Ý định hỏi chính sách bảo hành & đổi trả (`POLICY_WARRANTY`)
- Ý định hỏi giao hàng & phí vận chuyển (`POLICY_SHIPPING`)
- Ý định hỏi phương thức thanh toán (`POLICY_PAYMENT`)
- Ý định hỏi thông tin liên hệ / showroom (`CONTACT`)
- Ý định chào hỏi (`GREETING`)
- Ý định tìm kiếm & tư vấn sản phẩm (`SEARCH_PRODUCT`)

#### 2.2.2. Phương pháp trích xuất thực thể (Entity Extraction) và lọc điều kiện giá bằng Regex
Để hiểu các câu hỏi chứa ngân sách (ví dụ: *"dưới 1 triệu"*, *"dưới 500k"*, *"khoảng 2tr"*, *"từ 1 đến 2 triệu"*), hệ thống sử dụng biểu thức chính quy (`java.util.regex.Pattern`, `Matcher`) để bóc tách giá trị số và đơn vị (`trieu`, `tr`, `k`, `nghin`, `d`, `dong`), quy đổi về kiểu `BigDecimal` để lọc chính xác mức giá trần (`maxPrice`) và giá sàn (`minPrice`). Đồng thời, hệ thống trích xuất loại danh mục (`targetCategory`), thương hiệu (`targetBrand`) và thuộc tính mong muốn (`wantCheap`, `wantExpensive`, `wantMechanical`, `wantErgonomic`).

#### 2.2.3. Phương pháp chấm điểm độ khớp đa tiêu chí (Weighted Scoring) và gợi ý tương đồng
Hệ thống tính điểm phù hợp cho từng sản phẩm thỏa mãn bộ lọc giá theo trọng số:
- Khớp danh mục mục tiêu: **+50 điểm**
- Khớp thương hiệu mục tiêu: **+40 điểm**
- Khớp đặc tính nổi bật (bàn phím cơ, ghế công thái học): **+30 điểm**
- Khớp từng từ khóa (token) trong tên sản phẩm: **+15 điểm**; trong mô tả hoặc tên danh mục: **+8 điểm**

Kết quả được sắp xếp giảm dần theo điểm số (hoặc tăng/giảm dần theo giá nếu người dùng tìm *"rẻ nhất"* hoặc *"cao cấp"*), lấy tối đa 4 sản phẩm chính và dùng thuật toán tìm sản phẩm tương tự theo 3 mức ưu tiên (cùng danh mục con → cùng danh mục cha → sản phẩm khác trong kho) để hiển thị mục **Gợi ý cùng loại**.

### 2.3. Tổng quan về ngôn ngữ Java 21 và nền tảng Spring Boot 4.0.6

#### 2.3.1. Tổng quan về ngôn ngữ Java 21 và hệ sinh thái Spring Boot
- **Java 21 (LTS):** Ngôn ngữ lập trình hướng đối tượng mạnh mẽ, ổn định, hỗ trợ tốt các tính năng hiện đại như Stream API, Lambda, Text Blocks (`"""..."""`), Record/Pattern Matching (`instanceof Map<?, ?> parentMap`), quản lý bộ nhớ tự động và bảo mật cao.
- **Spring Boot 4.0.6:** Framework hàng đầu cho phát triển ứng dụng web và microservices bằng Java, cung cấp cơ chế tự động cấu hình (Auto-Configuration), nhúng sẵn máy chủ **Apache Tomcat** (chạy trên cổng `8080`), giúp đóng gói và triển khai nhanh chóng.

#### 2.3.2. Các module Spring được sử dụng trong dự án
- **Spring Web MVC (`spring-boot-starter-webmvc`):** Xây dựng cả Controller điều hướng giao diện (`@Controller` trong `WebController`) và RESTful API (`@RestController` trong các Controller API).
- **Spring Data JPA (`spring-boot-starter-data-jpa`):** Giao tiếp với cơ sở dữ liệu thông qua các `JpaRepository`, hỗ trợ truy vấn tự động theo tên hàm (Derived Query Methods như `findByNameContainingIgnoreCase`, `findByCode`, `findByUserIdOrderByOrderDateDesc`).
- **Spring Security & JWT (`spring-boot-starter-security` + `jjwt` 0.11.5):** Cấu hình bộ lọc bảo mật phi trạng thái (`SessionCreationPolicy.STATELESS`), cung cấp `BCryptPasswordEncoder` để mã hóa mật khẩu và thư viện `jjwt` để ký/xác thực token JWT bằng thuật toán `HS256`.
- **Spring Validation (`spring-boot-starter-validation`):** Kiểm tra hợp lệ dữ liệu đầu vào trên DTO bằng annotation (`@Valid`).
- **Thymeleaf (`spring-boot-starter-thymeleaf`):** Engine render giao diện HTML phía server, hỗ trợ tái sử dụng thành phần giao diện qua fragment (`fragments/navbar.html`).
- **Lombok & DevTools:** Giảm thiểu mã lặp (boilerplate code như Getter/Setter/Builder/Constructor) và hỗ trợ tự động tải lại khi phát triển.

### 2.4. Hệ quản trị cơ sở dữ liệu MySQL 8.4 và ngôn ngữ truy vấn SQL

#### 2.4.1. Hệ quản trị Cơ sở Dữ liệu MySQL
Dự án sử dụng **MySQL 8.4.3** (kết nối qua driver `mysql-connector-j`) với bộ mã ký tự chuẩn **`utf8mb4`** (`utf8mb4_0900_ai_ci`) nhằm lưu trữ và hiển thị chính xác dữ liệu tiếng Việt có dấu cũng như các ký tự đặc biệt. Cấu hình Hibernate JPA (`ddl-auto: update`) giúp tự động đồng bộ cấu trúc bảng từ các lớp Entity Java.

#### 2.4.2. Ứng dụng SQL và ORM (Hibernate) trong quản lý dữ liệu
- Các bảng được ánh xạ qua JPA Entity kế thừa từ `BaseEntity` (tự động sinh `id` tăng dần và tự động ghi nhận `created_at`, `updated_at` thông qua `@CreationTimestamp` và `@UpdateTimestamp`).
- Với các thao tác phức tạp cần xóa dữ liệu liên kết theo thứ tự ràng buộc khóa ngoại (như xóa toàn bộ `order_details`, `orders`, `cart_items`, `carts`, `reviews` trước khi xóa `user` trong `UserController.deleteUser`), hệ thống kết hợp sử dụng Native SQL thông qua `EntityManager` trong giao dịch `@Transactional`.

### 2.5. Công nghệ Frontend và Môi trường phát triển

#### 2.5.1. Công nghệ Frontend (HTML5, CSS3, JavaScript ES6+)
- **HTML5 & Thymeleaf:** Xây dựng cấu trúc các trang người dùng và trang quản trị.
- **CSS3:** Thiết kế giao diện hiện đại sử dụng Flexbox, CSS Grid, biến CSS (`:root`), hiệu ứng chuyển động mượt (animation cho cửa sổ chat, typing indicator 3 chấm) kết hợp font chữ `Be Vietnam Pro` hỗ trợ tiếng Việt đẹp mắt.
- **JavaScript (ES6+):** Tách thành các module dùng chung như `api-client.js` (quản lý JWT trong `localStorage`, hàm `apiRequest`, `authHeaders`), `layout.js` và `chatbot.js` (IIFE tự khởi tạo widget chat, lưu lịch sử hội thoại tạm trong `sessionStorage`, gọi `fetch()` bất đồng bộ tới API).

#### 2.5.2. Môi trường phát triển và bộ công cụ xây dựng
- **IDE:** Visual Studio Code (VS Code) / IntelliJ IDEA.
- **Công cụ build:** Maven Wrapper (`mvnw.cmd` / `mvnw`) quản lý phụ thuộc qua file `pom.xml` và khởi chạy ứng dụng bằng lệnh `.\mvnw.cmd spring-boot:run`.
- **Quản trị MySQL cục bộ:** Laragon (MySQL Server 8.4.3 trên cổng `3306`).

---

## CHƯƠNG 3: PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG

### 3.1. Mục tiêu và phạm vi thiết kế

**Mục tiêu thiết kế:**
- Xây dựng kiến trúc hệ thống rõ ràng, dễ bảo trì và mở rộng tính năng.
- Đáp ứng đầy đủ nghiệp vụ thương mại điện tử (tài khoản, danh mục, sản phẩm, giỏ hàng, voucher, đặt hàng, thanh toán, quản trị) và trợ lý ảo AI tư vấn sản phẩm.

**Phạm vi hệ thống:**
- Phân hệ Khách hàng (Storefront): Trang chủ, cửa hàng, chi tiết sản phẩm, giỏ hàng, thanh toán (COD & VietQR), lịch sử đơn hàng, hồ sơ cá nhân, đăng nhập/đăng ký/quên mật khẩu, widget Chatbot AI.
- Phân hệ Quản trị (Admin Dashboard): Quản lý sản phẩm, danh mục cha – con, đơn hàng, tài khoản người dùng, mã giảm giá và đánh giá.

### 3.2. Phân tích chức năng và mô hình Use-Case

#### 3.2.1. Xác định tác nhân của hệ thống
- **Khách vãng lai / Khách hàng (`USER`):** Người dùng truy cập website để tìm kiếm, hỏi đáp với Chatbot AI, đăng ký/đăng nhập, quản lý giỏ hàng, đặt hàng và theo dõi đơn hàng.
- **Quản trị viên (`ADMIN`):** Người quản lý toàn bộ dữ liệu sản phẩm, danh mục, voucher, đơn hàng và tài khoản người dùng trên hệ thống.

#### 3.2.2. Sơ đồ Use-Case hệ thống

```mermaid
flowchart LR
    Guest([Khách hàng / USER])
    Admin([Quản trị viên / ADMIN])

    subgraph GEARSHOP_SYSTEM ["Hệ thống Website GEARSHOP & GEARBOT AI"]
        UC1["Đăng ký / Đăng nhập / Quên mật khẩu"]
        UC2["Xem & Tìm kiếm sản phẩm theo danh mục"]
        UC3["Chat tư vấn sản phẩm & hỏi chính sách (GEARBOT)"]
        UC4["Quản lý giỏ hàng (Thêm / Sửa / Xóa)"]
        UC5["Đặt hàng & Áp dụng Voucher (Checkout)"]
        UC6["Xem lịch sử & Hủy đơn hàng (PENDING)"]
        UC7["Cập nhật hồ sơ cá nhân"]

        UC8["Quản lý Sản phẩm (CRUD)"]
        UC9["Quản lý Danh mục cha-con (CRUD)"]
        UC10["Quản lý Đơn hàng & Cập nhật trạng thái"]
        UC11["Quản lý Người dùng (Khóa/Mở/Đổi Role/Xóa)"]
        UC12["Quản lý Voucher khuyến mãi (CRUD)"]
    end

    Guest --> UC1
    Guest --> UC2
    Guest --> UC3
    Guest --> UC4
    Guest --> UC5
    Guest --> UC6
    Guest --> UC7

    Admin --> UC1
    Admin --> UC8
    Admin --> UC9
    Admin --> UC10
    Admin --> UC11
    Admin --> UC12
```

#### 3.2.3. Đặc tả các Use-Case cốt lõi

**1. Use-Case UC-01: Tư vấn & Tìm kiếm sản phẩm qua Chatbot AI (GEARBOT)**
- **Tác nhân:** Khách hàng.
- **Tiền điều kiện:** Trang web đã nạp `chatbot.js` và kết nối thành công tới `POST /api/chatbot/message`.
- **Luồng sự kiện chính:**
  1. Khách hàng bấm vào biểu tượng GEARBOT ở góc dưới bên phải màn hình hoặc chọn một gợi ý nhanh (chip).
  2. Khách hàng nhập nội dung cần hỏi (ví dụ: *"Chuột Logitech dưới 1 triệu"* hoặc *"Mã giảm giá hôm nay"*).
  3. Frontend gửi JSON `{ message, userId }` lên `ChatbotController`.
  4. `ChatbotService` chuẩn hóa chuỗi, phân loại ý định (Voucher / Chính sách / Chào hỏi / Tìm kiếm sản phẩm).
  5. Nếu là tìm kiếm sản phẩm, hệ thống lọc giá, chấm điểm các sản phẩm phù hợp nhất, tìm thêm tối đa 3 sản phẩm gợi ý cùng loại và trả về phản hồi kèm quick replies.
  6. Frontend hiển thị nội dung markdown, thẻ sản phẩm (ảnh, giá, nút **Chi tiết**, nút **Thêm giỏ**) và danh sách gợi ý cùng loại.

**2. Use-Case UC-02: Đặt hàng và Áp dụng Voucher (Checkout)**
- **Tác nhân:** Khách hàng đã có sản phẩm trong giỏ.
- **Tiền điều kiện:** Giỏ hàng của người dùng có ít nhất 1 sản phẩm và số lượng tồn kho đủ đáp ứng.
- **Luồng sự kiện chính:**
  1. Khách hàng truy cập `/checkout`, nhập địa chỉ giao hàng, chọn hình thức thanh toán (COD hoặc chuyển khoản VietQR Techcombank) và tùy chọn nhập mã voucher.
  2. Frontend gọi `POST /api/orders/checkout` với `{ userId, shippingAddress, voucherCode }`.
  3. `OrderService.placeOrder` kiểm tra giỏ hàng, kiểm tra lại tồn kho từng sản phẩm và thực hiện trừ `stockQuantity`.
  4. Nếu có mã `voucherCode`, hệ thống kiểm tra mã tồn tại, đang hoạt động (`isActive`), chưa hết hạn (`expirationDate`) và đạt giá trị đơn tối thiểu (`minOrderValue`), sau đó trừ tiền theo `PERCENTAGE` hoặc `FIXED_AMOUNT`.
  5. Hệ thống sinh mã đơn `ORD-XXXXXXXX`, lưu `Order` (trạng thái `PENDING`), lưu danh sách `OrderDetail` (chốt `unitPrice` tại thời điểm mua) và xóa các `CartItem` trong giỏ.
  6. Trả về thông báo đặt hàng thành công kèm mã đơn và tổng tiền thanh toán.

**3. Use-Case UC-03: Quản lý đơn hàng & Hoàn trả tồn kho**
- **Tác nhân:** Khách hàng (hủy đơn) / Quản trị viên (cập nhật trạng thái, xóa đơn).
- **Luồng sự kiện chính:**
  1. Admin chuyển trạng thái đơn hàng (`PENDING` → `CONFIRMED` → `SHIPPING` → `COMPLETED` / `CANCELLED`) qua `PUT /api/orders/{id}/status`.
  2. Nếu khách hàng hủy đơn qua `PUT /api/orders/{orderId}/cancel`, hệ thống xác minh đúng chủ đơn hàng và kiểm tra trạng thái phải là `PENDING`, chuyển sang `CANCELLED` và cộng trả số lượng từng sản phẩm về `stockQuantity`.

### 3.3. Thiết kế kiến trúc tổng thể

#### 3.3.1. Kiến trúc các tầng (Layered Architecture)

Hệ thống được thiết kế theo mô hình kiến trúc phân tầng chuẩn của Spring Boot kết hợp mô hình MVC và RESTful API:

```mermaid
flowchart TB
    subgraph Client ["Tầng Trình diễn (Presentation Layer)"]
        Browser["Trình duyệt Web (HTML5 / CSS3 / JavaScript ES6+)"]
        Thymeleaf["Thymeleaf Templates (index, shop, detail, cart, checkout, dashboard)"]
        ChatbotUI["Widget GEARBOT AI (chatbot.js / chatbot.css)"]
    end

    subgraph Security ["Tầng Bảo mật & Điều hướng"]
        SecFilter["SecurityConfig (Stateless, BCrypt, Static Permit)"]
        JwtUtil["JwtUtils (HS256 Token Generation & Validation)"]
        ExHandler["GlobalExceptionHandler (@RestControllerAdvice)"]
    end

    subgraph Controller ["Tầng Điều khiển (Controller Layer)"]
        WebCtrl["WebController (Trả về HTML View)"]
        RestCtrl["REST Controllers (User, Product, Category, Cart, Order, Voucher, Chatbot)"]
    end

    subgraph Service ["Tầng Nghiệp vụ (Service Layer)"]
        Services["UserService, ProductService, CartService, OrderService, ChatbotService"]
    end

    subgraph Persistence ["Tầng Truy xuất dữ liệu (Repository & Entity Layer)"]
        Repos["JpaRepository Interfaces (8 Repositories)"]
        Entities["JPA Entities (User, Category, Product, Cart, CartItem, Order, OrderDetail, Voucher, Review)"]
        MySQL[("Cơ sở dữ liệu MySQL 8.4 (gearshop_db)")]
    end

    Browser --> Thymeleaf
    Browser --> ChatbotUI
    Thymeleaf --> WebCtrl
    ChatbotUI --> RestCtrl
    Browser -->|Fetch API + JWT| SecFilter
    SecFilter --> RestCtrl
    RestCtrl --> Services
    RestCtrl -.-> ExHandler
    Services --> JwtUtil
    Services --> Repos
    Repos --> Entities
    Entities --> MySQL
```

- **Tầng Presentation (View / Frontend):** Chứa các template Thymeleaf trong `src/main/resources/templates/` và tài nguyên tĩnh (`static/js/api-client.js`, `static/js/chatbot.js`, `static/css/chatbot.css`, `static/style.css`).
- **Tầng Controller:**
  - `WebController`: Phục vụ các trang giao diện HTML.
  - Các `@RestController`: Tiếp nhận JSON request, xác thực dữ liệu đầu vào qua `@Valid` và DTO, trả về JSON response.
- **Tầng Service:** Chứa toàn bộ logic nghiệp vụ (tính toán đơn hàng, kiểm tra tồn kho, áp mã giảm giá, xử lý ngôn ngữ tự nhiên cho chatbot, mã hóa mật khẩu và cấp JWT).
- **Tầng Repository & Entity:** Giao tiếp với MySQL thông qua Spring Data JPA / Hibernate ORM.

### 3.4. Thiết kế lớp phân tích và lớp thiết kế

#### 3.4.1. Sơ đồ lớp phân tích theo mô hình BCE (Boundary – Control – Entity)

| Nhóm lớp BCE | Thành phần trong dự án GEARSHOP | Vai trò |
| :--- | :--- | :--- |
| **Boundary (Lớp Biên)** | Các trang Thymeleaf (`login.html`, `index.html`, `shop.html`, `detail.html`, `cart.html`, `checkout.html`, `order-history.html`, `profile.html`, `dashboard.html`), `chatbot.js`, `api-client.js`, và các `@RestController` / `WebController` | Tiếp nhận tương tác người dùng, gửi HTTP request và hiển thị kết quả trả về |
| **Control (Lớp Điều khiển)** | `UserService`, `ProductService`, `CategoryService`, `CartService`, `OrderService`, `VoucherService`, `ChatbotService`, `JwtUtils`, `GlobalExceptionHandler` | Thực thi nghiệp vụ, kiểm tra ràng buộc, chấm điểm tìm kiếm AI, tính toán tiền và giao dịch |
| **Entity (Lớp Thực thể)** | `BaseEntity`, `User`, `Category`, `Product`, `Cart`, `CartItem`, `Order`, `OrderDetail`, `Voucher`, `Review` (cùng các Enum `Role`, `OrderStatus`, `DiscountType`) | Lưu trữ trạng thái và ánh xạ trực tiếp tới các bảng trong CSDL `gearshop_db` |

#### 3.4.2. Thiết kế lớp chi tiết theo Package (`vn.gearshop.backend`)

1. **`config`:** `SecurityConfig` (cấu hình `BCryptPasswordEncoder`, bỏ qua security cho `/js/**`, `/css/**`, `/images/**`, `/uploads/**`, cấu hình Stateless session).
2. **`controller`:** `WebController`, `UserController`, `ProductController`, `CategoryController`, `CartController`, `OrderController`, `VoucherController`, `ChatbotController`.
3. **`dto.request`:** `LoginRequest`, `UserCreationRequest`, `UserProfileUpdateRequest`, `CartRequest`, `OrderRequest`, `OrderStatusUpdateRequest`, `CancelOrderRequest`, `ChatbotRequest`.
4. **`dto.response`:** `LoginResponse`, `UserResponse`, `ProductResponse`, `CartResponse`, `CartItemResponse`, `OrderResponse`, `ChatbotResponse`.
5. **`entity`:** `BaseEntity` (lớp cha `@MappedSuperclass` chứa `id`, `createdAt`, `updatedAt`), `User`, `Category`, `Product`, `Cart`, `CartItem`, `Order`, `OrderDetail`, `Voucher`, `Review`, `Role`, `OrderStatus`, `DiscountType`.
6. **`repository`:** `UserRepository`, `CategoryRepository`, `ProductRepository`, `CartRepository`, `CartItemRepository`, `OrderRepository`, `OrderDetailRepository`, `VoucherRepository`.
7. **`service`:** `UserService`, `ProductService`, `CategoryService`, `CartService`, `OrderService`, `VoucherService`, `ChatbotService`.
8. **`utils` & `exception`:** `JwtUtils` (tạo, giải mã và kiểm tra JWT), `GlobalExceptionHandler` (bắt `RuntimeException` và `MethodArgumentNotValidException` trả về HTTP 400 kèm JSON `{"message": "..."}`).

### 3.5. Thiết kế cơ sở dữ liệu quan hệ

#### 3.5.1. Nguyên tắc thiết kế dữ liệu
- **Kế thừa trường chuẩn hóa:** Mọi bảng đều kế thừa từ `BaseEntity` gồm khóa chính tự tăng `id` (`BIGINT AUTO_INCREMENT`) và hai trường dấu thời gian kiểm toán `created_at`, `updated_at` (`DATETIME(6)`).
- **Chuẩn hóa quan hệ & Tránh dư thừa:** Tách biệt `orders` và `order_details`, lưu `unit_price` tại thời điểm mua trong `order_details` để lịch sử hóa đơn không bị ảnh hưởng khi giá sản phẩm thay đổi về sau.
- **Hỗ trợ phân cấp danh mục đệ quy:** Bảng `categories` sử dụng khóa ngoại tự tham chiếu `parent_id` trỏ tới chính `categories(id)` để tạo cây danh mục cha – con.
- **Đảm bảo tính duy nhất và độ chính xác tài chính:** Các trường định danh (`username`, `email`, `order_number`, `code`) đều có ràng buộc `UNIQUE`; các trường tiền tệ (`price`, `total_price`, `unit_price`, `discount_value`) dùng kiểu `DECIMAL(12,2)` thay vì số thực dấu phẩy động để tránh sai số làm tròn.

#### 3.5.2. Sơ đồ quan hệ cơ sở dữ liệu (ERD)

```mermaid
erDiagram
    USERS ||--o| CARTS : "1-1 sở hữu"
    USERS ||--o{ ORDERS : "1-N đặt hàng"
    USERS ||--o{ REVIEWS : "1-N đánh giá"

    CATEGORIES ||--o{ CATEGORIES : "1-N danh mục cha-con"
    CATEGORIES ||--o{ PRODUCTS : "1-N phân loại"

    CARTS ||--o{ CART_ITEMS : "1-N chứa"
    PRODUCTS ||--o{ CART_ITEMS : "1-N thuộc"

    ORDERS ||--o{ ORDER_DETAILS : "1-N gồm"
    PRODUCTS ||--o{ ORDER_DETAILS : "1-N được đặt"
    VOUCHERS ||--o{ ORDERS : "1-N áp dụng"

    PRODUCTS ||--o{ REVIEWS : "1-N nhận"

    USERS {
        bigint id PK
        varchar username UK
        varchar password
        varchar email UK
        varchar phone
        enum role
        bit active
        date date_of_birth
    }

    CATEGORIES {
        bigint id PK
        varchar name
        text description
        bigint parent_id FK
    }

    PRODUCTS {
        bigint id PK
        varchar name
        decimal price
        int stock_quantity
        varchar image_url
        text description
        bigint category_id FK
    }

    CARTS {
        bigint id PK
        bigint user_id FK
    }

    CART_ITEMS {
        bigint id PK
        int quantity
        bigint cart_id FK
        bigint product_id FK
    }

    ORDERS {
        bigint id PK
        varchar order_number UK
        datetime order_date
        decimal total_price
        enum status
        text shipping_address
        bigint user_id FK
        bigint voucher_id FK
    }

    ORDER_DETAILS {
        bigint id PK
        int quantity
        decimal unit_price
        bigint order_id FK
        bigint product_id FK
    }

    VOUCHERS {
        bigint id PK
        varchar code UK
        enum discount_type
        decimal discount_value
        datetime expiration_date
        decimal min_order_value
        bit is_active
    }

    REVIEWS {
        bigint id PK
        int rating
        text comment
        bigint user_id FK
        bigint product_id FK
    }
```

#### 3.5.3. Mô tả chi tiết các bảng dữ liệu (trong `gearshop_db.sql`)

| STT | Tên bảng | Mô tả chức năng | Các cột chính |
| :---: | :--- | :--- | :--- |
| 1 | `users` | Lưu thông tin tài khoản khách hàng và quản trị viên | `id` (PK), `username` (UNIQUE), `password` (BCrypt), `email` (UNIQUE), `phone`, `role` (`USER`/`ADMIN`), `active` (`BIT(1)`), `date_of_birth` |
| 2 | `categories` | Lưu danh mục sản phẩm phân cấp cha – con | `id` (PK), `name`, `description`, `parent_id` (FK → `categories.id`) |
| 3 | `products` | Lưu thông tin sản phẩm phụ kiện gaming & văn phòng | `id` (PK), `name`, `price` (`DECIMAL(12,2)`), `stock_quantity`, `image_url`, `description`, `category_id` (FK → `categories.id`) |
| 4 | `carts` | Lưu giỏ hàng gắn duy nhất với mỗi người dùng | `id` (PK), `user_id` (PK/UNIQUE FK → `users.id`) |
| 5 | `cart_items` | Lưu danh sách từng sản phẩm và số lượng trong giỏ | `id` (PK), `quantity`, `cart_id` (FK → `carts.id`), `product_id` (FK → `products.id`) |
| 6 | `orders` | Lưu thông tin tổng quan hóa đơn đặt hàng | `id` (PK), `order_number` (UNIQUE), `order_date`, `total_price`, `status` (`PENDING`/`CONFIRMED`/`SHIPPING`/`COMPLETED`/`CANCELLED`), `shipping_address`, `user_id` (FK), `voucher_id` (FK) |
| 7 | `order_details` | Lưu chi tiết từng dòng sản phẩm thuộc đơn hàng | `id` (PK), `quantity`, `unit_price`, `order_id` (FK → `orders.id`), `product_id` (FK → `products.id`) |
| 8 | `vouchers` | Lưu danh sách mã giảm giá và điều kiện áp dụng | `id` (PK), `code` (UNIQUE), `discount_type` (`PERCENTAGE`/`FIXED_AMOUNT`), `discount_value`, `expiration_date`, `min_order_value`, `is_active` |
| 9 | `reviews` | Lưu đánh giá sao và nhận xét của khách hàng | `id` (PK), `rating` (`INT`), `comment`, `user_id` (FK → `users.id`), `product_id` (FK → `products.id`) |

### 3.6. Thiết kế ràng buộc dữ liệu và nghiệp vụ

#### 3.6.1. Sơ đồ ràng buộc nghiệp vụ
Mọi yêu cầu từ Client đi qua Controller đều phải vượt qua hai lớp kiểm tra: **Kiểm tra hợp lệ dữ liệu đầu vào (Validation & Security)** và **Kiểm tra ràng buộc nghiệp vụ (Business Rules)** tại tầng Service trước khi ghi xuống MySQL.

#### 3.6.2. Danh sách ràng buộc cốt lõi

| Mã RB | Nhóm ràng buộc | Mô tả chi tiết quy tắc | Vị trí cài đặt trong code |
| :---: | :--- | :--- | :--- |
| **RB-01** | Tài khoản & Bảo mật | `username` và `email` không được trùng; mật khẩu phải tối thiểu 6 ký tự khi đổi mật khẩu và luôn được mã hóa BCrypt; tài khoản bị khóa (`active = false`) không được phép đăng nhập | `UserService`, `UserController`, `User` |
| **RB-02** | Phân quyền Admin | Không thể xóa tài khoản `ADMIN` cuối cùng trong hệ thống (kiểm tra `adminCount <= 1`) | `UserController.deleteUser` |
| **RB-03** | Danh mục sản phẩm | Khi tạo mới sản phẩm bắt buộc phải gắn `category_id` hợp lệ tồn tại trong CSDL | `ProductService.attachCategory` |
| **RB-04** | Tồn kho giỏ hàng | Số lượng thêm vào giỏ phải `> 0`; tổng số lượng dự kiến trong giỏ không được vượt quá `stockQuantity` hiện có | `CartService.validateStock` |
| **RB-05** | Tồn kho đặt hàng | Giỏ hàng không được rỗng khi checkout; kiểm tra lại tồn kho từng mặt hàng ngay trước khi trừ kho; nếu hủy đơn (`PENDING`) hoặc xóa đơn chưa hủy phải hoàn lại `stockQuantity` | `OrderService.placeOrder`, `cancelOrder`, `deleteOrder` |
| **RB-06** | Mã giảm giá | Voucher phải tồn tại, `isActive = true`, `expirationDate` sau thời điểm hiện tại và tổng tiền đơn hàng phải `>= minOrderValue`; tổng tiền sau giảm không âm (`>= 0`) | `OrderService.placeOrder`, `VoucherController` |
| **RB-07** | Hủy đơn hàng | Chỉ chủ sở hữu đơn hàng (`order.user.id == userId`) mới được phép hủy và chỉ hủy được khi đơn ở trạng thái `PENDING` | `OrderService.cancelOrder` |

### 3.7. Thiết kế quy trình xử lý và thuật toán cốt lõi

#### 3.7.1. Kiểm tra, chuẩn hóa dữ liệu đầu vào và trích xuất ngữ cảnh trong Chatbot AI
Trong `ChatbotService.java`:
1. Tin nhắn đầu vào `request.getMessage()` được cắt khoảng trắng. Nếu rỗng, trả về lời chào mặc định cùng danh sách `DEFAULT_CHIPS`.
2. Hàm `removeAccents()` chuẩn hóa chuỗi về chữ thường không dấu (dùng `Normalizer.Form.NFD`).
3. Hàm `extractPriceFilter(normalized)` áp dụng 2 biểu thức Regex:
   - Mẫu giá trần (`pUnder`): bắt các cụm như `"duoi 1 trieu"`, `"< 500k"`, `"tam 2tr"`, `"khoang 1.5 trieu"`.
   - Mẫu khoảng giá (`pRange`): bắt các cụm như `"tu 1 den 2 trieu"`, `"tu 500k - 1tr"`.
   - Hàm `parseNumber()` quy đổi đơn vị `tr`/`trieu` (`× 1.000.000`) và `k`/`nghin` (`× 1.000`) sang `BigDecimal`.

#### 3.7.2. Thuật toán tính điểm độ khớp (Scoring) và gợi ý sản phẩm tương đồng
- Với mỗi sản phẩm trong kho:
  - Loại bỏ ngay sản phẩm ngoài khoảng giá `[minPrice, maxPrice]`.
  - Tính điểm trọng số:
    $$\text{Score}(p) = 50 \cdot I_{\text{cat}} + 40 \cdot I_{\text{brand}} + 30 \cdot I_{\text{feature}} + \sum_{t \in \text{tokens}} w(t, p)$$
    Trong đó $I_{\text{cat}}, I_{\text{brand}}, I_{\text{feature}} \in \{0, 1\}$ biểu thị việc khớp danh mục, thương hiệu, đặc tính (`cơ`, `công thái học`); $w(t, p) = 15$ nếu từ khóa $t$ xuất hiện trong tên sản phẩm, hoặc $w(t, p) = 8$ nếu xuất hiện trong mô tả/danh mục.
- Sắp xếp danh sách sản phẩm khớp theo giá (nếu khách hỏi rẻ nhất/cao cấp nhất) hoặc giảm dần theo `Score(p)` và chọn tối đa 4 sản phẩm chính (`mainProducts`).
- Hàm `findSimilarProducts()` chọn thêm tối đa 3 sản phẩm gợi ý cùng loại theo thứ tự ưu tiên: (1) Cùng `category_id` với sản phẩm đầu bảng → (2) Cùng `parent_id` (danh mục cha) → (3) Sản phẩm khác trong kho.

#### 3.7.3. Quy trình đặt hàng, tính tiền và lưu kết quả (`OrderService.placeOrder`)
1. Duyệt từng `CartItem` trong giỏ: kiểm tra tồn kho → trừ `stockQuantity` → cộng dồn `total += price × quantity`.
2. Kiểm tra và áp dụng `Voucher`:
   - Nếu `PERCENTAGE`: $\text{total} = \text{total} - \frac{\text{total} \times \text{discountValue}}{100}$.
   - Nếu `FIXED_AMOUNT`: $\text{total} = \text{total} - \text{discountValue}$.
   - Chặn dưới: nếu $\text{total} < 0 \Rightarrow \text{total} = 0$.
3. Sinh `orderNumber` duy nhất (`"ORD-" + UUID`), lưu `Order`, lưu từng `OrderDetail` và xóa sạch `CartItem`.

#### 3.7.4. Sơ đồ hoạt động xử lý tin nhắn Chatbot AI (Activity Diagram)

```mermaid
flowchart TD
    Start([Khách hàng gửi tin nhắn]) --> Trim{Tin nhắn rỗng?}
    Trim -- Có --> EmptyRes[Trả về lời chào + Quick Replies mặc định]
    Trim -- Không --> Norm[Chuẩn hóa chữ thường & bỏ dấu tiếng Việt]
    Norm --> CheckIntent{Phân tích Intent theo từ khóa}

    CheckIntent -->|voucher / giam gia| Voucher[Truy vấn Voucher còn hạn & active]
    CheckIntent -->|bao hanh / doi tra| Warranty[Trả lời chính sách bảo hành 12-24T, 1 đổi 1 7 ngày]
    CheckIntent -->|giao hang / ship| Shipping[Trả lời chính sách ship & Freeship >= 1tr]
    CheckIntent -->|thanh toan / vietqr| Payment[Trả lời hình thức COD & VietQR Techcombank]
    CheckIntent -->|dia chi / lien he| Contact[Trả lời thông tin Showroom & Hotline]
    CheckIntent -->|chao hoi ngắn| Greeting[Trả lời giới thiệu GEARBOT]
    CheckIntent -->|Tìm kiếm sản phẩm| Extract[Trích xuất khoảng giá, danh mục, thương hiệu, đặc tính]

    Extract --> FilterPrice[Lọc sản phẩm thỏa điều kiện minPrice / maxPrice]
    FilterPrice --> Score[Chấm điểm trọng số từng sản phẩm]
    Score --> Sort[Sắp xếp & lấy Top 4 sản phẩm chính]
    Sort --> Similar[Tìm tối đa 3 sản phẩm gợi ý cùng loại]
    Similar --> BuildReply[Tạo nội dung Markdown + Product Cards + Chips]
    BuildReply --> End([Trả về JSON ChatbotResponse cho Frontend])
```

### 3.8. Thiết kế giao diện người dùng

Giao diện hệ thống được xây dựng bằng **Thymeleaf + HTML5 + CSS3 + JavaScript**, sử dụng tông màu chủ đạo hiện đại (Trắng/Xám nhạt kết hợp điểm nhấn Đỏ–Hồng `#e94560` / `#ff3f73`, phong cách Gaming Gear tương tự GearVN):
- **Thanh điều hướng dùng chung (`fragments/navbar.html`):** Hiển thị logo GEARSHOP, ô tìm kiếm nhanh, menu nhóm sản phẩm (`Gaming Gear`, `Office Gear`), giỏ hàng kèm badge số lượng real-time, menu tài khoản và tự động nhúng widget `chatbot.css` / `chatbot.js` trên mọi trang.
- **Nhóm trang khách hàng:**
  - `login.html`, `register.html`: Đăng nhập, đăng ký, quên mật khẩu.
  - `index.html`, `shop.html`: Trang chủ, danh sách sản phẩm nổi bật, bộ lọc theo nhóm danh mục và từ khóa.
  - `detail.html`: Thông tin chi tiết sản phẩm, giá, tồn kho, mô tả, thêm vào giỏ hàng.
  - `cart.html`, `checkout.html`: Điều chỉnh số lượng/xóa món trong giỏ; nhập địa chỉ, chọn voucher, chọn COD hoặc quét mã QR Techcombank (`qr-techcombank.jpg`).
  - `order-history.html`, `profile.html`: Xem đơn hàng đã đặt, hủy đơn đang chờ xác nhận, cập nhật thông tin cá nhân.
- **Nhóm trang quản trị (`dashboard.html` & `templates/admin/*`):** Bố cục 2 cột (Sidebar cố định bên trái + vùng làm việc bên phải), thẻ thống kê tổng quan (4 stat cards) và các bảng CRUD cho Sản phẩm, Danh mục, Đơn hàng, Người dùng, Voucher và Đánh giá.

### 3.9. Thiết kế API trao đổi dữ liệu

| Nhóm API | Phương thức | Endpoint | Mô tả chức năng |
| :--- | :---: | :--- | :--- |
| **User** | `POST` | `/api/users/register` | Đăng ký tài khoản mới (mã hóa BCrypt) |
| | `POST` | `/api/users/login` | Đăng nhập và trả về JWT token + thông tin user |
| | `POST` | `/api/users/forgot-password` | Đặt lại mật khẩu mới theo username hoặc email |
| | `GET` | `/api/users` | Lấy danh sách toàn bộ người dùng (Admin) |
| | `PUT` | `/api/users/{id}/lock` / `unlock` | Khóa hoặc mở khóa tài khoản người dùng |
| | `PUT` | `/api/users/{id}/role` / `password` | Phân quyền (`USER`/`ADMIN`) hoặc đổi mật khẩu |
| | `DELETE` | `/api/users/{id}` | Xóa người dùng và dữ liệu liên quan trong transaction |
| **Product** | `GET` | `/api/products` | Lấy danh sách tất cả sản phẩm (`ProductResponse`) |
| | `GET` | `/api/products/{id}` | Xem chi tiết một sản phẩm theo ID |
| | `GET` | `/api/products/type/{type}` | Lọc sản phẩm theo nhóm (`gaming`, `office`, `2n`) và từ khóa |
| | `POST` / `PUT` / `DELETE` | `/api/products`, `/api/products/{id}` | Thêm, sửa, xóa sản phẩm |
| **Category** | `GET` / `POST` / `PUT` / `DELETE` | `/api/categories`, `/api/categories/{id}` | Xem và quản lý danh mục cha – con |
| **Cart** | `POST` | `/api/cart/add` | Thêm sản phẩm vào giỏ hàng (có kiểm tra tồn kho) |
| | `GET` | `/api/cart/{userId}` | Lấy thông tin giỏ hàng và tổng tiền của user |
| | `PUT` | `/api/cart/{userId}/items/{productId}` | Cập nhật số lượng sản phẩm trong giỏ |
| | `DELETE` | `/api/cart/{userId}/items/{productId}` | Xóa sản phẩm khỏi giỏ hàng |
| **Order** | `POST` | `/api/orders/checkout` | Đặt hàng, trừ tồn kho, áp voucher và làm trống giỏ |
| | `GET` | `/api/orders`, `/api/orders/user/{userId}` | Xem tất cả đơn hàng (Admin) hoặc đơn của một user |
| | `PUT` | `/api/orders/{id}/status` | Cập nhật trạng thái đơn hàng |
| | `PUT` | `/api/orders/{orderId}/cancel` | Khách hàng hủy đơn `PENDING` và hoàn trả tồn kho |
| | `DELETE` | `/api/orders/{id}` | Xóa đơn hàng (hoàn kho nếu đơn chưa hủy) |
| **Voucher** | `GET` / `POST` / `PUT` / `DELETE` | `/api/vouchers`, `/api/vouchers/{id}` | Xem và quản lý mã giảm giá |
| **Chatbot AI** | `POST` | `/api/chatbot/message` | Tiếp nhận câu hỏi và trả lời tư vấn sản phẩm / chính sách |

### 3.10. Kết luận chương

Chương 3 đã hoàn thành việc phân tích yêu cầu chức năng thông qua mô hình Use-Case, thiết kế kiến trúc phân tầng Spring Boot, phân tích lớp theo mô hình BCE, xây dựng sơ đồ thực thể quan hệ (ERD) cho 9 bảng dữ liệu trong `gearshop_db`, thiết lập các ràng buộc nghiệp vụ chặt chẽ (đặc biệt là đồng bộ tồn kho và voucher), cùng thiết kế thuật toán Chatbot AI và danh mục RESTful API làm nền tảng cho giai đoạn cài đặt thực nghiệm ở Chương 4.

---

## CHƯƠNG 4: THỰC NGHIỆM VÀ TRIỂN KHAI HỆ THỐNG

### 4.1. Giới thiệu chương

Chương này trình bày quá trình hiện thực hóa hệ thống **GEARSHOP** dựa trên thiết kế ở Chương 3: mô tả các giao diện thực tế đã xây dựng, hướng dẫn cài đặt môi trường và vận hành cơ sở dữ liệu MySQL – Spring Boot Backend – Frontend, cùng kết quả kiểm thử các kịch bản chức năng chính và đánh giá tổng thể hệ thống.

### 4.2. Giao diện hệ thống

#### 4.2.1. Giao diện đăng nhập và đăng ký (`/login`, `/register`)
- Cho phép người dùng đăng nhập bằng `username` và `password`. Khi xác thực thành công qua `POST /api/users/login`, `api-client.js` gọi `saveLoginData()` để lưu `jwtToken`, `userId`, `username`, `role` vào `localStorage` và điều hướng về trang chủ hoặc trang quản trị tùy vai trò.
- Hỗ trợ đăng ký tài khoản mới và chức năng quên mật khẩu (`/api/users/forgot-password`).

#### 4.2.2. Giao diện trang chủ & danh sách sản phẩm (`/index`, `/shop`)
- Hiển thị thanh tìm kiếm, bộ lọc theo nhóm danh mục cha (`Gaming Gear`, `Office Gear`), danh sách thẻ sản phẩm gồm hình ảnh, tên sản phẩm, giá bán định dạng VNĐ, số lượng tồn kho còn lại và nút xem chi tiết.

#### 4.2.3. Giao diện chi tiết sản phẩm (`/detail/{id}`)
- Hiển thị đầy đủ hình ảnh lớn, tên sản phẩm, danh mục, giá bán, số lượng tồn kho, mô tả chi tiết cấu hình/tính năng và nút thêm sản phẩm vào giỏ hàng.

#### 4.2.4. Giao diện giỏ hàng & thanh toán (`/cart`, `/checkout`)
- Trang giỏ hàng hiển thị danh sách sản phẩm đã chọn, cho phép tăng/giảm số lượng hoặc xóa sản phẩm khỏi giỏ với tính toán lại thành tiền tức thì.
- Trang thanh toán (`checkout.html`) cho phép nhập địa chỉ giao hàng, áp dụng mã giảm giá (như `GEAR10`, `FREESHIP`, `VIP100K`), chọn hình thức thanh toán COD hoặc chuyển khoản ngân hàng **Techcombank** (hiển thị thông tin tài khoản và ảnh mã **VietQR** `qr-techcombank.jpg` kèm số tiền và nội dung chuyển khoản `GEARSHOP`).

#### 4.2.5. Giao diện Chatbot AI tư vấn sản phẩm (Widget GEARBOT AI 2.0)
- Nút launcher robot nổi ở góc dưới bên phải kèm bong bóng chào *"Bạn cần hỗ trợ gì?"*.
- Khi mở cửa sổ chat: hiển thị thanh tiêu đề **GEARBOT AI 2.0**, nút làm mới hội thoại, danh sách tin nhắn định dạng Markdown, các nút **Quick Replies** bấm chọn nhanh, thẻ **Product Card** có nút **Chi tiết** và **Thêm giỏ** trực tiếp, cùng mục **Gợi ý cùng loại bạn có thể thích** bên dưới.

#### 4.2.6. Giao diện lịch sử đơn hàng & hồ sơ cá nhân (`/order-history`, `/profile`)
- Khách hàng theo dõi danh sách đơn hàng theo thứ tự mới nhất, xem trạng thái (`PENDING`, `CONFIRMED`, `SHIPPING`, `COMPLETED`, `CANCELLED`), hủy đơn khi còn ở trạng thái `PENDING` và cập nhật email, số điện thoại, ngày sinh trong trang hồ sơ.

#### 4.2.7. Giao diện tổng quan & quản trị Admin Dashboard (`/admin/dashboard`)
- Sử dụng sidebar điều hướng các phân hệ: Quản lý sản phẩm, Quản lý danh mục, Quản lý đơn hàng, Quản lý người dùng (khóa/mở khóa, đổi role `USER`/`ADMIN`, đổi mật khẩu, xóa tài khoản), Quản lý voucher và Quản lý đánh giá.

### 4.3. Cài đặt và triển khai hệ thống

#### 4.3.1. Môi trường và công cụ phát triển
- **JDK:** Java 21 (Microsoft OpenJDK 21 LTS).
- **Framework:** Spring Boot `4.0.6`, Maven Wrapper (`mvnw.cmd`).
- **Database:** MySQL Server `8.4.3` (Laragon) chạy trên cổng `3306`.
- **Trình duyệt kiểm thử:** Chrome / Edge truy cập `http://localhost:8080`.

#### 4.3.2. Cài đặt và cấu hình cơ sở dữ liệu
1. Khởi động MySQL Server trên Laragon.
2. Tạo cơ sở dữ liệu và import dữ liệu mẫu chuẩn UTF-8 (`utf8mb4`) từ file `gearshop_db.sql`:
   ```sql
   CREATE DATABASE IF NOT EXISTS gearshop_db;
   ```
   ```bash
   mysql --default-character-set=utf8mb4 -u root gearshop_db < gearshop_db.sql
   ```
   *(Dữ liệu nạp sẵn gồm: 7 danh mục, 10 sản phẩm tiếng Việt có dấu chuẩn, 3 voucher `GEAR10`, `FREESHIP`, `VIP100K` và 2 tài khoản mẫu gồm `USER` và `ADMIN`.)*
3. Kiểm tra cấu hình kết nối trong `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: "jdbc:mysql://localhost:3306/gearshop_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
       username: root
       password: ""
       driver-class-name: com.mysql.cj.jdbc.Driver
     jpa:
       hibernate:
         ddl-auto: update
   server:
     port: 8080
   ```

#### 4.3.3. Cài đặt và chạy ứng dụng (Backend + Frontend tích hợp)
Vì dự án sử dụng kiến trúc Spring Boot tích hợp Thymeleaf và static resources trong cùng một ứng dụng, mở terminal tại thư mục gốc `z:\DACN_AI` và chạy:
```bash
.\mvnw.cmd spring-boot:run
```
Khi console hiển thị `Started BackendApplication` và `Tomcat started on port 8080`, mở trình duyệt truy cập:
- Trang người dùng: `http://localhost:8080/login` hoặc `http://localhost:8080/index`
- Trang quản trị: `http://localhost:8080/admin/dashboard`

#### 4.3.4. Quy trình vận hành và trao đổi dữ liệu
Client gửi HTTP Request kèm tiêu đề `Content-Type: application/json` và `Authorization: Bearer <jwtToken>` (qua hàm `apiRequest` trong `api-client.js`). Server xử lý qua chuỗi `SecurityConfig` → `@RestController` → `@Service` → `JpaRepository` → MySQL và trả kết quả JSON (hoặc HTTP 400 kèm thông báo lỗi từ `GlobalExceptionHandler`).

### 4.4. Kiểm thử chức năng hệ thống

| Mã TC | Chức năng kiểm thử | Đầu vào / Thao tác | Kết quả mong đợi | Kết quả thực tế |
| :---: | :--- | :--- | :--- | :---: |
| **TC-01** | Đăng nhập hợp lệ | Nhập đúng `username` & `password` tại `/login` | Trả về JWT token, lưu `localStorage`, điều hướng vào hệ thống | **Đạt** |
| **TC-02** | Đăng nhập sai mật khẩu / tài khoản khóa | Nhập sai mật khẩu hoặc user `active = false` | Backend ném ngoại lệ, `GlobalExceptionHandler` trả HTTP 400 + thông báo rõ | **Đạt** |
| **TC-03** | Hiển thị danh sách sản phẩm & tiếng Việt | Truy cập `/index` hoặc gọi `GET /api/products` | Hiển thị đủ 10 sản phẩm từ `gearshop_db`, hiển thị chuẩn UTF-8 tiếng Việt | **Đạt** |
| **TC-04** | Chatbot hỏi chính sách & Voucher | Gửi `"Mã giảm giá hôm nay"` vào GEARBOT | Bot trả về danh sách voucher đang active (`GEAR10`, `FREESHIP`, `VIP100K`) kèm điều kiện | **Đạt** |
| **TC-05** | Chatbot tìm theo hãng & khoảng giá | Gửi `"Chuột Logitech dưới 1 triệu"` | Regex bóc tách `maxPrice = 1.000.000`, trả về chuột Logitech G102/Gaming giá `398.000₫` và gợi ý cùng loại | **Đạt** |
| **TC-06** | Thêm giỏ hàng ngay trong Chatbot | Bấm nút **"🛒 Thêm giỏ"** trên Product Card trong khung chat | Gọi `POST /api/cart/add`, nút chuyển thành **"✅ Đã thêm!"**, cập nhật số lượng giỏ | **Đạt** |
| **TC-07** | Kiểm tra ràng buộc tồn kho giỏ hàng | Thêm số lượng lớn hơn `stock_quantity` hiện có | Hệ thống chặn lại và báo lỗi *"Rất tiếc, kho không đủ hàng..."* | **Đạt** |
| **TC-08** | Đặt hàng & Áp dụng Voucher | Checkout đơn `>= 500.000đ` với mã `GEAR10` | Giảm 10% tổng tiền, trừ `stock_quantity`, tạo đơn `ORD-...` (`PENDING`), xóa giỏ hàng | **Đạt** |
| **TC-09** | Hủy đơn hàng & Hoàn kho | Khách bấm hủy đơn ở trạng thái `PENDING` | Đơn chuyển `CANCELLED`, số lượng sản phẩm được cộng trả lại vào `products.stock_quantity` | **Đạt** |
| **TC-10** | Quản trị Admin (CRUD & Khóa user) | Thêm/sửa sản phẩm, cập nhật trạng thái đơn, khóa user tại `/admin/dashboard` | Dữ liệu cập nhật chính xác xuống MySQL, không cho xóa admin cuối cùng | **Đạt** |

#### 4.4.1. Nguyên tắc ghi nhận kết quả
- Mỗi chức năng được kiểm thử độc lập ở cả tầng giao diện (trình duyệt) và tầng API/dữ liệu trong MySQL (`SELECT` đối chiếu số lượng tồn kho, bảng `orders`, `order_details`, `cart_items`).

#### 4.4.2. Các điểm cần chú ý khi chạy kiểm thử
- Cần đảm bảo MySQL Server (Laragon) đã chạy và import đúng file `gearshop_db.sql` với `--default-character-set=utf8mb4` để tránh lỗi font tiếng Việt.
- Khi thay đổi file tĩnh HTML/CSS/JS cần tải lại trang bằng `Ctrl + F5` để tránh cache của trình duyệt.

### 4.5. Đánh giá kết quả thực nghiệm

#### 4.5.1. Ưu điểm
- **Hoàn thiện đầy đủ chu trình thương mại điện tử:** Từ duyệt sản phẩm, tìm kiếm, quản lý giỏ hàng, thanh toán áp dụng voucher, theo dõi/hủy đơn cho đến trang quản trị Admin đều hoạt động ổn định.
- **Tích hợp Chatbot AI thực tế và phản hồi tức thì:** GEARBOT hoạt động không phụ thuộc API trả phí bên ngoài, đọc dữ liệu real-time từ MySQL nên không bị "ảo giác" (hallucination) về giá hay sản phẩm không có trong kho; hỗ trợ tiếng Việt không dấu, lọc khoảng giá bằng Regex và gợi ý sản phẩm cùng loại thông minh.
- **Bảo toàn tính toàn vẹn dữ liệu:** Tồn kho được kiểm soát chặt chẽ khi thêm giỏ hàng, chốt đơn, hủy đơn và xóa đơn.

#### 4.5.2. Hạn chế và vấn đề cần hoàn thiện
- **Xác thực phân quyền trên URL nâng cao:** Hiện tại `SecurityConfig` đang mở `permitAll()` cho các route `/admin/**` và `/api/**` để thuận tiện kiểm thử đồ án; trong môi trường thực tế cần bổ sung `JwtAuthenticationFilter` và ràng buộc `.hasRole("ADMIN")` chặt chẽ ở tầng Backend.
- **Chưa tích hợp thanh toán Webhook tự động & LLM:** Thanh toán VietQR hiện dừng ở mức hiển thị mã QR tĩnh; bộ hiểu ngôn ngữ của Chatbot mới dựa trên từ khóa, Regex và chấm điểm trọng số (Rule-based NLP), chưa kết hợp LLM hoặc Vector Search cho các câu hỏi ngữ nghĩa phức tạp.
- **Một số controller tham chiếu `userId = 1L` mặc định:** Trong `WebController` (`/cart`, `/checkout`), trang SSR mặc định đọc giỏ của `userId = 1L`, nên hướng mở rộng tiếp theo là đồng bộ hoàn toàn phiên đăng nhập JWT/Session giữa Client và Server.

### 4.6. Kết luận chương

Qua quá trình cài đặt và kiểm thử thực nghiệm, hệ thống **GEARSHOP** tích hợp **GEARBOT AI** đã vận hành ổn định trên nền tảng Spring Boot 4.0.6, Java 21 và MySQL 8.4. Các chức năng mua sắm, quản trị và tư vấn sản phẩm tự động đáp ứng tốt các yêu cầu đặt ra của đề tài, sẵn sàng làm cơ sở để mở rộng lên quy mô sản phẩm thực tế.

---

## TÀI LIỆU THAM KHẢO

1. Spring Framework Documentation – *Spring Boot Reference Documentation (v4.0.x)*, https://docs.spring.io/spring-boot/index.html
2. Spring Data JPA Reference Documentation, https://docs.spring.io/spring-data/jpa/reference/
3. Spring Security Reference Documentation, https://docs.spring.io/spring-security/reference/
4. Thymeleaf Official Documentation – *Tutorial: Using Thymeleaf*, https://www.thymeleaf.org/documentation.html
5. MySQL 8.4 Reference Manual – *Unicode Support (`utf8mb4`) and InnoDB Storage Engine*, https://dev.mysql.com/doc/refman/8.4/en/
6. JSON Web Token (JJWT) Documentation, https://github.com/jwtk/jjwt
7. Oracle Java 21 Documentation – *java.text.Normalizer & java.util.regex*, https://docs.oracle.com/en/java/javase/21/
