package com.eatfreshfruit.tohealthylifepro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class GrapesDetailActivity extends AppCompatActivity {

    private ImageView iconGrapes;
    private TextView titleGrapes;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grapes);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Grapes");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconGrapes = findViewById(R.id.iconGrapes);
        titleGrapes = findViewById(R.id.titleGrapes);
        btnShare = findViewById(R.id.btnShareGrapes);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleGrapes.setText("Learn About Grapes");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Grapes");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "grapes");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Grapes:\n"
                + "• Eaten fresh or as raisins\n"
                + "• Used to make wine\n"
                + "• Fun facts about grapes\n\n"
                + "Example Tip:\nGrapes have been grown for over 6,000 years!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}