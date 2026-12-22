package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzajg implements zzadu {
    public static final zzaea zza = new zzaea() { // from class: com.google.android.gms.internal.ads.zzaje
        @Override // com.google.android.gms.internal.ads.zzaea
        public final /* synthetic */ zzadu[] zza(Uri uri, Map map) {
            return new zzadu[]{new zzajg(0)};
        }
    };
    private static final zzaho zzb = new zzaho() { // from class: com.google.android.gms.internal.ads.zzajf
    };
    private final zzfu zzc;
    private final zzaen zzd;
    private final zzaej zze;
    private final zzael zzf;
    private final zzafa zzg;
    private zzadx zzh;
    private zzafa zzi;
    private zzafa zzj;
    private int zzk;
    private zzcd zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzaji zzq;
    private boolean zzr;

    public zzajg() {
        throw null;
    }

    public zzajg(int i) {
        this.zzc = new zzfu(10);
        this.zzd = new zzaen();
        this.zze = new zzaej();
        this.zzm = -9223372036854775807L;
        this.zzf = new zzael();
        zzadt zzadtVar = new zzadt();
        this.zzg = zzadtVar;
        this.zzj = zzadtVar;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x023c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0245  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd  */
    /* JADX WARN: Multi-variable type inference failed */
    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private final int zzg(zzadv zzadvVar) throws IOException {
        int iZzf;
        int i;
        int iZzg;
        long j;
        zzajk zzajkVarZza;
        zzaej zzaejVar;
        long jZzf;
        long j2;
        long j3;
        zzaji zzajiVarZzi;
        int i2;
        int i3;
        zzajd zzajdVarZzb;
        long jZzr;
        if (this.zzk == 0) {
            try {
                zzl(zzadvVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzq == null) {
            zzfu zzfuVar = new zzfu(this.zzd.zzc);
            zzadi zzadiVar = (zzadi) zzadvVar;
            zzadiVar.zzm(zzfuVar.zzM(), 0, this.zzd.zzc, false);
            zzaen zzaenVar = this.zzd;
            int i4 = 21;
            if ((zzaenVar.zza & 1) != 0) {
                if (zzaenVar.zze != 1) {
                    i4 = 36;
                }
            } else if (zzaenVar.zze == 1) {
                i4 = 13;
            }
            if (zzfuVar.zze() >= i4 + 4) {
                zzfuVar.zzK(i4);
                iZzg = zzfuVar.zzg();
                if (iZzg != 1483304551) {
                    if (iZzg == 1231971951) {
                        iZzg = 1231971951;
                    } else if (zzfuVar.zze() >= 40) {
                        zzfuVar.zzK(36);
                        if (zzfuVar.zzg() == 1447187017) {
                            iZzg = 1447187017;
                        } else {
                            iZzg = 0;
                        }
                    } else {
                        iZzg = 0;
                    }
                }
            } else if (zzfuVar.zze() >= 40) {
                zzfuVar.zzK(36);
                if (zzfuVar.zzg() == 1447187017) {
                    iZzg = 1447187017;
                } else {
                    iZzg = 0;
                }
            } else {
                iZzg = 0;
            }
            if (iZzg == 1231971951) {
                j = -1;
                zzajkVarZza = zzajk.zza(this.zzd, zzfuVar);
                zzaejVar = this.zze;
                if (!zzaejVar.zza() && (i2 = zzajkVarZza.zzd) != -1 && (i3 = zzajkVarZza.zze) != -1) {
                    zzaejVar.zza = i2;
                    zzaejVar.zzb = i3;
                }
                jZzf = zzadvVar.zzf();
                zzadiVar.zzo(this.zzd.zzc, false);
                if (iZzg == 1483304551) {
                    zzajiVarZzi = zzajl.zzb(zzadvVar.zzd(), zzajkVarZza, jZzf);
                } else {
                    j2 = zzajkVarZza.zzc;
                    if (j2 != -1) {
                        j3 = jZzf + j2;
                    } else {
                        j3 = -1;
                    }
                    zzajiVarZzi = zzi(zzadvVar, j3, false);
                }
            } else if (iZzg == 1447187017) {
                j = -1;
                zzajiVarZzi = zzajj.zzb(zzadvVar.zzd(), zzadvVar.zzf(), this.zzd, zzfuVar);
                zzadiVar.zzo(this.zzd.zzc, false);
            } else if (iZzg != 1483304551) {
                zzadvVar.zzj();
                j = -1;
                zzajiVarZzi = null;
            } else {
                j = -1;
                zzajkVarZza = zzajk.zza(this.zzd, zzfuVar);
                zzaejVar = this.zze;
                if (!zzaejVar.zza()) {
                    zzaejVar.zza = i2;
                    zzaejVar.zzb = i3;
                }
                jZzf = zzadvVar.zzf();
                zzadiVar.zzo(this.zzd.zzc, false);
                if (iZzg == 1483304551) {
                    zzajiVarZzi = zzajl.zzb(zzadvVar.zzd(), zzajkVarZza, jZzf);
                } else {
                    j2 = zzajkVarZza.zzc;
                    if (j2 != -1) {
                        j3 = jZzf + j2;
                    } else {
                        j3 = -1;
                    }
                    zzajiVarZzi = zzi(zzadvVar, j3, false);
                }
            }
            zzcd zzcdVar = this.zzl;
            long jZzf2 = zzadvVar.zzf();
            if (zzcdVar == null) {
                zzajdVarZzb = null;
                break;
            }
            int iZza = zzcdVar.zza();
            int i5 = 0;
            while (true) {
                if (i5 >= iZza) {
                    zzajdVarZzb = null;
                    break;
                }
                zzcc zzccVarZzb = zzcdVar.zzb(i5);
                if (zzccVarZzb instanceof zzahv) {
                    zzahv zzahvVar = (zzahv) zzccVarZzb;
                    int iZza2 = zzcdVar.zza();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= iZza2) {
                            jZzr = -9223372036854775807L;
                            break;
                        }
                        zzcc zzccVarZzb2 = zzcdVar.zzb(i6);
                        if (zzccVarZzb2 instanceof zzahz) {
                            zzahz zzahzVar = (zzahz) zzccVarZzb2;
                            if (zzahzVar.zzf.equals("TLEN")) {
                                jZzr = zzgd.zzr(Long.parseLong((String) zzahzVar.zzc.get(0)));
                                break;
                            }
                        }
                        i6++;
                    }
                    zzajdVarZzb = zzajd.zzb(jZzf2, zzahvVar, jZzr);
                    break;
                }
                i5++;
            }
            if (this.zzr) {
                zzajiVarZzi = new zzajh();
            } else {
                if (zzajdVarZzb != null) {
                    zzajiVarZzi = zzajdVarZzb;
                } else if (zzajiVarZzi == null) {
                    zzajiVarZzi = null;
                }
                if (zzajiVarZzi != null) {
                    zzajiVarZzi.zzh();
                } else {
                    zzajiVarZzi = zzi(zzadvVar, j, false);
                }
            }
            this.zzq = zzajiVarZzi;
            this.zzh.zzO(zzajiVarZzi);
            zzal zzalVar = new zzal();
            zzalVar.zzX(this.zzd.zzb);
            zzalVar.zzP(4096);
            zzalVar.zzy(this.zzd.zze);
            zzalVar.zzY(this.zzd.zzd);
            zzalVar.zzF(this.zze.zza);
            zzalVar.zzG(this.zze.zzb);
            zzalVar.zzQ(this.zzl);
            if (this.zzq.zzc() != -2147483647) {
                zzalVar.zzx(this.zzq.zzc());
            }
            this.zzj.zzl(zzalVar.zzad());
            this.zzo = zzadvVar.zzf();
        } else {
            long j4 = this.zzo;
            if (j4 != 0) {
                long jZzf3 = zzadvVar.zzf();
                if (jZzf3 < j4) {
                    ((zzadi) zzadvVar).zzo((int) (j4 - jZzf3), false);
                }
            }
        }
        int i7 = this.zzp;
        if (i7 == 0) {
            zzadvVar.zzj();
            if (zzk(zzadvVar)) {
                return -1;
            }
            this.zzc.zzK(0);
            int iZzg2 = this.zzc.zzg();
            if (!zzj(iZzg2, this.zzk) || zzaeo.zzb(iZzg2) == -1) {
                ((zzadi) zzadvVar).zzo(1, false);
                this.zzk = 0;
            } else {
                this.zzd.zza(iZzg2);
                if (this.zzm == -9223372036854775807L) {
                    this.zzm = this.zzq.zze(zzadvVar.zzf());
                }
                zzaen zzaenVar2 = this.zzd;
                int i8 = zzaenVar2.zzc;
                this.zzp = i8;
                zzaji zzajiVar = this.zzq;
                if (zzajiVar instanceof zzajc) {
                    zzh(this.zzn + ((long) zzaenVar2.zzg));
                    throw null;
                }
                i7 = i8;
                iZzf = this.zzj.zzf(zzadvVar, i7, true);
                if (iZzf == -1) {
                    return -1;
                }
                i = this.zzp - iZzf;
                this.zzp = i;
                if (i <= 0) {
                    this.zzj.zzs(zzh(this.zzn), 1, this.zzd.zzc, 0, null);
                    this.zzn += (long) this.zzd.zzg;
                    this.zzp = 0;
                    return 0;
                }
            }
        } else {
            iZzf = this.zzj.zzf(zzadvVar, i7, true);
            if (iZzf == -1) {
                return -1;
            }
            i = this.zzp - iZzf;
            this.zzp = i;
            if (i <= 0) {
                this.zzj.zzs(zzh(this.zzn), 1, this.zzd.zzc, 0, null);
                this.zzn += (long) this.zzd.zzg;
                this.zzp = 0;
                return 0;
            }
        }
        return 0;
    }

    private final long zzh(long j) {
        return this.zzm + ((j * 1000000) / ((long) this.zzd.zzd));
    }

    private final zzaji zzi(zzadv zzadvVar, long j, boolean z) throws IOException {
        ((zzadi) zzadvVar).zzm(this.zzc.zzM(), 0, 4, false);
        this.zzc.zzK(0);
        this.zzd.zza(this.zzc.zzg());
        if (zzadvVar.zzd() != -1) {
            j = zzadvVar.zzd();
        }
        return new zzajb(j, zzadvVar.zzf(), this.zzd, false);
    }

    private static boolean zzj(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    private final boolean zzk(zzadv zzadvVar) throws IOException {
        zzaji zzajiVar = this.zzq;
        if (zzajiVar != null) {
            long jZzd = zzajiVar.zzd();
            if (jZzd != -1 && zzadvVar.zze() > jZzd - 4) {
                return true;
            }
        }
        try {
            return !zzadvVar.zzm(this.zzc.zzM(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzl(zzadv zzadvVar, boolean z) throws IOException {
        int i;
        int iZze;
        int iZzb;
        zzadvVar.zzj();
        if (zzadvVar.zzf() == 0) {
            zzcd zzcdVarZza = this.zzf.zza(zzadvVar, null);
            this.zzl = zzcdVarZza;
            if (zzcdVarZza != null) {
                this.zze.zzb(zzcdVarZza);
            }
            iZze = (int) zzadvVar.zze();
            if (!z) {
                ((zzadi) zzadvVar).zzo(iZze, false);
            }
            i = 0;
        } else {
            i = 0;
            iZze = 0;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (zzk(zzadvVar)) {
                if (i2 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.zzc.zzK(0);
            int iZzg = this.zzc.zzg();
            if ((i == 0 || zzj(iZzg, i)) && (iZzb = zzaeo.zzb(iZzg)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.zzd.zza(iZzg);
                    i = iZzg;
                }
                ((zzadi) zzadvVar).zzl(iZzb - 4, false);
            } else {
                int i4 = i3 + 1;
                if (i3 == (true != z ? 131072 : 32768)) {
                    if (z) {
                        return false;
                    }
                    throw zzch.zza("Searched too many bytes.", null);
                }
                if (z) {
                    zzadvVar.zzj();
                    ((zzadi) zzadvVar).zzl(iZze + i4, false);
                } else {
                    ((zzadi) zzadvVar).zzo(1, false);
                }
                i3 = i4;
                i = 0;
                i2 = 0;
            }
        }
        if (z) {
            ((zzadi) zzadvVar).zzo(iZze + i3, false);
        } else {
            zzadvVar.zzj();
        }
        this.zzk = i;
        return true;
    }

    public final void zza() {
        this.zzr = true;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv zzadvVar, zzaeq zzaeqVar) throws IOException {
        zzeq.zzb(this.zzi);
        int i = zzgd.zza;
        int iZzg = zzg(zzadvVar);
        if (iZzg == -1 && (this.zzq instanceof zzajc)) {
            if (this.zzq.zza() != zzh(this.zzn)) {
                throw null;
            }
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx zzadxVar) {
        this.zzh = zzadxVar;
        zzafa zzafaVarZzw = zzadxVar.zzw(0, 1);
        this.zzi = zzafaVarZzw;
        this.zzj = zzafaVarZzw;
        this.zzh.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long j, long j2) {
        this.zzk = 0;
        this.zzm = -9223372036854775807L;
        this.zzn = 0L;
        this.zzp = 0;
        zzaji zzajiVar = this.zzq;
        if (zzajiVar instanceof zzajc) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv zzadvVar) throws IOException {
        return zzl(zzadvVar, true);
    }
}
