package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.core.view.PointerIconCompat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzlh implements Handler.Callback, zzvl, zzzl, zzme, zzje, zzmh {
    private boolean zzA;
    private boolean zzC;
    private boolean zzF;
    private int zzG;
    private zzlg zzH;
    private long zzI;
    private int zzJ;
    private boolean zzK;
    private zzjh zzL;
    private final zzjs zzN;
    private final zzja zzO;
    private final zzmn[] zza;
    private final Set zzb;
    private final zzmp[] zzc;
    private final zzzm zzd;
    private final zzzn zze;
    private final zzlk zzf;
    private final zzzu zzg;
    private final zzfb zzh;
    private final HandlerThread zzi;
    private final Looper zzj;
    private final zzdb zzk;
    private final zzcz zzl;
    private final long zzm;
    private final zzjf zzn;
    private final ArrayList zzo;
    private final zzer zzp;
    private final zzlt zzq;
    private final zzmf zzr;
    private final long zzs;
    private final zzpj zzt;
    private zzmr zzu;
    private zzmg zzv;
    private zzlf zzw;
    private boolean zzx;
    private boolean zzz;
    private int zzD = 0;
    private boolean zzE = false;
    private boolean zzy = false;
    private long zzM = -9223372036854775807L;
    private long zzB = -9223372036854775807L;

    public zzlh(zzmn[] zzmnVarArr, zzzm zzzmVar, zzzn zzznVar, zzlk zzlkVar, zzzu zzzuVar, int i, boolean z, zzmx zzmxVar, zzmr zzmrVar, zzja zzjaVar, long j, boolean z2, Looper looper, zzer zzerVar, zzjs zzjsVar, zzpj zzpjVar, Looper looper2) {
        this.zzN = zzjsVar;
        this.zza = zzmnVarArr;
        this.zzd = zzzmVar;
        this.zze = zzznVar;
        this.zzf = zzlkVar;
        this.zzg = zzzuVar;
        int i2 = 0;
        this.zzu = zzmrVar;
        this.zzO = zzjaVar;
        this.zzs = j;
        this.zzp = zzerVar;
        this.zzt = zzpjVar;
        this.zzm = zzlkVar.zzb(zzpjVar);
        zzlkVar.zzg(zzpjVar);
        zzmg zzmgVarZzg = zzmg.zzg(zzznVar);
        this.zzv = zzmgVarZzg;
        this.zzw = new zzlf(zzmgVarZzg);
        int length = zzmnVarArr.length;
        this.zzc = new zzmp[2];
        zzmo zzmoVarZze = zzzmVar.zze();
        while (true) {
            int length2 = zzmnVarArr.length;
            if (i2 >= 2) {
                this.zzn = new zzjf(this, zzerVar);
                this.zzo = new ArrayList();
                this.zzb = Collections.newSetFromMap(new IdentityHashMap());
                this.zzk = new zzdb();
                this.zzl = new zzcz();
                zzzmVar.zzs(this, zzzuVar);
                this.zzK = true;
                zzfb zzfbVarZzb = zzerVar.zzb(looper, null);
                this.zzq = new zzlt(zzmxVar, zzfbVarZzb, new zzkz(this));
                this.zzr = new zzmf(this, zzmxVar, zzfbVarZzb, zzpjVar);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.zzi = handlerThread;
                handlerThread.start();
                Looper looper3 = handlerThread.getLooper();
                this.zzj = looper3;
                this.zzh = zzerVar.zzb(looper3, this);
                return;
            }
            zzmnVarArr[i2].zzu(i2, zzpjVar, zzerVar);
            this.zzc[i2] = zzmnVarArr[i2].zzl();
            this.zzc[i2].zzL(zzmoVarZze);
            i2++;
        }
    }

    private final void zzA(zzmn zzmnVar) throws zzjh {
        if (zzaf(zzmnVar)) {
            this.zzn.zzd(zzmnVar);
            zzam(zzmnVar);
            zzmnVar.zzq();
            this.zzG--;
        }
    }

    private final void zzB() throws zzjh {
        int length = this.zza.length;
        zzC(new boolean[2], this.zzq.zzf().zzf());
    }

    private final void zzC(boolean[] zArr, long j) throws zzjh {
        zzlq zzlqVarZzf = this.zzq.zzf();
        zzzn zzznVarZzi = zzlqVarZzf.zzi();
        int i = 0;
        while (true) {
            int length = this.zza.length;
            if (i >= 2) {
                break;
            }
            if (!zzznVarZzi.zzb(i) && this.zzb.remove(this.zza[i])) {
                this.zza[i].zzI();
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            int length2 = this.zza.length;
            if (i2 >= 2) {
                zzlqVarZzf.zzg = true;
                return;
            }
            if (zzznVarZzi.zzb(i2)) {
                boolean z = zArr[i2];
                zzmn zzmnVar = this.zza[i2];
                if (!zzaf(zzmnVar)) {
                    zzlt zzltVar = this.zzq;
                    zzlq zzlqVarZzf2 = zzltVar.zzf();
                    boolean z2 = zzlqVarZzf2 == zzltVar.zze();
                    zzzn zzznVarZzi2 = zzlqVarZzf2.zzi();
                    zzmq zzmqVar = zzznVarZzi2.zzb[i2];
                    zzan[] zzanVarArrZzak = zzak(zzznVarZzi2.zzc[i2]);
                    boolean z3 = zzai() && this.zzv.zze == 3;
                    boolean z4 = !z && z3;
                    this.zzG++;
                    this.zzb.add(zzmnVar);
                    zzmnVar.zzr(zzmqVar, zzanVarArrZzak, zzlqVarZzf2.zzc[i2], this.zzI, z4, z2, j, zzlqVarZzf2.zze(), zzlqVarZzf2.zzf.zza);
                    zzmnVar.zzt(11, new zzla(this));
                    this.zzn.zze(zzmnVar);
                    if (z3 && z2) {
                        zzmnVar.zzO();
                    }
                }
            }
            i2++;
        }
    }

    private final void zzD(IOException iOException, int i) {
        zzlt zzltVar = this.zzq;
        zzjh zzjhVarZzc = zzjh.zzc(iOException, i);
        zzlq zzlqVarZze = zzltVar.zze();
        if (zzlqVarZze != null) {
            zzjhVarZzc = zzjhVarZzc.zza(zzlqVarZze.zzf.zza);
        }
        zzfk.zzd("ExoPlayerImplInternal", "Playback error", zzjhVarZzc);
        zzW(false, false);
        this.zzv = this.zzv.zzd(zzjhVarZzc);
    }

    private final void zzE(boolean z) {
        zzlq zzlqVarZzd = this.zzq.zzd();
        zzvo zzvoVar = zzlqVarZzd == null ? this.zzv.zzb : zzlqVarZzd.zzf.zza;
        boolean z2 = !this.zzv.zzk.equals(zzvoVar);
        if (z2) {
            this.zzv = this.zzv.zza(zzvoVar);
        }
        zzmg zzmgVar = this.zzv;
        zzmgVar.zzp = zzlqVarZzd == null ? zzmgVar.zzr : zzlqVarZzd.zzc();
        this.zzv.zzq = zzt();
        if ((z2 || z) && zzlqVarZzd != null && zzlqVarZzd.zzd) {
            zzZ(zzlqVarZzd.zzf.zza, zzlqVarZzd.zzh(), zzlqVarZzd.zzi());
        }
    }

    /* JADX WARN: Code duplicated, block: B:192:0x038c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0392  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:202:0x03bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:208:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:211:0x03db  */
    /* JADX WARN: Code duplicated, block: B:215:0x0406  */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0378: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:185:0x0378 */
    private final void zzF(zzdc zzdcVar, boolean z) throws Throwable {
        zzvo zzvoVar;
        zzcz zzczVar;
        zzdb zzdbVar;
        int i;
        long j;
        Object obj;
        int iZzg;
        boolean z2;
        boolean z3;
        boolean z4;
        int iZzg2;
        boolean z5;
        long j2;
        boolean z6;
        long jZzv;
        boolean z7;
        boolean z8;
        boolean z9;
        zzvo zzvoVarZzh;
        long j3;
        int i2;
        boolean z10;
        int iZzg3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Throwable th;
        long j4;
        int i3;
        boolean z16;
        boolean z17;
        long j5;
        boolean z18;
        zzmg zzmgVar = this.zzv;
        zzlg zzlgVar = this.zzH;
        int i4 = this.zzD;
        boolean z19 = this.zzE;
        if (zzdcVar.zzo()) {
            zzvoVarZzh = zzmg.zzh();
            j3 = -9223372036854775807L;
            z7 = false;
            z8 = true;
            z9 = false;
            z6 = true;
            jZzv = 0;
            j = 0;
        } else {
            zzcz zzczVar2 = this.zzl;
            zzvo zzvoVar2 = zzmgVar.zzb;
            Object obj2 = zzvoVar2.zza;
            boolean zZzah = zzah(zzmgVar, zzczVar2);
            long jLongValue = (zzmgVar.zzb.zzb() || zZzah) ? zzmgVar.zzc : zzmgVar.zzr;
            zzdb zzdbVar2 = this.zzk;
            if (zzlgVar != null) {
                zzvoVar = zzvoVar2;
                zzczVar = zzczVar2;
                Pair pairZzy = zzy(zzdcVar, zzlgVar, true, i4, z19, zzdbVar2, zzczVar);
                if (pairZzy == null) {
                    iZzg3 = zzdcVar.zzg(z19);
                    jLongValue = jLongValue;
                    obj = obj2;
                    z12 = false;
                    z11 = false;
                    z13 = true;
                } else {
                    if (zzlgVar.zzc == -9223372036854775807L) {
                        iZzg3 = zzdcVar.zzn(pairZzy.first, zzczVar).zzd;
                        jLongValue = jLongValue;
                        obj = obj2;
                        z10 = false;
                    } else {
                        Object obj3 = pairZzy.first;
                        jLongValue = ((Long) pairZzy.second).longValue();
                        obj = obj3;
                        z10 = true;
                        iZzg3 = -1;
                    }
                    z11 = zzmgVar.zze == 4;
                    z12 = z10;
                    z13 = false;
                }
                z2 = z11;
                z3 = z13;
                iZzg = iZzg3;
                zzdbVar = zzdbVar2;
                i = -1;
                j = 0;
                z4 = z12;
            } else {
                zzvoVar = zzvoVar2;
                zzczVar = zzczVar2;
                zzdbVar = zzdbVar2;
                if (zzmgVar.zza.zzo()) {
                    iZzg = zzdcVar.zzg(z19);
                    obj = obj2;
                    z2 = false;
                    z3 = false;
                    i = -1;
                } else if (zzdcVar.zza(obj2) == -1) {
                    i = -1;
                    Object objZzf = zzf(zzdbVar, zzczVar, i4, z19, obj2, zzmgVar.zza, zzdcVar);
                    if (objZzf == null) {
                        iZzg2 = zzdcVar.zzg(z19);
                        z5 = true;
                    } else {
                        iZzg2 = zzdcVar.zzn(objZzf, zzczVar).zzd;
                        z5 = false;
                    }
                    iZzg = iZzg2;
                    z3 = z5;
                    obj = obj2;
                    z2 = false;
                } else {
                    i = -1;
                    if (jLongValue == -9223372036854775807L) {
                        iZzg = zzdcVar.zzn(obj2, zzczVar).zzd;
                        obj = obj2;
                        z2 = false;
                        z3 = false;
                    } else if (zZzah) {
                        zzmgVar.zza.zzn(zzvoVar.zza, zzczVar);
                        zzdbVar = zzdbVar;
                        j = 0;
                        if (zzmgVar.zza.zze(zzczVar.zzd, zzdbVar, 0L).zzp == zzmgVar.zza.zza(zzvoVar.zza)) {
                            Pair pairZzl = zzdcVar.zzl(zzdbVar, zzczVar, zzdcVar.zzn(obj2, zzczVar).zzd, jLongValue);
                            Object obj4 = pairZzl.first;
                            jLongValue = ((Long) pairZzl.second).longValue();
                            obj = obj4;
                        } else {
                            obj = obj2;
                            jLongValue = jLongValue;
                        }
                        iZzg = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        zzdbVar = zzdbVar;
                        j = 0;
                        jLongValue = jLongValue;
                        iZzg = -1;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                }
                z4 = false;
                j = 0;
            }
            if (iZzg != i) {
                obj = obj2;
                Pair pairZzl2 = zzdcVar.zzl(zzdbVar, zzczVar, iZzg, -9223372036854775807L);
                Object obj5 = pairZzl2.first;
                long jLongValue2 = ((Long) pairZzl2.second).longValue();
                obj = obj5;
                j2 = jLongValue2;
                jLongValue = -9223372036854775807L;
            } else {
                obj = obj2;
                j2 = jLongValue;
            }
            zzvo zzvoVarZzi = this.zzq.zzi(zzdcVar, obj, j2);
            int i5 = zzvoVarZzi.zze;
            boolean z20 = zzvoVar.zza.equals(obj) && !zzvoVar.zzb() && !zzvoVarZzi.zzb() && (i5 == i || ((i2 = zzvoVar.zze) != i && i5 >= i2));
            zzcz zzczVarZzn = zzdcVar.zzn(obj, zzczVar);
            if (!zZzah && jLongValue == jLongValue && zzvoVar.zza.equals(zzvoVarZzi.zza)) {
                if (zzvoVar.zzb()) {
                    zzczVarZzn.zzn(zzvoVar.zzb);
                }
                if (zzvoVarZzi.zzb()) {
                    zzczVarZzn.zzn(zzvoVarZzi.zzb);
                }
            }
            z6 = true;
            if (true == z20) {
                zzvoVarZzi = zzvoVar;
            }
            if (zzvoVarZzi.zzb()) {
                if (zzvoVarZzi.equals(zzvoVar)) {
                    j2 = zzmgVar.zzr;
                } else {
                    zzdcVar.zzn(zzvoVarZzi.zza, zzczVar);
                    if (zzvoVarZzi.zzc == zzczVar.zze(zzvoVarZzi.zzb)) {
                        zzczVar.zzj();
                    }
                    j2 = j;
                }
            }
            jZzv = j2;
            z7 = z2;
            z8 = z3;
            z9 = z4;
            zzvoVarZzh = zzvoVarZzi;
            j3 = jLongValue;
        }
        boolean z21 = (this.zzv.zzb.equals(zzvoVarZzh) && jZzv == this.zzv.zzr) ? false : true;
        if (z8) {
            try {
                if (this.zzv.zze != z6) {
                    zzU(4);
                }
                zzM(false, false, false, z6);
            } catch (Throwable th2) {
                th = th2;
                z15 = z9;
                z14 = false;
                zzmg zzmgVar2 = this.zzv;
                zzdc zzdcVar2 = zzmgVar2.zza;
                zzvo zzvoVar3 = zzmgVar2.zzb;
                if (true != z15) {
                    j4 = -9223372036854775807L;
                } else {
                    j4 = jZzv;
                }
                zzab(zzdcVar, zzvoVarZzh, zzdcVar2, zzvoVar3, j4, false);
                if (z21) {
                    zzmg zzmgVar3 = this.zzv;
                    Object obj6 = zzmgVar3.zzb.zza;
                    zzdc zzdcVar3 = zzmgVar3.zza;
                    this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, (z21 || !z || zzdcVar3.zzo() || zzdcVar3.zzn(obj6, this.zzl).zzg) ? false : true, zzdcVar.zza(obj6) == -1 ? 4 : 3);
                } else {
                    zzmg zzmgVar4 = this.zzv;
                    Object obj7 = zzmgVar4.zzb.zza;
                    zzdc zzdcVar4 = zzmgVar4.zza;
                    this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, (z21 || !z || zzdcVar4.zzo() || zzdcVar4.zzn(obj7, this.zzl).zzg) ? false : true, zzdcVar.zza(obj7) == -1 ? 4 : 3);
                }
                zzN();
                zzP(zzdcVar, this.zzv.zza);
                this.zzv = this.zzv.zzf(zzdcVar);
                if (!zzdcVar.zzo()) {
                    this.zzH = z14;
                }
                zzE(false);
                throw th;
            }
        }
        zzmn[] zzmnVarArr = this.zza;
        int length = zzmnVarArr.length;
        int i6 = 0;
        while (true) {
            i3 = 2;
            if (i6 < 2) {
                zzmnVarArr[i6].zzN(zzdcVar);
                i6++;
            } else {
                try {
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    z15 = z16;
                }
            }
        }
        if (z21) {
            z17 = z9;
            if (!zzdcVar.zzo()) {
                for (zzlq zzlqVarZze = this.zzq.zze(); zzlqVarZze != null; zzlqVarZze = zzlqVarZze.zzg()) {
                    if (zzlqVarZze.zzf.zza.equals(zzvoVarZzh)) {
                        zzlqVarZze.zzf = this.zzq.zzh(zzdcVar, zzlqVarZze.zzf);
                        zzlqVarZze.zzq();
                    }
                }
                jZzv = zzv(zzvoVarZzh, jZzv, z7);
            }
        } else {
            try {
                zzlt zzltVar = this.zzq;
                long j6 = this.zzI;
                zzlq zzlqVarZzf = zzltVar.zzf();
                if (zzlqVarZzf == null) {
                    z17 = z9;
                    j5 = j;
                } else {
                    long jZze = zzlqVarZzf.zze();
                    z17 = z9;
                    if (zzlqVarZzf.zzd) {
                        long jMax = jZze;
                        int i7 = 0;
                        while (true) {
                            try {
                                zzmn[] zzmnVarArr2 = this.zza;
                                int length2 = zzmnVarArr2.length;
                                if (i7 >= i3) {
                                    j5 = jMax;
                                    break;
                                }
                                if (zzaf(zzmnVarArr2[i7]) && this.zza[i7].zzo() == zzlqVarZzf.zzc[i7]) {
                                    long jZzcW = this.zza[i7].zzcW();
                                    j5 = Long.MIN_VALUE;
                                    if (jZzcW == Long.MIN_VALUE) {
                                        break;
                                    } else {
                                        jMax = Math.max(jZzcW, jMax);
                                    }
                                }
                                i7++;
                                i3 = 2;
                            } catch (Throwable th4) {
                                th = th4;
                                z15 = z17;
                                z14 = false;
                                zzmg zzmgVar5 = this.zzv;
                                zzdc zzdcVar5 = zzmgVar5.zza;
                                zzvo zzvoVar4 = zzmgVar5.zzb;
                                if (true != z15) {
                                    j4 = -9223372036854775807L;
                                } else {
                                    j4 = jZzv;
                                }
                                zzab(zzdcVar, zzvoVarZzh, zzdcVar5, zzvoVar4, j4, false);
                                if (z21) {
                                    zzmg zzmgVar6 = this.zzv;
                                    Object obj8 = zzmgVar6.zzb.zza;
                                    zzdc zzdcVar6 = zzmgVar6.zza;
                                    this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, (z21 || !z || zzdcVar6.zzo() || zzdcVar6.zzn(obj8, this.zzl).zzg) ? false : true, zzdcVar.zza(obj8) == -1 ? 4 : 3);
                                } else {
                                    zzmg zzmgVar7 = this.zzv;
                                    Object obj9 = zzmgVar7.zzb.zza;
                                    zzdc zzdcVar7 = zzmgVar7.zza;
                                    this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, (z21 || !z || zzdcVar7.zzo() || zzdcVar7.zzn(obj9, this.zzl).zzg) ? false : true, zzdcVar.zza(obj9) == -1 ? 4 : 3);
                                }
                                zzN();
                                zzP(zzdcVar, this.zzv.zza);
                                this.zzv = this.zzv.zzf(zzdcVar);
                                if (!zzdcVar.zzo()) {
                                    this.zzH = z14;
                                }
                                zzE(false);
                                throw th;
                            }
                        }
                    } else {
                        j5 = jZze;
                    }
                }
                if (!zzltVar.zzp(zzdcVar, j6, j5)) {
                    zzR(false);
                }
            } catch (Throwable th5) {
                th = th5;
                z15 = z9;
                z14 = false;
                zzmg zzmgVar8 = this.zzv;
                zzdc zzdcVar8 = zzmgVar8.zza;
                zzvo zzvoVar5 = zzmgVar8.zzb;
                if (true != z15) {
                    j4 = -9223372036854775807L;
                } else {
                    j4 = jZzv;
                }
                zzab(zzdcVar, zzvoVarZzh, zzdcVar8, zzvoVar5, j4, false);
                if (z21 || j3 != this.zzv.zzc) {
                    zzmg zzmgVar9 = this.zzv;
                    Object obj10 = zzmgVar9.zzb.zza;
                    zzdc zzdcVar9 = zzmgVar9.zza;
                    this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, (z21 || !z || zzdcVar9.zzo() || zzdcVar9.zzn(obj10, this.zzl).zzg) ? false : true, zzdcVar.zza(obj10) == -1 ? 4 : 3);
                }
                zzN();
                zzP(zzdcVar, this.zzv.zza);
                this.zzv = this.zzv.zzf(zzdcVar);
                if (!zzdcVar.zzo()) {
                    this.zzH = z14;
                }
                zzE(false);
                throw th;
            }
        }
        zzmg zzmgVar10 = this.zzv;
        zzab(zzdcVar, zzvoVarZzh, zzmgVar10.zza, zzmgVar10.zzb, true != z17 ? -9223372036854775807L : jZzv, false);
        if (z21 || j3 != this.zzv.zzc) {
            zzmg zzmgVar11 = this.zzv;
            Object obj11 = zzmgVar11.zzb.zza;
            zzdc zzdcVar10 = zzmgVar11.zza;
            z18 = false;
            this.zzv = zzz(zzvoVarZzh, jZzv, j3, this.zzv.zzd, z21 && z && !zzdcVar10.zzo() && !zzdcVar10.zzn(obj11, this.zzl).zzg, zzdcVar.zza(obj11) == -1 ? 4 : 3);
        } else {
            z18 = false;
        }
        zzN();
        zzP(zzdcVar, this.zzv.zza);
        this.zzv = this.zzv.zzf(zzdcVar);
        if (!zzdcVar.zzo()) {
            this.zzH = null;
        }
        zzE(z18);
    }

    private final void zzG(zzcl zzclVar, boolean z) throws zzjh {
        zzH(zzclVar, zzclVar.zzc, true, z);
    }

    private final void zzH(zzcl zzclVar, float f, boolean z, boolean z2) throws zzjh {
        int i;
        zzlh zzlhVar = this;
        if (z) {
            if (z2) {
                zzlhVar.zzw.zza(1);
            }
            zzmg zzmgVar = zzlhVar.zzv;
            zzdc zzdcVar = zzmgVar.zza;
            zzvo zzvoVar = zzmgVar.zzb;
            long j = zzmgVar.zzc;
            long j2 = zzmgVar.zzd;
            int i2 = zzmgVar.zze;
            zzjh zzjhVar = zzmgVar.zzf;
            boolean z3 = zzmgVar.zzg;
            zzxr zzxrVar = zzmgVar.zzh;
            zzzn zzznVar = zzmgVar.zzi;
            List list = zzmgVar.zzj;
            zzvo zzvoVar2 = zzmgVar.zzk;
            boolean z4 = zzmgVar.zzl;
            int i3 = zzmgVar.zzm;
            long j3 = zzmgVar.zzp;
            long j4 = zzmgVar.zzq;
            long j5 = zzmgVar.zzr;
            long j6 = zzmgVar.zzs;
            boolean z5 = zzmgVar.zzo;
            zzlhVar = this;
            zzlhVar.zzv = new zzmg(zzdcVar, zzvoVar, j, j2, i2, zzjhVar, z3, zzxrVar, zzznVar, list, zzvoVar2, z4, i3, zzclVar, j3, j4, j5, j6, false);
        }
        float f2 = zzclVar.zzc;
        zzlq zzlqVarZze = zzlhVar.zzq.zze();
        while (true) {
            i = 0;
            if (zzlqVarZze == null) {
                break;
            }
            zzzg[] zzzgVarArr = zzlqVarZze.zzi().zzc;
            int length = zzzgVarArr.length;
            while (i < length) {
                zzzg zzzgVar = zzzgVarArr[i];
                i++;
            }
            zzlqVarZze = zzlqVarZze.zzg();
        }
        zzmn[] zzmnVarArr = zzlhVar.zza;
        int length2 = zzmnVarArr.length;
        while (i < 2) {
            zzmn zzmnVar = zzmnVarArr[i];
            if (zzmnVar != null) {
                zzmnVar.zzM(f, zzclVar.zzc);
            }
            i++;
        }
    }

    private final void zzI() {
        long jZze;
        long jZze2;
        boolean zZzh = false;
        if (zzae()) {
            zzlq zzlqVarZzd = this.zzq.zzd();
            long jZzu = zzu(zzlqVarZzd.zzd());
            if (zzlqVarZzd == this.zzq.zze()) {
                jZze = this.zzI;
                jZze2 = zzlqVarZzd.zze();
            } else {
                jZze = this.zzI - zzlqVarZzd.zze();
                jZze2 = zzlqVarZzd.zzf.zzb;
            }
            long j = jZze - jZze2;
            boolean zZzh2 = this.zzf.zzh(this.zzt, this.zzv.zza, zzlqVarZzd.zzf.zza, j, jZzu, this.zzn.zzc().zzc);
            if (zZzh2 || jZzu >= 500000 || this.zzm <= 0) {
                zZzh = zZzh2;
            } else {
                this.zzq.zze().zza.zzj(this.zzv.zzr, false);
                zZzh = this.zzf.zzh(this.zzt, this.zzv.zza, zzlqVarZzd.zzf.zza, j, jZzu, this.zzn.zzc().zzc);
            }
        }
        this.zzC = zZzh;
        if (zZzh) {
            this.zzq.zzd().zzk(this.zzI, this.zzn.zzc().zzc, this.zzB);
        }
        zzY();
    }

    private final void zzJ() {
        this.zzw.zzc(this.zzv);
        if (this.zzw.zzg) {
            zzjs zzjsVar = this.zzN;
            zzjsVar.zza.zzT(this.zzw);
            this.zzw = new zzlf(this.zzv);
        }
    }

    private final void zzK() throws zzjh {
        int i;
        float f = this.zzn.zzc().zzc;
        zzlt zzltVar = this.zzq;
        zzlq zzlqVarZze = zzltVar.zze();
        zzlq zzlqVarZzf = zzltVar.zzf();
        zzzn zzznVar = null;
        boolean z = true;
        while (zzlqVarZze != null && zzlqVarZze.zzd) {
            zzzn zzznVarZzj = zzlqVarZze.zzj(f, this.zzv.zza);
            zzzn zzznVar2 = zzlqVarZze == this.zzq.zze() ? zzznVarZzj : zzznVar;
            zzzn zzznVarZzi = zzlqVarZze.zzi();
            boolean z2 = false;
            if (zzznVarZzi != null) {
                if (zzznVarZzi.zzc.length == zzznVarZzj.zzc.length) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= zzznVarZzj.zzc.length) {
                            if (zzlqVarZze != zzlqVarZzf) {
                                z2 = true;
                            }
                            z &= z2;
                            zzlqVarZze = zzlqVarZze.zzg();
                            zzznVar = zzznVar2;
                        } else if (zzznVarZzj.zza(zzznVarZzi, i2)) {
                            i2++;
                        }
                    }
                }
            }
            if (z) {
                zzlt zzltVar2 = this.zzq;
                zzlq zzlqVarZze2 = zzltVar2.zze();
                boolean zZzn = zzltVar2.zzn(zzlqVarZze2);
                int length = this.zza.length;
                boolean[] zArr = new boolean[2];
                zzznVar2.getClass();
                long jZzb = zzlqVarZze2.zzb(zzznVar2, this.zzv.zzr, zZzn, zArr);
                zzmg zzmgVar = this.zzv;
                boolean z3 = (zzmgVar.zze == 4 || jZzb == zzmgVar.zzr) ? false : true;
                zzmg zzmgVar2 = this.zzv;
                i = 2;
                this.zzv = zzz(zzmgVar2.zzb, jZzb, zzmgVar2.zzc, zzmgVar2.zzd, z3, 5);
                if (z3) {
                    zzO(jZzb);
                }
                int length2 = this.zza.length;
                boolean[] zArr2 = new boolean[2];
                int i3 = 0;
                while (true) {
                    zzmn[] zzmnVarArr = this.zza;
                    int length3 = zzmnVarArr.length;
                    if (i3 >= 2) {
                        break;
                    }
                    zzmn zzmnVar = zzmnVarArr[i3];
                    boolean zZzaf = zzaf(zzmnVar);
                    zArr2[i3] = zZzaf;
                    zzxf zzxfVar = zzlqVarZze2.zzc[i3];
                    if (zZzaf) {
                        if (zzxfVar != zzmnVar.zzo()) {
                            zzA(zzmnVar);
                        } else if (zArr[i3]) {
                            zzmnVar.zzJ(this.zzI);
                        }
                    }
                    i3++;
                }
                zzC(zArr2, this.zzI);
            } else {
                i = 2;
                this.zzq.zzn(zzlqVarZze);
                if (zzlqVarZze.zzd) {
                    zzlqVarZze.zza(zzznVarZzj, Math.max(zzlqVarZze.zzf.zzb, this.zzI - zzlqVarZze.zze()), false);
                }
            }
            zzE(true);
            if (this.zzv.zze != 4) {
                zzI();
                zzaa();
                this.zzh.zzi(i);
                return;
            }
            return;
        }
    }

    private final void zzL() throws zzjh {
        zzK();
        zzR(true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[PHI: r2 r6 r8
      0x00a6: PHI (r2v2 com.google.android.gms.internal.ads.zzvo) = (r2v1 com.google.android.gms.internal.ads.zzvo), (r2v19 com.google.android.gms.internal.ads.zzvo) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r6v3 long) = (r6v2 long), (r6v9 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r8v3 long) = (r8v2 long), (r8v5 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1 A[PHI: r0
      0x00f1: PHI (r0v11 com.google.android.gms.internal.ads.zzdc) = 
      (r0v10 com.google.android.gms.internal.ads.zzdc)
      (r0v10 com.google.android.gms.internal.ads.zzdc)
      (r0v15 com.google.android.gms.internal.ads.zzdc)
      (r0v15 com.google.android.gms.internal.ads.zzdc)
     binds: [B:36:0x00b5, B:38:0x00b9, B:40:0x00ca, B:42:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    private final void zzM(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        zzdc zzdcVar;
        zzvo zzvoVar;
        this.zzh.zzf(2);
        this.zzL = null;
        boolean z5 = true;
        zzac(false, true);
        this.zzn.zzi();
        this.zzI = 1000000000000L;
        zzmn[] zzmnVarArr = this.zza;
        int length = zzmnVarArr.length;
        for (int i = 0; i < 2; i++) {
            try {
                zzA(zzmnVarArr[i]);
            } catch (zzjh | RuntimeException e) {
                zzfk.zzd("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            zzmn[] zzmnVarArr2 = this.zza;
            int length2 = zzmnVarArr2.length;
            for (int i2 = 0; i2 < 2; i2++) {
                zzmn zzmnVar = zzmnVarArr2[i2];
                if (this.zzb.remove(zzmnVar)) {
                    try {
                        zzmnVar.zzI();
                    } catch (RuntimeException e2) {
                        zzfk.zzd("ExoPlayerImplInternal", "Reset failed.", e2);
                    }
                }
            }
        }
        this.zzG = 0;
        zzmg zzmgVar = this.zzv;
        zzvo zzvoVar2 = zzmgVar.zzb;
        long jLongValue = zzmgVar.zzr;
        long j3 = (this.zzv.zzb.zzb() || zzah(this.zzv, this.zzl)) ? this.zzv.zzc : this.zzv.zzr;
        if (z2) {
            this.zzH = null;
            Pair pairZzx = zzx(this.zzv.zza);
            zzvoVar2 = (zzvo) pairZzx.first;
            jLongValue = ((Long) pairZzx.second).longValue();
            j3 = -9223372036854775807L;
            if (zzvoVar2.equals(this.zzv.zzb)) {
                j = jLongValue;
                j2 = j3;
                z5 = false;
            } else {
                j = jLongValue;
                j2 = -9223372036854775807L;
            }
        } else {
            j = jLongValue;
            j2 = j3;
            z5 = false;
        }
        this.zzq.zzj();
        this.zzC = false;
        zzdc zzdcVarZzx = this.zzv.zza;
        if (z3 && (zzdcVarZzx instanceof zzml)) {
            zzdcVarZzx = ((zzml) zzdcVarZzx).zzx(this.zzr.zzq());
            if (zzvoVar2.zzb != -1) {
                zzdcVarZzx.zzn(zzvoVar2.zza, this.zzl);
                zzcz zzczVar = this.zzl;
                zzdb zzdbVar = this.zzk;
                zzdcVarZzx.zze(zzczVar.zzd, zzdbVar, 0L);
                if (zzdbVar.zzb()) {
                    zzdcVar = zzdcVarZzx;
                    zzvoVar = new zzvo(zzvoVar2.zza, zzvoVar2.zzd);
                } else {
                    zzdcVar = zzdcVarZzx;
                    zzvoVar = zzvoVar2;
                }
            } else {
                zzdcVar = zzdcVarZzx;
                zzvoVar = zzvoVar2;
            }
        } else {
            zzdcVar = zzdcVarZzx;
            zzvoVar = zzvoVar2;
        }
        zzmg zzmgVar2 = this.zzv;
        int i3 = zzmgVar2.zze;
        zzjh zzjhVar = z4 ? null : zzmgVar2.zzf;
        zzxr zzxrVar = z5 ? zzxr.zza : zzmgVar2.zzh;
        zzzn zzznVar = z5 ? this.zze : this.zzv.zzi;
        List listZzm = z5 ? zzgbc.zzm() : this.zzv.zzj;
        zzmg zzmgVar3 = this.zzv;
        this.zzv = new zzmg(zzdcVar, zzvoVar, j2, j, i3, zzjhVar, false, zzxrVar, zzznVar, listZzm, zzvoVar, zzmgVar3.zzl, zzmgVar3.zzm, zzmgVar3.zzn, j, 0L, j, 0L, false);
        if (z3) {
            this.zzr.zzh();
        }
    }

    private final void zzN() {
        zzlq zzlqVarZze = this.zzq.zze();
        boolean z = false;
        if (zzlqVarZze != null && zzlqVarZze.zzf.zzh && this.zzy) {
            z = true;
        }
        this.zzz = z;
    }

    private final void zzO(long j) throws zzjh {
        zzlq zzlqVarZze = this.zzq.zze();
        long jZze = j + (zzlqVarZze == null ? 1000000000000L : zzlqVarZze.zze());
        this.zzI = jZze;
        this.zzn.zzf(jZze);
        zzmn[] zzmnVarArr = this.zza;
        int length = zzmnVarArr.length;
        for (int i = 0; i < 2; i++) {
            zzmn zzmnVar = zzmnVarArr[i];
            if (zzaf(zzmnVar)) {
                zzmnVar.zzJ(this.zzI);
            }
        }
        for (zzlq zzlqVarZze2 = this.zzq.zze(); zzlqVarZze2 != null; zzlqVarZze2 = zzlqVarZze2.zzg()) {
            for (zzzg zzzgVar : zzlqVarZze2.zzi().zzc) {
            }
        }
    }

    private final void zzP(zzdc zzdcVar, zzdc zzdcVar2) {
        if (zzdcVar.zzo() && zzdcVar2.zzo()) {
            return;
        }
        int size = this.zzo.size() - 1;
        if (size < 0) {
            Collections.sort(this.zzo);
            return;
        }
        zzle zzleVar = (zzle) this.zzo.get(size);
        Object obj = zzleVar.zzb;
        zzmj zzmjVar = zzleVar.zza;
        int i = zzgd.zza;
        zzmj zzmjVar2 = zzleVar.zza;
        throw null;
    }

    private final void zzQ(long j, long j2) {
        this.zzh.zzj(2, j + j2);
    }

    private final void zzR(boolean z) throws zzjh {
        zzvo zzvoVar = this.zzq.zze().zzf.zza;
        long jZzw = zzw(zzvoVar, this.zzv.zzr, true, false);
        if (jZzw != this.zzv.zzr) {
            zzmg zzmgVar = this.zzv;
            this.zzv = zzz(zzvoVar, jZzw, zzmgVar.zzc, zzmgVar.zzd, z, 5);
        }
    }

    private final void zzS(zzcl zzclVar) {
        this.zzh.zzf(16);
        this.zzn.zzg(zzclVar);
    }

    private final void zzT(boolean z, int i, boolean z2, int i2) throws zzjh {
        this.zzw.zza(z2 ? 1 : 0);
        this.zzw.zzb(i2);
        this.zzv = this.zzv.zzc(z, i);
        zzac(false, false);
        for (zzlq zzlqVarZze = this.zzq.zze(); zzlqVarZze != null; zzlqVarZze = zzlqVarZze.zzg()) {
            for (zzzg zzzgVar : zzlqVarZze.zzi().zzc) {
            }
        }
        if (!zzai()) {
            zzX();
            zzaa();
            return;
        }
        int i3 = this.zzv.zze;
        if (i3 != 3) {
            if (i3 == 2) {
                this.zzh.zzi(2);
            }
        } else {
            zzac(false, false);
            this.zzn.zzh();
            zzV();
            this.zzh.zzi(2);
        }
    }

    private final void zzU(int i) {
        zzmg zzmgVar = this.zzv;
        if (zzmgVar.zze != i) {
            if (i != 2) {
                this.zzM = -9223372036854775807L;
            }
            this.zzv = zzmgVar.zze(i);
        }
    }

    private final void zzV() throws zzjh {
        zzlq zzlqVarZze = this.zzq.zze();
        if (zzlqVarZze == null) {
            return;
        }
        zzzn zzznVarZzi = zzlqVarZze.zzi();
        int i = 0;
        while (true) {
            int length = this.zza.length;
            if (i >= 2) {
                return;
            }
            if (zzznVarZzi.zzb(i) && this.zza[i].zzcU() == 1) {
                this.zza[i].zzO();
            }
            i++;
        }
    }

    private final void zzW(boolean z, boolean z2) {
        zzM(z || !this.zzF, false, true, false);
        this.zzw.zza(z2 ? 1 : 0);
        this.zzf.zze(this.zzt);
        zzU(1);
    }

    private final void zzX() throws zzjh {
        this.zzn.zzi();
        zzmn[] zzmnVarArr = this.zza;
        int length = zzmnVarArr.length;
        for (int i = 0; i < 2; i++) {
            zzmn zzmnVar = zzmnVarArr[i];
            if (zzaf(zzmnVar)) {
                zzam(zzmnVar);
            }
        }
    }

    private final void zzY() {
        zzlq zzlqVarZzd = this.zzq.zzd();
        boolean z = this.zzC || (zzlqVarZzd != null && zzlqVarZzd.zza.zzp());
        zzmg zzmgVar = this.zzv;
        if (z != zzmgVar.zzg) {
            zzdc zzdcVar = zzmgVar.zza;
            zzvo zzvoVar = zzmgVar.zzb;
            long j = zzmgVar.zzc;
            long j2 = zzmgVar.zzd;
            int i = zzmgVar.zze;
            zzjh zzjhVar = zzmgVar.zzf;
            zzxr zzxrVar = zzmgVar.zzh;
            zzzn zzznVar = zzmgVar.zzi;
            List list = zzmgVar.zzj;
            zzvo zzvoVar2 = zzmgVar.zzk;
            boolean z2 = zzmgVar.zzl;
            int i2 = zzmgVar.zzm;
            zzcl zzclVar = zzmgVar.zzn;
            long j3 = zzmgVar.zzp;
            long j4 = zzmgVar.zzq;
            long j5 = zzmgVar.zzr;
            long j6 = zzmgVar.zzs;
            boolean z3 = zzmgVar.zzo;
            this.zzv = new zzmg(zzdcVar, zzvoVar, j, j2, i, zzjhVar, z, zzxrVar, zzznVar, list, zzvoVar2, z2, i2, zzclVar, j3, j4, j5, j6, false);
        }
    }

    private final void zzZ(zzvo zzvoVar, zzxr zzxrVar, zzzn zzznVar) {
        zzdc zzdcVar = this.zzv.zza;
        zzzg[] zzzgVarArr = zzznVar.zzc;
        this.zzf.zzf(this.zzt, zzdcVar, zzvoVar, this.zza, zzxrVar, zzzgVarArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ad, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzaa() throws com.google.android.gms.internal.ads.zzjh {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlh.zzaa():void");
    }

    private final void zzab(zzdc zzdcVar, zzvo zzvoVar, zzdc zzdcVar2, zzvo zzvoVar2, long j, boolean z) throws zzjh {
        if (!zzaj(zzdcVar, zzvoVar)) {
            zzcl zzclVar = zzvoVar.zzb() ? zzcl.zza : this.zzv.zzn;
            if (this.zzn.zzc().equals(zzclVar)) {
                return;
            }
            zzS(zzclVar);
            zzH(this.zzv.zzn, zzclVar.zzc, false, false);
            return;
        }
        zzdcVar.zze(zzdcVar.zzn(zzvoVar.zza, this.zzl).zzd, this.zzk, 0L);
        zzja zzjaVar = this.zzO;
        zzbk zzbkVar = this.zzk.zzl;
        int i = zzgd.zza;
        zzjaVar.zzd(zzbkVar);
        if (j != -9223372036854775807L) {
            this.zzO.zze(zzs(zzdcVar, zzvoVar.zza, j));
            return;
        }
        if (!zzgd.zzG(!zzdcVar2.zzo() ? zzdcVar2.zze(zzdcVar2.zzn(zzvoVar2.zza, this.zzl).zzd, this.zzk, 0L).zzc : null, this.zzk.zzc) || z) {
            this.zzO.zze(-9223372036854775807L);
        }
    }

    private final void zzac(boolean z, boolean z2) {
        this.zzA = z;
        this.zzB = z2 ? -9223372036854775807L : SystemClock.elapsedRealtime();
    }

    private final synchronized void zzad(zzfyw zzfywVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!Boolean.valueOf(((zzkx) zzfywVar).zza.zzx).booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzae() {
        zzlq zzlqVarZzd = this.zzq.zzd();
        return (zzlqVarZzd == null || zzlqVarZzd.zzd() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean zzaf(zzmn zzmnVar) {
        return zzmnVar.zzcU() != 0;
    }

    private final boolean zzag() {
        zzlq zzlqVarZze = this.zzq.zze();
        long j = zzlqVarZze.zzf.zze;
        if (zzlqVarZze.zzd) {
            return j == -9223372036854775807L || this.zzv.zzr < j || !zzai();
        }
        return false;
    }

    private static boolean zzah(zzmg zzmgVar, zzcz zzczVar) {
        zzvo zzvoVar = zzmgVar.zzb;
        zzdc zzdcVar = zzmgVar.zza;
        return zzdcVar.zzo() || zzdcVar.zzn(zzvoVar.zza, zzczVar).zzg;
    }

    private final boolean zzai() {
        zzmg zzmgVar = this.zzv;
        return zzmgVar.zzl && zzmgVar.zzm == 0;
    }

    private final boolean zzaj(zzdc zzdcVar, zzvo zzvoVar) {
        if (!zzvoVar.zzb() && !zzdcVar.zzo()) {
            zzdcVar.zze(zzdcVar.zzn(zzvoVar.zza, this.zzl).zzd, this.zzk, 0L);
            if (this.zzk.zzb()) {
                zzdb zzdbVar = this.zzk;
                if (zzdbVar.zzj && zzdbVar.zzg != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private static zzan[] zzak(zzzg zzzgVar) {
        int iZzc = zzzgVar != null ? zzzgVar.zzc() : 0;
        zzan[] zzanVarArr = new zzan[iZzc];
        for (int i = 0; i < iZzc; i++) {
            zzanVarArr[i] = zzzgVar.zzd(i);
        }
        return zzanVarArr;
    }

    private static final void zzal(zzmj zzmjVar) throws zzjh {
        zzmjVar.zzj();
        try {
            zzmjVar.zzc().zzt(zzmjVar.zza(), zzmjVar.zzg());
        } finally {
            zzmjVar.zzh(true);
        }
    }

    private static final void zzam(zzmn zzmnVar) {
        if (zzmnVar.zzcU() == 2) {
            zzmnVar.zzP();
        }
    }

    private static final void zzan(zzmn zzmnVar, long j) {
        zzmnVar.zzK();
        if (zzmnVar instanceof zzxv) {
            throw null;
        }
    }

    public static /* synthetic */ zzlq zzd(zzlh zzlhVar, zzlr zzlrVar, long j) {
        zzlk zzlkVar = zzlhVar.zzf;
        zzzm zzzmVar = zzlhVar.zzd;
        zzzv zzzvVarZzj = zzlkVar.zzj();
        zzzn zzznVar = zzlhVar.zze;
        return new zzlq(zzlhVar.zzc, j, zzzmVar, zzzvVarZzj, zzlhVar.zzr, zzlrVar, zzznVar);
    }

    static Object zzf(zzdb zzdbVar, zzcz zzczVar, int i, boolean z, Object obj, zzdc zzdcVar, zzdc zzdcVar2) {
        int iZza = zzdcVar.zza(obj);
        int iZzb = zzdcVar.zzb();
        int iZzi = iZza;
        int iZza2 = -1;
        for (int i2 = 0; i2 < iZzb && iZza2 == -1; i2++) {
            iZzi = zzdcVar.zzi(iZzi, zzczVar, zzdbVar, i, z);
            if (iZzi == -1) {
                iZza2 = -1;
                break;
            }
            iZza2 = zzdcVar2.zza(zzdcVar.zzf(iZzi));
        }
        if (iZza2 == -1) {
            return null;
        }
        return zzdcVar2.zzf(iZza2);
    }

    static final /* synthetic */ void zzr(zzmj zzmjVar) {
        try {
            zzal(zzmjVar);
        } catch (zzjh e) {
            zzfk.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    private final long zzs(zzdc zzdcVar, Object obj, long j) {
        zzdcVar.zze(zzdcVar.zzn(obj, this.zzl).zzd, this.zzk, 0L);
        zzdb zzdbVar = this.zzk;
        if (zzdbVar.zzg != -9223372036854775807L && zzdbVar.zzb()) {
            zzdb zzdbVar2 = this.zzk;
            if (zzdbVar2.zzj) {
                long j2 = zzdbVar2.zzh;
                return zzgd.zzr((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - this.zzk.zzg) - j;
            }
        }
        return -9223372036854775807L;
    }

    private final long zzt() {
        return zzu(this.zzv.zzp);
    }

    private final long zzu(long j) {
        zzlq zzlqVarZzd = this.zzq.zzd();
        if (zzlqVarZzd == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzI - zzlqVarZzd.zze()));
    }

    private final long zzv(zzvo zzvoVar, long j, boolean z) throws zzjh {
        zzlt zzltVar = this.zzq;
        return zzw(zzvoVar, j, zzltVar.zze() != zzltVar.zzf(), z);
    }

    private final long zzw(zzvo zzvoVar, long j, boolean z, boolean z2) throws zzjh {
        zzX();
        zzac(false, true);
        if (z2 || this.zzv.zze == 3) {
            zzU(2);
        }
        zzlq zzlqVarZze = this.zzq.zze();
        zzlq zzlqVarZzg = zzlqVarZze;
        while (zzlqVarZzg != null && !zzvoVar.equals(zzlqVarZzg.zzf.zza)) {
            zzlqVarZzg = zzlqVarZzg.zzg();
        }
        if (z || zzlqVarZze != zzlqVarZzg || (zzlqVarZzg != null && zzlqVarZzg.zze() + j < 0)) {
            zzmn[] zzmnVarArr = this.zza;
            int length = zzmnVarArr.length;
            for (int i = 0; i < 2; i++) {
                zzA(zzmnVarArr[i]);
            }
            if (zzlqVarZzg != null) {
                while (this.zzq.zze() != zzlqVarZzg) {
                    this.zzq.zza();
                }
                this.zzq.zzn(zzlqVarZzg);
                zzlqVarZzg.zzp(1000000000000L);
                zzB();
            }
        }
        if (zzlqVarZzg != null) {
            this.zzq.zzn(zzlqVarZzg);
            if (!zzlqVarZzg.zzd) {
                zzlqVarZzg.zzf = zzlqVarZzg.zzf.zzb(j);
            } else if (zzlqVarZzg.zze) {
                j = zzlqVarZzg.zza.zze(j);
                zzlqVarZzg.zza.zzj(j - this.zzm, false);
            }
            zzO(j);
            zzI();
        } else {
            this.zzq.zzj();
            zzO(j);
        }
        zzE(false);
        this.zzh.zzi(2);
        return j;
    }

    private final Pair zzx(zzdc zzdcVar) {
        long j = 0;
        if (zzdcVar.zzo()) {
            return Pair.create(zzmg.zzh(), 0L);
        }
        Pair pairZzl = zzdcVar.zzl(this.zzk, this.zzl, zzdcVar.zzg(this.zzE), -9223372036854775807L);
        zzvo zzvoVarZzi = this.zzq.zzi(zzdcVar, pairZzl.first, 0L);
        long jLongValue = ((Long) pairZzl.second).longValue();
        if (zzvoVarZzi.zzb()) {
            zzdcVar.zzn(zzvoVarZzi.zza, this.zzl);
            if (zzvoVarZzi.zzc == this.zzl.zze(zzvoVarZzi.zzb)) {
                this.zzl.zzj();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzvoVarZzi, Long.valueOf(j));
    }

    private static Pair zzy(zzdc zzdcVar, zzlg zzlgVar, boolean z, int i, boolean z2, zzdb zzdbVar, zzcz zzczVar) {
        zzdc zzdcVar2 = zzlgVar.zza;
        if (zzdcVar.zzo()) {
            return null;
        }
        zzdc zzdcVar3 = true == zzdcVar2.zzo() ? zzdcVar : zzdcVar2;
        try {
            Pair pairZzl = zzdcVar3.zzl(zzdbVar, zzczVar, zzlgVar.zzb, zzlgVar.zzc);
            if (zzdcVar.equals(zzdcVar3)) {
                return pairZzl;
            }
            if (zzdcVar.zza(pairZzl.first) != -1) {
                return (zzdcVar3.zzn(pairZzl.first, zzczVar).zzg && zzdcVar3.zze(zzczVar.zzd, zzdbVar, 0L).zzp == zzdcVar3.zza(pairZzl.first)) ? zzdcVar.zzl(zzdbVar, zzczVar, zzdcVar.zzn(pairZzl.first, zzczVar).zzd, zzlgVar.zzc) : pairZzl;
            }
            Object objZzf = zzf(zzdbVar, zzczVar, i, z2, pairZzl.first, zzdcVar3, zzdcVar);
            if (objZzf != null) {
                return zzdcVar.zzl(zzdbVar, zzczVar, zzdcVar.zzn(objZzf, zzczVar).zzd, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    private final zzmg zzz(zzvo zzvoVar, long j, long j2, long j3, boolean z, int i) {
        List listZzm;
        zzzn zzznVar;
        zzxr zzxrVar;
        int i2 = 0;
        this.zzK = (!this.zzK && j == this.zzv.zzr && zzvoVar.equals(this.zzv.zzb)) ? false : true;
        zzN();
        zzmg zzmgVar = this.zzv;
        zzxr zzxrVarZzh = zzmgVar.zzh;
        zzzn zzznVarZzi = zzmgVar.zzi;
        List list = zzmgVar.zzj;
        if (!this.zzr.zzj()) {
            if (zzvoVar.equals(this.zzv.zzb)) {
                listZzm = list;
            } else {
                zzznVar = this.zze;
                zzxrVar = zzxr.zza;
                listZzm = zzgbc.zzm();
            }
            if (z) {
                this.zzw.zzd(i);
            }
            return this.zzv.zzb(zzvoVar, j, j2, j3, zzt(), zzxrVar, zzznVar, listZzm);
        }
        zzlq zzlqVarZze = this.zzq.zze();
        zzxrVarZzh = zzlqVarZze == null ? zzxr.zza : zzlqVarZze.zzh();
        zzznVarZzi = zzlqVarZze == null ? this.zze : zzlqVarZze.zzi();
        zzzg[] zzzgVarArr = zzznVarZzi.zzc;
        zzgaz zzgazVar = new zzgaz();
        boolean z2 = false;
        for (zzzg zzzgVar : zzzgVarArr) {
            if (zzzgVar != null) {
                zzcd zzcdVar = zzzgVar.zzd(0).zzl;
                if (zzcdVar == null) {
                    zzgazVar.zzf(new zzcd(-9223372036854775807L, new zzcc[0]));
                } else {
                    zzgazVar.zzf(zzcdVar);
                    z2 = true;
                }
            }
        }
        zzgbc zzgbcVarZzi = z2 ? zzgazVar.zzi() : zzgbc.zzm();
        if (zzlqVarZze != null) {
            zzlr zzlrVar = zzlqVarZze.zzf;
            if (zzlrVar.zzc != j2) {
                zzlqVarZze.zzf = zzlrVar.zza(j2);
            }
        }
        zzlq zzlqVarZze2 = this.zzq.zze();
        if (zzlqVarZze2 != null) {
            zzzn zzznVarZzi2 = zzlqVarZze2.zzi();
            while (true) {
                int length = this.zza.length;
                if (i2 >= 2) {
                    break;
                }
                if (zzznVarZzi2.zzb(i2)) {
                    if (this.zza[i2].zzb() != 1) {
                        break;
                    }
                    int i3 = zzznVarZzi2.zzb[i2].zzb;
                }
                i2++;
            }
        }
        listZzm = zzgbcVarZzi;
        zzxrVar = zzxrVarZzh;
        zzznVar = zzznVarZzi;
        if (z) {
            this.zzw.zzd(i);
        }
        return this.zzv.zzb(zzvoVar, j, j2, j3, zzt(), zzxrVar, zzznVar, listZzm);
    }

    /* JADX WARN: Code duplicated, block: B:220:0x049b  */
    /* JADX WARN: Code duplicated, block: B:345:0x06f1 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x0705 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:351:0x070b A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:416:0x07f7 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:418:0x07fe A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:420:0x0802 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:422:0x0808  */
    /* JADX WARN: Code duplicated, block: B:423:0x080a  */
    /* JADX WARN: Code duplicated, block: B:424:0x080c  */
    /* JADX WARN: Code duplicated, block: B:425:0x080e A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:427:0x0812 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:429:0x0826 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:430:0x082f  */
    /* JADX WARN: Code duplicated, block: B:436:0x0848  */
    /* JADX WARN: Code duplicated, block: B:442:0x0859  */
    /* JADX WARN: Code duplicated, block: B:449:0x0896 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:450:0x08a3 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:452:0x08a9 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:454:0x08ad A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:456:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:457:0x08b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:458:0x08b6 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:460:0x08c6 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:462:0x08ce A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:464:0x08d8 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, LOOP:7: B:463:0x08d6->B:464:0x08d8, LOOP_END, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:493:0x0955 A[Catch: RuntimeException -> 0x09d3, IOException -> 0x09fe, zzup -> 0x0a06, zzhc -> 0x0a0e, zzch -> 0x0a16, zzsm -> 0x0a2d, zzjh -> 0x0a37, TryCatch #10 {zzch -> 0x0a16, zzhc -> 0x0a0e, zzjh -> 0x0a37, zzsm -> 0x0a2d, zzup -> 0x0a06, IOException -> 0x09fe, RuntimeException -> 0x09d3, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x002e, B:9:0x0033, B:10:0x0038, B:14:0x003f, B:16:0x0048, B:18:0x0056, B:19:0x005e, B:20:0x0069, B:21:0x007d, B:22:0x0095, B:23:0x00b1, B:25:0x00c0, B:26:0x00c4, B:27:0x00d5, B:29:0x00e4, B:30:0x0100, B:31:0x0113, B:32:0x011c, B:34:0x012e, B:35:0x013a, B:36:0x014a, B:38:0x0156, B:41:0x0161, B:42:0x0168, B:43:0x0175, B:47:0x017c, B:49:0x0184, B:51:0x0188, B:53:0x018e, B:55:0x0196, B:57:0x019e, B:58:0x01a1, B:60:0x01a6, B:67:0x01b3, B:68:0x01b4, B:72:0x01bb, B:74:0x01c9, B:75:0x01cc, B:76:0x01d1, B:78:0x01e1, B:79:0x01e4, B:80:0x01e9, B:81:0x01ee, B:83:0x01fa, B:84:0x0206, B:86:0x0212, B:88:0x023e, B:89:0x025e, B:96:0x0287, B:98:0x028b, B:99:0x028e, B:106:0x0299, B:119:0x02af, B:120:0x02b4, B:121:0x02bc, B:122:0x02ce, B:124:0x02f5, B:190:0x040c, B:174:0x03d9, B:173:0x03d5, B:199:0x041d, B:200:0x042a, B:125:0x0317, B:129:0x032a, B:131:0x033a, B:133:0x0351, B:135:0x035b, B:201:0x042b, B:203:0x043f, B:206:0x0449, B:208:0x0458, B:210:0x0464, B:212:0x0479, B:213:0x047e, B:214:0x0482, B:216:0x0486, B:218:0x0493, B:290:0x05ef, B:292:0x05f7, B:294:0x05ff, B:297:0x0604, B:298:0x0610, B:300:0x0616, B:302:0x061e, B:305:0x062e, B:307:0x0634, B:308:0x0654, B:310:0x065a, B:312:0x065f, B:314:0x0664, B:316:0x0668, B:318:0x066e, B:320:0x0672, B:322:0x067a, B:324:0x0680, B:326:0x068a, B:329:0x0690, B:330:0x0693, B:332:0x069c, B:334:0x06ae, B:336:0x06b7, B:338:0x06bf, B:343:0x06c9, B:345:0x06f1, B:346:0x06f4, B:347:0x06ff, B:349:0x0705, B:351:0x070b, B:352:0x0712, B:356:0x0721, B:360:0x072c, B:362:0x0736, B:363:0x073b, B:365:0x0747, B:366:0x075f, B:368:0x0765, B:370:0x076d, B:372:0x0774, B:376:0x077d, B:381:0x078c, B:387:0x0799, B:389:0x079f, B:399:0x07b2, B:400:0x07b5, B:402:0x07bf, B:404:0x07c5, B:408:0x07d2, B:410:0x07da, B:412:0x07de, B:413:0x07e9, B:415:0x07ef, B:468:0x08ea, B:471:0x08f2, B:473:0x08f7, B:475:0x08ff, B:477:0x090d, B:478:0x0914, B:479:0x0918, B:481:0x091e, B:483:0x0927, B:485:0x092d, B:487:0x0938, B:494:0x095c, B:496:0x0962, B:500:0x096b, B:512:0x098d, B:508:0x097e, B:510:0x0982, B:511:0x0988, B:488:0x093f, B:491:0x094d, B:492:0x0954, B:493:0x0955, B:416:0x07f7, B:418:0x07fe, B:420:0x0802, B:447:0x088a, B:449:0x0896, B:425:0x080e, B:427:0x0812, B:429:0x0826, B:431:0x0834, B:433:0x0840, B:437:0x0849, B:439:0x0853, B:445:0x085e, B:450:0x08a3, B:452:0x08a9, B:454:0x08ad, B:458:0x08b6, B:460:0x08c6, B:462:0x08ce, B:464:0x08d8, B:465:0x08dd, B:466:0x08e2, B:467:0x08e7, B:401:0x07b8, B:221:0x04a2, B:223:0x04a8, B:226:0x04ae, B:229:0x04b9, B:231:0x04be, B:234:0x04cc, B:236:0x04d2, B:237:0x04da, B:238:0x04dd, B:240:0x04e5, B:242:0x04f3, B:244:0x052f, B:246:0x0539, B:249:0x0544, B:251:0x054c, B:252:0x054f, B:253:0x0552, B:255:0x0558, B:257:0x0567, B:259:0x056d, B:261:0x0579, B:263:0x0583, B:265:0x0594, B:267:0x059a, B:268:0x05a5, B:269:0x05aa, B:271:0x05b5, B:274:0x05ba, B:276:0x05c0, B:278:0x05c8, B:280:0x05ce, B:282:0x05d4, B:286:0x05e2, B:288:0x05e9, B:289:0x05ec, B:217:0x0490, B:513:0x0992, B:517:0x0999, B:518:0x09a1, B:522:0x09c1, B:108:0x029b, B:110:0x02a0, B:111:0x02a3, B:114:0x02aa, B:118:0x02ae), top: B:600:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:619:0x0712 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:462:0x08ce, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v44, types: [com.google.android.gms.internal.ads.zzie, com.google.android.gms.internal.ads.zzzu] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z;
        boolean z2;
        int i;
        zzlq zzlqVarZzf;
        int i2;
        boolean z3;
        boolean z4;
        zzmg zzmgVar;
        zzlq zzlqVarZze;
        int i3;
        zzlq zzlqVarZze2;
        long jZzb;
        zzlq zzlqVarZzd;
        boolean z5;
        boolean z6;
        zzlq zzlqVarZze3;
        zzlq zzlqVarZzg;
        boolean z7;
        zzzn zzznVarZzi;
        int i4;
        zzlr zzlrVarZzg;
        long jLongValue;
        long j;
        boolean z8;
        zzvo zzvoVar;
        zzvo zzvoVar2;
        Throwable th;
        Throwable th2;
        long j2;
        long jZza;
        long j3;
        zzmg zzmgVar2;
        int i5;
        zzmg zzmgVarZzz;
        try {
            switch (message.what) {
                case 0:
                    this.zzw.zza(1);
                    zzM(false, false, false, true);
                    this.zzf.zzc(this.zzt);
                    zzU(true != this.zzv.zza.zzo() ? 2 : 4);
                    this.zzr.zzg(this.zzg);
                    this.zzh.zzi(2);
                    break;
                case 1:
                    zzT(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    int i6 = 4;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.zzh.zzf(2);
                    if (this.zzv.zza.zzo() || !this.zzr.zzj()) {
                        i2 = 3;
                    } else {
                        this.zzq.zzl(this.zzI);
                        if (this.zzq.zzo() && (zzlrVarZzg = this.zzq.zzg(this.zzI, this.zzv)) != null) {
                            zzlq zzlqVarZzc = this.zzq.zzc(zzlrVarZzg);
                            zzlqVarZzc.zza.zzl(this, zzlrVarZzg.zzb);
                            if (this.zzq.zze() == zzlqVarZzc) {
                                zzO(zzlrVarZzg.zzb);
                            }
                            zzE(false);
                        }
                        if (this.zzC) {
                            this.zzC = zzae();
                            zzY();
                        } else {
                            zzI();
                        }
                        zzlq zzlqVarZzf2 = this.zzq.zzf();
                        if (zzlqVarZzf2 != null) {
                            if (zzlqVarZzf2.zzg() != null && !this.zzz) {
                                zzlq zzlqVarZzf3 = this.zzq.zzf();
                                if (zzlqVarZzf3.zzd) {
                                    int i7 = 0;
                                    while (true) {
                                        zzmn[] zzmnVarArr = this.zza;
                                        int length = zzmnVarArr.length;
                                        if (i7 < 2) {
                                            zzmn zzmnVar = zzmnVarArr[i7];
                                            zzxf zzxfVar = zzlqVarZzf3.zzc[i7];
                                            if (zzmnVar.zzo() == zzxfVar) {
                                                if (zzxfVar == null || zzmnVar.zzQ()) {
                                                    i7++;
                                                } else {
                                                    zzlqVarZzf3.zzg();
                                                    boolean z9 = zzlqVarZzf3.zzf.zzf;
                                                }
                                            }
                                        } else if (zzlqVarZzf2.zzg().zzd || this.zzI >= zzlqVarZzf2.zzg().zzf()) {
                                            zzzn zzznVarZzi2 = zzlqVarZzf2.zzi();
                                            zzlq zzlqVarZzb = this.zzq.zzb();
                                            zzzn zzznVarZzi3 = zzlqVarZzb.zzi();
                                            zzdc zzdcVar = this.zzv.zza;
                                            zzzn zzznVar = zzznVarZzi3;
                                            zzab(zzdcVar, zzlqVarZzb.zzf.zza, zzdcVar, zzlqVarZzf2.zzf.zza, -9223372036854775807L, false);
                                            if (!zzlqVarZzb.zzd || zzlqVarZzb.zza.zzd() == -9223372036854775807L) {
                                                int i8 = 0;
                                                while (true) {
                                                    int length2 = this.zza.length;
                                                    if (i8 < 2) {
                                                        boolean zZzb = zzznVarZzi2.zzb(i8);
                                                        zzzn zzznVar2 = zzznVar;
                                                        boolean zZzb2 = zzznVar2.zzb(i8);
                                                        if (zZzb && !this.zza[i8].zzR()) {
                                                            this.zzc[i8].zzb();
                                                            zzmq zzmqVar = zzznVarZzi2.zzb[i8];
                                                            zzmq zzmqVar2 = zzznVar2.zzb[i8];
                                                            if (!zZzb2 || !zzmqVar2.equals(zzmqVar)) {
                                                                zzan(this.zza[i8], zzlqVarZzb.zzf());
                                                            }
                                                        }
                                                        i8++;
                                                        zzznVar = zzznVar2;
                                                    }
                                                }
                                            } else {
                                                long jZzf = zzlqVarZzb.zzf();
                                                zzmn[] zzmnVarArr2 = this.zza;
                                                int length3 = zzmnVarArr2.length;
                                                for (int i9 = 0; i9 < 2; i9++) {
                                                    zzmn zzmnVar2 = zzmnVarArr2[i9];
                                                    if (zzmnVar2.zzo() != null) {
                                                        zzan(zzmnVar2, jZzf);
                                                    }
                                                }
                                                if (!zzlqVarZzb.zzr()) {
                                                    this.zzq.zzn(zzlqVarZzb);
                                                    zzE(false);
                                                    zzI();
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (zzlqVarZzf2.zzf.zzi || this.zzz) {
                                int i10 = 0;
                                while (true) {
                                    zzmn[] zzmnVarArr3 = this.zza;
                                    int length4 = zzmnVarArr3.length;
                                    if (i10 < 2) {
                                        zzmn zzmnVar3 = zzmnVarArr3[i10];
                                        zzxf zzxfVar2 = zzlqVarZzf2.zzc[i10];
                                        if (zzxfVar2 != null && zzmnVar3.zzo() == zzxfVar2 && zzmnVar3.zzQ()) {
                                            long j4 = zzlqVarZzf2.zzf.zze;
                                            zzan(zzmnVar3, (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? -9223372036854775807L : zzlqVarZzf2.zze() + j4);
                                        }
                                        i10++;
                                    }
                                }
                            }
                        }
                        zzlq zzlqVarZzf4 = this.zzq.zzf();
                        if (zzlqVarZzf4 != null && this.zzq.zze() != zzlqVarZzf4 && !zzlqVarZzf4.zzg) {
                            zzlq zzlqVarZzf5 = this.zzq.zzf();
                            zzzn zzznVarZzi4 = zzlqVarZzf5.zzi();
                            int i11 = 0;
                            boolean z10 = false;
                            while (true) {
                                zzmn[] zzmnVarArr4 = this.zza;
                                int length5 = zzmnVarArr4.length;
                                if (i11 < 2) {
                                    zzmn zzmnVar4 = zzmnVarArr4[i11];
                                    if (zzaf(zzmnVar4)) {
                                        zzxf zzxfVarZzo = zzmnVar4.zzo();
                                        zzxf zzxfVar3 = zzlqVarZzf5.zzc[i11];
                                        if (!zzznVarZzi4.zzb(i11) || zzxfVarZzo != zzxfVar3) {
                                            if (!zzmnVar4.zzR()) {
                                                zzmnVar4.zzH(zzak(zzznVarZzi4.zzc[i11]), zzlqVarZzf5.zzc[i11], zzlqVarZzf5.zzf(), zzlqVarZzf5.zze(), zzlqVarZzf5.zzf.zza);
                                            } else if (zzmnVar4.zzW()) {
                                                zzA(zzmnVar4);
                                            } else {
                                                z10 = true;
                                            }
                                        }
                                    }
                                    i11++;
                                } else if (!z10) {
                                    zzB();
                                }
                            }
                        }
                        boolean z11 = false;
                        while (zzai() && !this.zzz && (zzlqVarZze3 = this.zzq.zze()) != null && (zzlqVarZzg = zzlqVarZze3.zzg()) != null && this.zzI >= zzlqVarZzg.zzf() && zzlqVarZzg.zzg) {
                            if (z11) {
                                zzJ();
                            }
                            zzlq zzlqVarZza = this.zzq.zza();
                            zzlqVarZza.getClass();
                            if (this.zzv.zzb.zza.equals(zzlqVarZza.zzf.zza.zza)) {
                                zzvo zzvoVar3 = this.zzv.zzb;
                                if (zzvoVar3.zzb == -1) {
                                    zzvo zzvoVar4 = zzlqVarZza.zzf.zza;
                                    if (zzvoVar4.zzb == -1 && zzvoVar3.zze != zzvoVar4.zze) {
                                        z7 = true;
                                    }
                                }
                                zzlr zzlrVar = zzlqVarZza.zzf;
                                zzvo zzvoVar5 = zzlrVar.zza;
                                long j5 = zzlrVar.zzb;
                                this.zzv = zzz(zzvoVar5, j5, zzlrVar.zzc, j5, !z7, 0);
                                zzN();
                                zzaa();
                                if (this.zzv.zze == 3) {
                                    zzV();
                                }
                                zzznVarZzi = this.zzq.zze().zzi();
                                i4 = 0;
                                while (true) {
                                    int length6 = this.zza.length;
                                    if (i4 < 2) {
                                        if (zzznVarZzi.zzb(i4)) {
                                            this.zza[i4].zzs();
                                        }
                                        i4++;
                                    }
                                }
                                z11 = true;
                            }
                            z7 = false;
                            zzlr zzlrVar2 = zzlqVarZza.zzf;
                            zzvo zzvoVar6 = zzlrVar2.zza;
                            long j6 = zzlrVar2.zzb;
                            this.zzv = zzz(zzvoVar6, j6, zzlrVar2.zzc, j6, !z7, 0);
                            zzN();
                            zzaa();
                            if (this.zzv.zze == 3) {
                                zzV();
                            }
                            zzznVarZzi = this.zzq.zze().zzi();
                            i4 = 0;
                            while (true) {
                                int length7 = this.zza.length;
                                if (i4 < 2) {
                                    if (zzznVarZzi.zzb(i4)) {
                                        this.zza[i4].zzs();
                                    }
                                    i4++;
                                }
                            }
                            z11 = true;
                        }
                        i2 = 3;
                        i6 = 4;
                    }
                    int i12 = this.zzv.zze;
                    if (i12 != 1 && i12 != i6) {
                        zzlq zzlqVarZze4 = this.zzq.zze();
                        if (zzlqVarZze4 == null) {
                            zzQ(jUptimeMillis, 10L);
                        } else {
                            Trace.beginSection("doSomeWork");
                            zzaa();
                            if (zzlqVarZze4.zzd) {
                                long jZzr = zzgd.zzr(SystemClock.elapsedRealtime());
                                zzlqVarZze4.zza.zzj(this.zzv.zzr - this.zzm, false);
                                z3 = true;
                                z4 = true;
                                int i13 = 0;
                                while (true) {
                                    zzmn[] zzmnVarArr5 = this.zza;
                                    int length8 = zzmnVarArr5.length;
                                    if (i13 < 2) {
                                        zzmn zzmnVar5 = zzmnVarArr5[i13];
                                        if (zzaf(zzmnVar5)) {
                                            zzmnVar5.zzV(this.zzI, jZzr);
                                            z3 = z3 && zzmnVar5.zzW();
                                            boolean z12 = zzlqVarZze4.zzc[i13] != zzmnVar5.zzo();
                                            boolean z13 = z12 || (!z12 && zzmnVar5.zzQ()) || zzmnVar5.zzX() || zzmnVar5.zzW();
                                            z4 = z4 && z13;
                                            if (!z13) {
                                                zzmnVar5.zzv();
                                            }
                                        }
                                        i13++;
                                    }
                                }
                            } else {
                                zzlqVarZze4.zza.zzk();
                                z3 = true;
                                z4 = true;
                            }
                            long j7 = zzlqVarZze4.zzf.zze;
                            if (z3 && zzlqVarZze4.zzd && (j7 == -9223372036854775807L || j7 <= this.zzv.zzr)) {
                                if (this.zzz) {
                                    this.zzz = false;
                                    zzT(false, this.zzv.zzm, false, 5);
                                }
                                if (zzlqVarZze4.zzf.zzi) {
                                    zzU(i6);
                                    zzX();
                                } else {
                                    zzmgVar = this.zzv;
                                    if (zzmgVar.zze != 2) {
                                        if (this.zzv.zze == i2) {
                                            if (this.zzG == 0) {
                                                if (!zzag()) {
                                                    zzac(zzai(), false);
                                                    zzU(2);
                                                    if (this.zzA) {
                                                        for (zzlqVarZze = this.zzq.zze(); zzlqVarZze != null; zzlqVarZze = zzlqVarZze.zzg()) {
                                                            for (zzzg zzzgVar : zzlqVarZze.zzi().zzc) {
                                                            }
                                                        }
                                                        this.zzO.zzc();
                                                    }
                                                    zzX();
                                                }
                                            } else if (!z4) {
                                                zzac(zzai(), false);
                                                zzU(2);
                                                if (this.zzA) {
                                                    while (zzlqVarZze != null) {
                                                        while (i3 < r5) {
                                                        }
                                                    }
                                                    this.zzO.zzc();
                                                }
                                                zzX();
                                            }
                                        }
                                    } else if (this.zzG == 0) {
                                        if (z4) {
                                            if (zzmgVar.zzg) {
                                                zzlqVarZze2 = this.zzq.zze();
                                                if (zzaj(this.zzv.zza, zzlqVarZze2.zzf.zza)) {
                                                    jZzb = this.zzO.zzb();
                                                } else {
                                                    jZzb = -9223372036854775807L;
                                                }
                                                zzlqVarZzd = this.zzq.zzd();
                                                if (zzlqVarZzd.zzr()) {
                                                    z5 = false;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (zzlqVarZzd.zzf.zza.zzb()) {
                                                    z6 = false;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (!z5) {
                                                }
                                            }
                                            zzU(i2);
                                            this.zzL = null;
                                            if (zzai()) {
                                                zzac(false, false);
                                                this.zzn.zzh();
                                                zzV();
                                            }
                                        }
                                        if (this.zzv.zze == i2) {
                                            if (this.zzG == 0) {
                                                if (!zzag()) {
                                                    zzac(zzai(), false);
                                                    zzU(2);
                                                    if (this.zzA) {
                                                        while (zzlqVarZze != null) {
                                                            while (i3 < r5) {
                                                            }
                                                        }
                                                        this.zzO.zzc();
                                                    }
                                                    zzX();
                                                }
                                            } else if (!z4) {
                                                zzac(zzai(), false);
                                                zzU(2);
                                                if (this.zzA) {
                                                    while (zzlqVarZze != null) {
                                                        while (i3 < r5) {
                                                        }
                                                    }
                                                    this.zzO.zzc();
                                                }
                                                zzX();
                                            }
                                        }
                                    } else if (zzag()) {
                                        zzU(i2);
                                        this.zzL = null;
                                        if (zzai()) {
                                            zzac(false, false);
                                            this.zzn.zzh();
                                            zzV();
                                        }
                                    } else if (this.zzv.zze == i2) {
                                        if (this.zzG == 0) {
                                            if (!zzag()) {
                                                zzac(zzai(), false);
                                                zzU(2);
                                                if (this.zzA) {
                                                    while (zzlqVarZze != null) {
                                                        while (i3 < r5) {
                                                        }
                                                    }
                                                    this.zzO.zzc();
                                                }
                                                zzX();
                                            }
                                        } else if (!z4) {
                                            zzac(zzai(), false);
                                            zzU(2);
                                            if (this.zzA) {
                                                while (zzlqVarZze != null) {
                                                    while (i3 < r5) {
                                                    }
                                                }
                                                this.zzO.zzc();
                                            }
                                            zzX();
                                        }
                                    }
                                }
                            } else {
                                zzmgVar = this.zzv;
                                if (zzmgVar.zze != 2) {
                                    if (this.zzv.zze == i2) {
                                        if (this.zzG == 0) {
                                            if (!zzag()) {
                                                zzac(zzai(), false);
                                                zzU(2);
                                                if (this.zzA) {
                                                    while (zzlqVarZze != null) {
                                                        while (i3 < r5) {
                                                        }
                                                    }
                                                    this.zzO.zzc();
                                                }
                                                zzX();
                                            }
                                        } else if (!z4) {
                                            zzac(zzai(), false);
                                            zzU(2);
                                            if (this.zzA) {
                                                while (zzlqVarZze != null) {
                                                    while (i3 < r5) {
                                                    }
                                                }
                                                this.zzO.zzc();
                                            }
                                            zzX();
                                        }
                                    }
                                } else if (this.zzG == 0) {
                                    if (z4) {
                                        if (zzmgVar.zzg) {
                                            zzlqVarZze2 = this.zzq.zze();
                                            if (zzaj(this.zzv.zza, zzlqVarZze2.zzf.zza)) {
                                                jZzb = this.zzO.zzb();
                                            } else {
                                                jZzb = -9223372036854775807L;
                                            }
                                            zzlqVarZzd = this.zzq.zzd();
                                            if (zzlqVarZzd.zzr() || !zzlqVarZzd.zzf.zzi) {
                                                z5 = false;
                                            } else {
                                                z5 = true;
                                            }
                                            if (zzlqVarZzd.zzf.zza.zzb() || zzlqVarZzd.zzd) {
                                                z6 = false;
                                            } else {
                                                z6 = true;
                                            }
                                            if (!z5 || z6 || this.zzf.zzi(this.zzt, this.zzv.zza, zzlqVarZze2.zzf.zza, zzt(), this.zzn.zzc().zzc, this.zzA, jZzb)) {
                                            }
                                        }
                                        zzU(i2);
                                        this.zzL = null;
                                        if (zzai()) {
                                            zzac(false, false);
                                            this.zzn.zzh();
                                            zzV();
                                        }
                                    }
                                    if (this.zzv.zze == i2) {
                                        if (this.zzG == 0) {
                                            if (!zzag()) {
                                                zzac(zzai(), false);
                                                zzU(2);
                                                if (this.zzA) {
                                                    while (zzlqVarZze != null) {
                                                        while (i3 < r5) {
                                                        }
                                                    }
                                                    this.zzO.zzc();
                                                }
                                                zzX();
                                            }
                                        } else if (!z4) {
                                            zzac(zzai(), false);
                                            zzU(2);
                                            if (this.zzA) {
                                                while (zzlqVarZze != null) {
                                                    while (i3 < r5) {
                                                    }
                                                }
                                                this.zzO.zzc();
                                            }
                                            zzX();
                                        }
                                    }
                                } else if (zzag()) {
                                    zzU(i2);
                                    this.zzL = null;
                                    if (zzai()) {
                                        zzac(false, false);
                                        this.zzn.zzh();
                                        zzV();
                                    }
                                } else if (this.zzv.zze == i2) {
                                    if (this.zzG == 0) {
                                        if (!zzag()) {
                                            zzac(zzai(), false);
                                            zzU(2);
                                            if (this.zzA) {
                                                while (zzlqVarZze != null) {
                                                    while (i3 < r5) {
                                                    }
                                                }
                                                this.zzO.zzc();
                                            }
                                            zzX();
                                        }
                                    } else if (!z4) {
                                        zzac(zzai(), false);
                                        zzU(2);
                                        if (this.zzA) {
                                            while (zzlqVarZze != null) {
                                                while (i3 < r5) {
                                                }
                                            }
                                            this.zzO.zzc();
                                        }
                                        zzX();
                                    }
                                }
                            }
                            int i14 = 2;
                            if (this.zzv.zze == 2) {
                                int i15 = 0;
                                while (true) {
                                    zzmn[] zzmnVarArr6 = this.zza;
                                    int length9 = zzmnVarArr6.length;
                                    if (i15 < i14) {
                                        if (zzaf(zzmnVarArr6[i15]) && this.zza[i15].zzo() == zzlqVarZze4.zzc[i15]) {
                                            this.zza[i15].zzv();
                                        }
                                        i15++;
                                        i14 = 2;
                                    } else {
                                        zzmg zzmgVar3 = this.zzv;
                                        if (zzmgVar3.zzg || zzmgVar3.zzq >= 500000 || !zzae()) {
                                            this.zzM = -9223372036854775807L;
                                        } else if (this.zzM == -9223372036854775807L) {
                                            this.zzM = SystemClock.elapsedRealtime();
                                        } else if (SystemClock.elapsedRealtime() - this.zzM >= 4000) {
                                            throw new IllegalStateException("Playback stuck buffering and not loading");
                                        }
                                    }
                                }
                            } else {
                                this.zzM = -9223372036854775807L;
                            }
                            boolean z14 = zzai() && this.zzv.zze == i2;
                            boolean z15 = this.zzv.zzo;
                            int i16 = this.zzv.zze;
                            if (i16 != i6) {
                                if (z14 || i16 == 2) {
                                    zzQ(jUptimeMillis, 10L);
                                } else if (i16 == i2 && this.zzG != 0) {
                                    zzQ(jUptimeMillis, 1000L);
                                }
                            }
                            Trace.endSection();
                        }
                    }
                    break;
                case 3:
                    zzlg zzlgVar = (zzlg) message.obj;
                    this.zzw.zza(1);
                    Pair pairZzy = zzy(this.zzv.zza, zzlgVar, true, this.zzD, this.zzE, this.zzk, this.zzl);
                    if (pairZzy == null) {
                        Pair pairZzx = zzx(this.zzv.zza);
                        zzvoVar = (zzvo) pairZzx.first;
                        long jLongValue2 = ((Long) pairZzx.second).longValue();
                        j = -9223372036854775807L;
                        z8 = !this.zzv.zza.zzo();
                        jLongValue = jLongValue2;
                    } else {
                        Object obj = pairZzy.first;
                        jLongValue = ((Long) pairZzy.second).longValue();
                        j = zzlgVar.zzc == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                        zzvo zzvoVarZzi = this.zzq.zzi(this.zzv.zza, obj, jLongValue);
                        if (zzvoVarZzi.zzb()) {
                            this.zzv.zza.zzn(zzvoVarZzi.zza, this.zzl);
                            if (this.zzl.zze(zzvoVarZzi.zzb) == zzvoVarZzi.zzc) {
                                this.zzl.zzj();
                            }
                            zzvoVar = zzvoVarZzi;
                            jLongValue = 0;
                            z8 = true;
                        } else {
                            z8 = zzlgVar.zzc == -9223372036854775807L;
                            zzvoVar = zzvoVarZzi;
                        }
                    }
                    try {
                        try {
                            if (!this.zzv.zza.zzo()) {
                                if (pairZzy == null) {
                                    if (this.zzv.zze != 1) {
                                        zzU(4);
                                    }
                                    zzM(false, true, false, true);
                                } else {
                                    if (zzvoVar.equals(this.zzv.zzb)) {
                                        zzlq zzlqVarZze5 = this.zzq.zze();
                                        jZza = (zzlqVarZze5 == null || !zzlqVarZze5.zzd || jLongValue == 0) ? jLongValue : zzlqVarZze5.zza.zza(jLongValue, this.zzu);
                                        zzvoVar2 = zzvoVar;
                                        try {
                                            if (zzgd.zzu(jZza) == zzgd.zzu(this.zzv.zzr) && ((i5 = (zzmgVar2 = this.zzv).zze) == 2 || i5 == 3)) {
                                                long j8 = zzmgVar2.zzr;
                                                zzmgVarZzz = zzz(zzvoVar2, j8, j, j8, z8, 2);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th = th;
                                            th2 = th;
                                            j2 = jLongValue;
                                            this.zzv = zzz(zzvoVar2, j2, j, j2, z8, 2);
                                            throw th2;
                                        }
                                    } else {
                                        zzvoVar2 = zzvoVar;
                                        jZza = jLongValue;
                                    }
                                    long jZzv = zzv(zzvoVar2, jZza, this.zzv.zze == 4);
                                    z8 |= jLongValue != jZzv;
                                    try {
                                        zzmg zzmgVar4 = this.zzv;
                                        zzdc zzdcVar2 = zzmgVar4.zza;
                                        zzab(zzdcVar2, zzvoVar2, zzdcVar2, zzmgVar4.zzb, j, true);
                                        j3 = jZzv;
                                        zzmgVarZzz = zzz(zzvoVar2, j3, j, j3, z8, 2);
                                    } catch (Throwable th4) {
                                        j2 = jZzv;
                                        th2 = th4;
                                        this.zzv = zzz(zzvoVar2, j2, j, j2, z8, 2);
                                        throw th2;
                                    }
                                }
                                this.zzv = zzmgVarZzz;
                            } else {
                                this.zzH = zzlgVar;
                            }
                            j3 = jLongValue;
                            zzvoVar2 = zzvoVar;
                            zzmgVarZzz = zzz(zzvoVar2, j3, j, j3, z8, 2);
                            this.zzv = zzmgVarZzz;
                        } catch (Throwable th5) {
                            th = th5;
                            zzvoVar2 = zzvoVar;
                            th2 = th;
                            j2 = jLongValue;
                            this.zzv = zzz(zzvoVar2, j2, j, j2, z8, 2);
                            throw th2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        zzvoVar2 = zzvoVar;
                    }
                    break;
                case 4:
                    zzS((zzcl) message.obj);
                    zzG(this.zzn.zzc(), true);
                    break;
                case 5:
                    this.zzu = (zzmr) message.obj;
                    break;
                case 6:
                    zzW(false, true);
                    break;
                case 7:
                    try {
                        zzM(true, false, true, false);
                        int i17 = 0;
                        while (true) {
                            int length10 = this.zza.length;
                            if (i17 >= 2) {
                                this.zzf.zzd(this.zzt);
                                zzU(1);
                                HandlerThread handlerThread = this.zzi;
                                if (handlerThread != null) {
                                    handlerThread.quit();
                                }
                                synchronized (this) {
                                    this.zzx = true;
                                    notifyAll();
                                    break;
                                }
                                return true;
                            }
                            this.zzc[i17].zzp();
                            this.zza[i17].zzG();
                            i17++;
                        }
                    } catch (Throwable th7) {
                        HandlerThread handlerThread2 = this.zzi;
                        if (handlerThread2 != null) {
                            handlerThread2.quit();
                        }
                        synchronized (this) {
                            this.zzx = true;
                            notifyAll();
                            throw th7;
                        }
                    }
                    break;
                case 8:
                    if (this.zzq.zzm((zzvm) message.obj)) {
                        zzlq zzlqVarZzd2 = this.zzq.zzd();
                        zzlqVarZzd2.zzl(this.zzn.zzc().zzc, this.zzv.zza);
                        zzZ(zzlqVarZzd2.zzf.zza, zzlqVarZzd2.zzh(), zzlqVarZzd2.zzi());
                        if (zzlqVarZzd2 == this.zzq.zze()) {
                            zzO(zzlqVarZzd2.zzf.zzb);
                            zzB();
                            zzmg zzmgVar5 = this.zzv;
                            zzvo zzvoVar7 = zzmgVar5.zzb;
                            long j9 = zzlqVarZzd2.zzf.zzb;
                            this.zzv = zzz(zzvoVar7, j9, zzmgVar5.zzc, j9, false, 5);
                        }
                        zzI();
                    }
                    break;
                case 9:
                    if (this.zzq.zzm((zzvm) message.obj)) {
                        this.zzq.zzl(this.zzI);
                        zzI();
                    }
                    break;
                case 10:
                    zzK();
                    break;
                case 11:
                    int i18 = message.arg1;
                    this.zzD = i18;
                    if (!this.zzq.zzq(this.zzv.zza, i18)) {
                        zzR(true);
                    }
                    zzE(false);
                    break;
                case 12:
                    boolean z16 = message.arg1 != 0;
                    this.zzE = z16;
                    if (!this.zzq.zzr(this.zzv.zza, z16)) {
                        zzR(true);
                    }
                    zzE(false);
                    break;
                case 13:
                    boolean z17 = message.arg1 != 0;
                    AtomicBoolean atomicBoolean = (AtomicBoolean) message.obj;
                    if (this.zzF != z17) {
                        this.zzF = z17;
                        if (!z17) {
                            zzmn[] zzmnVarArr7 = this.zza;
                            int length11 = zzmnVarArr7.length;
                            for (int i19 = 0; i19 < 2; i19++) {
                                zzmn zzmnVar6 = zzmnVarArr7[i19];
                                if (!zzaf(zzmnVar6) && this.zzb.remove(zzmnVar6)) {
                                    zzmnVar6.zzI();
                                }
                            }
                        }
                    }
                    if (atomicBoolean != null) {
                        synchronized (this) {
                            atomicBoolean.set(true);
                            notifyAll();
                        }
                    }
                    break;
                case 14:
                    zzmj zzmjVar = (zzmj) message.obj;
                    if (zzmjVar.zzb() == this.zzj) {
                        zzal(zzmjVar);
                        int i20 = this.zzv.zze;
                        if (i20 == 3 || i20 == 2) {
                            this.zzh.zzi(2);
                        }
                    } else {
                        this.zzh.zzc(15, zzmjVar).zza();
                    }
                    break;
                case 15:
                    final zzmj zzmjVar2 = (zzmj) message.obj;
                    Looper looperZzb = zzmjVar2.zzb();
                    if (looperZzb.getThread().isAlive()) {
                        this.zzp.zzb(looperZzb, null).zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzky
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzlh.zzr(zzmjVar2);
                            }
                        });
                    } else {
                        zzfk.zzf("TAG", "Trying to send message on a dead thread.");
                        zzmjVar2.zzh(false);
                    }
                    break;
                case 16:
                    zzG((zzcl) message.obj, false);
                    break;
                case 17:
                    zzlc zzlcVar = (zzlc) message.obj;
                    this.zzw.zza(1);
                    if (zzlcVar.zzb != -1) {
                        this.zzH = new zzlg(new zzml(zzlcVar.zza, zzlcVar.zzd), zzlcVar.zzb, zzlcVar.zzc);
                    }
                    zzF(this.zzr.zzn(zzlcVar.zza, zzlcVar.zzd), false);
                    break;
                case 18:
                    zzlc zzlcVar2 = (zzlc) message.obj;
                    int iZza = message.arg1;
                    this.zzw.zza(1);
                    zzmf zzmfVar = this.zzr;
                    if (iZza == -1) {
                        iZza = zzmfVar.zza();
                    }
                    zzF(zzmfVar.zzk(iZza, zzlcVar2.zza, zzlcVar2.zzd), false);
                    break;
                case 19:
                    zzld zzldVar = (zzld) message.obj;
                    this.zzw.zza(1);
                    zzmf zzmfVar2 = this.zzr;
                    int i21 = zzldVar.zza;
                    int i22 = zzldVar.zzb;
                    int i23 = zzldVar.zzc;
                    zzxi zzxiVar = zzldVar.zzd;
                    zzF(zzmfVar2.zzl(0, 0, 0, null), false);
                    break;
                case 20:
                    int i24 = message.arg1;
                    int i25 = message.arg2;
                    zzxi zzxiVar2 = (zzxi) message.obj;
                    this.zzw.zza(1);
                    zzF(this.zzr.zzm(i24, i25, zzxiVar2), false);
                    break;
                case 21:
                    zzxi zzxiVar3 = (zzxi) message.obj;
                    this.zzw.zza(1);
                    zzF(this.zzr.zzo(zzxiVar3), false);
                    break;
                case 22:
                    zzF(this.zzr.zzb(), true);
                    break;
                case 23:
                    this.zzy = message.arg1 != 0;
                    zzN();
                    if (this.zzz && this.zzq.zzf() != this.zzq.zze()) {
                        zzR(true);
                        zzE(false);
                    }
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    zzL();
                    break;
                case 26:
                    zzL();
                    break;
                case 27:
                    int i26 = message.arg1;
                    int i27 = message.arg2;
                    List list = (List) message.obj;
                    this.zzw.zza(1);
                    zzF(this.zzr.zzc(i26, i27, list), false);
                    break;
            }
        } catch (zzch e) {
            zzD(e, e.zzb == 1 ? true != e.zza ? 3003 : 3001 : 1000);
        } catch (zzhc e2) {
            zzD(e2, e2.zza);
        } catch (zzjh e3) {
            zzjh zzjhVarZza = e3;
            if (zzjhVarZza.zze == 1 && (zzlqVarZzf = this.zzq.zzf()) != null) {
                zzjhVarZza = zzjhVarZza.zza(zzlqVarZzf.zzf.zza);
            }
            if (zzjhVarZza.zzk && (this.zzL == null || (i = zzjhVarZza.zzb) == 5004 || i == 5003)) {
                zzfk.zzg("ExoPlayerImplInternal", "Recoverable renderer error", zzjhVarZza);
                zzjh zzjhVar = this.zzL;
                if (zzjhVar != null) {
                    zzjhVar.addSuppressed(zzjhVarZza);
                    zzjhVarZza = this.zzL;
                } else {
                    this.zzL = zzjhVarZza;
                }
                zzfb zzfbVar = this.zzh;
                zzfbVar.zzk(zzfbVar.zzc(25, zzjhVarZza));
            } else {
                zzjh zzjhVar2 = this.zzL;
                if (zzjhVar2 != null) {
                    zzjhVar2.addSuppressed(zzjhVarZza);
                    zzjhVarZza = this.zzL;
                }
                zzjh zzjhVar3 = zzjhVarZza;
                zzfk.zzd("ExoPlayerImplInternal", "Playback error", zzjhVar3);
                z = true;
                if (zzjhVar3.zze == 1) {
                    zzlt zzltVar = this.zzq;
                    if (zzltVar.zze() != zzltVar.zzf()) {
                        while (true) {
                            zzlt zzltVar2 = this.zzq;
                            if (zzltVar2.zze() == zzltVar2.zzf()) {
                                break;
                            }
                            this.zzq.zza();
                        }
                        zzlq zzlqVarZze6 = this.zzq.zze();
                        zzlqVarZze6.getClass();
                        zzlr zzlrVar3 = zzlqVarZze6.zzf;
                        zzvo zzvoVar8 = zzlrVar3.zza;
                        long j10 = zzlrVar3.zzb;
                        this.zzv = zzz(zzvoVar8, j10, zzlrVar3.zzc, j10, true, 0);
                    }
                    z2 = false;
                    z = true;
                } else {
                    z2 = false;
                }
                zzW(z, z2);
                this.zzv = this.zzv.zzd(zzjhVar3);
            }
            zzJ();
            return z;
        } catch (zzsm e4) {
            zzD(e4, e4.zza);
        } catch (zzup e5) {
            zzD(e5, PointerIconCompat.TYPE_HAND);
        } catch (IOException e6) {
            zzD(e6, 2000);
        } catch (RuntimeException e7) {
            zzjh zzjhVarZzd = zzjh.zzd(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? PointerIconCompat.TYPE_WAIT : 1000);
            zzfk.zzd("ExoPlayerImplInternal", "Playback error", zzjhVarZzd);
            zzW(true, false);
            this.zzv = this.zzv.zzd(zzjhVarZzd);
        }
        z = true;
        zzJ();
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zza(zzcl zzclVar) {
        this.zzh.zzc(16, zzclVar).zza();
    }

    public final Looper zzb() {
        return this.zzj;
    }

    final /* synthetic */ Boolean zze() {
        return Boolean.valueOf(this.zzx);
    }

    @Override // com.google.android.gms.internal.ads.zzxg
    public final /* bridge */ /* synthetic */ void zzg(zzxh zzxhVar) {
        this.zzh.zzc(9, (zzvm) zzxhVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzme
    public final void zzh() {
        this.zzh.zzi(22);
    }

    @Override // com.google.android.gms.internal.ads.zzvl
    public final void zzi(zzvm zzvmVar) {
        this.zzh.zzc(8, zzvmVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzzl
    public final void zzj() {
        this.zzh.zzi(10);
    }

    public final void zzk() {
        this.zzh.zzb(0).zza();
    }

    public final void zzl(zzdc zzdcVar, int i, long j) {
        this.zzh.zzc(3, new zzlg(zzdcVar, i, j)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzmh
    public final synchronized void zzm(zzmj zzmjVar) {
        if (!this.zzx && this.zzj.getThread().isAlive()) {
            this.zzh.zzc(14, zzmjVar).zza();
            return;
        }
        zzfk.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        zzmjVar.zzh(false);
    }

    public final void zzn(boolean z, int i) {
        this.zzh.zzd(1, z ? 1 : 0, i).zza();
    }

    public final void zzo() {
        this.zzh.zzb(6).zza();
    }

    public final synchronized boolean zzp() {
        if (!this.zzx && this.zzj.getThread().isAlive()) {
            this.zzh.zzi(7);
            zzad(new zzkx(this), this.zzs);
            return this.zzx;
        }
        return true;
    }

    public final void zzq(List list, int i, long j, zzxi zzxiVar) {
        this.zzh.zzc(17, new zzlc(list, zzxiVar, i, j, null)).zza();
    }
}
