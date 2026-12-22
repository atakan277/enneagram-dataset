package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcsu implements zzhkp {
    private final zzcsm zza;
    private final zzhlg zzb;

    public zzcsu(zzcsm zzcsmVar, zzhlg zzhlgVar) {
        this.zza = zzcsmVar;
        this.zzb = zzhlgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setZzg = zzcsm.zzg((zzcue) this.zzb.zzb());
        zzhkx.zzb(setZzg);
        return setZzg;
    }
}
