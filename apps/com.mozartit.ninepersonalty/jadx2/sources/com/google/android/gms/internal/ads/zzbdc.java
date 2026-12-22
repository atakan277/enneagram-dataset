package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbdc extends zzccn {
    final /* synthetic */ zzbdi zza;

    zzbdc(zzbdi zzbdiVar) {
        this.zza = zzbdiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzccn, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        zzbdi.zze(this.zza);
        return super.cancel(z);
    }
}
