package com.example.demo.config;

import org.sitemesh.builder.SiteMeshFilterBuilder;
import org.sitemesh.config.ConfigurableSiteMeshFilter;

public class CustomSiteMeshFilter extends ConfigurableSiteMeshFilter {

    @Override
    protected void applyCustomConfiguration(SiteMeshFilterBuilder builder) {
        // Decorator mac dinh
        builder.addDecoratorPath("/*", "/web.jsp")
                // Khu vuc admin
                .addDecoratorPath("/admin", "/admin.jsp")
                .addDecoratorPath("/admin/*", "/admin.jsp")
                // Trang dang nhap / dang ky
                .addDecoratorPath("/login*", "/login.jsp")
                .addDecoratorPath("/register*", "/login.jsp")
                // Khong trang tri static / api
                .addExcludedPath("/static/*")
                .addExcludedPath("/api/*");
    }
}
