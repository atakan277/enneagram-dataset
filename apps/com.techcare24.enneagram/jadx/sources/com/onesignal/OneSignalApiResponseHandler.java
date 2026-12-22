package com.onesignal;

/* JADX INFO: loaded from: classes2.dex */
public interface OneSignalApiResponseHandler {
    void onFailure(int i, String str, Throwable th);

    void onSuccess(String str);
}
