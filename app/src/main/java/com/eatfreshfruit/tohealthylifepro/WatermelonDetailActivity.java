package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class WatermelonDetailActivity extends AppCompatActivity {

    private ImageView iconWatermelon;
    private TextView titleWatermelon;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_watermelon);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Watermelon");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconWatermelon = findViewById(R.id.iconWatermelon);
        titleWatermelon = findViewById(R.id.titleWatermelon);
        btnShare = findViewById(R.id.btnShareWatermelon);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleWatermelon.setText("Learn About Watermelons");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Watermelons");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "watermelon");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Watermelons:\n"
                + "• Over 90% water\n"
                + "• Sweet and hydrating\n"
                + "• Fun facts about watermelons\n\n"
                + "Example Tip:\nEvery part of a watermelon is edible!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}