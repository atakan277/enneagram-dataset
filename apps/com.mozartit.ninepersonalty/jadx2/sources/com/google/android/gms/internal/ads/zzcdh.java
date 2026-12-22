package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzcdh implements Runnable {
    final /* synthetic */ zzcdi zza;

    zzcdh(zzcdi zzcdiVar) {
        this.zza = zzcdiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi zzcdiVar = this.zza;
        if (zzcdiVar.zzq != null) {
            zzcdiVar.zzq.zzd();
        }
    }
}
