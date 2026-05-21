package btvn.it211_ss7_ex2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* btvn.it211_ss7_ex2.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            System.out.println("LOG AOP: Phát hiện truy cập trái phép, chuẩn bị chặn...");

            // SỬA LỖI LOGIC: Ném ngoại lệ để chặt đứt luồng chạy, chặn phương thức gốc
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền thực hiện hành động này.");
        }

        // Nếu là ADMIN, code sẽ bỏ qua lệnh if và kết thúc method bình thường,
        // Spring AOP sẽ cho phép phương thức gốc (ví dụ: addProduct) được chạy tiếp.
    }
}
