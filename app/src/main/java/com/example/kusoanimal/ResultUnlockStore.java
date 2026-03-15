package com.example.kusoanimal;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class ResultUnlockStore {

    private static final String PREF_NAME = "result_unlock_pref";
    private static final String KEY_UNLOCKED_SET = "unlocked_set";

    // SharedPreferences取得処理を共通化して、同じコードの重複を防いでいる
    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static void unlock(Context context, int resultId) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        Set<String> copy = new HashSet<>(current);

        // resultId を文字列として保存し、重複追加は Set が自動的に防ぐ
        copy.add(String.valueOf(resultId));

        // apply() を使って非同期保存し、UIスレッドの処理を止めないようにしている
        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply();
    }

    public static boolean isUnlocked(Context context, int resultId) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());

        // resultId を String に変換して Set 内に存在するかを判定している
        return current.contains(String.valueOf(resultId));
    }

    public static Set<String> getUnlockedAll(Context context) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());

        // 内部Setを直接返すと外部から変更される可能性があるためコピーを返す
        return new HashSet<>(current);
    }
}