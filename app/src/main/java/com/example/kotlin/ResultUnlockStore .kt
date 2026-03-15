package com.example.kotlin

import android.content.Context

object ResultUnlockStore {

    private const val PREF_NAME = "result_unlock_pref"
    private const val KEY_UNLOCKED_SET = "unlocked_set"

    // SharedPreferences取得処理を共通化している
    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun unlock(context: Context, resultId: Int) {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        val copy = HashSet(current)

        // resultId を文字列として保存し、Set構造で重複保存を防いでいる
        copy.add(resultId.toString())

        // apply() を使って非同期保存し、UIスレッドをブロックしないようにしている
        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply()
    }

    fun isUnlocked(context: Context, resultId: Int): Boolean {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        // resultId を文字列に変換して、保存済みのIDセットに含まれているか判定する
        return current.contains(resultId.toString())
    }

    fun getUnlockedAll(context: Context): Set<String> {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        // 内部Setを直接返すと外部から変更される可能性があるためコピーを返している
        return HashSet(current)
    }
}