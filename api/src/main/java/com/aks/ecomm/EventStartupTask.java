package com.aks.ecomm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.aks.ecomm.ApiConfig.AdminProperties;

@Component
public class EventStartupTask {

    private final AdminProperties admin;

    @Value("${app.admin.superAdmin}")
    private String superAdmin;

    public EventStartupTask(ApiConfig.AdminProperties admin) {
        this.admin = admin;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        System.out.println("Super admin enabled? " + admin.isSuperEnabled());
        System.out.println("Super admin is : " + superAdmin);
    }
}
