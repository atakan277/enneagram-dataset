package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfed implements zzfxu {
    final /* synthetic */ zzfeg zza;

    zzfed(zzfeg zzfegVar) {
        this.zza = zzfegVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzbxu zzbxuVar = (zzbxu) obj;
        this.zza.zzd = new zzfef(zzbxuVar, new zzfjo(zzbxuVar.zzj), null);
        return this.zza.zzd;
    }
}
