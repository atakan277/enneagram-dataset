package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgre extends zzgsi {
    private final zzgrn zza;
    private final zzgzf zzb;
    private final zzgze zzc;

    @Nullable
    private final Integer zzd;

    /* synthetic */ zzgre(zzgrn zzgrnVar, zzgzf zzgzfVar, zzgze zzgzeVar, Integer num, zzgrd zzgrdVar) {
        this.zza = zzgrnVar;
        this.zzb = zzgzfVar;
        this.zzc = zzgzeVar;
        this.zzd = num;
    }

    public static zzgrc zza() {
        return new zzgrc(null);
    }

    public final zzgrn zzb() {
        return this.zza;
    }

    public final zzgze zzc() {
        return this.zzc;
    }

    public final zzgzf zzd() {
        return this.zzb;
    }

    @Nullable
    public final Integer zze() {
        return this.zzd;
    }
}
