package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzghv {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzghu zza(String str) throws GeneralSecurityException {
        for (zzghu zzghuVar : zza) {
            if (zzghuVar.zza()) {
                return zzghuVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
