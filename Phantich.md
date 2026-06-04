Nguyên nhân người dùng phải đăng nhập lại quá sớm là do dòng code sau:

private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);

Dòng này cấu hình thời gian sống của Access Token chỉ là 30 giây.

Trong hàm generateAccessToken(), thời điểm hết hạn được tính như sau:

Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

Nghĩa là token sẽ hết hạn sau:

thời điểm hiện tại + 30 giây

Vì vậy, sau khoảng 30 giây, khi người dùng gọi các API cần đăng nhập như thông tin cá nhân, giỏ hàng, đơn hàng, hệ thống sẽ kiểm tra token và thấy token đã hết hạn. Khi đó validateToken() trả về false, khiến người dùng phải đăng nhập lại.

Trong khi đó, yêu cầu nghiệp vụ ban đầu là Access Token phải có thời hạn 15 phút, nên cấu hình 30 giây là sai.