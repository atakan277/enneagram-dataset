package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfbh {
    public static zzexw zza(zzfal zzfalVar, zzevw zzevwVar, ScheduledExecutorService scheduledExecutorService, int i) {
        zzexw zzexwVar = zzfalVar;
        if (i == 0) {
            zzexwVar = zzevwVar;
        }
        return new zzewe(zzexwVar, 0L, scheduledExecutorService);
    }

    public static zzexw zzb(zzfav zzfavVar, ScheduledExecutorService scheduledExecutorService) {
        return new zzewe(zzfavVar, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzee)).longValue(), scheduledExecutorService);
    }

    public static zzexw zzc(zzfbq zzfbqVar, ScheduledExecutorService scheduledExecutorService) {
        return new zzewe(zzfbqVar, 0L, scheduledExecutorService);
    }
}
