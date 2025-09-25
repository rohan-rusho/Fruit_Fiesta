package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class BananaDetailActivity extends AppCompatActivity {

    private ImageView iconBanana;
    private TextView titleBanana;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banana);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Banana");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconBanana = findViewById(R.id.iconBanana);
        titleBanana = findViewById(R.id.titleBanana);
        btnShare = findViewById(R.id.btnShareBanana);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleBanana.setText("Learn About Bananas");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Bananas");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "banana");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Bananas:\n"
                + "• High in potassium\n"
                + "• Natural energy snack\n"
                + "• Fun facts about bananas\n\n"
                + "Example Tip:\nBananas float in water!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}