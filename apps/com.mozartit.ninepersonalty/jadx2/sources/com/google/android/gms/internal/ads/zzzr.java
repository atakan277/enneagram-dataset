package com.google.android.gms.internal.ads;

import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzzr {
    private final Handler zza;
    private final zzzt zzb;
    private boolean zzc;

    public zzzr(Handler handler, zzzt zzztVar) {
        this.zza = handler;
        this.zzb = zzztVar;
    }

    public final void zzc() {
        this.zzc = true;
    }
}
