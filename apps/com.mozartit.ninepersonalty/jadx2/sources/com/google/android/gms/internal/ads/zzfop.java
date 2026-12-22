package com.google.android.gms.internal.ads;

import com.facebook.internal.FacebookRequestErrorClassification;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum zzfop {
    CTV("ctv"),
    MOBILE("mobile"),
    OTHER(FacebookRequestErrorClassification.KEY_OTHER);

    private final String zze;

    zzfop(String str) {
        this.zze = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
