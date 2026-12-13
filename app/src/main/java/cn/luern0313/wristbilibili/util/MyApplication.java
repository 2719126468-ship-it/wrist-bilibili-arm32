package cn.luern0313.wristbilibili.util;

import android.app.Application;
import android.content.Context;

import androidx.appcompat.app.AppCompatDelegate;

/**
 * 被 luern0313 创建于 2020/5/4.
 */

public class MyApplication extends Application
{
    private static Context mContext;

    @Override
    public void onCreate()
    {
        super.onCreate();
        mContext = getApplicationContext();
        // 注入内置 B 站凭证（仅首次），让无扫码登录的旧机也能直接访问 API
        BiliCred.install();
        AppCompatDelegate.setDefaultNightMode(ThemeUtil.getCurrentTheme().isDarkTheme()
                ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);

    }

    public static Context getContext()
    {
        return mContext;
    }
}
