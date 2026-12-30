package com.rotbartxczm.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;

import androidx.preference.PreferenceManager;

import com.baidu.location.LocationClient;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.elvishew.xlog.XLog;

import java.security.MessageDigest;

/**
 * 百度地图/定位 SDK 初始化与 API Key（AK）管理。
 * 应用不再内置作者 AK，由用户在启动时或设置页填写自己的 AK。
 */
public final class MapSdk {
    public static final String PREF_BAIDU_API_KEY = "setting_baidu_api_key";

    private MapSdk() {
    }

    public static String getApiKey(Context context) {
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(context);
        String key = sp.getString(PREF_BAIDU_API_KEY, "");
        return key == null ? "" : key.trim();
    }

    public static void saveApiKey(Context context, String key) {
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(context);
        sp.edit().putString(PREF_BAIDU_API_KEY, key == null ? "" : key.trim()).apply();
    }

    public static boolean hasApiKey(Context context) {
        return !TextUtils.isEmpty(getApiKey(context));
    }

    public static boolean isInitialized() {
        try {
            return SDKInitializer.isInitialized();
        } catch (Throwable t) {
            return false;
        }
    }

    /**
     * 使用用户自己填写的 AK 初始化 SDK。重复调用是安全的；初始化后进程内无法更换 AK，
     * 修改 AK 后需要重启应用。
     *
     * @return true 表示已初始化或本次初始化成功
     */
    public static boolean init(Context context) {
        try {
            if (SDKInitializer.isInitialized()) {
                return true;
            }
            String key = getApiKey(context);
            if (TextUtils.isEmpty(key)) {
                return false;
            }

            Context app = context.getApplicationContext();
            SDKInitializer.setAgreePrivacy(app, true);
            LocationClient.setAgreePrivacy(true);
            SDKInitializer.setApiKey(key);
            SDKInitializer.initialize(app);
            SDKInitializer.setCoordType(CoordType.BD09LL);

            // 定位 SDK 的鉴权对象也要拿到同一把 AK
            try {
                com.baidu.lbsapi.auth.LBSAuthManager.getInstance(app).setKey(key);
            } catch (Throwable t) {
                XLog.e("MapSdk: set LBSAuthManager key failed: " + t);
            }

            XLog.i("MapSdk: Baidu SDK initialized");
            return true;
        } catch (Throwable t) {
            XLog.e("MapSdk: initialize failed: " + t);
            return false;
        }
    }

    /**
     * 当前安装包的签名 SHA1（大写冒号分隔），用于在百度地图开放平台申请 AK。
     */
    public static String getSignatureSHA1(Context context) {
        try {
            PackageManager pm = context.getPackageManager();
            PackageInfo info = pm.getPackageInfo(context.getPackageName(), PackageManager.GET_SIGNATURES);
            Signature[] signatures = info.signatures;
            if (signatures == null || signatures.length == 0) {
                return "";
            }
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                if (sb.length() > 0) {
                    sb.append(':');
                }
                sb.append(String.format("%02X", b));
            }
            return sb.toString();
        } catch (Exception e) {
            XLog.e("MapSdk: get signature failed: " + e);
            return "";
        }
    }

    /**
     * 申请 AK 时需要填写的包名与签名 SHA1。
     */
    public static String getKeyRegistrationInfo(Context context) {
        return "包名: " + context.getPackageName()
                + "\n签名 SHA1: " + getSignatureSHA1(context);
    }
}
