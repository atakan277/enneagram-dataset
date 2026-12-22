package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgiq extends zzgih {
    private final zzgja zza;
    private final zzgzf zzb;
    private final zzgzf zzc;
    private final zzgze zzd;

    @Nullable
    private final Integer zze;

    /* synthetic */ zzgiq(zzgja zzgjaVar, zzgzf zzgzfVar, zzgzf zzgzfVar2, zzgze zzgzeVar, Integer num, zzgip zzgipVar) {
        this.zza = zzgjaVar;
        this.zzb = zzgzfVar;
        this.zzc = zzgzfVar2;
        this.zzd = zzgzeVar;
        this.zze = num;
    }

    public static zzgio zza() {
        return new zzgio(null);
    }

    public final zzgja zzb() {
        return this.zza;
    }

    public final zzgze zzc() {
        return this.zzd;
    }

    public final zzgzf zzd() {
        return this.zzb;
    }

    public final zzgzf zze() {
        return this.zzc;
    }

    @Nullable
    public final Integer zzf() {
        return this.zze;
    }
}
