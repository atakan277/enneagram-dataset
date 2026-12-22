package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzim extends IllegalStateException {
    public zzim(int i, int i2) {
        super("Buffer too small (" + i + " < " + i2 + ")");
    }
}
