package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbew {
    public static boolean zza(zzbfe zzbfeVar, zzbfb zzbfbVar, String... strArr) {
        if (zzbfbVar == null) {
            return false;
        }
        zzbfeVar.zze(zzbfbVar, com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime(), strArr);
        return true;
    }
}
