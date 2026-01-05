package com.example.smartconnect;

import android.content.Context;

public class MockFirebaseAuth {
    private Context context;

    public MockFirebaseAuth(Context context) {
        this.context = context;
    }

    public static MockFirebaseAuth getInstance() {
        return null; // Will be set in activities
    }

    public void signInWithEmailAndPassword(String email, String password, MockOnCompleteListener listener) {
        // Simulate login after 1 second
        new android.os.Handler().postDelayed(() -> {
            if (email.contains("@") && password.length() >= 6) {
                listener.onComplete(new MockTask(true));
            } else {
                listener.onComplete(new MockTask(false, "Invalid email or password"));
            }
        }, 1000);
    }

    public void sendPasswordResetEmail(String email, MockOnCompleteListener listener) {
        new android.os.Handler().postDelayed(() -> {
            if (email.contains("@")) {
                listener.onComplete(new MockTask(true));
            } else {
                listener.onComplete(new MockTask(false, "Invalid email"));
            }
        }, 1000);
    }

    public MockFirebaseUser getCurrentUser() {
        return new MockFirebaseUser();
    }

    public void signOut() {
        // Do nothing
    }

    public interface MockOnCompleteListener {
        void onComplete(MockTask task);
    }

    public static class MockTask {
        private boolean success;
        private Exception exception;

        public MockTask(boolean success) {
            this.success = success;
        }

        public MockTask(boolean success, String error) {
            this.success = success;
            this.exception = new Exception(error);
        }

        public boolean isSuccessful() {
            return success;
        }

        public Exception getException() {
            return exception;
        }
    }

    public static class MockFirebaseUser {
        public String getDisplayName() {
            return "Test User";
        }

        public String getEmail() {
            return "test@example.com";
        }
    }
}