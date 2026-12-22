package com.google.android.gms.internal.ads;

import androidx.core.view.PointerIconCompat;
import com.google.common.primitives.SignedBytes;
import com.mozartit.ninepersonalty.AllConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzacw {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, AllConstants.ScreenHeight, 1601, 1600, PointerIconCompat.TYPE_CONTEXT_MENU, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    public static zzacv zza(zzft zzftVar) {
        int i;
        int i2;
        int iZzd;
        int iZzd2 = zzftVar.zzd(16);
        int iZzd3 = zzftVar.zzd(16);
        if (iZzd3 == 65535) {
            iZzd3 = zzftVar.zzd(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iZzd3 + i;
        if (iZzd2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iZzd4 = zzftVar.zzd(2);
        if (iZzd4 == 3) {
            int i5 = 0;
            while (true) {
                iZzd = i5 + zzftVar.zzd(2);
                if (!zzftVar.zzo()) {
                    break;
                }
                i5 = (iZzd + 1) << 2;
            }
            iZzd4 = iZzd + 3;
        }
        int i6 = iZzd4;
        int iZzd5 = zzftVar.zzd(10);
        if (zzftVar.zzo() && zzftVar.zzd(3) > 0) {
            zzftVar.zzm(2);
        }
        int i7 = true != zzftVar.zzo() ? 44100 : 48000;
        int iZzd6 = zzftVar.zzd(4);
        if (i7 == 44100 && iZzd6 == 13) {
            i2 = zzb[13];
        } else if (i7 != 48000 || iZzd6 >= 14) {
            i2 = 0;
        } else {
            int i8 = zzb[iZzd6];
            int i9 = iZzd5 % 5;
            if (i9 == 1) {
                if (iZzd6 != 3 || iZzd6 == 8) {
                    i8++;
                }
            } else if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 == 4 && (iZzd6 == 3 || iZzd6 == 8 || iZzd6 == 11)) {
                        i8++;
                    }
                } else if (iZzd6 != 3) {
                    i8++;
                } else {
                    i8++;
                }
            } else if (iZzd6 == 8 || iZzd6 == 11) {
                i8++;
            }
            i2 = i8;
        }
        return new zzacv(i6, 2, i7, i4, i2, null);
    }

    public static void zzb(int i, zzfu zzfuVar) {
        zzfuVar.zzH(7);
        byte[] bArrZzM = zzfuVar.zzM();
        bArrZzM[0] = -84;
        bArrZzM[1] = SignedBytes.MAX_POWER_OF_TWO;
        bArrZzM[2] = -1;
        bArrZzM[3] = -1;
        bArrZzM[4] = (byte) ((i >> 16) & 255);
        bArrZzM[5] = (byte) ((i >> 8) & 255);
        bArrZzM[6] = (byte) (i & 255);
    }
}
