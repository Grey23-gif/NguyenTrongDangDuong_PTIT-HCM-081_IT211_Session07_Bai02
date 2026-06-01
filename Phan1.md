# Phân tích lỗi AOP Security

Trong `@Before Advice`, nếu chỉ dùng:

```java
System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
```

thì chương trình chỉ in ra thông báo cảnh báo, chứ không làm dừng luồng xử lý.

`@Before` chạy trước phương thức gốc, nhưng sau khi advice chạy xong bình thường,
Spring AOP vẫn tiếp tục cho phương thức gốc thực thi.
Vì vậy, dù user không có quyền ADMIN, hàm `addProduct()` 
vẫn được gọi và sản phẩm vẫn được thêm thành công.

Muốn ngăn phương thức gốc chạy tiếp, trong advice phải ném ra ngoại lệ
như `RuntimeException` hoặc `AccessDeniedException`. Khi exception được ném ra,
luồng chương trình bị ngắt ngay lập tức, phương thức gốc sẽ không được thực thi.
