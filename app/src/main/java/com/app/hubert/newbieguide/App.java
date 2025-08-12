package com.app.hubert.newbieguide;

import android.app.Application;

/**
 * Created by hubert on 2018/5/2.
 */
public class App extends Application {

    private static App instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        // LeakCanary 2.x 会自动检测内存泄漏，无需手动初始化
    }

    public static App getInstance() {
        return instance;
    }
}