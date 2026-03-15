package com.example.kusoanimal;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

/**
 * 「一度見た占い結果」を永続化（アプリを閉じても残るように）するためのクラス。
 *
 * - unlock(): 結果IDを「見た」扱いとして保存する
 * - isUnlocked(): その結果IDがすでに見たことがあるか判定する
 * - getUnlockedAll(): 見たことがある結果ID一覧を取得する
 *
 * 保存先：SharedPreferences（Android標準の軽量な永続保存）
 */
public class ResultUnlockStore {

    // SharedPreferences のファイル名
    private static final String PREF_NAME = "result_unlock_pref";

    // 保存するキー名（このキーにアンロック済みIDセットを入れる）
    private static final String KEY_UNLOCKED_SET = "unlocked_set";

    /**
     * resultId をアンロック済みとして保存する。
     */
    public static void unlock(Context context, int resultId) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // getStringSet は「内部のSetへの参照」を返すので、
        // そのまま編集すると不具合の原因になることがある。
        // なので必ずコピーしてから編集する。
        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        Set<String> copy = new HashSet<>(current);

        // int を Set<String> で保存する（SharedPreferences が Set<String> に対応しているため）
        copy.add(String.valueOf(resultId));

        // apply() は非同期保存（UIスレッドを止めにくい）。commit() は同期保存。
        sp.edit().putStringSet(KEY_UNLOCKED_SET, copy).apply();
    }

    /**
     * resultId がアンロック済み（=一度でも見た）かどうかを返す。
     */
    public static boolean isUnlocked(Context context, int resultId) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        return current.contains(String.valueOf(resultId));
    }

    /**
     * アンロック済みIDの全件を返す。
     */
    public static Set<String> getUnlockedAll(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> current = sp.getStringSet(KEY_UNLOCKED_SET, new HashSet<>());
        return new HashSet<>(current); // 外に返すときもコピーを返す
    }
}