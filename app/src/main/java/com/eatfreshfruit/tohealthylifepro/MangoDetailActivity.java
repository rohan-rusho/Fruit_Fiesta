package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class MangoDetailActivity extends AppCompatActivity {

    private ImageView iconMango;
    private TextView titleMango;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mango);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Mango");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconMango = findViewById(R.id.iconMango);
        titleMango = findViewById(R.id.titleMango);
        btnShare = findViewById(R.id.btnShareMango);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleMango.setText("Learn About Mangoes");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Mangoes");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "mango");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Mangoes:\n"
                + "• The king of fruits\n"
                + "• Packed with vitamins\n"
                + "• Fun facts about mangoes\n\n"
                + "Example Tip:\nMangoes are the national fruit of India!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}