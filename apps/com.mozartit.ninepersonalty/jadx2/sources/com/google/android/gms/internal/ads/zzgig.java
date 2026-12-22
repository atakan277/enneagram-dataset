package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgig {

    @Deprecated
    static final zzgxq zza;

    @Deprecated
    static final zzgxq zzb;

    @Deprecated
    static final zzgxq zzc;

    static {
        zzgxq zzgxqVarZzc = zzgxq.zzc();
        zza = zzgxqVarZzc;
        zzb = zzgxqVarZzc;
        zzc = zzgxqVarZzc;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzgim.zzd();
        zzgsh.zza();
        zzgiu.zza(true);
        zzgju.zza(true);
        if (zzgod.zzb()) {
            return;
        }
        zzgjh.zza(true);
        zzgkh.zza(true);
        zzgkq.zza(true);
        zzgkv.zza(true);
        zzgkz.zza(true);
        zzgmf.zza(true);
    }
}
