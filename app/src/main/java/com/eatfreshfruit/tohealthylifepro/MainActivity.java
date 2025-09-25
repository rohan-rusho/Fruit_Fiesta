package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set up Card click listeners for each fruit
        setupCardClicks();
    }

    private void setupCardClicks() {
        findViewById(R.id.cardApple).setOnClickListener(v -> openDetail(AppleDetailActivity.class));
        findViewById(R.id.cardBanana).setOnClickListener(v -> openDetail(BananaDetailActivity.class));
        findViewById(R.id.cardMango).setOnClickListener(v -> openDetail(MangoDetailActivity.class));
        findViewById(R.id.cardOrange).setOnClickListener(v -> openDetail(OrangeDetailActivity.class));
        findViewById(R.id.cardGrapes).setOnClickListener(v -> openDetail(GrapesDetailActivity.class));
        findViewById(R.id.cardPineapple).setOnClickListener(v -> openDetail(PineappleDetailActivity.class));
        findViewById(R.id.cardStrawberry).setOnClickListener(v -> openDetail(StrawberryDetailActivity.class));
        findViewById(R.id.cardWatermelon).setOnClickListener(v -> openDetail(WatermelonDetailActivity.class));
    }

    private void openDetail(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }
}