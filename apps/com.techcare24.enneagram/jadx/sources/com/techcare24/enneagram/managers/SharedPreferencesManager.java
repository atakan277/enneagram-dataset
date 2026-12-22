package com.techcare24.enneagram.managers;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesManager {
    private static Context context;
    private static SharedPreferencesManager instance;

    public static SharedPreferencesManager init(Context context2) {
        if (instance == null) {
            instance = new SharedPreferencesManager();
        }
        context = context2;
        return instance;
    }

    public static SharedPreferencesManager getInstance() {
        return instance;
    }

    public void saveTestDoneFlag(boolean isDone) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("Result", 0).edit();
        editorEdit.putBoolean("isDone", isDone);
        editorEdit.commit();
    }

    public boolean loadTestDoneFlag() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("Result", 0);
        if (sharedPreferences.contains("isDone")) {
            return sharedPreferences.getBoolean("isDone", false);
        }
        return false;
    }

    public void saveLastResult(HashMap<Integer, Float> res) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("Result", 0).edit();
        for (int i = 1; i <= res.size(); i++) {
            editorEdit.putFloat("char" + i, res.get(Integer.valueOf(i)).floatValue());
        }
        editorEdit.commit();
    }

    public HashMap<Integer, Float> loadLastResult(int numberOfCharacters) {
        HashMap<Integer, Float> map = new HashMap<>();
        SharedPreferences sharedPreferences = context.getSharedPreferences("Result", 0);
        for (int i = 1; i <= numberOfCharacters; i++) {
            Float fValueOf = Float.valueOf(0.0f);
            if (sharedPreferences.contains("char" + i)) {
                fValueOf = Float.valueOf(sharedPreferences.getFloat("char" + i, 0.0f));
            }
            map.put(Integer.valueOf(i), fValueOf);
        }
        return map;
    }

    public void saveEnableDownloadPersonalityTestApp(boolean isEnabled) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("PersonalityTestApp", 0).edit();
        editorEdit.putBoolean("isEnabled", isEnabled);
        editorEdit.apply();
    }

    public boolean loadEnableDownloadPersonalityTestApp() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("PersonalityTestApp", 0);
        if (sharedPreferences.contains("isEnabled")) {
            return sharedPreferences.getBoolean("isEnabled", false);
        }
        return false;
    }

    public void savePersonalityTestAppPackageId(String packageId) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("PersonalityTestApp", 0).edit();
        editorEdit.putString("packageId", packageId);
        editorEdit.apply();
    }

    public String loadPersonalityTestAppPackageId() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("PersonalityTestApp", 0);
        return sharedPreferences.contains("packageId") ? sharedPreferences.getString("packageId", "") : "";
    }
}
