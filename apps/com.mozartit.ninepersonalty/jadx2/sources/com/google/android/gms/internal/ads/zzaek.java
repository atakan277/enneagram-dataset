package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaek {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final float zzh;
    public final String zzi;

    private zzaek(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, String str) {
        this.zza = list;
        this.zzb = i;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = f;
        this.zzi = str;
    }

    public static zzaek zza(zzfu zzfuVar) throws zzch {
        try {
            zzfuVar.zzL(21);
            int iZzm = zzfuVar.zzm() & 3;
            int iZzm2 = zzfuVar.zzm();
            int iZzd = zzfuVar.zzd();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < iZzm2; i3++) {
                zzfuVar.zzL(1);
                int iZzq = zzfuVar.zzq();
                for (int i4 = 0; i4 < iZzq; i4++) {
                    int iZzq2 = zzfuVar.zzq();
                    i2 += iZzq2 + 4;
                    zzfuVar.zzL(iZzq2);
                }
            }
            zzfuVar.zzK(iZzd);
            byte[] bArr = new byte[i2];
            String strZzb = null;
            int i5 = 0;
            int i6 = 0;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            float f = 1.0f;
            while (i5 < iZzm2) {
                int iZzm3 = zzfuVar.zzm() & 63;
                int iZzq3 = zzfuVar.zzq();
                int i14 = 0;
                while (i14 < iZzq3) {
                    int iZzq4 = zzfuVar.zzq();
                    int i15 = iZzm2;
                    System.arraycopy(zzgr.zza, i, bArr, i6, 4);
                    int i16 = i6 + 4;
                    System.arraycopy(zzfuVar.zzM(), zzfuVar.zzd(), bArr, i16, iZzq4);
                    int i17 = i16 + iZzq4;
                    if (iZzm3 == 33 && i14 == 0) {
                        zzgo zzgoVarZzc = zzgr.zzc(bArr, i16 + 2, i17);
                        i7 = zzgoVarZzc.zzi;
                        i8 = zzgoVarZzc.zzj;
                        i9 = zzgoVarZzc.zze + 8;
                        i10 = zzgoVarZzc.zzf + 8;
                        int i18 = zzgoVarZzc.zzl;
                        int i19 = zzgoVarZzc.zzm;
                        int i20 = zzgoVarZzc.zzn;
                        float f2 = zzgoVarZzc.zzk;
                        strZzb = zzes.zzb(zzgoVarZzc.zza, zzgoVarZzc.zzb, zzgoVarZzc.zzc, zzgoVarZzc.zzd, zzgoVarZzc.zzg, zzgoVarZzc.zzh);
                        f = f2;
                        i11 = i18;
                        i13 = i20;
                        i12 = i19;
                        i14 = 0;
                    }
                    zzfuVar.zzL(iZzq4);
                    i14++;
                    iZzm2 = i15;
                    i6 = i17;
                    iZzm3 = iZzm3;
                    iZzq3 = iZzq3;
                    i = 0;
                }
                i5++;
                i = 0;
            }
            return new zzaek(i2 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iZzm + 1, i7, i8, i9, i10, i11, i12, i13, f, strZzb);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzch.zza("Error parsing HEVC config", e);
        }
    }
}
