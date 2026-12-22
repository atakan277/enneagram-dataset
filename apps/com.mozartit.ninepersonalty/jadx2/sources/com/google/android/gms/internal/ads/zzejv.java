package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzejv extends zzbsu {
    private final zzeho zza;

    @Override // com.google.android.gms.internal.ads.zzbsv
    public final void zze(String str) throws RemoteException {
        ((zzejh) this.zza.zzc).zzi(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbsv
    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        ((zzejh) this.zza.zzc).zzh(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbsv
    public final void zzg() throws RemoteException {
        ((zzejh) this.zza.zzc).zzo();
    }
}
