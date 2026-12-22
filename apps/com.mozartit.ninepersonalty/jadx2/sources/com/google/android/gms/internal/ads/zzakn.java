package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzakn {
    private static final zzfyt zza = zzfyt.zzc(zzfxr.zzc(':'));
    private static final zzfyt zzb = zzfyt.zzc(zzfxr.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    public final int zza(zzadv zzadvVar, zzaeq zzaeqVar, List list) throws IOException {
        byte b;
        char c;
        int i = this.zzd;
        if (i == 0) {
            long jZzd = zzadvVar.zzd();
            zzaeqVar.zza = (jZzd == -1 || jZzd < 8) ? 0L : jZzd - 8;
            this.zzd = 1;
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            char c2 = 2819;
            short s = 2817;
            short s2 = 2816;
            short s3 = 2192;
            if (i != 2) {
                long jZzf = zzadvVar.zzf();
                int iZzd = (int) ((zzadvVar.zzd() - zzadvVar.zzf()) - ((long) this.zze));
                zzfu zzfuVar = new zzfu(iZzd);
                zzadvVar.zzi(zzfuVar.zzM(), 0, iZzd);
                int i3 = 0;
                while (i3 < this.zzc.size()) {
                    zzakm zzakmVar = (zzakm) this.zzc.get(i3);
                    zzfuVar.zzK((int) (zzakmVar.zza - jZzf));
                    zzfuVar.zzL(4);
                    int iZzi = zzfuVar.zzi();
                    switch (zzfuVar.zzA(iZzi, zzfxs.zzc)) {
                        case "SlowMotion_Data":
                            b = 0;
                            break;
                        case "Super_SlowMotion_Edit_Data":
                            b = 3;
                            break;
                        case "Super_SlowMotion_Data":
                            b = 1;
                            break;
                        case "Super_SlowMotion_Deflickering_On":
                            b = 4;
                            break;
                        case "Super_SlowMotion_BGM":
                            b = 2;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        c = 2192;
                    } else if (b == 1) {
                        c = 2816;
                    } else if (b == 2) {
                        c = 2817;
                    } else if (b == 3) {
                        c = 2819;
                    } else {
                        if (b != 4) {
                            throw zzch.zza("Invalid SEF name", null);
                        }
                        c = 2820;
                    }
                    int i4 = zzakmVar.zzb - (iZzi + 8);
                    if (c == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List listZzf = zzb.zzf(zzfuVar.zzA(i4, zzfxs.zzc));
                        for (int i5 = 0; i5 < listZzf.size(); i5++) {
                            List listZzf2 = zza.zzf((CharSequence) listZzf.get(i5));
                            if (listZzf2.size() != 3) {
                                throw zzch.zza(null, null);
                            }
                            try {
                                arrayList.add(new zzaii(Long.parseLong((String) listZzf2.get(0)), Long.parseLong((String) listZzf2.get(1)), 1 << (Integer.parseInt((String) listZzf2.get(2)) - 1)));
                            } catch (NumberFormatException e) {
                                throw zzch.zza(null, e);
                            }
                        }
                        list.add(new zzaij(arrayList));
                    } else if (c != 2816 && c != 2817 && c != c2 && c != 2820) {
                        throw new IllegalStateException();
                    }
                    i3++;
                    c2 = 2819;
                }
                zzaeqVar.zza = 0L;
            } else {
                long jZzd2 = zzadvVar.zzd();
                int i6 = this.zze - 20;
                zzfu zzfuVar2 = new zzfu(i6);
                zzadvVar.zzi(zzfuVar2.zzM(), 0, i6);
                int i7 = 0;
                while (i7 < i6 / 12) {
                    zzfuVar2.zzL(i2);
                    short sZzC = zzfuVar2.zzC();
                    if (sZzC == s3 || sZzC == s2 || sZzC == s || sZzC == 2819 || sZzC == 2820) {
                        this.zzc.add(new zzakm(sZzC, (jZzd2 - ((long) this.zze)) - ((long) zzfuVar2.zzi()), zzfuVar2.zzi()));
                    } else {
                        zzfuVar2.zzL(8);
                    }
                    i7++;
                    i6 = i6;
                    i2 = 2;
                    s = 2817;
                    s2 = 2816;
                    s3 = 2192;
                }
                if (this.zzc.isEmpty()) {
                    zzaeqVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzaeqVar.zza = ((zzakm) this.zzc.get(0)).zza;
                }
            }
        } else {
            zzfu zzfuVar3 = new zzfu(8);
            zzadvVar.zzi(zzfuVar3.zzM(), 0, 8);
            this.zze = zzfuVar3.zzi() + 8;
            if (zzfuVar3.zzg() != 1397048916) {
                zzaeqVar.zza = 0L;
            } else {
                zzaeqVar.zza = zzadvVar.zzf() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }
}
