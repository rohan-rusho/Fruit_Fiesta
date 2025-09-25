package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class OrangeDetailActivity extends AppCompatActivity {

    private ImageView iconOrange;
    private TextView titleOrange;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orange);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Orange");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconOrange = findViewById(R.id.iconOrange);
        titleOrange = findViewById(R.id.titleOrange);
        btnShare = findViewById(R.id.btnShareOrange);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleOrange.setText("Learn About Oranges");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Oranges");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "orange");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Oranges:\n"
                + "• Excellent source of vitamin C\n"
                + "• Refreshing and juicy\n"
                + "• Fun facts about oranges\n\n"
                + "Example Tip:\nBrazil produces the most oranges in the world!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}