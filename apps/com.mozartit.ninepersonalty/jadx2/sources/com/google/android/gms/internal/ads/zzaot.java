package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaot implements zzapp {
    private final zzaoc zza;
    private final zzft zzb = new zzft(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzgb zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzaot(zzaoc zzaocVar) {
        this.zza = zzaocVar;
    }

    private final void zzd(int i) {
        this.zzc = i;
        this.zzd = 0;
    }

    private final boolean zze(zzfu zzfuVar, byte[] bArr, int i) {
        int iMin = Math.min(zzfuVar.zzb(), i - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzfuVar.zzL(iMin);
        } else {
            zzfuVar.zzG(bArr, this.zzd, iMin);
        }
        int i2 = this.zzd + iMin;
        this.zzd = i2;
        return i2 == i;
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zza(zzfu zzfuVar, int i) throws zzch {
        long jZzb;
        zzeq.zzb(this.zze);
        int i2 = -1;
        int i3 = 2;
        int i4 = 1;
        if ((i & 1) != 0) {
            int i5 = this.zzc;
            if (i5 != 0 && i5 != 1) {
                if (i5 != 2) {
                    int i6 = this.zzj;
                    if (i6 != -1) {
                        zzfk.zzf("PesReader", "Unexpected start indicator: expected " + i6 + " more bytes");
                    }
                    this.zza.zzc();
                } else {
                    zzfk.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zzd(1);
        }
        int i7 = i;
        while (zzfuVar.zzb() > 0) {
            int i8 = this.zzc;
            if (i8 != 0) {
                if (i8 != i4) {
                    if (i8 != i3) {
                        int iZzb = zzfuVar.zzb();
                        int i9 = this.zzj;
                        int i10 = i9 != i2 ? iZzb - i9 : 0;
                        if (i10 > 0) {
                            iZzb -= i10;
                            zzfuVar.zzJ(zzfuVar.zzd() + iZzb);
                        }
                        this.zza.zza(zzfuVar);
                        int i11 = this.zzj;
                        if (i11 != i2) {
                            int i12 = i11 - iZzb;
                            this.zzj = i12;
                            if (i12 == 0) {
                                this.zza.zzc();
                                zzd(i4);
                            }
                        }
                    } else {
                        if (zze(zzfuVar, this.zzb.zza, Math.min(10, this.zzi)) && zze(zzfuVar, null, this.zzi)) {
                            this.zzb.zzk(0);
                            if (this.zzf) {
                                this.zzb.zzm(4);
                                long jZzd = this.zzb.zzd(3);
                                this.zzb.zzm(i4);
                                int iZzd = this.zzb.zzd(15) << 15;
                                this.zzb.zzm(i4);
                                long jZzd2 = this.zzb.zzd(15);
                                this.zzb.zzm(i4);
                                if (!this.zzh && this.zzg) {
                                    this.zzb.zzm(4);
                                    long jZzd3 = ((long) this.zzb.zzd(3)) << 30;
                                    this.zzb.zzm(i4);
                                    int iZzd2 = this.zzb.zzd(15) << 15;
                                    this.zzb.zzm(i4);
                                    long jZzd4 = this.zzb.zzd(15);
                                    this.zzb.zzm(i4);
                                    this.zze.zzb(jZzd3 | ((long) iZzd2) | jZzd4);
                                    this.zzh = true;
                                }
                                jZzb = this.zze.zzb((jZzd << 30) | ((long) iZzd) | jZzd2);
                            } else {
                                jZzb = -9223372036854775807L;
                            }
                            i7 |= true != this.zzk ? 0 : 4;
                            this.zza.zzd(jZzb, i7);
                            zzd(3);
                            i2 = -1;
                            i3 = 2;
                            i4 = 1;
                        }
                    }
                } else if (zze(zzfuVar, this.zzb.zza, 9)) {
                    int i13 = 0;
                    this.zzb.zzk(0);
                    int iZzd3 = this.zzb.zzd(24);
                    i4 = 1;
                    if (iZzd3 != 1) {
                        zzfk.zzf("PesReader", "Unexpected start code prefix: " + iZzd3);
                        i2 = -1;
                        this.zzj = -1;
                    } else {
                        this.zzb.zzm(8);
                        zzft zzftVar = this.zzb;
                        int iZzd4 = zzftVar.zzd(16);
                        zzftVar.zzm(5);
                        this.zzk = this.zzb.zzo();
                        this.zzb.zzm(2);
                        this.zzf = this.zzb.zzo();
                        this.zzg = this.zzb.zzo();
                        this.zzb.zzm(6);
                        int iZzd5 = this.zzb.zzd(8);
                        this.zzi = iZzd5;
                        if (iZzd4 == 0) {
                            this.zzj = -1;
                        } else {
                            int i14 = (iZzd4 - 3) - iZzd5;
                            this.zzj = i14;
                            if (i14 < 0) {
                                zzfk.zzf("PesReader", "Found negative packet payload size: " + i14);
                                i2 = -1;
                                this.zzj = -1;
                            }
                            i13 = 2;
                        }
                        i2 = -1;
                        i13 = 2;
                    }
                    zzd(i13);
                } else {
                    i2 = -1;
                    i4 = 1;
                }
            } else {
                zzfuVar.zzL(zzfuVar.zzb());
            }
            i3 = 2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzb(zzgb zzgbVar, zzadx zzadxVar, zzapo zzapoVar) {
        this.zze = zzgbVar;
        this.zza.zzb(zzadxVar, zzapoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }
}
