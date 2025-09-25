package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class PineappleDetailActivity extends AppCompatActivity {

    private ImageView iconPineapple;
    private TextView titlePineapple;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pineapple);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Pineapple");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconPineapple = findViewById(R.id.iconPineapple);
        titlePineapple = findViewById(R.id.titlePineapple);
        btnShare = findViewById(R.id.btnSharePineapple);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titlePineapple.setText("Learn About Pineapples");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Pineapples");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "pineapple");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Pineapples:\n"
                + "• Tropical and sweet\n"
                + "• Excellent for digestion\n"
                + "• Fun facts about pineapples\n\n"
                + "Example Tip:\nIt takes almost 3 years for a pineapple to grow!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}