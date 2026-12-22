package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgov extends zzghx {
    private final zzgqm zza;

    public zzgov(zzgqm zzgqmVar) {
        this.zza = zzgqmVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgov)) {
            return false;
        }
        zzgqm zzgqmVar = ((zzgov) obj).zza;
        return this.zza.zzc().zzg().equals(zzgqmVar.zzc().zzg()) && this.zza.zzc().zzi().equals(zzgqmVar.zzc().zzi()) && this.zza.zzc().zzh().equals(zzgqmVar.zzc().zzh());
    }

    public final int hashCode() {
        zzgqm zzgqmVar = this.zza;
        return Objects.hash(zzgqmVar.zzc(), zzgqmVar.zzd());
    }

    public final String toString() {
        String str;
        Object[] objArr = new Object[2];
        objArr[0] = this.zza.zzc().zzi();
        zzgxn zzgxnVarZzg = this.zza.zzc().zzg();
        zzgxn zzgxnVar = zzgxn.UNKNOWN_PREFIX;
        int iOrdinal = zzgxnVarZzg.ordinal();
        if (iOrdinal == 1) {
            str = "TINK";
        } else if (iOrdinal == 2) {
            str = "LEGACY";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        objArr[1] = str;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", objArr);
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        return this.zza.zzc().zzg() != zzgxn.RAW;
    }

    public final zzgqm zzb() {
        return this.zza;
    }
}
