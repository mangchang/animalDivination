package com.example.kusoanimal;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuestionActivity extends AppCompatActivity {

    @Override
    public void onBackPressed() { }

    // ====== 追加：保存に使うキー ======
    private static final String KEY_REMAINING = "KEY_REMAINING";
    private static final String KEY_CURRENT_QUESTION_ID = "KEY_CURRENT_QUESTION_ID";

    private final List<Integer> remaining = new ArrayList<>();
    private final Set<Integer> endYesSet = new HashSet<>();
    private final Set<Integer> endNoSet = new HashSet<>();

    private int currentQuestionId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question); // ←リネーム済み想定（元が activity_sub_1 でもOK）

        initEndSets();

        if (savedInstanceState != null) {
            // ====== ここがポイント：状態を復元する ======
            ArrayList<Integer> restored = savedInstanceState.getIntegerArrayList(KEY_REMAINING);
            if (restored != null) {
                remaining.clear();
                remaining.addAll(restored);
            }
            currentQuestionId = savedInstanceState.getInt(KEY_CURRENT_QUESTION_ID, -1);

            // 復元した currentQuestionId を画面に表示し直す
            if (currentQuestionId >= 0) {
                showQuestionById(currentQuestionId);
            } else {
                // 何らかの理由で復元できなかった場合は新規開始
                initRemainingIfEmpty();
                showNextQuestion();
            }
        } else {
            // ====== 新規開始 ======
            initRemainingIfEmpty();
            showNextQuestion();
        }
    }

    /**
     * remaining が空なら 0〜99 を詰める（保険も兼ねる）
     */
    private void initRemainingIfEmpty() {
        if (!remaining.isEmpty()) return;
        for (int i = 0; i < 100; i++) remaining.add(i);
    }

    /**
     * remaining からランダムに1問引いて表示（表示したIDは remaining から削除）
     */
    private void showNextQuestion() {
        if (remaining.isEmpty()) {
            // 101個目の結果へ
            goResult(100); // ← resultId=100 を「該当なし」などにする
            return;
        }

        int index = (int) Math.floor(Math.random() * remaining.size());
        currentQuestionId = remaining.get(index);
        remaining.remove(index);

        showQuestionById(currentQuestionId);
    }

    /**
     * 指定した質問IDの文言を resources から読んで TextView に表示する
     * （復元時にも使う）
     */
    private void showQuestionById(int questionId) {
        TypedArray quests = getResources().obtainTypedArray(R.array.quests);
        String q = quests.getString(questionId);
        quests.recycle();

        TextView quest = findViewById(R.id.quest);
        quest.setText(q);
    }

    public void clickYes(View view) {
        final Button yesButton = findViewById(R.id.yes);
        yesButton.setEnabled(false);
        new Handler().postDelayed(() -> yesButton.setEnabled(true), 250L);

        if (endYesSet.contains(currentQuestionId)) {
            goResult(currentQuestionId);
            return;
        }
        showNextQuestion();
    }

    public void clickNo(View view) {
        final Button noButton = findViewById(R.id.no);
        noButton.setEnabled(false);
        new Handler().postDelayed(() -> noButton.setEnabled(true), 250L);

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

    // ====== 追加：状態保存（ここが本題）======
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        // remaining を Integer の ArrayList として保存
        outState.putIntegerArrayList(KEY_REMAINING, new ArrayList<>(remaining));

        // 現在表示中の質問IDを保存
        outState.putInt(KEY_CURRENT_QUESTION_ID, currentQuestionId);
    }

    private void initEndSets() {
        int[] yes = {2,5,7,8,9,10,12,13,17,18,19,22,24,25,27,30,31,32,33,37,38,41,44,45,46,47,49,50,53,55,57,58,61,62,64,66,69,71,74,76,77,79,81,85,87,88,90,91,93,98};
        int[] no  = {0,1,3,4,6,11,14,15,16,20,21,23,26,28,29,34,35,36,39,40,42,43,48,51,52,54,56,59,60,63,65,67,68,70,72,73,75,78,80,82,83,84,86,89,92,94,95,96,97,99};

        for (int v : yes) endYesSet.add(v);
        for (int v : no) endNoSet.add(v);
    }
}