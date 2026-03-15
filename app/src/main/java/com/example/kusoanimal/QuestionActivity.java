package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class QuestionActivity extends AppCompatActivity {

    @Override
    public void onBackPressed() { }

    // ====== 保存に使うキー ======
    private static final String KEY_REMAINING = "KEY_REMAINING";
    private static final String KEY_CURRENT_QUESTION_ID = "KEY_CURRENT_QUESTION_ID";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private final List<Integer> remaining = new ArrayList<>();
    private final Set<Integer> endYesSet = new HashSet<>();
    private final Set<Integer> endNoSet = new HashSet<>();
    private TextView questTextView;
    private Button yesButton;
    private Button noButton;

    private int currentQuestionId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        questTextView = findViewById(R.id.quest);
        yesButton = findViewById(R.id.yes);
        noButton = findViewById(R.id.no);

        initEndSets();

        if (savedInstanceState != null) {
            ArrayList<Integer> restored = savedInstanceState.getIntegerArrayList(KEY_REMAINING);
            if (restored != null) {
                remaining.clear();
                remaining.addAll(restored);
            }

            currentQuestionId = savedInstanceState.getInt(KEY_CURRENT_QUESTION_ID, -1);

            if (currentQuestionId >= 0) {
                showQuestionById(currentQuestionId);
            } else {
                initRemainingIfEmpty();
                showNextQuestion();
            }
        } else {
            initRemainingIfEmpty();
            showNextQuestion();
        }
    }

    /**
     * remaining が空なら 0〜99 を詰める
     */
    private void initRemainingIfEmpty() {
        if (!remaining.isEmpty()) {
            return;
        }

        for (int i = 0; i < 100; i++) {
            remaining.add(i);
        }
    }

    /**
     * remaining からランダムに1問引いて表示
     * 表示したIDは remaining から削除
     */
    private void showNextQuestion() {
        if (remaining.isEmpty()) {
            // 101個目の結果へ
            goResult(100);
            return;
        }

        int index = random.nextInt(remaining.size());
        currentQuestionId = remaining.get(index);
        remaining.remove(index);

        showQuestionById(currentQuestionId);
    }

    /**
     * 指定した質問IDの文言を resources から読んで TextView に表示する
     */
    private void showQuestionById(int questionId) {
        String[] questions = getResources().getStringArray(R.array.quests);

        if (questionId < 0 || questionId >= questions.length) {
            questTextView.setText("");
            return;
        }

        String question = questions[questionId];
        questTextView.setText(question);
    }

    public void clickYes(View view) {
        yesButton.setEnabled(false);

        handler.postDelayed(() -> yesButton.setEnabled(true), 250L);

        if (endYesSet.contains(currentQuestionId)) {
            goResult(currentQuestionId);
            return;
        }

        showNextQuestion();
    }

    public void clickNo(View view) {
        noButton.setEnabled(false);

        handler.postDelayed(() -> noButton.setEnabled(true), 250L);

        if (endNoSet.contains(currentQuestionId)) {
            goResult(currentQuestionId);
            return;
        }

        showNextQuestion();
    }

    private void goResult(int resultId) {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("RESULT_ID", resultId);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putIntegerArrayList(KEY_REMAINING, new ArrayList<>(remaining));
        outState.putInt(KEY_CURRENT_QUESTION_ID, currentQuestionId);
    }

    private void initEndSets() {
        int[] yes = {
                2, 5, 7, 8, 9, 10, 12, 13, 17, 18,
                19, 22, 24, 25, 27, 30, 31, 32, 33, 37,
                38, 41, 44, 45, 46, 47, 49, 50, 53, 55,
                57, 58, 61, 62, 64, 66, 69, 71, 74, 76,
                77, 79, 81, 85, 87, 88, 90, 91, 93, 98
        };

        int[] no = {
                0, 1, 3, 4, 6, 11, 14, 15, 16, 20,
                21, 23, 26, 28, 29, 34, 35, 36, 39, 40,
                42, 43, 48, 51, 52, 54, 56, 59, 60, 63,
                65, 67, 68, 70, 72, 73, 75, 78, 80, 82,
                83, 84, 86, 89, 92, 94, 95, 96, 97, 99
        };

        for (int v : yes) {
            endYesSet.add(v);
        }

        for (int v : no) {
            endNoSet.add(v);
        }
    }
}