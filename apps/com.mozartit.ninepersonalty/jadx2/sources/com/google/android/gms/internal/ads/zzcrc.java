package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcrc implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcrc(zzhlg zzhlgVar, zzhlg zzhlgVar2, zzhlg zzhlgVar3) {
        this.zza = zzhlgVar;
        this.zzb = zzhlgVar2;
        this.zzc = zzhlgVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbaj zzbajVar = (zzbaj) this.zza.zzb();
        zzbqq zzbqqVar = (zzbqq) this.zzb.zzb();
        zzgge zzggeVarZza = zzfkg.zza();
        zzhkx.zzb(zzggeVarZza);
        return new zzcqv(zzbajVar.zzc(), zzbqqVar, zzggeVarZza);
    }
}
