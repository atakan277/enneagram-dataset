package com.techcare24.enneagram.utils;

import android.content.Context;
import android.graphics.Typeface;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class FontsOverride {
    public static void setDefaultFont(Context context, String staticTypefaceFieldName, String fontAssetName) {
        replaceFont(staticTypefaceFieldName, Typeface.createFromAsset(context.getAssets(), fontAssetName));
    }

    protected static void replaceFont(String staticTypefaceFieldName, final Typeface newTypeface) {
        try {
            Field declaredField = Typeface.class.getDeclaredField(staticTypefaceFieldName);
            declaredField.setAccessible(true);
            declaredField.set(null, newTypeface);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }
}
