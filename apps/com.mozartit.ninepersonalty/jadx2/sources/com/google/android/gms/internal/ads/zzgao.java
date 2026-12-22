package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgao extends zzgar {
    zzgao() {
        super(null);
    }

    static final zzgar zzg(int i) {
        if (i < 0) {
            return zzgar.zzb;
        }
        return i > 0 ? zzgar.zzc : zzgar.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzb(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return zzg(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzc(long j, long j2) {
        int i;
        if (j < j2) {
            i = -1;
        } else {
            i = j > j2 ? 1 : 0;
        }
        return zzg(i);
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzd(Object obj, Object obj2, Comparator comparator) {
        return zzg(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zze(boolean z, boolean z2) {
        return zzg(zzgdw.zza(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzf(boolean z, boolean z2) {
        return zzg(zzgdw.zza(z2, z));
    }
}
