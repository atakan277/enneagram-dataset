package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfli implements zzgfp {
    final /* synthetic */ zzfky zza;
    final /* synthetic */ zzflk zzb;

    zzfli(zzflk zzflkVar, zzfky zzfkyVar) {
        this.zza = zzfkyVar;
        this.zzb = zzflkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable th) {
        this.zzb.zza.zzd.zzb(this.zza, th);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object obj) {
        this.zzb.zza.zzd.zzd(this.zza);
    }
}
