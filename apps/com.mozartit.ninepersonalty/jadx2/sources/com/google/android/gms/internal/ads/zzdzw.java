package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdzw implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdzw(zzhlg zzhlgVar, zzhlg zzhlgVar2) {
        this.zza = zzhlgVar;
        this.zzb = zzhlgVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeap zzb() {
        Context context = (Context) this.zza.zzb();
        zzgge zzggeVar = zzcci.zza;
        zzhkx.zzb(zzggeVar);
        return new zzeap(context, zzggeVar);
    }
}
