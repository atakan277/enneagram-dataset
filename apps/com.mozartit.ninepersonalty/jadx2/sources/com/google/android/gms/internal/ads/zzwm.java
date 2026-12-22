package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzwm implements zzaae, zzvd {
    final /* synthetic */ zzwr zza;
    private final Uri zzc;
    private final zzid zzd;
    private final zzwg zze;
    private final zzadx zzf;
    private final zzeu zzg;
    private volatile boolean zzi;
    private long zzk;
    private zzafa zzm;
    private boolean zzn;
    private final zzaeq zzh = new zzaeq();
    private boolean zzj = true;
    private final long zzb = zzvf.zza();
    private zzhh zzl = zzi(0);

    public zzwm(zzwr zzwrVar, Uri uri, zzhb zzhbVar, zzwg zzwgVar, zzadx zzadxVar, zzeu zzeuVar) {
        this.zza = zzwrVar;
        this.zzc = uri;
        this.zzd = new zzid(zzhbVar);
        this.zze = zzwgVar;
        this.zzf = zzadxVar;
        this.zzg = zzeuVar;
    }

    static /* bridge */ /* synthetic */ void zzf(zzwm zzwmVar, long j, long j2) {
        zzwmVar.zzh.zza = j;
        zzwmVar.zzk = j2;
        zzwmVar.zzj = true;
        zzwmVar.zzn = false;
    }

    private final zzhh zzi(long j) {
        zzhf zzhfVar = new zzhf();
        zzhfVar.zzd(this.zzc);
        zzhfVar.zzc(j);
        zzhfVar.zza(6);
        zzhfVar.zzb(zzwr.zzb);
        return zzhfVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaae
    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01e1 */
    @Override // com.google.android.gms.internal.ads.zzaae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwm.zzh():void");
    }

    @Override // com.google.android.gms.internal.ads.zzvd
    public final void zza(zzfu zzfuVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(zzwr.zzr(this.zza, true), this.zzk);
        int iZzb = zzfuVar.zzb();
        zzafa zzafaVar = this.zzm;
        zzafaVar.getClass();
        zzaey.zzb(zzafaVar, zzfuVar, iZzb);
        zzafaVar.zzs(jMax, 1, iZzb, 0, null);
        this.zzn = true;
    }
}
