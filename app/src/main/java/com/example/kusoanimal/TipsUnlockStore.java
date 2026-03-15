package com.example.kusoanimal;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class TipsUnlockStore {

    private static final String PREF_NAME = "tips_unlock_pref";
    private static final String KEY_UNLOCKED_SET = "unlocked_tips_set";

    // SharedPreferences取得処理を共通化して、同じコードの重複を防いでいる
    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static void unlock(Context context, int tipsId) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        Set<String> copy = new HashSet<>(current);

        // tipsIdを文字列として保存し、Set構造により同じIDの重複保存を防ぐ
        copy.add(String.valueOf(tipsId));

        // apply()を使うことで非同期保存になり、UIスレッドをブロックしない
        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply();
    }

    public static boolean isUnlocked(Context context, int tipsId) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());

        // tipsIdを文字列に変換して、保存済みのIDセットに含まれているか判定する
        return current.contains(String.valueOf(tipsId));
    }

    public static Set<String> getUnlockedAll(Context context) {
        SharedPreferences sp = getPrefs(context);

        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());

        // 内部のSetを直接返すと外部から変更される可能性があるためコピーを返す
        return new HashSet<>(current);
    }
}