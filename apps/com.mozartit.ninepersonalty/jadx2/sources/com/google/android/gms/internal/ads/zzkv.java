package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkv implements zzlu {
    private final Object zza;
    private final zzvq zzb;
    private zzdc zzc;

    public zzkv(Object obj, zzvj zzvjVar) {
        this.zza = obj;
        this.zzb = zzvjVar;
        this.zzc = zzvjVar.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final zzdc zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final Object zzb() {
        return this.zza;
    }

    public final void zzc(zzdc zzdcVar) {
        this.zzc = zzdcVar;
    }
}
