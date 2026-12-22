package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzapj implements zzapb {
    final /* synthetic */ zzapk zza;
    private final zzft zzb = new zzft(new byte[5], 5);
    private final SparseArray zzc = new SparseArray();
    private final SparseIntArray zzd = new SparseIntArray();
    private final int zze;

    public zzapj(zzapk zzapkVar, int i) {
        this.zza = zzapkVar;
        this.zze = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00da  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zza(zzfu zzfuVar) {
        zzgb zzgbVar;
        zzgb zzgbVar2;
        if (zzfuVar.zzm() != 2) {
            return;
        }
        zzgb zzgbVar3 = (zzgb) this.zza.zzb.get(0);
        if ((zzfuVar.zzm() & 128) != 0) {
            zzfuVar.zzL(1);
            int iZzq = zzfuVar.zzq();
            int i = 3;
            zzfuVar.zzL(3);
            zzfuVar.zzF(this.zzb, 2);
            this.zzb.zzm(3);
            int i2 = 13;
            this.zza.zzr = this.zzb.zzd(13);
            zzfuVar.zzF(this.zzb, 2);
            int i3 = 4;
            this.zzb.zzm(4);
            int i4 = 12;
            zzfuVar.zzL(this.zzb.zzd(12));
            this.zzc.clear();
            this.zzd.clear();
            int iZzb = zzfuVar.zzb();
            while (iZzb > 0) {
                int i5 = 5;
                zzfuVar.zzF(this.zzb, 5);
                zzft zzftVar = this.zzb;
                int iZzd = zzftVar.zzd(8);
                zzftVar.zzm(i);
                int iZzd2 = this.zzb.zzd(i2);
                this.zzb.zzm(i3);
                int iZzd3 = this.zzb.zzd(i4);
                int iZzd4 = zzfuVar.zzd();
                int i6 = iZzd4 + iZzd3;
                String str = null;
                ArrayList arrayList = null;
                int i7 = -1;
                int iZzm = 0;
                while (zzfuVar.zzd() < i6) {
                    int iZzm2 = zzfuVar.zzm();
                    int iZzd5 = zzfuVar.zzd() + zzfuVar.zzm();
                    if (iZzd5 > i6) {
                        break;
                    }
                    if (iZzm2 == i5) {
                        long jZzu = zzfuVar.zzu();
                        if (jZzu == 1094921523) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 129;
                        } else if (jZzu == 1161904947) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 135;
                        } else if (jZzu == 1094921524) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 172;
                        } else if (jZzu == 1212503619) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 36;
                        } else {
                            zzgbVar2 = zzgbVar3;
                        }
                    } else if (iZzm2 == 106) {
                        zzgbVar2 = zzgbVar3;
                        i7 = 129;
                    } else if (iZzm2 == 122) {
                        zzgbVar2 = zzgbVar3;
                        i7 = 135;
                    } else if (iZzm2 == 127) {
                        int iZzm3 = zzfuVar.zzm();
                        if (iZzm3 == 21) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 172;
                        } else if (iZzm3 == 14) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 136;
                        } else if (iZzm3 == 33) {
                            zzgbVar2 = zzgbVar3;
                            i7 = 139;
                        } else {
                            zzgbVar2 = zzgbVar3;
                        }
                    } else if (iZzm2 == 123) {
                        zzgbVar2 = zzgbVar3;
                        i7 = 138;
                    } else if (iZzm2 == 10) {
                        String strTrim = zzfuVar.zzA(i, zzfxs.zzc).trim();
                        iZzm = zzfuVar.zzm();
                        zzgbVar2 = zzgbVar3;
                        str = strTrim;
                    } else if (iZzm2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (zzfuVar.zzd() < iZzd5) {
                            String strTrim2 = zzfuVar.zzA(i, zzfxs.zzc).trim();
                            int iZzm4 = zzfuVar.zzm();
                            zzgb zzgbVar4 = zzgbVar3;
                            byte[] bArr = new byte[i3];
                            zzfuVar.zzG(bArr, 0, i3);
                            arrayList2.add(new zzapl(strTrim2, iZzm4, bArr));
                            zzgbVar3 = zzgbVar4;
                            i = 3;
                            i3 = 4;
                        }
                        zzgbVar2 = zzgbVar3;
                        arrayList = arrayList2;
                        i7 = 89;
                    } else {
                        zzgbVar2 = zzgbVar3;
                        if (iZzm2 == 111) {
                            i7 = 257;
                        }
                    }
                    zzfuVar.zzL(iZzd5 - zzfuVar.zzd());
                    zzgbVar3 = zzgbVar2;
                    i = 3;
                    i3 = 4;
                    i5 = 5;
                }
                zzgb zzgbVar5 = zzgbVar3;
                zzfuVar.zzK(i6);
                zzapm zzapmVar = new zzapm(i7, str, iZzm, arrayList, Arrays.copyOfRange(zzfuVar.zzM(), iZzd4, i6));
                if (iZzd == 6 || iZzd == 5) {
                    iZzd = zzapmVar.zza;
                }
                iZzb -= iZzd3 + 5;
                if (!this.zza.zzh.get(iZzd2)) {
                    zzapp zzappVarZza = this.zza.zze.zza(iZzd, zzapmVar);
                    this.zzd.put(iZzd2, iZzd2);
                    this.zzc.put(iZzd2, zzappVarZza);
                }
                zzgbVar3 = zzgbVar5;
                i = 3;
                i3 = 4;
                i4 = 12;
                i2 = 13;
            }
            zzgb zzgbVar6 = zzgbVar3;
            int size = this.zzd.size();
            int i8 = 0;
            while (i8 < size) {
                SparseIntArray sparseIntArray = this.zzd;
                zzapk zzapkVar = this.zza;
                int iKeyAt = sparseIntArray.keyAt(i8);
                int iValueAt = sparseIntArray.valueAt(i8);
                zzapkVar.zzh.put(iKeyAt, true);
                this.zza.zzi.put(iValueAt, true);
                zzapp zzappVar = (zzapp) this.zzc.valueAt(i8);
                if (zzappVar != null) {
                    zzadx zzadxVar = this.zza.zzl;
                    zzapo zzapoVar = new zzapo(iZzq, iKeyAt, 8192);
                    zzgbVar = zzgbVar6;
                    zzappVar.zzb(zzgbVar, zzadxVar, zzapoVar);
                    this.zza.zzg.put(iValueAt, zzappVar);
                } else {
                    zzgbVar = zzgbVar6;
                }
                i8++;
                zzgbVar6 = zzgbVar;
            }
            this.zza.zzg.remove(this.zze);
            this.zza.zzm = 0;
            zzapk zzapkVar2 = this.zza;
            if (zzapkVar2.zzm == 0) {
                zzapkVar2.zzl.zzD();
                this.zza.zzn = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zzb(zzgb zzgbVar, zzadx zzadxVar, zzapo zzapoVar) {
    }
}
