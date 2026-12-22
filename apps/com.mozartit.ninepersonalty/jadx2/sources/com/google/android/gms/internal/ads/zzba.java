package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzba {
    public final long zze;
    public final long zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public static final zzba zza = new zzba(new zzay());
    private static final String zzj = Integer.toString(0, 36);
    private static final String zzk = Integer.toString(1, 36);
    private static final String zzl = Integer.toString(2, 36);
    private static final String zzm = Integer.toString(3, 36);
    private static final String zzn = Integer.toString(4, 36);
    static final String zzb = Integer.toString(5, 36);
    static final String zzc = Integer.toString(6, 36);

    @Deprecated
    public static final zzn zzd = new zzn() { // from class: com.google.android.gms.internal.ads.zzax
    };

    private zzba(zzay zzayVar) {
        int i = zzgd.zza;
        this.zze = 0L;
        this.zzf = Long.MIN_VALUE;
        this.zzg = false;
        this.zzh = false;
        this.zzi = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzba)) {
            return false;
        }
        zzba zzbaVar = (zzba) obj;
        long j = zzbaVar.zze;
        long j2 = zzbaVar.zzf;
        boolean z = zzbaVar.zzg;
        boolean z2 = zzbaVar.zzh;
        boolean z3 = zzbaVar.zzi;
        return true;
    }

    public final int hashCode() {
        return ((int) (-9223372034707292160L)) * 29791;
    }
}
