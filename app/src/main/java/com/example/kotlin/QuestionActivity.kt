package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import java.util.ArrayList
import java.util.Random

class QuestionActivity : AppCompatActivity() {

    companion object {
        private const val KEY_REMAINING = "KEY_REMAINING"
        private const val KEY_CURRENT_QUESTION_ID = "KEY_CURRENT_QUESTION_ID"
        private const val EXTRA_RESULT_ID = "RESULT_ID"
    }

    private val handler = Handler(Looper.getMainLooper())
    private val random = Random()

    private val remaining = mutableListOf<Int>()
    private val endYesSet = mutableSetOf<Int>()
    private val endNoSet = mutableSetOf<Int>()

    private lateinit var questTextView: TextView
    private lateinit var yesButton: Button
    private lateinit var noButton: Button

    private var currentQuestionId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        // 戻るボタン無効
        onBackPressedDispatcher.addCallback(this) {}

        questTextView = findViewById(R.id.quest)
        yesButton = findViewById(R.id.yes)
        noButton = findViewById(R.id.no)

        initEndSets()

        if (savedInstanceState != null) {

            val restored = savedInstanceState.getIntegerArrayList(KEY_REMAINING)

            if (restored != null) {
                remaining.clear()
                remaining.addAll(restored)
            }

            currentQuestionId =
                savedInstanceState.getInt(KEY_CURRENT_QUESTION_ID, -1)

            if (currentQuestionId >= 0) {
                showQuestionById(currentQuestionId)
            } else {
                initRemainingIfEmpty()
                showNextQuestion()
            }

        } else {

            initRemainingIfEmpty()
            showNextQuestion()
        }
    }

    private fun initRemainingIfEmpty() {

        if (remaining.isNotEmpty()) return

        for (i in 0 until 100) {
            remaining.add(i)
        }
    }

    private fun showNextQuestion() {

        if (remaining.isEmpty()) {

            goResult(100)
            return
        }

        val index = random.nextInt(remaining.size)

        currentQuestionId = remaining[index]

        remaining.removeAt(index)

        showQuestionById(currentQuestionId)
    }

    private fun showQuestionById(questionId: Int) {

        val questions = resources.getStringArray(R.array.quests)

        if (questionId < 0 || questionId >= questions.size) {
            questTextView.text = ""
            return
        }

        questTextView.text = questions[questionId]
    }

    fun clickYes(view: View) {

        yesButton.isEnabled = false

        handler.postDelayed({

            yesButton.isEnabled = true

        }, 250L)

        if (endYesSet.contains(currentQuestionId)) {

            goResult(currentQuestionId)

            return
        }

        showNextQuestion()
    }

    fun clickNo(view: View) {

        noButton.isEnabled = false

        handler.postDelayed({

            noButton.isEnabled = true

        }, 250L)

        if (endNoSet.contains(currentQuestionId)) {

            goResult(currentQuestionId)

            return
        }

        showNextQuestion()
    }

    private fun goResult(resultId: Int) {

        val intent = Intent(this, ResultActivity::class.java)

        intent.putExtra(EXTRA_RESULT_ID, resultId)

        startActivity(intent)

        finish()
    }

    override fun onSaveInstanceState(outState: Bundle) {

        super.onSaveInstanceState(outState)

        outState.putIntegerArrayList(
            KEY_REMAINING,
            ArrayList(remaining)
        )

        outState.putInt(
            KEY_CURRENT_QUESTION_ID,
            currentQuestionId
        )
    }

    private fun initEndSets() {

        val yes = intArrayOf(
            2,5,7,8,9,10,12,13,17,18,
            19,22,24,25,27,30,31,32,33,37,
            38,41,44,45,46,47,49,50,53,55,
            57,58,61,62,64,66,69,71,74,76,
            77,79,81,85,87,88,90,91,93,98
        )

        val no = intArrayOf(
            0,1,3,4,6,11,14,15,16,20,
            21,23,26,28,29,34,35,36,39,40,
            42,43,48,51,52,54,56,59,60,63,
            65,67,68,70,72,73,75,78,80,82,
            83,84,86,89,92,94,95,96,97,99
        )

        endYesSet.addAll(yes.toList())
        endNoSet.addAll(no.toList())
    }
}