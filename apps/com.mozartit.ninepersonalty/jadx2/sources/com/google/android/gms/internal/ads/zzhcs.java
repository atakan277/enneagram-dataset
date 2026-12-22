package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzhcs {
    private static final zzhcs zza = new zzhco(null);
    private static final zzhcs zzb = new zzhcq(0 == true ? 1 : 0);

    /* synthetic */ zzhcs(zzhcr zzhcrVar) {
    }

    static zzhcs zzd() {
        return zza;
    }

    static zzhcs zze() {
        return zzb;
    }

    abstract List zza(Object obj, long j);

    abstract void zzb(Object obj, long j);

    abstract void zzc(Object obj, Object obj2, long j);
}
