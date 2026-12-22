package com.google.android.gms.internal.ads;

import androidx.work.WorkRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzxx {
    private final zzer zza = zzer.zza;

    protected final zzxy zza(zzde zzdeVar, int[] iArr, int i, zzzu zzzuVar, zzgbc zzgbcVar) {
        return new zzxy(zzdeVar, iArr, 0, zzzuVar, WorkRequest.MIN_BACKOFF_MILLIS, 25000L, 25000L, 1279, 719, 0.7f, 0.75f, zzgbcVar, this.zza);
    }
}
