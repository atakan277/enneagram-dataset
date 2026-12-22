package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcyt {
    private Context zza;
    private zzfho zzb;
    private Bundle zzc;
    private zzfhg zzd;
    private zzcyn zze;
    private zzehq zzf;

    public final zzcyt zzd(zzehq zzehqVar) {
        this.zzf = zzehqVar;
        return this;
    }

    public final zzcyt zze(Context context) {
        this.zza = context;
        return this;
    }

    public final zzcyt zzf(Bundle bundle) {
        this.zzc = bundle;
        return this;
    }

    public final zzcyt zzg(zzcyn zzcynVar) {
        this.zze = zzcynVar;
        return this;
    }

    public final zzcyt zzh(zzfhg zzfhgVar) {
        this.zzd = zzfhgVar;
        return this;
    }

    public final zzcyt zzi(zzfho zzfhoVar) {
        this.zzb = zzfhoVar;
        return this;
    }

    public final zzcyv zzj() {
        return new zzcyv(this, null);
    }
}
