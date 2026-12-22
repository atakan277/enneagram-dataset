package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcsz implements zzhkp {
    private final zzcsm zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcsz(zzcsm zzcsmVar, zzhlg zzhlgVar, zzhlg zzhlgVar2) {
        this.zza = zzcsmVar;
        this.zzb = zzhlgVar;
        this.zzc = zzhlgVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcul zzculVar = (zzcul) this.zzb.zzb();
        zzgge zzggeVar = zzcci.zza;
        zzhkx.zzb(zzggeVar);
        return new zzdha(zzculVar, zzggeVar);
    }
}
