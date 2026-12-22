package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzalc {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[255];
    private final zzfu zzg = new zzfu(255);

    zzalc() {
    }

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzadv zzadvVar, boolean z) throws IOException {
        zza();
        this.zzg.zzH(27);
        if (zzady.zzc(zzadvVar, this.zzg.zzM(), 0, 27, z) && this.zzg.zzu() == 1332176723) {
            if (this.zzg.zzm() != 0) {
                if (z) {
                    return false;
                }
                throw zzch.zzc("unsupported bit stream revision");
            }
            this.zza = this.zzg.zzm();
            this.zzb = this.zzg.zzr();
            this.zzg.zzs();
            this.zzg.zzs();
            this.zzg.zzs();
            int iZzm = this.zzg.zzm();
            this.zzc = iZzm;
            this.zzd = iZzm + 27;
            this.zzg.zzH(iZzm);
            if (zzady.zzc(zzadvVar, this.zzg.zzM(), 0, this.zzc, z)) {
                for (int i = 0; i < this.zzc; i++) {
                    this.zzf[i] = this.zzg.zzm();
                    this.zze += this.zzf[i];
                }
                return true;
            }
        }
        return false;
    }

    public final boolean zzc(zzadv zzadvVar, long j) throws IOException {
        zzeq.zzd(zzadvVar.zzf() == zzadvVar.zze());
        this.zzg.zzH(4);
        while (true) {
            if ((j != -1 && zzadvVar.zzf() + 4 >= j) || !zzady.zzc(zzadvVar, this.zzg.zzM(), 0, 4, true)) {
                break;
            }
            this.zzg.zzK(0);
            if (this.zzg.zzu() == 1332176723) {
                zzadvVar.zzj();
                return true;
            }
            ((zzadi) zzadvVar).zzo(1, false);
        }
        do {
            if (j != -1 && zzadvVar.zzf() >= j) {
                break;
            }
        } while (zzadvVar.zzc(1) != -1);
        return false;
    }
}
