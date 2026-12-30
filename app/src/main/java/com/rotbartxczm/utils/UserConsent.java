package com.rotbartxczm.utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 记录用户是否已阅读并同意《用户协议》和《隐私政策》。
 * 首页同意之前不得初始化百度地图/定位 SDK。
 */
public final class UserConsent {
    private static final String PREF_NAME = "KEY_ACCEPT_AGREEMENT";
    private static final String KEY_AGREEMENT = "KEY_ACCEPT_AGREEMENT";
    private static final String KEY_PRIVACY = "KEY_ACCEPT_PRIVACY";

    private UserConsent() {
    }

    public static boolean isAccepted(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_AGREEMENT, false) && sp.getBoolean(KEY_PRIVACY, false);
    }

    public static void save(Context context, boolean agreement, boolean privacy) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_AGREEMENT, agreement)
                .putBoolean(KEY_PRIVACY, privacy)
                .apply();
    }
}
