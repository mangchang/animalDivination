package com.example.kusoanimal;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class TipsUnlockStore {
    private static final String PREF_NAME = "tips_unlock_pref";
    private static final String KEY_UNLOCKED_SET = "unlocked_tips_set";

    public static void unlock(Context context, int tipsId) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        Set<String> copy = new HashSet<>(current);
        copy.add(String.valueOf(tipsId));
        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply();
    }

    public static boolean isUnlocked(Context context, int tipsId) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        return current.contains(String.valueOf(tipsId));
    }
}