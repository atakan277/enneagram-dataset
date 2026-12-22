package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzecg implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzecg(zzhlg zzhlgVar, zzhlg zzhlgVar2, zzhlg zzhlgVar3) {
        this.zza = zzhlgVar;
        this.zzb = zzhlgVar2;
        this.zzc = zzhlgVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzecf zzb() {
        zzgge zzggeVar = zzcci.zzb;
        zzhkx.zzb(zzggeVar);
        zzgge zzggeVar2 = zzcci.zza;
        zzhkx.zzb(zzggeVar2);
        return new zzecf(zzggeVar, zzggeVar2, ((zzecy) this.zzc).zzb());
    }
}
