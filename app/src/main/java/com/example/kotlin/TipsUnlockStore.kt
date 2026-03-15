package com.example.kotlin

import android.content.Context

object TipsUnlockStore {

    private const val PREF_NAME = "tips_unlock_pref"
    private const val KEY_UNLOCKED_SET = "unlocked_tips_set"

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun unlock(context: Context, tipsId: Int) {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        val copy = HashSet(current)

        copy.add(tipsId.toString())

        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply()
    }

    fun isUnlocked(context: Context, tipsId: Int): Boolean {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        return current.contains(tipsId.toString())
    }

    fun getUnlockedAll(context: Context): Set<String> {

        val sp = getPrefs(context)

        val current = sp.getStringSet(KEY_UNLOCKED_SET, emptySet()) ?: emptySet()

        return HashSet(current)
    }
}