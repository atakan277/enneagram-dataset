package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzcfc extends zzasn {
    static final zzcfc zzb = new zzcfc();

    zzcfc() {
    }

    @Override // com.google.android.gms.internal.ads.zzasn
    public final zzasr zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzast();
        }
        return "mvhd".equals(str) ? new zzasu() : new zzasv(str);
    }
}
