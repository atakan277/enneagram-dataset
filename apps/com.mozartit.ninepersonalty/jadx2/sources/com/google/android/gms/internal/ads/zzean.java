package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzean implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;

    public zzean(zzhlg zzhlgVar, zzhlg zzhlgVar2, zzhlg zzhlgVar3, zzhlg zzhlgVar4, zzhlg zzhlgVar5, zzhlg zzhlgVar6, zzhlg zzhlgVar7, zzhlg zzhlgVar8) {
        this.zza = zzhlgVar;
        this.zzb = zzhlgVar2;
        this.zzc = zzhlgVar3;
        this.zzd = zzhlgVar4;
        this.zze = zzhlgVar5;
        this.zzf = zzhlgVar6;
        this.zzg = zzhlgVar7;
        this.zzh = zzhlgVar8;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeam zzb() {
        zzcjd zzcjdVar = (zzcjd) this.zza.zzb();
        Context contextZza = ((zzcjj) this.zzb).zza();
        VersionInfoParcel versionInfoParcelZza = ((zzcjv) this.zzc).zza();
        zzfho zzfhoVarZza = ((zzczc) this.zzd).zza();
        zzgge zzggeVar = zzcci.zza;
        zzhkx.zzb(zzggeVar);
        return new zzeam(zzcjdVar, contextZza, versionInfoParcelZza, zzfhoVarZza, zzggeVar, (String) this.zzf.zzb(), (zzfmn) this.zzg.zzb(), (zzdux) this.zzh.zzb());
    }
}
