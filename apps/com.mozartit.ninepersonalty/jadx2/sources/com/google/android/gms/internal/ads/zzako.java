package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzako {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static zzaex zza(zzadv zzadvVar) throws IOException {
        return zzc(zzadvVar, true, false);
    }

    public static zzaex zzb(zzadv zzadvVar, boolean z) throws IOException {
        return zzc(zzadvVar, false, z);
    }

    private static zzaex zzc(zzadv zzadvVar, boolean z, boolean z2) throws IOException {
        long jZzt;
        int i;
        int[] iArr;
        long jZzd = zzadvVar.zzd();
        long j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j2 = -1;
        if (jZzd != -1 && jZzd <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j = jZzd;
        }
        zzfu zzfuVar = new zzfu(64);
        int i2 = (int) j;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < i2) {
            zzfuVar.zzH(8);
            if (!zzadvVar.zzm(zzfuVar.zzM(), i3, 8, true)) {
                break;
            }
            long jZzu = zzfuVar.zzu();
            int iZzg = zzfuVar.zzg();
            if (jZzu == 1) {
                zzadvVar.zzh(zzfuVar.zzM(), 8, 8);
                i = 16;
                zzfuVar.zzJ(16);
                jZzt = zzfuVar.zzt();
            } else {
                if (jZzu == 0) {
                    long jZzd2 = zzadvVar.zzd();
                    if (jZzd2 != j2) {
                        jZzu = (jZzd2 - zzadvVar.zze()) + 8;
                    }
                }
                jZzt = jZzu;
                i = 8;
            }
            long j3 = i;
            if (jZzt < j3) {
                return new zzajx(iZzg, jZzt, i);
            }
            i4 += i;
            if (iZzg == 1836019574) {
                i2 += (int) jZzt;
                if (jZzd != -1 && i2 > jZzd) {
                    i2 = (int) jZzd;
                }
                i3 = 0;
            } else {
                if (iZzg == 1836019558 || iZzg == 1836475768) {
                    i3 = 1;
                    break;
                }
                z3 |= !(iZzg != 1835295092);
                long j4 = jZzd;
                int i5 = i2;
                if ((((long) i4) + jZzt) - j3 >= i5) {
                    i3 = 0;
                    break;
                }
                int i6 = (int) (jZzt - j3);
                i4 += i6;
                if (iZzg != 1718909296) {
                    i3 = 0;
                    if (i6 != 0) {
                        zzadvVar.zzg(i6);
                    }
                } else {
                    if (i6 < 8) {
                        return new zzajx(1718909296, i6, 8);
                    }
                    zzfuVar.zzH(i6);
                    i3 = 0;
                    zzadvVar.zzh(zzfuVar.zzM(), 0, i6);
                    int iZzg2 = zzfuVar.zzg();
                    boolean zZzd = zzd(iZzg2, z2) | z3;
                    zzfuVar.zzL(4);
                    int iZzb = zzfuVar.zzb() / 4;
                    if (zZzd || iZzb <= 0) {
                        iArr = null;
                    } else {
                        iArr = new int[iZzb];
                        for (int i7 = 0; i7 < iZzb; i7++) {
                            int iZzg3 = zzfuVar.zzg();
                            iArr[i7] = iZzg3;
                            if (zzd(iZzg3, z2)) {
                                zZzd = true;
                                break;
                            }
                        }
                    }
                    if (!zZzd) {
                        return new zzakt(iZzg2, iArr);
                    }
                    z3 = zZzd;
                }
                i2 = i5;
                jZzd = j4;
            }
            j2 = -1;
        }
        if (!z3) {
            return zzakk.zza;
        }
        if (z != i3) {
            return i3 != 0 ? zzake.zza : zzake.zzb;
        }
        return null;
    }

    private static boolean zzd(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579) {
            if (z) {
                return true;
            }
            i = 1751476579;
        }
        int[] iArr = zza;
        for (int i2 = 0; i2 < 29; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }
}
