package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdiq implements zzhkp {
    private final zzdik zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdiq(zzdik zzdikVar, zzhlg zzhlgVar, zzhlg zzhlgVar2, zzhlg zzhlgVar3, zzhlg zzhlgVar4) {
        this.zza = zzdikVar;
        this.zzb = zzhlgVar;
        this.zzc = zzhlgVar2;
        this.zzd = zzhlgVar3;
        this.zze = zzhlgVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context context = (Context) this.zzb.zzb();
        final VersionInfoParcel versionInfoParcelZza = ((zzcjv) this.zzc).zza();
        final zzfgt zzfgtVarZza = ((zzcvg) this.zzd).zza();
        final zzfho zzfhoVarZza = ((zzczc) this.zze).zza();
        return new zzdha(new zzdaz() { // from class: com.google.android.gms.internal.ads.zzdii
            @Override // com.google.android.gms.internal.ads.zzdaz
            public final void zzs() {
                com.google.android.gms.ads.internal.zzu.zzs().zzn(context, versionInfoParcelZza.afmaVersion, zzfgtVarZza.zzD.toString(), zzfhoVarZza.zzf);
            }
        }, zzcci.zzf);
    }
}
