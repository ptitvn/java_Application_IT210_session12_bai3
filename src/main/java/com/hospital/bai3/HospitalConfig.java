package com.hospital.bai3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalConfig {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @Value("${hospital.db.ip}")
    private String dbIp;

    public void printInfo() {
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Hotline: " + hotline);
        System.out.println("Địa chỉ IP DB: " + dbIp);
    }
}
