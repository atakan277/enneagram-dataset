package com.margelo.nitro.iap;

import android.util.Log;
import androidx.autofill.HintConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.login.LoginLogger;
import com.facebook.react.uimanager.ViewProps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RnIapLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002J&\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/margelo/nitro/iap/RnIapLog;", "", "<init>", "()V", "TAG", "", "emittedDeprecations", "", "SENSITIVE_KEY_FRAGMENTS", "", "SENSITIVE_AUTH_KEYS", "payload", "", "name", "result", "value", LoginLogger.EVENT_EXTRAS_FAILURE, "error", "", "debug", "message", "warn", "deprecation", SDKConstants.PARAM_KEY, "stringify", "sanitize", "sanitizeMap", "", "source", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RnIapLog {
    public static final RnIapLog INSTANCE = new RnIapLog();
    private static final Set<String> SENSITIVE_AUTH_KEYS;
    private static final Set<String> SENSITIVE_KEY_FRAGMENTS;
    private static final String TAG = "RnIap";
    private static final Set<String> emittedDeprecations;

    private RnIapLog() {
    }

    static {
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        emittedDeprecations = setNewSetFromMap;
        SENSITIVE_KEY_FRAGMENTS = SetsKt.setOf((Object[]) new String[]{"token", "apikey", "secret", "jws", "receiptid", "userid", HintConstants.AUTOFILL_HINT_PASSWORD, "bearer"});
        SENSITIVE_AUTH_KEYS = SetsKt.setOf((Object[]) new String[]{"auth", "authorization", "authheader"});
    }

    public final void payload(String name, Object payload) {
        Intrinsics.checkNotNullParameter(name, "name");
        debug(name + " payload: " + stringify(payload));
    }

    public final void result(String name, Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        debug(name + " result: " + stringify(value));
    }

    public final void failure(String name, Throwable error) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(error, "error");
        Log.e(TAG, name + " failed: " + error.getLocalizedMessage(), error);
    }

    public final void debug(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, message);
        }
    }

    public final void warn(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w(TAG, message);
    }

    public final void deprecation(String key, String message) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        if (emittedDeprecations.add(key)) {
            Log.w(TAG, message);
        }
    }

    private final String stringify(Object value) {
        Object objSanitize = sanitize(value);
        if (objSanitize == null) {
            return AbstractJsonLexerKt.NULL;
        }
        if (objSanitize instanceof String) {
            return (String) objSanitize;
        }
        if ((objSanitize instanceof Number) || (objSanitize instanceof Boolean)) {
            return objSanitize.toString();
        }
        if (objSanitize instanceof Map) {
            String string = new JSONObject((Map) objSanitize).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (objSanitize instanceof List) {
            String string2 = new JSONArray((Collection) objSanitize).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        if (!(objSanitize instanceof Object[])) {
            return objSanitize.toString();
        }
        String string3 = new JSONArray(objSanitize).toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    private final Object sanitize(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Map) {
            return sanitizeMap((Map) value);
        }
        if (!(value instanceof List)) {
            if (!(value instanceof Object[])) {
                return value;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Object[]) value) {
                Object objSanitize = INSTANCE.sanitize(obj);
                if (objSanitize != null) {
                    arrayList.add(objSanitize);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Iterable) value).iterator();
        while (it.hasNext()) {
            Object objSanitize2 = INSTANCE.sanitize(it.next());
            if (objSanitize2 != null) {
                arrayList2.add(objSanitize2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    private static final boolean sanitizeMap$isSensitiveKey(String str) throws IOException {
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = lowerCase;
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Set<String> set = SENSITIVE_KEY_FRAGMENTS;
        if ((set instanceof Collection) && set.isEmpty()) {
            if (SENSITIVE_AUTH_KEYS.contains(string)) {
                return false;
            }
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                }
            }
            if (SENSITIVE_AUTH_KEYS.contains(string)) {
                return false;
            }
        }
        return true;
    }

    private final Map<String, Object> sanitizeMap(Map<?, ?> source) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : source.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            if (str != null) {
                if (sanitizeMap$isSensitiveKey(str)) {
                    linkedHashMap.put(str, ViewProps.HIDDEN);
                } else {
                    linkedHashMap.put(str, sanitize(value));
                }
            }
        }
        return linkedHashMap;
    }
}
