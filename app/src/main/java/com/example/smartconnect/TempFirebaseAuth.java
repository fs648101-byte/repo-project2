package com.example.smartconnect;

// Temporary class to bypass Firebase issues
public class TempFirebaseAuth {
    public static TempFirebaseAuth getInstance() {
        return new TempFirebaseAuth();
    }

    public TempFirebaseUser getCurrentUser() {
        return new TempFirebaseUser();
    }

    public void signOut() {
        // Do nothing
    }

    public static class TempFirebaseUser {
        public String getDisplayName() {
            return "Guest User";
        }
    }
}