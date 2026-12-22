package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzett implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzett(zzhlg zzhlgVar, zzhlg zzhlgVar2) {
        this.zza = zzhlgVar;
        this.zzb = zzhlgVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgbh zzgbhVarZzn;
        zzeut zzeutVarZzb = ((zzeuv) this.zza).zzb();
        Context contextZza = ((zzcjj) this.zzb).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlr)).booleanValue()) {
            com.google.android.gms.ads.internal.zzu.zzp();
            if (com.google.android.gms.ads.internal.util.zzt.zzB(contextZza)) {
                zzgbhVarZzn = zzgbh.zzo(zzeutVarZzb);
            } else {
                zzgbhVarZzn = zzgbh.zzn();
            }
        } else {
            zzgbhVarZzn = zzgbh.zzn();
        }
        zzhkx.zzb(zzgbhVarZzn);
        return zzgbhVarZzn;
    }
}
