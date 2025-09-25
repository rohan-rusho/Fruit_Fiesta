package com.eatfreshfruit.tohealthylifepro;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnowledgeCheckActivity extends AppCompatActivity {
    private TextView tvKnowledgeProgress, tvKnowledgeQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextKnowledge;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int selectedOption = -1;
    private int displayedCorrectIndex = -1;
    private String topic = "";

    public static class Question {
        String question;
        String[] options;
        int correctIndex;
        public Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knowledge_check);

        tvKnowledgeProgress = findViewById(R.id.tvKnowledgeProgress);
        tvKnowledgeQuestion = findViewById(R.id.tvKnowledgeQuestion);

        cardOptions[0] = findViewById(R.id.cardKOption1);
        cardOptions[1] = findViewById(R.id.cardKOption2);
        cardOptions[2] = findViewById(R.id.cardKOption3);
        cardOptions[3] = findViewById(R.id.cardKOption4);

        tvOptions[0] = findViewById(R.id.tvKOption1);
        tvOptions[1] = findViewById(R.id.tvKOption2);
        tvOptions[2] = findViewById(R.id.tvKOption3);
        tvOptions[3] = findViewById(R.id.tvKOption4);

        btnNextKnowledge = findViewById(R.id.btnNextKnowledge);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "apple";

        questions = getQuestionsForFruit(topic);
        Collections.shuffle(questions);
        if (questions.size() > 4) questions = questions.subList(0, 4);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            cardOptions[i].setOnClickListener(v -> selectOption(idx));
        }

        btnNextKnowledge.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) correctAnswers++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResult();
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        tvKnowledgeProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvKnowledgeQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) displayedCorrectIndex = i;
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00"));
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResult() {
        int percent = (int) (correctAnswers * 100.0 / questions.size());
        String topicLabel = topic.substring(0,1).toUpperCase() + topic.substring(1);
        new AlertDialog.Builder(this)
                .setTitle("Result")
                .setMessage("You scored " + correctAnswers + "/" + questions.size() + "\n"
                        + "Your knowledge is " + percent + "% on " + topicLabel + ".")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }

    private List<Question> getQuestionsForFruit(String topic) {
        List<Question> list = new ArrayList<>();
        switch (topic) {
            case "apple":
                list.add(new Question("What color can apples be?", new String[]{"Red, green, or yellow", "Blue", "Purple", "Black"}, 0));
                list.add(new Question("What vitamin are apples a good source of?", new String[]{"Vitamin C", "Vitamin D", "Vitamin K", "Vitamin B12"}, 0));
                list.add(new Question("Which part of the apple is commonly eaten?", new String[]{"Flesh", "Stem", "Seeds", "Leaves"}, 0));
                list.add(new Question("What is a popular dessert made from apples?", new String[]{"Apple pie", "Banana bread", "Pumpkin soup", "Grape juice"}, 0));
                break;
            case "banana":
                list.add(new Question("What color is a ripe banana?", new String[]{"Yellow", "Green", "Red", "Purple"}, 0));
                list.add(new Question("Bananas are rich in which mineral?", new String[]{"Potassium", "Iron", "Zinc", "Sodium"}, 0));
                list.add(new Question("What shape is a banana?", new String[]{"Curved", "Square", "Round", "Triangular"}, 0));
                list.add(new Question("How are bananas usually eaten?", new String[]{"Raw", "Fried", "Boiled", "Baked"}, 0));
                break;
            case "mango":
                list.add(new Question("What is the color of ripe mango flesh?", new String[]{"Yellow or orange", "Blue", "Green", "White"}, 0));
                list.add(new Question("Mangoes are the national fruit of which country?", new String[]{"India", "Japan", "USA", "Brazil"}, 0));
                list.add(new Question("Which vitamin is abundant in mangoes?", new String[]{"Vitamin A", "Vitamin D", "Vitamin K", "Vitamin B12"}, 0));
                list.add(new Question("What is inside a mango?", new String[]{"Large seed", "Juice", "Honey", "Multiple seeds"}, 0));
                break;
            case "orange":
                list.add(new Question("What vitamin is most abundant in oranges?", new String[]{"Vitamin C", "Vitamin A", "Vitamin D", "Vitamin B6"}, 0));
                list.add(new Question("Oranges are what type of fruit?", new String[]{"Citrus", "Berry", "Stone fruit", "Melon"}, 0));
                list.add(new Question("Which part of the orange is usually peeled before eating?", new String[]{"Skin", "Flesh", "Seed", "Leaf"}, 0));
                list.add(new Question("Which country produces the most oranges?", new String[]{"Brazil", "Canada", "Russia", "India"}, 0));
                break;
            case "grapes":
                list.add(new Question("What do grapes grow in?", new String[]{"Clusters", "Pairs", "Singles", "Bundles"}, 0));
                list.add(new Question("What is made by fermenting grapes?", new String[]{"Wine", "Juice", "Bread", "Tea"}, 0));
                list.add(new Question("What color can grapes be?", new String[]{"Green, red, or purple", "Blue", "Orange", "Black"}, 0));
                list.add(new Question("What are dried grapes called?", new String[]{"Raisins", "Plums", "Dates", "Apricots"}, 0));
                break;
            case "pineapple":
                list.add(new Question("What is the outer skin of a pineapple like?", new String[]{"Spiky and tough", "Smooth", "Fuzzy", "Soft"}, 0));
                list.add(new Question("Pineapples are rich in which vitamin?", new String[]{"Vitamin C", "Vitamin B12", "Vitamin K", "Vitamin D"}, 0));
                list.add(new Question("Where do pineapples grow?", new String[]{"On the ground", "On trees", "Underwater", "On vines"}, 0));
                list.add(new Question("What is a common use for pineapple?", new String[]{"Making juice", "Making bread", "Making noodles", "Making soup"}, 0));
                break;
            case "strawberry":
                list.add(new Question("What color are ripe strawberries?", new String[]{"Red", "Yellow", "Purple", "Green"}, 0));
                list.add(new Question("Where are the seeds of a strawberry?", new String[]{"On the outside", "On the inside", "In the leaves", "In the stem"}, 0));
                list.add(new Question("Strawberries are a good source of which vitamin?", new String[]{"Vitamin C", "Vitamin D", "Vitamin B6", "Vitamin K"}, 0));
                list.add(new Question("Strawberries are often used in which dessert?", new String[]{"Shortcake", "Pizza", "Soup", "Bread"}, 0));
                break;
            case "watermelon":
                list.add(new Question("What is the main component of watermelon?", new String[]{"Water", "Oil", "Sugar", "Fat"}, 0));
                list.add(new Question("What color is the flesh of most watermelons?", new String[]{"Red", "Blue", "Yellow", "White"}, 0));
                list.add(new Question("What is the outer layer of a watermelon called?", new String[]{"Rind", "Skin", "Shell", "Peel"}, 0));
                list.add(new Question("What shape is a typical watermelon?", new String[]{"Round or oval", "Square", "Triangle", "Star"}, 0));
                break;
            default:
                // Fallback questions (about fruits in general)
                list.add(new Question("Which fruit is known for being red and sweet?", new String[]{"Apple", "Banana", "Grape", "Pineapple"}, 0));
                list.add(new Question("Which fruit grows on vines?", new String[]{"Grapes", "Banana", "Apple", "Orange"}, 0));
                list.add(new Question("Which fruit is tropical and spiky?", new String[]{"Pineapple", "Strawberry", "Watermelon", "Apple"}, 0));
                list.add(new Question("Which fruit is the main ingredient in orange juice?", new String[]{"Orange", "Mango", "Banana", "Apple"}, 0));
        }
        return list;
    }
}