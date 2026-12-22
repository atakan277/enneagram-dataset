package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaoh implements zzaoc {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final zzapr zzb;
    private final zzfu zzc;
    private final boolean[] zzd;
    private final zzaof zze;
    private final zzaor zzf;
    private zzaog zzg;
    private long zzh;
    private String zzi;
    private zzafa zzj;
    private boolean zzk;
    private long zzl;

    public zzaoh() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu zzfuVar) {
        int i;
        float f;
        float f2;
        zzeq.zzb(this.zzg);
        zzeq.zzb(this.zzj);
        int iZzd = zzfuVar.zzd();
        int iZze = zzfuVar.zze();
        byte[] bArrZzM = zzfuVar.zzM();
        this.zzh += (long) zzfuVar.zzb();
        this.zzj.zzq(zzfuVar, zzfuVar.zzb());
        while (true) {
            int iZza = zzgr.zza(bArrZzM, iZzd, iZze, this.zzd);
            if (iZza == iZze) {
                break;
            }
            int i2 = iZza + 3;
            int i3 = zzfuVar.zzM()[i2] & 255;
            int i4 = iZza - iZzd;
            if (!this.zzk) {
                if (i4 > 0) {
                    this.zze.zza(bArrZzM, iZzd, iZza);
                }
                if (this.zze.zzc(i3, i4 < 0 ? -i4 : 0)) {
                    zzafa zzafaVar = this.zzj;
                    zzaof zzaofVar = this.zze;
                    int i5 = zzaofVar.zzb;
                    String str = this.zzi;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzaofVar.zzc, zzaofVar.zza);
                    zzft zzftVar = new zzft(bArrCopyOf, bArrCopyOf.length);
                    zzftVar.zzn(i5);
                    zzftVar.zzn(4);
                    zzftVar.zzl();
                    zzftVar.zzm(8);
                    if (zzftVar.zzo()) {
                        zzftVar.zzm(4);
                        zzftVar.zzm(3);
                    }
                    int iZzd2 = zzftVar.zzd(4);
                    if (iZzd2 == 15) {
                        int iZzd3 = zzftVar.zzd(8);
                        int iZzd4 = zzftVar.zzd(8);
                        if (iZzd4 == 0) {
                            zzfk.zzf("H263Reader", "Invalid aspect ratio");
                            f2 = 1.0f;
                        } else {
                            f = iZzd3 / iZzd4;
                            f2 = f;
                        }
                    } else if (iZzd2 < 7) {
                        f = zza[iZzd2];
                        f2 = f;
                    } else {
                        zzfk.zzf("H263Reader", "Invalid aspect ratio");
                        f2 = 1.0f;
                    }
                    if (zzftVar.zzo()) {
                        zzftVar.zzm(2);
                        zzftVar.zzm(1);
                        if (zzftVar.zzo()) {
                            zzftVar.zzm(15);
                            zzftVar.zzl();
                            zzftVar.zzm(15);
                            zzftVar.zzl();
                            zzftVar.zzm(15);
                            zzftVar.zzl();
                            zzftVar.zzm(3);
                            zzftVar.zzm(11);
                            zzftVar.zzl();
                            zzftVar.zzm(15);
                            zzftVar.zzl();
                        }
                    }
                    if (zzftVar.zzd(2) != 0) {
                        zzfk.zzf("H263Reader", "Unhandled video object layer shape");
                    }
                    zzftVar.zzl();
                    int iZzd5 = zzftVar.zzd(16);
                    zzftVar.zzl();
                    if (zzftVar.zzo()) {
                        if (iZzd5 == 0) {
                            zzfk.zzf("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i6 = iZzd5 - 1;
                            int i7 = 0;
                            while (i6 > 0) {
                                i6 >>= 1;
                                i7++;
                            }
                            zzftVar.zzm(i7);
                        }
                    }
                    zzftVar.zzl();
                    int iZzd6 = zzftVar.zzd(13);
                    zzftVar.zzl();
                    int iZzd7 = zzftVar.zzd(13);
                    zzftVar.zzl();
                    zzftVar.zzl();
                    zzal zzalVar = new zzal();
                    zzalVar.zzK(str);
                    zzalVar.zzX("video/mp4v-es");
                    zzalVar.zzac(iZzd6);
                    zzalVar.zzI(iZzd7);
                    zzalVar.zzT(f2);
                    zzalVar.zzL(Collections.singletonList(bArrCopyOf));
                    zzafaVar.zzl(zzalVar.zzad());
                    this.zzk = true;
                }
            }
            this.zzg.zza(bArrZzM, iZzd, iZza);
            zzaor zzaorVar = this.zzf;
            if (zzaorVar != null) {
                if (i4 > 0) {
                    zzaorVar.zza(bArrZzM, iZzd, iZza);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.zzf.zzd(i)) {
                    zzaor zzaorVar2 = this.zzf;
                    int iZzb = zzgr.zzb(zzaorVar2.zza, zzaorVar2.zzb);
                    zzfu zzfuVar2 = this.zzc;
                    int i8 = zzgd.zza;
                    zzfuVar2.zzI(this.zzf.zza, iZzb);
                    this.zzb.zza(this.zzl, this.zzc);
                }
                if (i3 == 178) {
                    if (zzfuVar.zzM()[iZza + 2] == 1) {
                        this.zzf.zzc(178);
                    }
                    i3 = 178;
                }
            }
            int i9 = iZze - iZza;
            this.zzg.zzb(this.zzh - ((long) i9), i9, this.zzk);
            this.zzg.zzc(i3, this.zzl);
            iZzd = i2;
        }
        if (!this.zzk) {
            this.zze.zza(bArrZzM, iZzd, iZze);
        }
        this.zzg.zza(bArrZzM, iZzd, iZze);
        zzaor zzaorVar3 = this.zzf;
        if (zzaorVar3 != null) {
            zzaorVar3.zza(bArrZzM, iZzd, iZze);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx zzadxVar, zzapo zzapoVar) {
        zzapoVar.zzc();
        this.zzi = zzapoVar.zzb();
        zzafa zzafaVarZzw = zzadxVar.zzw(zzapoVar.zza(), 2);
        this.zzj = zzafaVarZzw;
        this.zzg = new zzaog(zzafaVarZzw);
        zzapr zzaprVar = this.zzb;
        if (zzaprVar != null) {
            zzaprVar.zzb(zzadxVar, zzapoVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long j, int i) {
        this.zzl = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        zzgr.zzf(this.zzd);
        this.zze.zzb();
        zzaog zzaogVar = this.zzg;
        if (zzaogVar != null) {
            zzaogVar.zzd();
        }
        zzaor zzaorVar = this.zzf;
        if (zzaorVar != null) {
            zzaorVar.zzb();
        }
        this.zzh = 0L;
        this.zzl = -9223372036854775807L;
    }

    zzaoh(zzapr zzaprVar) {
        zzfu zzfuVar;
        this.zzb = zzaprVar;
        this.zzd = new boolean[4];
        this.zze = new zzaof(128);
        this.zzl = -9223372036854775807L;
        if (zzaprVar != null) {
            this.zzf = new zzaor(178, 128);
            zzfuVar = new zzfu();
        } else {
            zzfuVar = null;
            this.zzf = null;
        }
        this.zzc = zzfuVar;
    }
}
