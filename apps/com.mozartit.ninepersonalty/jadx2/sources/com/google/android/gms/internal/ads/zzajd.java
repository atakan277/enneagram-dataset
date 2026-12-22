package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mozartit.ninepersonalty.AllConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzajd implements zzaji {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzajd(long[] jArr, long[] jArr2, long j) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j == -9223372036854775807L ? zzgd.zzr(jArr2[jArr2.length - 1]) : j;
    }

    public static zzajd zzb(long j, zzahv zzahvVar, long j2) {
        int length = zzahvVar.zzd.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (zzahvVar.zzb + zzahvVar.zzd[i3]);
            j3 += (long) (zzahvVar.zzc + zzahvVar.zze[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new zzajd(jArr, jArr2, j2);
    }

    private static Pair zzf(long j, long[] jArr, long[] jArr2) {
        int iZzc = zzgd.zzc(jArr, j, true, true);
        long j2 = jArr[iZzc];
        long j3 = jArr2[iZzc];
        int i = iZzc + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? AllConstants.default_current_player_level_progress : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final int zzc() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zzd() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zze(long j) {
        return zzgd.zzr(((Long) zzf(j, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long j) {
        Pair pairZzf = zzf(zzgd.zzu(Math.max(0L, Math.min(j, this.zzc))), this.zzb, this.zza);
        zzaeu zzaeuVar = new zzaeu(zzgd.zzr(((Long) pairZzf.first).longValue()), ((Long) pairZzf.second).longValue());
        return new zzaer(zzaeuVar, zzaeuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
