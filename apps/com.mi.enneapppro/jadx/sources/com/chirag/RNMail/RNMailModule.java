package com.chirag.RNMail;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.Html;
import androidx.core.net.MailTo;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RNMailModule extends ReactContextBaseJavaModule {
    ReactApplicationContext reactContext;

    public RNMailModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNMail";
    }

    private String[] readableArrayToStringArray(ReadableArray readableArray) {
        int size = readableArray.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = readableArray.getString(i);
        }
        return strArr;
    }

    @ReactMethod
    public void mail(ReadableMap readableMap, Callback callback) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME));
        if (readableMap.hasKey("subject") && !readableMap.isNull("subject")) {
            intent.putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (readableMap.hasKey(SDKConstants.PARAM_A2U_BODY) && !readableMap.isNull(SDKConstants.PARAM_A2U_BODY)) {
            String string = readableMap.getString(SDKConstants.PARAM_A2U_BODY);
            if (readableMap.hasKey("isHTML") && readableMap.getBoolean("isHTML")) {
                intent.putExtra("android.intent.extra.TEXT", Html.fromHtml(string));
            } else {
                intent.putExtra("android.intent.extra.TEXT", string);
            }
        }
        if (readableMap.hasKey("recipients") && !readableMap.isNull("recipients")) {
            intent.putExtra("android.intent.extra.EMAIL", readableArrayToStringArray(readableMap.getArray("recipients")));
        }
        if (readableMap.hasKey("ccRecipients") && !readableMap.isNull("ccRecipients")) {
            intent.putExtra("android.intent.extra.CC", readableArrayToStringArray(readableMap.getArray("ccRecipients")));
        }
        if (readableMap.hasKey("bccRecipients") && !readableMap.isNull("bccRecipients")) {
            intent.putExtra("android.intent.extra.BCC", readableArrayToStringArray(readableMap.getArray("bccRecipients")));
        }
        if (readableMap.hasKey("attachment") && !readableMap.isNull("attachment")) {
            ReadableMap map = readableMap.getMap("attachment");
            if (map.hasKey(ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH) && !map.isNull(ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH)) {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(map.getString(ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH))));
            }
        }
        List<ResolveInfo> listQueryIntentActivities = this.reactContext.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() == 0) {
            callback.invoke("not_available");
            return;
        }
        if (listQueryIntentActivities.size() == 1) {
            intent.addFlags(268435456);
            try {
                this.reactContext.startActivity(intent);
                return;
            } catch (Exception unused) {
                callback.invoke("error");
                return;
            }
        }
        Intent intentCreateChooser = Intent.createChooser(intent, "Send Mail");
        intentCreateChooser.setFlags(268435456);
        try {
            this.reactContext.startActivity(intentCreateChooser);
        } catch (Exception unused2) {
            callback.invoke("error");
        }
    }
}
