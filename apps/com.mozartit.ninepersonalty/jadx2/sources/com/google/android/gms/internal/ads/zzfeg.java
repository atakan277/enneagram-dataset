package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfeg {
    private final zzfjc zza;
    private final zzcys zzb;
    private final Executor zzc;
    private zzfef zzd;

    public zzfeg(zzfjc zzfjcVar, zzcys zzcysVar, Executor executor) {
        this.zza = zzfjcVar;
        this.zzb = zzcysVar;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final zzfjm zze() {
        zzfho zzfhoVarZzg = this.zzb.zzg();
        return this.zza.zzc(zzfhoVarZzg.zzd, zzfhoVarZzg.zzf, zzfhoVarZzg.zzj);
    }

    public final ListenableFuture zzc() {
        ListenableFuture listenableFutureZze;
        zzfef zzfefVar = this.zzd;
        if (zzfefVar != null) {
            return zzgft.zzh(zzfefVar);
        }
        if (((Boolean) zzbgr.zza.zze()).booleanValue()) {
            listenableFutureZze = zzgft.zze(zzgft.zzm(zzgfk.zzu(this.zzb.zzb().zze(this.zza.zza())), new zzfed(this), this.zzc), zzebh.class, new zzfec(this), this.zzc);
        } else {
            zzfef zzfefVar2 = new zzfef(null, zze(), null);
            this.zzd = zzfefVar2;
            listenableFutureZze = zzgft.zzh(zzfefVar2);
        }
        return zzgft.zzm(listenableFutureZze, new zzfxu() { // from class: com.google.android.gms.internal.ads.zzfeb
            @Override // com.google.android.gms.internal.ads.zzfxu
            public final Object apply(Object obj) {
                return (zzfef) obj;
            }
        }, this.zzc);
    }
}
