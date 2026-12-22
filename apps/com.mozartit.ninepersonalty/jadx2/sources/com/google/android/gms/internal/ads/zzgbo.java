package com.google.android.gms.internal.ads;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgbo extends zzgdh {
    final /* synthetic */ zzgbp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgbo(zzgbp zzgbpVar, ListIterator listIterator) {
        super(listIterator);
        this.zza = zzgbpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdg
    final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}
