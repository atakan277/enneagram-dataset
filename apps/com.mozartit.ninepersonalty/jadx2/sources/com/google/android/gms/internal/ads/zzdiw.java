package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdiw implements zzhkp {
    private final zzdik zza;
    private final zzhlg zzb;

    public zzdiw(zzdik zzdikVar, zzhlg zzhlgVar) {
        this.zza = zzdikVar;
        this.zzb = zzhlgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdha((zzcyi) this.zzb.zzb(), zzcci.zzf));
        zzhkx.zzb(setSingleton);
        return setSingleton;
    }
}
