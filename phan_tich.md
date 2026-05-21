# Giải thích cơ chế hoạt động của @Before Advice trong Spring AOP

Trong Spring AOP, `@Before` là một loại advice được thiết kế để chạy **ngay trước khi** phương thức gốc (target method) được gọi.

Tuy nhiên, bản chất của `@Before` là luồng chạy sẽ tự động đi tiếp vào phương thức gốc ngay khi đoạn code bên trong `@Before` thực thi xong.
Việc sử dụng `System.out.println` chỉ là một lệnh in ra luồng I/O (console) bình thường. Nó không làm thay đổi trạng thái của JVM và không phát ra tín hiệu lỗi nào. Do đó, sau khi in dòng chữ cảnh báo xong, phương thức `verifyUser` kết thúc một cách "êm đẹp" (thành công), và Spring AOP mặc định cho phép luồng chạy đi tiếp vào phương thức `addProduct` của Service.

**Cách duy nhất để ngăn chặn (abort) phương thức gốc thực thi khi đang ở trong `@Before` Advice là ném ra một ngoại lệ (Exception).** Khi một ngoại lệ được ném ra, luồng thực thi thông thường sẽ bị ngắt ngay lập tức và ném ngược lỗi về phía người gọi (caller/controller), khiến phương thức đích không bao giờ được chạm tới.