package org.example.project_hikaricp.hikari;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
public class ConnectionTestController {
    @Autowired
    private DataSource dataSource;

    //Test Connection Pool
    @GetMapping("/test-pool")
    public String testPool() throws Exception {
        String threadName = Thread.currentThread().getName();
        System.out.println(">>> [" + threadName + "] Đang yêu cầu kết nối...");

        try (Connection conn = dataSource.getConnection()) {
            System.out.println("--- [" + threadName + "] ĐÃ LẤY ĐƯỢC KẾT NỐI: " + conn);

            Thread.sleep(10000); // Ngâm 10 giây

            System.out.println("<<< [" + threadName + "] ĐÃ XỬ LÝ XONG VÀ TRẢ KẾT NỐI.");

            return "Thành công: " + threadName;
        }
    }
}
