package com.example.session4foodmanagerapp.configuration;

// [SỬA LỖI 1]: Đã XÓA dòng 'import org.glassfish.jersey.servlet.WebConfig;'
// Vì đây là thư viện của Jersey, không liên quan đến cấu hình Spring MVC thuần của chúng ta.

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    // Khai báo các lớp cấu hình cho tầng Root (Database, Security, Business Logic dùng chung...)
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    // Khai báo các lớp cấu hình cho tầng Web/Servlet (Controller, ViewResolver...)
    @Override
    protected Class<?>[] getServletConfigClasses() {
        // [SỬA LỖI 2]: Thay đổi WebConfig.class thành AppConfig.class
        // Do file cấu hình chính của bạn có tên là AppConfig.java.
        // Lưu ý: Không cần lệnh import cho AppConfig vì nó nằm cùng package 'configuration' với AppInit.
        return new Class<?>[] { AppConfig.class };
    }

    // Thiết lập URL mapping cho DispatcherServlet
    // Dấu "/" có nghĩa là mọi request gửi đến ứng dụng đều sẽ đi qua Spring MVC xử lý
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
}