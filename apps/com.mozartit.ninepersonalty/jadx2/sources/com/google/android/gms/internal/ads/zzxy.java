package com.google.android.gms.internal.ads;

import com.mozartit.ninepersonalty.AllConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzxy extends zzya {
    private final zzzu zzd;
    private final zzgbc zze;
    private final zzer zzf;

    protected zzxy(zzde zzdeVar, int[] iArr, int i, zzzu zzzuVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, zzer zzerVar) {
        super(zzdeVar, iArr, 0);
        this.zzd = zzzuVar;
        this.zze = zzgbc.zzk(list);
        this.zzf = zzerVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ zzgbc zzf(zzzf[] zzzfVarArr) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        char c = 0;
        int i3 = 0;
        while (true) {
            i = 2;
            i2 = 1;
            if (i3 >= 2) {
                break;
            }
            zzzf zzzfVar = zzzfVarArr[i3];
            if (zzzfVar == null || zzzfVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                zzgaz zzgazVar = new zzgaz();
                zzgazVar.zzf(new zzxw(0L, 0L));
                arrayList.add(zzgazVar);
            }
            i3++;
        }
        long[][] jArr = new long[2][];
        for (int i4 = 0; i4 < 2; i4++) {
            zzzf zzzfVar2 = zzzfVarArr[i4];
            if (zzzfVar2 == null) {
                jArr[i4] = new long[0];
            } else {
                jArr[i4] = new long[zzzfVar2.zzb.length];
                int i5 = 0;
                while (true) {
                    int[] iArr = zzzfVar2.zzb;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    long j = zzzfVar2.zza.zzb(iArr[i5]).zzj;
                    long[] jArr2 = jArr[i4];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i5] = j;
                    i5++;
                }
                Arrays.sort(jArr[i4]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr3 = new long[2];
        for (int i6 = 0; i6 < 2; i6++) {
            long[] jArr4 = jArr[i6];
            jArr3[i6] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        zzg(arrayList, jArr3);
        zzgbn zzgbnVarZza = zzgci.zzc(zzgcn.zzc()).zzb(2).zza();
        int i7 = 0;
        while (i7 < i) {
            int length = jArr[i7].length;
            if (length > i2) {
                double[] dArr = new double[length];
                int i8 = 0;
                while (true) {
                    long[] jArr5 = jArr[i7];
                    int length2 = jArr5.length;
                    double dLog = AllConstants.default_current_player_level_progress;
                    if (i8 >= length2) {
                        break;
                    }
                    long j2 = jArr5[i8];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i8] = dLog;
                    i8++;
                }
                int i9 = length - 1;
                double d = dArr[i9] - dArr[c];
                int i10 = 0;
                while (i10 < i9) {
                    double d2 = dArr[i10];
                    i10++;
                    zzgbnVarZza.zzq(Double.valueOf(d == AllConstants.default_current_player_level_progress ? 1.0d : (((d2 + dArr[i10]) * 0.5d) - dArr[c]) / d), Integer.valueOf(i7));
                    c = 0;
                }
            }
            i7++;
            c = 0;
            i = 2;
            i2 = 1;
        }
        zzgbc zzgbcVarZzk = zzgbc.zzk(zzgbnVarZza.zzr());
        for (int i11 = 0; i11 < zzgbcVarZzk.size(); i11++) {
            int iIntValue = ((Integer) zzgbcVarZzk.get(i11)).intValue();
            int i12 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i12;
            jArr3[iIntValue] = jArr[iIntValue][i12];
            zzg(arrayList, jArr3);
        }
        for (int i13 = 0; i13 < 2; i13++) {
            if (arrayList.get(i13) != null) {
                long j3 = jArr3[i13];
                jArr3[i13] = j3 + j3;
            }
        }
        zzg(arrayList, jArr3);
        zzgaz zzgazVar2 = new zzgaz();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            zzgaz zzgazVar3 = (zzgaz) arrayList.get(i14);
            zzgazVar2.zzf(zzgazVar3 == null ? zzgbc.zzm() : zzgazVar3.zzi());
        }
        return zzgazVar2.zzi();
    }

    private static void zzg(List list, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzgaz zzgazVar = (zzgaz) list.get(i2);
            if (zzgazVar != null) {
                zzgazVar.zzf(new zzxw(j, jArr[i2]));
            }
        }
    }
}
