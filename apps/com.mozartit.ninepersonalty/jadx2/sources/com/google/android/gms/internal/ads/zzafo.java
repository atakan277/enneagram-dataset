package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzafo implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzafo(int i, int i2, int i3, int i4) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    public static zzafo zzb(zzfu zzfuVar) {
        int iZzi = zzfuVar.zzi();
        zzfuVar.zzL(8);
        int iZzi2 = zzfuVar.zzi();
        int iZzi3 = zzfuVar.zzi();
        zzfuVar.zzL(4);
        int iZzi4 = zzfuVar.zzi();
        zzfuVar.zzL(12);
        return new zzafo(iZzi, iZzi2, iZzi3, iZzi4);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1751742049;
    }
}
