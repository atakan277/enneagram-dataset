package com.google.android.gms.internal.ads;

import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbfb {
    private final long zza;
    private final String zzb;
    private final zzbfb zzc;

    public zzbfb(long j, String str, zzbfb zzbfbVar) {
        this.zza = j;
        this.zzb = str;
        this.zzc = zzbfbVar;
    }

    public final long zza() {
        return this.zza;
    }

    public final zzbfb zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }
}
