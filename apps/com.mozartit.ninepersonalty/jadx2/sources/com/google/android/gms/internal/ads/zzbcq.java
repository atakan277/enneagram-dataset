package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbcq implements Runnable {
    final /* synthetic */ zzbcu zza;

    zzbcq(zzbcu zzbcuVar) {
        this.zza = zzbcuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbcu.zzh(this.zza);
    }
}
