package com.example.flavornest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000;
    private static final String APP_NAME = "Flavor Nest";
    private TextView animatedText;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final int TYPING_DELAY = 100;
    private int textIndex = 0;

    private final Runnable typingRunnable = new Runnable() {
        @Override
        public void run() {
            if (animatedText != null && textIndex <= APP_NAME.length()) {
                animatedText.setText(APP_NAME.substring(0, textIndex));
                textIndex++;
                mainHandler.postDelayed(this, TYPING_DELAY);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.logo);
        animatedText = findViewById(R.id.animatedText);

        // Start typing animation
        mainHandler.postDelayed(typingRunnable, TYPING_DELAY);

        // Navigate after delay
        mainHandler.postDelayed(() -> {
            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            Intent intent = (user != null)
                    ? new Intent(SplashActivity.this, MainActivity.class)
                    : new Intent(SplashActivity.this, LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

        }, SPLASH_DURATION);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mainHandler.removeCallbacksAndMessages(null); // Prevent memory leaks
    }
}
