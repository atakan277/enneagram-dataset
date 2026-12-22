package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbcr implements zzbbg {
    final /* synthetic */ zzbcu zza;

    zzbcr(zzbcu zzbcuVar) {
        this.zza = zzbcuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbbg
    public final void zza(boolean z) {
        if (z) {
            this.zza.zzl();
        } else {
            zzbcu.zzh(this.zza);
        }
    }
}
