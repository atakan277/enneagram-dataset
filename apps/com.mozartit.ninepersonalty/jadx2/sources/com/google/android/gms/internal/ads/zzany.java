package com.google.android.gms.internal.ads;

import androidx.core.view.MotionEventCompat;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzany implements zzaoc {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final zzft zzc = new zzft(new byte[7], 7);
    private final zzfu zzd = new zzfu(Arrays.copyOf(zza, 10));
    private final String zze;
    private final int zzf;
    private String zzg;
    private zzafa zzh;
    private zzafa zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private long zzs;
    private int zzt;
    private long zzu;
    private zzafa zzv;
    private long zzw;

    public zzany(boolean z, String str, int i) {
        zzh();
        this.zzo = -1;
        this.zzp = -1;
        this.zzs = -9223372036854775807L;
        this.zzu = -9223372036854775807L;
        this.zzb = z;
        this.zze = str;
        this.zzf = i;
    }

    public static boolean zzf(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzn = false;
        zzh();
    }

    private final void zzh() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 256;
    }

    private final void zzi() {
        this.zzj = 3;
        this.zzk = 0;
    }

    private final void zzj(zzafa zzafaVar, long j, int i, int i2) {
        this.zzj = 4;
        this.zzk = i;
        this.zzv = zzafaVar;
        this.zzw = j;
        this.zzt = i2;
    }

    private final boolean zzk(zzfu zzfuVar, byte[] bArr, int i) {
        int iMin = Math.min(zzfuVar.zzb(), i - this.zzk);
        zzfuVar.zzG(bArr, this.zzk, iMin);
        int i2 = this.zzk + iMin;
        this.zzk = i2;
        return i2 == i;
    }

    private static final boolean zzl(byte b, byte b2) {
        return zzf((b2 & 255) | MotionEventCompat.ACTION_POINTER_INDEX_MASK);
    }

    private static final boolean zzm(zzfu zzfuVar, byte[] bArr, int i) {
        if (zzfuVar.zzb() < i) {
            return false;
        }
        zzfuVar.zzG(bArr, 0, i);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0283  */
    /* JADX WARN: Code duplicated, block: B:107:0x0287  */
    /* JADX WARN: Code duplicated, block: B:109:0x028b  */
    /* JADX WARN: Code duplicated, block: B:111:0x028f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0293  */
    /* JADX WARN: Code duplicated, block: B:114:0x029b  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:141:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0212  */
    /* JADX WARN: Code duplicated, block: B:73:0x0221  */
    /* JADX WARN: Code duplicated, block: B:75:0x022c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0230  */
    /* JADX WARN: Code duplicated, block: B:79:0x0234  */
    /* JADX WARN: Code duplicated, block: B:84:0x0242  */
    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu zzfuVar) throws zzch {
        int i;
        int i2;
        int i3;
        int iZzd;
        byte[] bArrZzM;
        int iZze;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        byte b2;
        this.zzh.getClass();
        int i8 = zzgd.zza;
        while (zzfuVar.zzb() > 0) {
            int i9 = this.zzj;
            int i10 = 13;
            int i11 = 2;
            if (i9 == 0) {
                byte[] bArrZzM2 = zzfuVar.zzM();
                int iZzd2 = zzfuVar.zzd();
                int iZze2 = zzfuVar.zze();
                while (true) {
                    if (iZzd2 < iZze2) {
                        int i12 = iZzd2 + 1;
                        int i13 = bArrZzM2[iZzd2] & 255;
                        if (this.zzl == 512 && zzl((byte) -1, (byte) i13)) {
                            if (!this.zzn) {
                                int i14 = i12 - 2;
                                zzfuVar.zzK(i14 + 1);
                                if (zzm(zzfuVar, this.zzc.zza, 1)) {
                                    this.zzc.zzk(4);
                                    int iZzd3 = this.zzc.zzd(1);
                                    int i15 = this.zzo;
                                    if (i15 == -1 || iZzd3 == i15) {
                                        if (this.zzp == -1) {
                                            if (zzm(zzfuVar, this.zzc.zza, 4)) {
                                                this.zzc.zzk(14);
                                                iZzd = this.zzc.zzd(i10);
                                                if (iZzd >= 7) {
                                                    bArrZzM = zzfuVar.zzM();
                                                    iZze = zzfuVar.zze();
                                                    i4 = i14 + iZzd;
                                                    if (i4 >= iZze) {
                                                        b = bArrZzM[i4];
                                                        if (b == -1) {
                                                            i7 = i4 + 1;
                                                            if (i7 != iZze) {
                                                                b2 = bArrZzM[i7];
                                                                if (zzl((byte) -1, b2) || ((b2 & 8) >> 3) != iZzd3) {
                                                                }
                                                            }
                                                        } else if (b == 73 || ((i5 = i4 + 1) != iZze && (bArrZzM[i5] != 68 || ((i6 = i4 + 2) != iZze && bArrZzM[i6] != 51)))) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (zzm(zzfuVar, this.zzc.zza, 1)) {
                                            this.zzc.zzk(i11);
                                            if (this.zzc.zzd(4) == this.zzp) {
                                                zzfuVar.zzK(i14 + 2);
                                                if (zzm(zzfuVar, this.zzc.zza, 4)) {
                                                    this.zzc.zzk(14);
                                                    iZzd = this.zzc.zzd(i10);
                                                    if (iZzd >= 7) {
                                                        bArrZzM = zzfuVar.zzM();
                                                        iZze = zzfuVar.zze();
                                                        i4 = i14 + iZzd;
                                                        if (i4 >= iZze) {
                                                            b = bArrZzM[i4];
                                                            if (b == -1) {
                                                                i7 = i4 + 1;
                                                                if (i7 != iZze) {
                                                                    b2 = bArrZzM[i7];
                                                                    if (zzl((byte) -1, b2)) {
                                                                    }
                                                                }
                                                            } else if (b == 73) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i = this.zzl;
                                i2 = i | i13;
                                if (i2 != 329) {
                                    i3 = 768;
                                } else if (i2 != 511) {
                                    if (i2 != 836) {
                                        i3 = 1024;
                                    } else if (i2 != 1075) {
                                        this.zzj = 2;
                                        this.zzk = 3;
                                        this.zzt = 0;
                                        this.zzd.zzK(0);
                                        zzfuVar.zzK(i12);
                                    } else if (i != 256) {
                                        this.zzl = 256;
                                        iZzd2 = i12 - 1;
                                        i10 = 13;
                                    } else {
                                        iZzd2 = i12;
                                        i10 = 13;
                                    }
                                    i11 = 2;
                                } else {
                                    i3 = 512;
                                }
                                this.zzl = i3;
                                iZzd2 = i12;
                                i10 = 13;
                                i11 = 2;
                            }
                            this.zzq = (i13 & 8) >> 3;
                            this.zzm = 1 == ((i13 & 1) ^ 1);
                            if (this.zzn) {
                                zzi();
                            } else {
                                this.zzj = 1;
                                this.zzk = 0;
                            }
                            zzfuVar.zzK(i12);
                        } else {
                            i = this.zzl;
                            i2 = i | i13;
                            if (i2 != 329) {
                                i3 = 768;
                            } else if (i2 != 511) {
                                if (i2 != 836) {
                                    i3 = 1024;
                                } else if (i2 != 1075) {
                                    this.zzj = 2;
                                    this.zzk = 3;
                                    this.zzt = 0;
                                    this.zzd.zzK(0);
                                    zzfuVar.zzK(i12);
                                } else if (i != 256) {
                                    this.zzl = 256;
                                    iZzd2 = i12 - 1;
                                    i10 = 13;
                                } else {
                                    iZzd2 = i12;
                                    i10 = 13;
                                }
                                i11 = 2;
                            } else {
                                i3 = 512;
                            }
                            this.zzl = i3;
                            iZzd2 = i12;
                            i10 = 13;
                            i11 = 2;
                        }
                    } else {
                        zzfuVar.zzK(iZzd2);
                    }
                }
            } else if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        int iMin = Math.min(zzfuVar.zzb(), this.zzt - this.zzk);
                        this.zzv.zzq(zzfuVar, iMin);
                        int i16 = this.zzk + iMin;
                        this.zzk = i16;
                        if (i16 == this.zzt) {
                            zzeq.zzf(this.zzu != -9223372036854775807L);
                            this.zzv.zzs(this.zzu, 1, this.zzt, 0, null);
                            this.zzu += this.zzw;
                            zzh();
                        }
                    } else {
                        if (zzk(zzfuVar, this.zzc.zza, true != this.zzm ? 5 : 7)) {
                            this.zzc.zzk(0);
                            if (this.zzr) {
                                this.zzc.zzm(10);
                            } else {
                                int iZzd4 = this.zzc.zzd(2) + 1;
                                if (iZzd4 != 2) {
                                    zzfk.zzf("AdtsReader", "Detected audio object type: " + iZzd4 + ", but assuming AAC LC.");
                                }
                                this.zzc.zzm(5);
                                int iZzd5 = this.zzc.zzd(3);
                                int i17 = this.zzp;
                                int i18 = zzacq.zza;
                                byte[] bArr = {(byte) (((i17 >> 1) & 7) | 16), (byte) (((iZzd5 << 3) & 120) | ((i17 << 7) & 128))};
                                zzacp zzacpVarZza = zzacq.zza(bArr);
                                zzal zzalVar = new zzal();
                                zzalVar.zzK(this.zzg);
                                zzalVar.zzX("audio/mp4a-latm");
                                zzalVar.zzz(zzacpVarZza.zzc);
                                zzalVar.zzy(zzacpVarZza.zzb);
                                zzalVar.zzY(zzacpVarZza.zza);
                                zzalVar.zzL(Collections.singletonList(bArr));
                                zzalVar.zzO(this.zze);
                                zzalVar.zzV(this.zzf);
                                zzan zzanVarZzad = zzalVar.zzad();
                                this.zzs = 1024000000 / ((long) zzanVarZzad.zzB);
                                this.zzh.zzl(zzanVarZzad);
                                this.zzr = true;
                            }
                            this.zzc.zzm(4);
                            int iZzd6 = this.zzc.zzd(13) - 7;
                            if (this.zzm) {
                                iZzd6 -= 2;
                            }
                            zzj(this.zzh, this.zzs, 0, iZzd6);
                        }
                    }
                } else if (zzk(zzfuVar, this.zzd.zzM(), 10)) {
                    this.zzi.zzq(this.zzd, 10);
                    this.zzd.zzK(6);
                    zzj(this.zzi, 0L, 10, 10 + this.zzd.zzl());
                }
            } else if (zzfuVar.zzb() != 0) {
                zzft zzftVar = this.zzc;
                zzftVar.zza[0] = zzfuVar.zzM()[zzfuVar.zzd()];
                zzftVar.zzk(2);
                int iZzd7 = this.zzc.zzd(4);
                int i19 = this.zzp;
                if (i19 == -1 || iZzd7 == i19) {
                    if (!this.zzn) {
                        this.zzn = true;
                        this.zzo = this.zzq;
                        this.zzp = iZzd7;
                    }
                    zzi();
                } else {
                    zzg();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx zzadxVar, zzapo zzapoVar) {
        zzapoVar.zzc();
        this.zzg = zzapoVar.zzb();
        zzafa zzafaVarZzw = zzadxVar.zzw(zzapoVar.zza(), 1);
        this.zzh = zzafaVarZzw;
        this.zzv = zzafaVarZzw;
        if (!this.zzb) {
            this.zzi = new zzadt();
            return;
        }
        zzapoVar.zzc();
        zzafa zzafaVarZzw2 = zzadxVar.zzw(zzapoVar.zza(), 5);
        this.zzi = zzafaVarZzw2;
        zzal zzalVar = new zzal();
        zzalVar.zzK(zzapoVar.zzb());
        zzalVar.zzX("application/id3");
        zzafaVarZzw2.zzl(zzalVar.zzad());
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long j, int i) {
        this.zzu = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzu = -9223372036854775807L;
        zzg();
    }
}
