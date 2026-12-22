package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzalk extends zzali {
    private zzalj zza;
    private int zzb;
    private boolean zzc;
    private zzaff zzd;
    private zzafd zze;

    zzalk() {
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final long zza(zzfu zzfuVar) {
        if ((zzfuVar.zzM()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzfuVar.zzM()[0];
        zzalj zzaljVar = this.zza;
        zzeq.zzb(zzaljVar);
        int i = !zzaljVar.zzd[(b >> 1) & (255 >>> (8 - zzaljVar.zze))].zza ? zzaljVar.zza.zze : zzaljVar.zza.zzf;
        int i2 = this.zzc ? (this.zzb + i) / 4 : 0;
        if (zzfuVar.zzc() < zzfuVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzfuVar.zzM(), zzfuVar.zze() + 4);
            zzfuVar.zzI(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzfuVar.zzJ(zzfuVar.zze() + 4);
        }
        long j = i2;
        byte[] bArrZzM = zzfuVar.zzM();
        bArrZzM[zzfuVar.zze() - 4] = (byte) (j & 255);
        bArrZzM[zzfuVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzM[zzfuVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzM[zzfuVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzb(boolean z) {
        super.zzb(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzi(long j) {
        super.zzi(j);
        this.zzc = j != 0;
        zzaff zzaffVar = this.zzd;
        this.zzb = zzaffVar != null ? zzaffVar.zze : 0;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03bf  */
    @Override // com.google.android.gms.internal.ads.zzali
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected final boolean zzc(zzfu zzfuVar, long j, zzalf zzalfVar) throws IOException {
        zzalj zzaljVar;
        int i;
        int iZzb;
        int i2;
        int i3;
        if (this.zza != null) {
            zzalfVar.zza.getClass();
            return false;
        }
        zzaff zzaffVar = this.zzd;
        int i4 = 4;
        if (zzaffVar != null) {
            zzafd zzafdVar = this.zze;
            if (zzafdVar == null) {
                this.zze = zzafg.zzc(zzfuVar, true, true);
            } else {
                byte[] bArr = new byte[zzfuVar.zze()];
                System.arraycopy(zzfuVar.zzM(), 0, bArr, 0, zzfuVar.zze());
                int i5 = zzaffVar.zza;
                int i6 = 5;
                zzafg.zzd(5, zzfuVar, false);
                int iZzm = zzfuVar.zzm() + 1;
                zzafc zzafcVar = new zzafc(zzfuVar.zzM());
                zzafcVar.zzc(zzfuVar.zzd() * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    if (i7 >= iZzm) {
                        zzaff zzaffVar2 = zzaffVar;
                        int i10 = 6;
                        int iZzb2 = zzafcVar.zzb(6) + 1;
                        for (int i11 = 0; i11 < iZzb2; i11++) {
                            if (zzafcVar.zzb(16) != 0) {
                                throw zzch.zza("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i12 = 1;
                        int iZzb3 = zzafcVar.zzb(6) + 1;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 >= iZzb3) {
                                int i15 = 1;
                                int iZzb4 = zzafcVar.zzb(i10) + 1;
                                int i16 = 0;
                                while (i16 < iZzb4) {
                                    if (zzafcVar.zzb(16) > 2) {
                                        throw zzch.zza("residueType greater than 2 is not decodable", null);
                                    }
                                    zzafcVar.zzc(24);
                                    zzafcVar.zzc(24);
                                    zzafcVar.zzc(24);
                                    int iZzb5 = zzafcVar.zzb(i10) + i15;
                                    int i17 = 8;
                                    zzafcVar.zzc(8);
                                    int[] iArr = new int[iZzb5];
                                    for (int i18 = 0; i18 < iZzb5; i18++) {
                                        iArr[i18] = ((zzafcVar.zzd() ? zzafcVar.zzb(5) : 0) * 8) + zzafcVar.zzb(3);
                                    }
                                    int i19 = 0;
                                    while (i19 < iZzb5) {
                                        int i20 = 0;
                                        while (i20 < i17) {
                                            if ((iArr[i19] & (1 << i20)) != 0) {
                                                zzafcVar.zzc(i17);
                                            }
                                            i20++;
                                            i17 = 8;
                                        }
                                        i19++;
                                        i17 = 8;
                                    }
                                    i16++;
                                    i10 = 6;
                                    i15 = 1;
                                }
                                int iZzb6 = zzafcVar.zzb(i10) + 1;
                                for (int i21 = 0; i21 < iZzb6; i21++) {
                                    int iZzb7 = zzafcVar.zzb(16);
                                    if (iZzb7 != 0) {
                                        zzfk.zzc("VorbisUtil", "mapping type other than 0 not supported: " + iZzb7);
                                    } else {
                                        if (zzafcVar.zzd()) {
                                            i = 1;
                                            iZzb = zzafcVar.zzb(4) + 1;
                                        } else {
                                            i = 1;
                                            iZzb = 1;
                                        }
                                        if (zzafcVar.zzd()) {
                                            int iZzb8 = zzafcVar.zzb(8) + i;
                                            for (int i22 = 0; i22 < iZzb8; i22++) {
                                                int i23 = i5 - 1;
                                                zzafcVar.zzc(zzafg.zza(i23));
                                                zzafcVar.zzc(zzafg.zza(i23));
                                            }
                                        }
                                        if (zzafcVar.zzb(2) != 0) {
                                            throw zzch.zza("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i24 = 0; i24 < i5; i24++) {
                                                zzafcVar.zzc(4);
                                            }
                                        }
                                        for (int i25 = 0; i25 < iZzb; i25++) {
                                            zzafcVar.zzc(8);
                                            zzafcVar.zzc(8);
                                            zzafcVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb9 = zzafcVar.zzb(6) + 1;
                                zzafe[] zzafeVarArr = new zzafe[iZzb9];
                                for (int i26 = 0; i26 < iZzb9; i26++) {
                                    zzafeVarArr[i26] = new zzafe(zzafcVar.zzd(), zzafcVar.zzb(16), zzafcVar.zzb(16), zzafcVar.zzb(8));
                                }
                                if (!zzafcVar.zzd()) {
                                    throw zzch.zza("framing bit after modes not set as expected", null);
                                }
                                zzaljVar = new zzalj(zzaffVar2, zzafdVar, bArr, zzafeVarArr, zzafg.zza(iZzb9 - 1));
                                break;
                            }
                            int iZzb10 = zzafcVar.zzb(i9);
                            if (iZzb10 == 0) {
                                i2 = iZzb3;
                                int i27 = 8;
                                zzafcVar.zzc(8);
                                zzafcVar.zzc(16);
                                zzafcVar.zzc(16);
                                zzafcVar.zzc(6);
                                zzafcVar.zzc(8);
                                int iZzb11 = zzafcVar.zzb(4) + 1;
                                int i28 = 0;
                                while (i28 < iZzb11) {
                                    zzafcVar.zzc(i27);
                                    i28++;
                                    i27 = 8;
                                }
                            } else {
                                if (iZzb10 != i12) {
                                    throw zzch.zza("floor type greater than 1 not decodable: " + iZzb10, null);
                                }
                                int iZzb12 = zzafcVar.zzb(i6);
                                int[] iArr2 = new int[iZzb12];
                                int i29 = -1;
                                for (int i30 = 0; i30 < iZzb12; i30++) {
                                    int iZzb13 = zzafcVar.zzb(4);
                                    iArr2[i30] = iZzb13;
                                    if (iZzb13 > i29) {
                                        i29 = iZzb13;
                                    }
                                }
                                int i31 = i29 + 1;
                                int[] iArr3 = new int[i31];
                                int i32 = 0;
                                while (i32 < i31) {
                                    iArr3[i32] = zzafcVar.zzb(i14) + 1;
                                    int iZzb14 = zzafcVar.zzb(i8);
                                    if (iZzb14 > 0) {
                                        i3 = 8;
                                        zzafcVar.zzc(8);
                                    } else {
                                        i3 = 8;
                                    }
                                    int i33 = iZzb3;
                                    int i34 = 0;
                                    for (int i35 = 1; i34 < (i35 << iZzb14); i35 = 1) {
                                        zzafcVar.zzc(i3);
                                        i34++;
                                        i3 = 8;
                                    }
                                    i32++;
                                    iZzb3 = i33;
                                    i8 = 2;
                                    i14 = 3;
                                }
                                i2 = iZzb3;
                                zzafcVar.zzc(2);
                                int iZzb15 = zzafcVar.zzb(4);
                                int i36 = 0;
                                int i37 = 0;
                                for (int i38 = 0; i38 < iZzb12; i38++) {
                                    i36 += iArr3[iArr2[i38]];
                                    while (i37 < i36) {
                                        zzafcVar.zzc(iZzb15);
                                        i37++;
                                    }
                                }
                            }
                            i13++;
                            iZzb3 = i2;
                            i10 = 6;
                            i9 = 16;
                            i8 = 2;
                            i12 = 1;
                            i6 = 5;
                        }
                    } else {
                        if (zzafcVar.zzb(24) != 5653314) {
                            throw zzch.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzafcVar.zza(), null);
                        }
                        int iZzb16 = zzafcVar.zzb(16);
                        int iZzb17 = zzafcVar.zzb(24);
                        if (zzafcVar.zzd()) {
                            zzafcVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzafcVar.zzb(zzafg.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZzd = zzafcVar.zzd();
                            for (int i39 = 0; i39 < iZzb17; i39++) {
                                if (!zZzd) {
                                    zzafcVar.zzc(5);
                                } else if (zzafcVar.zzd()) {
                                    zzafcVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzafcVar.zzb(i4);
                        if (iZzb19 > 2) {
                            throw zzch.zza("lookup type greater than 2 not decodable: " + iZzb19, null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzaffVar = zzaffVar;
                            }
                            i7++;
                            zzaffVar = zzaffVar;
                            i4 = 4;
                        } else {
                            i8 = iZzb19;
                        }
                        zzafcVar.zzc(32);
                        zzafcVar.zzc(32);
                        int iZzb20 = zzafcVar.zzb(i4) + 1;
                        zzafcVar.zzc(1);
                        zzafcVar.zzc((int) ((i8 == 1 ? iZzb16 != 0 ? (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16))) : 0L : ((long) iZzb16) * ((long) iZzb17)) * ((long) iZzb20)));
                        i7++;
                        zzaffVar = zzaffVar;
                        i4 = 4;
                    }
                }
            }
            this.zza = zzaljVar;
            if (zzaljVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzaff zzaffVar3 = zzaljVar.zza;
            arrayList.add(zzaffVar3.zzg);
            arrayList.add(zzaljVar.zzc);
            zzcd zzcdVarZzb = zzafg.zzb(zzgbc.zzl(zzaljVar.zzb.zzb));
            zzal zzalVar = new zzal();
            zzalVar.zzX("audio/vorbis");
            zzalVar.zzx(zzaffVar3.zzd);
            zzalVar.zzS(zzaffVar3.zzc);
            zzalVar.zzy(zzaffVar3.zza);
            zzalVar.zzY(zzaffVar3.zzb);
            zzalVar.zzL(arrayList);
            zzalVar.zzQ(zzcdVarZzb);
            zzalfVar.zza = zzalVar.zzad();
            return true;
        }
        zzafg.zzd(1, zzfuVar, false);
        int iZzj = zzfuVar.zzj();
        int iZzm2 = zzfuVar.zzm();
        int iZzj2 = zzfuVar.zzj();
        int iZzi = zzfuVar.zzi();
        int i40 = iZzi <= 0 ? -1 : iZzi;
        int iZzi2 = zzfuVar.zzi();
        int i41 = iZzi2 <= 0 ? -1 : iZzi2;
        int iZzi3 = zzfuVar.zzi();
        int i42 = iZzi3 <= 0 ? -1 : iZzi3;
        int iZzm3 = zzfuVar.zzm();
        this.zzd = new zzaff(iZzj, iZzm2, iZzj2, i40, i41, i42, (int) Math.pow(2.0d, iZzm3 & 15), (int) Math.pow(2.0d, (iZzm3 & 240) >> 4), 1 == (zzfuVar.zzm() & 1), Arrays.copyOf(zzfuVar.zzM(), zzfuVar.zze()));
        zzaljVar = null;
        this.zza = zzaljVar;
        if (zzaljVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzaff zzaffVar4 = zzaljVar.zza;
        arrayList2.add(zzaffVar4.zzg);
        arrayList2.add(zzaljVar.zzc);
        zzcd zzcdVarZzb2 = zzafg.zzb(zzgbc.zzl(zzaljVar.zzb.zzb));
        zzal zzalVar2 = new zzal();
        zzalVar2.zzX("audio/vorbis");
        zzalVar2.zzx(zzaffVar4.zzd);
        zzalVar2.zzS(zzaffVar4.zzc);
        zzalVar2.zzy(zzaffVar4.zza);
        zzalVar2.zzY(zzaffVar4.zzb);
        zzalVar2.zzL(arrayList2);
        zzalVar2.zzQ(zzcdVarZzb2);
        zzalfVar.zza = zzalVar2.zzad();
        return true;
    }
}
