package com.example.flavornest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000;
    private static final String APP_NAME = "Flavor Nest";
    private TextView animatedText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.logo);  // Still shows the logo, but no animation
        animatedText = findViewById(R.id.animatedText);

        // Only text typing animation
        startTypingAnimation(APP_NAME, 100);

        // Go to login screen after splash
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        }, SPLASH_DURATION);
    }

    private void startTypingAnimation(String text, long delay) {
        final Handler handler = new Handler();
        final int[] index = {0};
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (index[0] <= text.length()) {
                    animatedText.setText(text.substring(0, index[0]));
                    index[0]++;
                    handler.postDelayed(this, delay);
                }
            }
        }, delay);
    }
}
