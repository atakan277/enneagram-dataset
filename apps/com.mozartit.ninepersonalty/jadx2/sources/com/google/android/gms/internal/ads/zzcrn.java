package com.google.android.gms.internal.ads;

import com.facebook.internal.NativeProtocol;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcrn {
    private final zzdvc zza;
    private final zzfhf zzb;

    zzcrn(zzdvc zzdvcVar, zzfhf zzfhfVar) {
        this.zza = zzdvcVar;
        this.zzb = zzfhfVar;
    }

    public final void zza(long j, int i) {
        String str;
        zzdvb zzdvbVarZza = this.zza.zza();
        zzdvbVarZza.zzd(this.zzb.zzb.zzb);
        zzdvbVarZza.zzb(NativeProtocol.WEB_DIALOG_ACTION, "ad_closed");
        zzdvbVarZza.zzb("show_time", String.valueOf(j));
        zzdvbVarZza.zzb("ad_format", "app_open_ad");
        int i2 = i - 1;
        if (i2 == 0) {
            str = "h";
        } else if (i2 == 1) {
            str = "bb";
        } else if (i2 == 2) {
            str = "cc";
        } else if (i2 != 3) {
            str = i2 != 4 ? "u" : "ac";
        } else {
            str = "cb";
        }
        zzdvbVarZza.zzb("acr", str);
        zzdvbVarZza.zzf();
    }
}
