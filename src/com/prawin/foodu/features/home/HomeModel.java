package com.prawin.foodu.features.home;

import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.admin.AdminView;

public class HomeModel {
    private final HomeView homeView;
    HomeModel(HomeView homeView) {
        this.homeView = homeView;
    }
    void init(User currentCustomer) {
        if (currentCustomer == null) {
            homeView.showUnauthorized();
            return;
        }
        homeView.showMenuItemMenu();
    }
}

