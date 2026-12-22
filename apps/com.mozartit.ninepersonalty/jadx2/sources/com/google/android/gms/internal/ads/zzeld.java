package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzeld implements zzgfp {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfgw zzb;
    final /* synthetic */ zzfgt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfoa zze;
    final /* synthetic */ zzfhf zzf;
    final /* synthetic */ zzelf zzg;

    zzeld(zzelf zzelfVar, long j, zzfgw zzfgwVar, zzfgt zzfgtVar, String str, zzfoa zzfoaVar, zzfhf zzfhfVar) {
        this.zza = j;
        this.zzb = zzfgwVar;
        this.zzc = zzfgtVar;
        this.zzd = str;
        this.zze = zzfoaVar;
        this.zzf = zzfhfVar;
        this.zzg = zzelfVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072 A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:37:0x0081, B:38:0x008a, B:40:0x009c, B:41:0x00b1, B:43:0x00b9, B:45:0x00bb, B:53:0x00f9, B:54:0x0104, B:48:0x00de, B:50:0x00e2, B:52:0x00ec), top: B:59:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:37:0x0081, B:38:0x008a, B:40:0x009c, B:41:0x00b1, B:43:0x00b9, B:45:0x00bb, B:53:0x00f9, B:54:0x0104, B:48:0x00de, B:50:0x00e2, B:52:0x00ec), top: B:59:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009c A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:37:0x0081, B:38:0x008a, B:40:0x009c, B:41:0x00b1, B:43:0x00b9, B:45:0x00bb, B:53:0x00f9, B:54:0x0104, B:48:0x00de, B:50:0x00e2, B:52:0x00ec), top: B:59:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9 A[Catch: all -> 0x0106, DONT_GENERATE, TryCatch #0 {, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:37:0x0081, B:38:0x008a, B:40:0x009c, B:41:0x00b1, B:43:0x00b9, B:45:0x00bb, B:53:0x00f9, B:54:0x0104, B:48:0x00de, B:50:0x00e2, B:52:0x00ec), top: B:59:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:37:0x0081, B:38:0x008a, B:40:0x009c, B:41:0x00b1, B:43:0x00b9, B:45:0x00bb, B:53:0x00f9, B:54:0x0104, B:48:0x00de, B:50:0x00e2, B:52:0x00ec), top: B:59:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable th) {
        Integer numValueOf;
        int i;
        com.google.android.gms.ads.internal.client.zze zzeVarZzb;
        zzelf zzelfVar;
        zzelf zzelfVar2;
        com.google.android.gms.ads.internal.client.zze zzeVarZza;
        int i2;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        long jElapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        if (!(th instanceof TimeoutException)) {
            if (th instanceof zzekn) {
                numValueOf = null;
                i = 3;
            } else if (th instanceof CancellationException) {
                i = 4;
            } else if (th instanceof zzfhv) {
                i = 5;
            } else {
                if (th instanceof zzdzd) {
                    int i3 = zzfiq.zza(th).zza == 3 ? 1 : 6;
                    numValueOf = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbD)).booleanValue() && (th instanceof zzehp) && (zzeVarZzb = ((zzehp) th).zzb()) != null) ? Integer.valueOf(zzeVarZzb.zza) : null;
                    i = i3;
                } else {
                    numValueOf = null;
                    i = 6;
                }
            }
            synchronized (this.zzg) {
                zzelfVar = this.zzg;
                if (zzelfVar.zze) {
                    zzelfVar.zzb.zza(this.zzb, this.zzc, i, th instanceof zzehp ? (zzehp) th : null, jElapsedRealtime);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziu)).booleanValue()) {
                    zzfoe zzfoeVar = this.zzg.zzc;
                    zzfoa zzfoaVar = this.zze;
                    zzfhf zzfhfVar = this.zzf;
                    zzfgt zzfgtVar = this.zzc;
                    zzfoeVar.zzd(zzfoaVar.zzc(zzfhfVar, zzfgtVar, zzfgtVar.zzo));
                }
                zzelfVar2 = this.zzg;
                if (zzelfVar2.zzg) {
                    return;
                }
                LinkedHashMap linkedHashMap = zzelfVar2.zzd;
                zzfgt zzfgtVar2 = this.zzc;
                linkedHashMap.put(zzfgtVar2, new zzele(this.zzd, zzfgtVar2.zzag, i, jElapsedRealtime, numValueOf));
                zzeVarZza = zzfiq.zza(th);
                i2 = zzeVarZza.zza;
                if ((i2 != 3 || i2 == 0) && (zzeVar = zzeVarZza.zzd) != null && !zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                }
                this.zzg.zzf.zzf(this.zzc, jElapsedRealtime, zzeVarZza);
            }
        }
        i = 2;
        numValueOf = null;
        synchronized (this.zzg) {
            zzelfVar = this.zzg;
            if (zzelfVar.zze) {
                zzelfVar.zzb.zza(this.zzb, this.zzc, i, th instanceof zzehp ? (zzehp) th : null, jElapsedRealtime);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziu)).booleanValue()) {
                zzfoe zzfoeVar2 = this.zzg.zzc;
                zzfoa zzfoaVar2 = this.zze;
                zzfhf zzfhfVar2 = this.zzf;
                zzfgt zzfgtVar3 = this.zzc;
                zzfoeVar2.zzd(zzfoaVar2.zzc(zzfhfVar2, zzfgtVar3, zzfgtVar3.zzo));
            }
            zzelfVar2 = this.zzg;
            if (zzelfVar2.zzg) {
                return;
            }
            LinkedHashMap linkedHashMap2 = zzelfVar2.zzd;
            zzfgt zzfgtVar4 = this.zzc;
            linkedHashMap2.put(zzfgtVar4, new zzele(this.zzd, zzfgtVar4.zzag, i, jElapsedRealtime, numValueOf));
            zzeVarZza = zzfiq.zza(th);
            i2 = zzeVarZza.zza;
            zzeVarZza = i2 != 3 ? zzfiq.zza(new zzehp(13, zzeVarZza.zzd)) : zzfiq.zza(new zzehp(13, zzeVarZza.zzd));
            this.zzg.zzf.zzf(this.zzc, jElapsedRealtime, zzeVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object obj) {
        long jElapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        synchronized (this.zzg) {
            zzelf zzelfVar = this.zzg;
            if (zzelfVar.zze) {
                zzelfVar.zzb.zza(this.zzb, this.zzc, 0, null, jElapsedRealtime);
            }
            zzelf zzelfVar2 = this.zzg;
            if (zzelfVar2.zzg) {
                return;
            }
            if (zzelfVar2.zzq(this.zzc)) {
                ((zzele) this.zzg.zzd.get(this.zzc)).zzd = jElapsedRealtime;
            } else {
                LinkedHashMap linkedHashMap = this.zzg.zzd;
                zzfgt zzfgtVar = this.zzc;
                linkedHashMap.put(zzfgtVar, new zzele(this.zzd, zzfgtVar.zzag, 0, jElapsedRealtime, null));
            }
            this.zzg.zzf.zzg(this.zzc, jElapsedRealtime, null);
        }
    }
}
