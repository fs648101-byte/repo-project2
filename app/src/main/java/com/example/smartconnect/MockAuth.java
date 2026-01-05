package com.example.smartconnect;

import android.content.Context;
import android.content.SharedPreferences;

public class MockAuth {
    private SharedPreferences prefs;

    public MockAuth(Context context) {
        prefs = context.getSharedPreferences("mock_auth", Context.MODE_PRIVATE);
    }

    public boolean login(String email, String password) {
        // Simple validation
        if (email.contains("@") && password.length() >= 6) {
            prefs.edit().putString("user_email", email).apply();
            return true;
        }
        return false;
    }

    public boolean signup(String name, String email, String password) {
        if (!email.isEmpty() && password.length() >= 6 && !name.isEmpty()) {
            prefs.edit()
                    .putString("user_name", name)
                    .putString("user_email", email)
                    .apply();
            return true;
        }
        return false;
    }

    public String getCurrentUserName() {
        return prefs.getString("user_name", "Guest");
    }

    public boolean isLoggedIn() {
        return prefs.contains("user_email");
    }

    public void logout() {
        prefs.edit().clear().apply();
    }
}