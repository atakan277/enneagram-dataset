package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzghn {
    private boolean zza;

    @Nullable
    private final zzghx zzd;
    private final zzghk zzb = zzghk.zza;
    private zzgho zze = null;

    @Nullable
    private zzghp zzf = null;

    @Nullable
    private final zzghi zzc = null;

    /* synthetic */ zzghn(zzghx zzghxVar, zzghm zzghmVar) {
        this.zzd = zzghxVar;
    }

    static /* bridge */ /* synthetic */ zzghi zza(zzghn zzghnVar) {
        zzghi zzghiVar = zzghnVar.zzc;
        return null;
    }

    public final zzghn zzc() {
        zzghp zzghpVar = this.zzf;
        if (zzghpVar != null) {
            zzghpVar.zzd();
        }
        this.zza = true;
        return this;
    }

    public final zzghn zzd() {
        this.zze = zzgho.zza;
        return this;
    }
}
