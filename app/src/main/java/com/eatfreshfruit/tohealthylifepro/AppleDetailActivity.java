package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class AppleDetailActivity extends AppCompatActivity {

    private ImageView iconApple;
    private TextView titleApple;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apple);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Apple");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconApple = findViewById(R.id.iconApple);
        titleApple = findViewById(R.id.titleApple);
        btnShare = findViewById(R.id.btnShareApple);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleApple.setText("Learn About Apples");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Apples");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "apple");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Apples:\n"
                + "• Health benefits\n"
                + "• Different varieties\n"
                + "• Fun facts about apples\n\n"
                + "Example Tip:\nAn apple a day keeps the doctor away!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}