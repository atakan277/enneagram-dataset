package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzacq {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzacp zza(byte[] bArr) throws zzch {
        return zzb(new zzft(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        if (r11 != 3) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzacp zzb(com.google.android.gms.internal.ads.zzft r11, boolean r12) throws com.google.android.gms.internal.ads.zzch {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacq.zzb(com.google.android.gms.internal.ads.zzft, boolean):com.google.android.gms.internal.ads.zzacp");
    }

    private static int zzc(zzft zzftVar) {
        int iZzd = zzftVar.zzd(5);
        return iZzd == 31 ? zzftVar.zzd(6) + 32 : iZzd;
    }

    private static int zzd(zzft zzftVar) throws zzch {
        int iZzd = zzftVar.zzd(4);
        if (iZzd == 15) {
            if (zzftVar.zza() >= 24) {
                return zzftVar.zzd(24);
            }
            throw zzch.zza("AAC header insufficient data", null);
        }
        if (iZzd < 13) {
            return zzb[iZzd];
        }
        throw zzch.zza("AAC header wrong Sampling Frequency Index", null);
    }
}
