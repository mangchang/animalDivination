package com.example.kotlin

import android.content.Intent
import android.content.res.TypedArray
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class TipsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_FROM_HISTORY = "fromHistory"
        const val EXTRA_TIPS_ID = "tipsId"
    }

    private val handler = Handler(Looper.getMainLooper())
    private val random = Random()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)

        // 戻るボタン無効
        onBackPressedDispatcher.addCallback(this) {}

        val fromHistory = intent.getBooleanExtra(EXTRA_FROM_HISTORY, false)

        val tips: TextView = findViewById(R.id.randomTips)
        val tipsNumber: TextView = findViewById(R.id.tipsNumber)
        val nextTipsButton: Button = findViewById(R.id.nextTipsButton)

        val tipsArray: TypedArray = resources.obtainTypedArray(R.array.tips)
        val tipsNumberArray: TypedArray = resources.obtainTypedArray(R.array.tipsNumber)

        try {
            val availableCount = minOf(tipsArray.length(), tipsNumberArray.length())

            if (availableCount <= 0) {
                finish()
                return
            }

            val tipsId = if (fromHistory) {

                val id = intent.getIntExtra(EXTRA_TIPS_ID, -1)

                if (id < 0 || id >= availableCount) {
                    finish()
                    return
                }

                id

            } else {

                val id = random.nextInt(availableCount)

                TipsUnlockStore.unlock(this, id)

                id
            }

            val tipsStr = tipsArray.getString(tipsId)
            val tipsNumberStr = tipsNumberArray.getString(tipsId)

            tips.text = tipsStr ?: ""
            tipsNumber.text = tipsNumberStr ?: ""

        } finally {

            tipsArray.recycle()
            tipsNumberArray.recycle()
        }

        if (fromHistory) {

            nextTipsButton.text = "一覧に戻る"

            nextTipsButton.setOnClickListener {
                finish()
            }

        } else {

            nextTipsButton.text = getString(R.string.tipsNext)

            nextTipsButton.setOnClickListener {

                nextTipsButton.isEnabled = false

                handler.postDelayed({
                    nextTipsButton.isEnabled = true
                }, 300L)

                startActivity(Intent(this, QuestionActivity::class.java))
            }
        }
    }
}