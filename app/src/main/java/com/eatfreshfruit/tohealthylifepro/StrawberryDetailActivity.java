package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class StrawberryDetailActivity extends AppCompatActivity {

    private ImageView iconStrawberry;
    private TextView titleStrawberry;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_strawberry);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Strawberry");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconStrawberry = findViewById(R.id.iconStrawberry);
        titleStrawberry = findViewById(R.id.titleStrawberry);
        btnShare = findViewById(R.id.btnShareStrawberry);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleStrawberry.setText("Learn About Strawberries");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Strawberries");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "strawberry");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Strawberries:\n"
                + "• Sweet and red\n"
                + "• Rich in vitamin C\n"
                + "• Fun facts about strawberries\n\n"
                + "Example Tip:\nStrawberries are the only fruit with seeds on the outside!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}