
package com.koda.tapcounter;

import android.os.Bundle;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;

import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class MainActivity extends AppCompatActivity {

    int count = 0;

    FrameLayout mainLayout;
    TextView tvCounter;
    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        // Make status bar transparent
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        // Make status bar icons white
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(
                        getWindow(),
                        getWindow().getDecorView()
                );

        controller.setAppearanceLightStatusBars(false);

        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        tvCounter = findViewById(R.id.tvCounter);
        btnReset = findViewById(R.id.btnReset);

        // Apply system bar spacing without changing the root background
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (view, windowInsets) -> {

            Insets insets = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );

            view.setPadding(
                    insets.left,
                    insets.top,
                    insets.right,
                    insets.bottom
            );

            return windowInsets;
        });

        ViewCompat.requestApplyInsets(mainLayout);

        // Detect screen touches
        mainLayout.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {

                if (event.getAction() == MotionEvent.ACTION_DOWN) {

                    count++;
                    tvCounter.setText(String.valueOf(count));

                    // Create pulse at touch position
                    createPulse(event.getX(), event.getY());
                }

                return true;
            }
        });

        // Reset counter
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                count = 0;
                tvCounter.setText(String.valueOf(count));
            }
        });
    }

    private void createPulse(float x, float y) {

        View pulse = new View(this);

        pulse.setBackgroundResource(R.drawable.pulse_circle);

        FrameLayout.LayoutParams params =
                new FrameLayout.LayoutParams(100, 100);

        // Account for root layout padding
        params.leftMargin = (int) x - 50 - mainLayout.getPaddingLeft();
        params.topMargin = (int) y - 50 - mainLayout.getPaddingTop();

        mainLayout.addView(pulse, params);

        pulse.setScaleX(0.1f);
        pulse.setScaleY(0.1f);
        pulse.setAlpha(1f);

        ObjectAnimator scaleX =
                ObjectAnimator.ofFloat(pulse, "scaleX", 0.1f, 2.5f);

        ObjectAnimator scaleY =
                ObjectAnimator.ofFloat(pulse, "scaleY", 0.1f, 2.5f);

        ObjectAnimator fade =
                ObjectAnimator.ofFloat(pulse, "alpha", 1f, 0f);

        AnimatorSet animatorSet = new AnimatorSet();

        animatorSet.playTogether(scaleX, scaleY, fade);

        animatorSet.setDuration(500);
        animatorSet.setInterpolator(new DecelerateInterpolator());

        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                mainLayout.removeView(pulse);
            }
        });

        animatorSet.start();
    }
}
