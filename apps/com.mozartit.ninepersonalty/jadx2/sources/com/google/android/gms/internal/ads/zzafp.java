package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzafp implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzafp(int i, int i2, int i3, int i4, int i5, int i6) {
        this.zza = i;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
    }

    public static zzafp zzb(zzfu zzfuVar) {
        int iZzi = zzfuVar.zzi();
        zzfuVar.zzL(12);
        int iZzi2 = zzfuVar.zzi();
        int iZzi3 = zzfuVar.zzi();
        int iZzi4 = zzfuVar.zzi();
        zzfuVar.zzL(4);
        int iZzi5 = zzfuVar.zzi();
        int iZzi6 = zzfuVar.zzi();
        zzfuVar.zzL(8);
        return new zzafp(iZzi, iZzi2, iZzi3, iZzi4, iZzi5, iZzi6);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1752331379;
    }
}
