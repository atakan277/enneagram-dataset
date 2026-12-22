package com.google.android.gms.internal.ads;

import androidx.work.WorkRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbgx {
    public static final zzbfv zza = zzbfv.zzb("gads:ad_loader:timeout_ms", 60000);
    public static final zzbfv zzb = zzbfv.zzb("gads:rendering:timeout_ms", 60000);
    public static final zzbfv zzc = zzbfv.zzb("gads:resolve_future:default_timeout_ms", WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
}
