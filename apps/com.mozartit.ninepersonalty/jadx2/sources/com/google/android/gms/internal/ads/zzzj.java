package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzzj extends zzzm {
    private zzzi zza;

    protected abstract Pair zzd(zzzi zzziVar, int[][][] iArr, int[] iArr2, zzvo zzvoVar, zzdc zzdcVar) throws zzjh;

    @Override // com.google.android.gms.internal.ads.zzzm
    public final zzzn zzp(zzmp[] zzmpVarArr, zzxr zzxrVar, zzvo zzvoVar, zzdc zzdcVar) throws zzjh {
        boolean z;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzde[][] zzdeVarArr = new zzde[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i = 0; i < 3; i++) {
            int i2 = zzxrVar.zzc;
            zzdeVarArr[i] = new zzde[i2];
            iArr3[i] = new int[i2][];
        }
        int i3 = 2;
        int[] iArr4 = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            iArr4[i4] = zzmpVarArr[i4].zze();
        }
        int i5 = 0;
        while (i5 < zzxrVar.zzc) {
            zzde zzdeVarZzb = zzxrVar.zzb(i5);
            int i6 = zzdeVarZzb.zzd;
            int i7 = 0;
            int i8 = 2;
            int i9 = 0;
            boolean z2 = true;
            while (i7 < i3) {
                zzmp zzmpVar = zzmpVarArr[i7];
                int iMax = 0;
                for (int i10 = 0; i10 < zzdeVarZzb.zzb; i10++) {
                    iMax = Math.max(iMax, zzmpVar.zzY(zzdeVarZzb.zzb(i10)) & 7);
                }
                boolean z3 = iArr2[i7] == 0;
                if (iMax > i9) {
                    z2 = z3;
                    i8 = i7;
                    i9 = iMax;
                } else if (iMax == i9 && i6 == 5 && !z2 && z3) {
                    i8 = i7;
                    i9 = iMax;
                    z2 = true;
                }
                i7++;
                i3 = 2;
            }
            if (i8 == i3) {
                iArr = new int[zzdeVarZzb.zzb];
            } else {
                zzmp zzmpVar2 = zzmpVarArr[i8];
                int[] iArr5 = new int[zzdeVarZzb.zzb];
                for (int i11 = 0; i11 < zzdeVarZzb.zzb; i11++) {
                    iArr5[i11] = zzmpVar2.zzY(zzdeVarZzb.zzb(i11));
                }
                iArr = iArr5;
            }
            int i12 = iArr2[i8];
            zzdeVarArr[i8][i12] = zzdeVarZzb;
            iArr3[i8][i12] = iArr;
            iArr2[i8] = i12 + 1;
            i5++;
            i3 = 2;
        }
        zzxr[] zzxrVarArr = new zzxr[2];
        String[] strArr = new String[2];
        int[] iArr6 = new int[2];
        int i13 = 0;
        for (int i14 = 2; i13 < i14; i14 = 2) {
            int i15 = iArr2[i13];
            zzxrVarArr[i13] = new zzxr((zzde[]) zzgd.zzP(zzdeVarArr[i13], i15));
            iArr3[i13] = (int[][]) zzgd.zzP(iArr3[i13], i15);
            strArr[i13] = zzmpVarArr[i13].zzU();
            iArr6[i13] = zzmpVarArr[i13].zzb();
            i13++;
        }
        zzzi zzziVar = new zzzi(strArr, iArr6, zzxrVarArr, iArr4, iArr3, new zzxr((zzde[]) zzgd.zzP(zzdeVarArr[2], iArr2[2])));
        Pair pairZzd = zzd(zzziVar, iArr3, iArr4, zzvoVar, zzdcVar);
        zzzk[] zzzkVarArr = (zzzk[]) pairZzd.second;
        List[] listArr = new List[zzzkVarArr.length];
        for (int i16 = 0; i16 < zzzkVarArr.length; i16++) {
            zzzk zzzkVar = zzzkVarArr[i16];
            listArr[i16] = zzzkVar != null ? zzgbc.zzn(zzzkVar) : zzgbc.zzm();
        }
        zzgaz zzgazVar = new zzgaz();
        for (int i17 = 0; i17 < 2; i17++) {
            zzxr zzxrVarZzd = zzziVar.zzd(i17);
            List list = listArr[i17];
            for (int i18 = 0; i18 < zzxrVarZzd.zzc; i18++) {
                zzde zzdeVarZzb2 = zzxrVarZzd.zzb(i18);
                boolean z4 = zzziVar.zza(i17, i18, false) != 0;
                int i19 = zzdeVarZzb2.zzb;
                int[] iArr7 = new int[i19];
                boolean[] zArr = new boolean[i19];
                for (int i20 = 0; i20 < zzdeVarZzb2.zzb; i20++) {
                    iArr7[i20] = zzziVar.zzb(i17, i18, i20) & 7;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= list.size()) {
                            z = false;
                            break;
                        }
                        zzzk zzzkVar2 = (zzzk) list.get(i21);
                        if (zzzkVar2.zze().equals(zzdeVarZzb2) && zzzkVar2.zzb(i20) != -1) {
                            z = true;
                            break;
                        }
                        i21++;
                    }
                    zArr[i20] = z;
                }
                zzgazVar.zzf(new zzdo(zzdeVarZzb2, z4, iArr7, zArr));
            }
        }
        zzxr zzxrVarZze = zzziVar.zze();
        for (int i22 = 0; i22 < zzxrVarZze.zzc; i22++) {
            zzde zzdeVarZzb3 = zzxrVarZze.zzb(i22);
            int[] iArr8 = new int[zzdeVarZzb3.zzb];
            Arrays.fill(iArr8, 0);
            zzgazVar.zzf(new zzdo(zzdeVarZzb3, false, iArr8, new boolean[zzdeVarZzb3.zzb]));
        }
        return new zzzn((zzmq[]) pairZzd.first, (zzzg[]) pairZzd.second, new zzdp(zzgazVar.zzi()), zzziVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzq(Object obj) {
        this.zza = (zzzi) obj;
    }
}
