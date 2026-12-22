package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfql implements Runnable {
    zzfql() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzfqo.zzc != null) {
            zzfqo.zzc.post(zzfqo.zzd);
            zzfqo.zzc.postDelayed(zzfqo.zze, 200L);
        }
    }
}
