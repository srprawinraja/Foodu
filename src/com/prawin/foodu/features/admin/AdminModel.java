package com.prawin.foodu.features.admin;

import com.prawin.foodu.data.dto.User;

class AdminModel {
    private final AdminView adminView;
    AdminModel(AdminView adminView) {
        this.adminView = adminView;
    }
    void init(User currentAdmin) {
        if (currentAdmin == null) {
            adminView.showUnauthorized();
            return;
        }
        adminView.showMenuItemMenu();
    }
}
