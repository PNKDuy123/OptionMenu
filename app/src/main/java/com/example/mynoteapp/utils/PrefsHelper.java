package com.example.mynoteapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsHelper {
    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_USER = "username";
    private static final String KEY_PASS = "password";

    public static void saveUser(Context context, String username, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_USER, username);
        editor.putString(KEY_PASS, password);
        editor.apply();
    }

    public static boolean checkLogin(Context context, String username, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedUser = prefs.getString(KEY_USER, null);
        String savedPass = prefs.getString(KEY_PASS, null);
        return username.equals(savedUser) && password.equals(savedPass);
    }
    // ✅ Lấy username hiện tại
    public static String getUsername(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_USER, null);
    }

    // ✅ Xoá thông tin user (khi logout)
    public static void clearUser(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();
    }
}
