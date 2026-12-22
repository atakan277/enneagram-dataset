package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.core.view.PointerIconCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkw extends zzm implements zzjr {
    public static final /* synthetic */ int zzd = 0;
    private final zzmw zzA;
    private final long zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private int zzF;
    private zzmr zzG;
    private zzcp zzH;
    private zzca zzI;
    private zzca zzJ;
    private zzan zzK;
    private zzan zzL;
    private Object zzM;
    private Surface zzN;
    private int zzO;
    private zzfv zzP;
    private zzix zzQ;
    private zzix zzR;
    private int zzS;
    private zzk zzT;
    private float zzU;
    private boolean zzV;
    private zzek zzW;
    private boolean zzX;
    private boolean zzY;
    private zzaa zzZ;
    private zzdv zzaa;
    private zzca zzab;
    private zzmg zzac;
    private int zzad;
    private long zzae;
    private final zzjs zzaf;
    private zzxi zzag;
    final zzzn zzb;
    final zzcp zzc;
    private final zzeu zze;
    private final Context zzf;
    private final zzct zzg;
    private final zzmn[] zzh;
    private final zzzm zzi;
    private final zzfb zzj;
    private final zzlh zzk;
    private final zzfh zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzcz zzn;
    private final List zzo;
    private final boolean zzp;
    private final zzvn zzq;
    private final zzmx zzr;
    private final Looper zzs;
    private final zzzu zzt;
    private final zzer zzu;
    private final zzks zzv;
    private final zzku zzw;
    private final zzir zzx;
    private final zziv zzy;
    private final zzmv zzz;

    static {
        zzbv.zzb("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.ads.zzmx, com.google.android.gms.internal.ads.zzzt, java.lang.Object] */
    public zzkw(zzjq zzjqVar, zzct zzctVar) {
        zzeu zzeuVar = new zzeu(zzer.zza);
        this.zze = zzeuVar;
        try {
            zzfk.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0-alpha01] [" + zzgd.zze + "]");
            Context applicationContext = zzjqVar.zza.getApplicationContext();
            this.zzf = applicationContext;
            ?? Apply = zzjqVar.zzh.apply(zzjqVar.zzb);
            this.zzr = Apply;
            this.zzT = zzjqVar.zzj;
            this.zzO = zzjqVar.zzk;
            this.zzV = false;
            this.zzB = zzjqVar.zzo;
            zzks zzksVar = new zzks(this, null);
            this.zzv = zzksVar;
            zzku zzkuVar = new zzku(null == true ? 1 : 0);
            this.zzw = zzkuVar;
            Handler handler = new Handler(zzjqVar.zzi);
            zzmn[] zzmnVarArrZza = ((zzjj) zzjqVar.zzc).zza.zza(handler, zzksVar, zzksVar, zzksVar, zzksVar);
            this.zzh = zzmnVarArrZza;
            int length = zzmnVarArrZza.length;
            zzzm zzzmVar = (zzzm) zzjqVar.zze.zza();
            this.zzi = zzzmVar;
            this.zzq = zzjq.zza(((zzjk) zzjqVar.zzd).zza);
            zzzy zzzyVarZzg = zzzy.zzg(((zzjn) zzjqVar.zzg).zza);
            this.zzt = zzzyVarZzg;
            this.zzp = zzjqVar.zzl;
            this.zzG = zzjqVar.zzm;
            Looper looper = zzjqVar.zzi;
            this.zzs = looper;
            zzer zzerVar = zzjqVar.zzb;
            this.zzu = zzerVar;
            this.zzg = zzctVar;
            zzfh zzfhVar = new zzfh(looper, zzerVar, new zzff() { // from class: com.google.android.gms.internal.ads.zzkm
                @Override // com.google.android.gms.internal.ads.zzff
                public final void zza(Object obj, zzah zzahVar) {
                }
            });
            this.zzl = zzfhVar;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzm = copyOnWriteArraySet;
            this.zzo = new ArrayList();
            this.zzag = new zzxi(0);
            int length2 = zzmnVarArrZza.length;
            zzzn zzznVar = new zzzn(new zzmq[2], new zzzg[2], zzdp.zza, null);
            this.zzb = zzznVar;
            this.zzn = new zzcz();
            zzcn zzcnVar = new zzcn();
            zzcnVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzzmVar.zzn();
            zzcnVar.zzd(29, true);
            zzcnVar.zzd(23, false);
            zzcnVar.zzd(25, false);
            zzcnVar.zzd(33, false);
            zzcnVar.zzd(26, false);
            zzcnVar.zzd(34, false);
            zzcp zzcpVarZze = zzcnVar.zze();
            this.zzc = zzcpVarZze;
            zzcn zzcnVar2 = new zzcn();
            zzcnVar2.zzb(zzcpVarZze);
            zzcnVar2.zza(4);
            zzcnVar2.zza(10);
            this.zzH = zzcnVar2.zze();
            this.zzj = zzerVar.zzb(looper, null);
            zzjs zzjsVar = new zzjs(this);
            this.zzaf = zzjsVar;
            this.zzac = zzmg.zzg(zzznVar);
            Apply.zzR(zzctVar, looper);
            this.zzk = new zzlh(zzmnVarArrZza, zzzmVar, zzznVar, (zzlk) zzjqVar.zzf.zza(), zzzyVarZzg, 0, false, Apply, this.zzG, zzjqVar.zzs, zzjqVar.zzn, false, looper, zzerVar, zzjsVar, zzgd.zza < 31 ? new zzpj(zzjqVar.zzr) : zzkn.zza(applicationContext, this, zzjqVar.zzp, zzjqVar.zzr), null);
            this.zzU = 1.0f;
            this.zzI = zzca.zza;
            zzca zzcaVar = zzca.zza;
            this.zzJ = zzcaVar;
            this.zzab = zzcaVar;
            int iGenerateAudioSessionId = -1;
            this.zzad = -1;
            AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
            if (audioManager != null) {
                iGenerateAudioSessionId = audioManager.generateAudioSessionId();
            }
            this.zzS = iGenerateAudioSessionId;
            this.zzW = zzek.zza;
            this.zzX = true;
            Apply.getClass();
            zzfhVar.zzb(Apply);
            zzzyVarZzg.zze(new Handler(looper), Apply);
            copyOnWriteArraySet.add(zzksVar);
            this.zzx = new zzir(zzjqVar.zza, handler, zzksVar);
            this.zzy = new zziv(zzjqVar.zza, handler, zzksVar);
            zzgd.zzG(null, null);
            this.zzz = new zzmv(zzjqVar.zza);
            this.zzA = new zzmw(zzjqVar.zza);
            this.zzZ = new zzy(0).zza();
            this.zzaa = zzdv.zza;
            this.zzP = zzfv.zza;
            zzzmVar.zzk(this.zzT);
            zzag(1, 10, Integer.valueOf(this.zzS));
            zzag(2, 10, Integer.valueOf(this.zzS));
            zzag(1, 3, this.zzT);
            zzag(2, 4, Integer.valueOf(this.zzO));
            zzag(2, 5, 0);
            zzag(1, 9, Boolean.valueOf(this.zzV));
            zzag(2, 7, zzkuVar);
            zzag(6, 8, zzkuVar);
            zzeuVar.zze();
        } catch (Throwable th) {
            this.zze.zze();
            throw th;
        }
    }

    static /* bridge */ /* synthetic */ void zzP(zzkw zzkwVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzkwVar.zzai(surface);
        zzkwVar.zzN = surface;
    }

    private final int zzW(zzmg zzmgVar) {
        return zzmgVar.zza.zzo() ? this.zzad : zzmgVar.zza.zzn(zzmgVar.zzb.zza, this.zzn).zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzX(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    private final long zzY(zzmg zzmgVar) {
        if (!zzmgVar.zzb.zzb()) {
            return zzgd.zzu(zzZ(zzmgVar));
        }
        zzmgVar.zza.zzn(zzmgVar.zzb.zza, this.zzn);
        if (zzmgVar.zzc == -9223372036854775807L) {
            long j = zzmgVar.zza.zze(zzW(zzmgVar), this.zza, 0L).zzn;
            return zzgd.zzu(0L);
        }
        int i = zzgd.zza;
        return zzgd.zzu(zzmgVar.zzc) + zzgd.zzu(0L);
    }

    private final long zzZ(zzmg zzmgVar) {
        if (zzmgVar.zza.zzo()) {
            return zzgd.zzr(this.zzae);
        }
        boolean z = zzmgVar.zzo;
        long j = zzmgVar.zzr;
        if (zzmgVar.zzb.zzb()) {
            return j;
        }
        zzab(zzmgVar.zza, zzmgVar.zzb, j);
        return j;
    }

    private static long zzaa(zzmg zzmgVar) {
        zzdb zzdbVar = new zzdb();
        zzcz zzczVar = new zzcz();
        zzmgVar.zza.zzn(zzmgVar.zzb.zza, zzczVar);
        long j = zzmgVar.zzc;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = zzmgVar.zza.zze(zzczVar.zzd, zzdbVar, 0L).zzn;
        return 0L;
    }

    private final long zzab(zzdc zzdcVar, zzvo zzvoVar, long j) {
        zzdcVar.zzn(zzvoVar.zza, this.zzn);
        return j;
    }

    private final Pair zzac(zzdc zzdcVar, int i, long j) {
        if (zzdcVar.zzo()) {
            this.zzad = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.zzae = j;
            return null;
        }
        if (i == -1 || i >= zzdcVar.zzc()) {
            i = zzdcVar.zzg(false);
            long j2 = zzdcVar.zze(i, this.zza, 0L).zzn;
            j = zzgd.zzu(0L);
        }
        return zzdcVar.zzl(this.zza, this.zzn, i, zzgd.zzr(j));
    }

    private final zzmg zzad(zzmg zzmgVar, zzdc zzdcVar, Pair pair) {
        zzeq.zzd(zzdcVar.zzo() || pair != null);
        zzdc zzdcVar2 = zzmgVar.zza;
        long jZzY = zzY(zzmgVar);
        zzmg zzmgVarZzf = zzmgVar.zzf(zzdcVar);
        if (zzdcVar.zzo()) {
            zzvo zzvoVarZzh = zzmg.zzh();
            long jZzr = zzgd.zzr(this.zzae);
            zzmg zzmgVarZza = zzmgVarZzf.zzb(zzvoVarZzh, jZzr, jZzr, jZzr, 0L, zzxr.zza, this.zzb, zzgbc.zzm()).zza(zzvoVarZzh);
            zzmgVarZza.zzp = zzmgVarZza.zzr;
            return zzmgVarZza;
        }
        Object obj = zzmgVarZzf.zzb.zza;
        int i = zzgd.zza;
        boolean z = !obj.equals(pair.first);
        zzvo zzvoVar = z ? new zzvo(pair.first, -1L) : zzmgVarZzf.zzb;
        long jLongValue = ((Long) pair.second).longValue();
        long jZzr2 = zzgd.zzr(jZzY);
        if (!zzdcVar2.zzo()) {
            zzdcVar2.zzn(obj, this.zzn);
        }
        if (z || jLongValue < jZzr2) {
            zzeq.zzf(!zzvoVar.zzb());
            zzmg zzmgVarZza2 = zzmgVarZzf.zzb(zzvoVar, jLongValue, jLongValue, jLongValue, 0L, z ? zzxr.zza : zzmgVarZzf.zzh, z ? this.zzb : zzmgVarZzf.zzi, z ? zzgbc.zzm() : zzmgVarZzf.zzj).zza(zzvoVar);
            zzmgVarZza2.zzp = jLongValue;
            return zzmgVarZza2;
        }
        if (jLongValue != jZzr2) {
            zzeq.zzf(!zzvoVar.zzb());
            long jMax = Math.max(0L, zzmgVarZzf.zzq - (jLongValue - jZzr2));
            long j = zzmgVarZzf.zzp;
            if (zzmgVarZzf.zzk.equals(zzmgVarZzf.zzb)) {
                j = jLongValue + jMax;
            }
            zzmg zzmgVarZzb = zzmgVarZzf.zzb(zzvoVar, jLongValue, jLongValue, jLongValue, jMax, zzmgVarZzf.zzh, zzmgVarZzf.zzi, zzmgVarZzf.zzj);
            zzmgVarZzb.zzp = j;
            return zzmgVarZzb;
        }
        int iZza = zzdcVar.zza(zzmgVarZzf.zzk.zza);
        if (iZza != -1 && zzdcVar.zzd(iZza, this.zzn, false).zzd == zzdcVar.zzn(zzvoVar.zza, this.zzn).zzd) {
            return zzmgVarZzf;
        }
        zzdcVar.zzn(zzvoVar.zza, this.zzn);
        long jZzh = zzvoVar.zzb() ? this.zzn.zzh(zzvoVar.zzb, zzvoVar.zzc) : this.zzn.zze;
        zzmg zzmgVarZza3 = zzmgVarZzf.zzb(zzvoVar, zzmgVarZzf.zzr, zzmgVarZzf.zzr, zzmgVarZzf.zzd, jZzh - zzmgVarZzf.zzr, zzmgVarZzf.zzh, zzmgVarZzf.zzi, zzmgVarZzf.zzj).zza(zzvoVar);
        zzmgVarZza3.zzp = jZzh;
        return zzmgVarZza3;
    }

    private final zzmj zzae(zzmi zzmiVar) {
        int iZzW = zzW(this.zzac);
        zzdc zzdcVar = this.zzac.zza;
        int i = iZzW == -1 ? 0 : iZzW;
        zzer zzerVar = this.zzu;
        zzlh zzlhVar = this.zzk;
        return new zzmj(zzlhVar, zzmiVar, zzdcVar, i, zzerVar, zzlhVar.zzb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaf(final int i, final int i2) {
        if (i == this.zzP.zzb() && i2 == this.zzP.zza()) {
            return;
        }
        this.zzP = new zzfv(i, i2);
        zzfh zzfhVar = this.zzl;
        zzfhVar.zzd(24, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkj
            @Override // com.google.android.gms.internal.ads.zzfe
            public final void zza(Object obj) {
                int i3 = zzkw.zzd;
                ((zzcq) obj).zzo(i, i2);
            }
        });
        zzfhVar.zzc();
        zzag(2, 14, new zzfv(i, i2));
    }

    private final void zzag(int i, int i2, Object obj) {
        zzmn[] zzmnVarArr = this.zzh;
        int length = zzmnVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzmn zzmnVar = zzmnVarArr[i3];
            if (zzmnVar.zzb() == i) {
                zzmj zzmjVarZzae = zzae(zzmnVar);
                zzmjVarZzae.zzf(i2);
                zzmjVarZzae.zze(obj);
                zzmjVarZzae.zzd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzah() {
        zzag(1, 2, Float.valueOf(this.zzU * this.zzy.zza()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzai(Object obj) {
        ArrayList arrayList = new ArrayList();
        zzmn[] zzmnVarArr = this.zzh;
        int length = zzmnVarArr.length;
        boolean z = false;
        for (int i = 0; i < 2; i++) {
            zzmn zzmnVar = zzmnVarArr[i];
            if (zzmnVar.zzb() == 2) {
                zzmj zzmjVarZzae = zzae(zzmnVar);
                zzmjVarZzae.zzf(1);
                zzmjVarZzae.zze(obj);
                zzmjVarZzae.zzd();
                arrayList.add(zzmjVarZzae);
            }
        }
        Object obj2 = this.zzM;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((zzmj) it.next()).zzi(this.zzB);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj3 = this.zzM;
            Surface surface = this.zzN;
            if (obj3 == surface) {
                surface.release();
                this.zzN = null;
            }
        }
        this.zzM = obj;
        if (z) {
            zzaj(zzjh.zzd(new zzli(3), PointerIconCompat.TYPE_HELP));
        }
    }

    private final void zzaj(zzjh zzjhVar) {
        zzmg zzmgVar = this.zzac;
        zzmg zzmgVarZza = zzmgVar.zza(zzmgVar.zzb);
        zzmgVarZza.zzp = zzmgVarZza.zzr;
        zzmgVarZza.zzq = 0L;
        zzmg zzmgVarZze = zzmgVarZza.zze(1);
        if (zzjhVar != null) {
            zzmgVarZze = zzmgVarZze.zzd(zzjhVar);
        }
        this.zzC++;
        this.zzk.zzo();
        zzal(zzmgVarZze, 0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzak(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        zzmg zzmgVar = this.zzac;
        if (zzmgVar.zzl == z2 && zzmgVar.zzm == i3) {
            return;
        }
        this.zzC++;
        boolean z3 = zzmgVar.zzo;
        zzmg zzmgVarZzc = zzmgVar.zzc(z2, i3);
        this.zzk.zzn(z2, i3);
        zzal(zzmgVarZzc, 0, i2, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:101:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0300  */
    /* JADX WARN: Code duplicated, block: B:111:0x030e  */
    /* JADX WARN: Code duplicated, block: B:114:0x031e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0332  */
    /* JADX WARN: Code duplicated, block: B:118:0x0342  */
    /* JADX WARN: Code duplicated, block: B:121:0x0351  */
    /* JADX WARN: Code duplicated, block: B:124:0x035f  */
    /* JADX WARN: Code duplicated, block: B:127:0x036c  */
    /* JADX WARN: Code duplicated, block: B:130:0x037f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0394  */
    /* JADX WARN: Code duplicated, block: B:136:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x03df  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:149:0x0401  */
    /* JADX WARN: Code duplicated, block: B:152:0x040d  */
    /* JADX WARN: Code duplicated, block: B:153:0x040f  */
    /* JADX WARN: Code duplicated, block: B:155:0x041f  */
    /* JADX WARN: Code duplicated, block: B:158:0x042a  */
    /* JADX WARN: Code duplicated, block: B:160:0x043e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0440  */
    /* JADX WARN: Code duplicated, block: B:165:0x044f  */
    /* JADX WARN: Code duplicated, block: B:168:0x045f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x047b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x0485  */
    /* JADX WARN: Code duplicated, block: B:181:0x048c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0496  */
    /* JADX WARN: Code duplicated, block: B:189:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:194:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:204:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:212:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[LOOP:1: B:50:0x0136->B:52:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Code duplicated, block: B:58:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:62:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0195  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:69:0x019c  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:84:0x0210  */
    /* JADX WARN: Code duplicated, block: B:85:0x021f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0226  */
    /* JADX WARN: Code duplicated, block: B:88:0x022d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0230  */
    /* JADX WARN: Code duplicated, block: B:91:0x0238  */
    /* JADX WARN: Code duplicated, block: B:92:0x023f  */
    /* JADX WARN: Code duplicated, block: B:96:0x026b  */
    /* JADX WARN: Code duplicated, block: B:97:0x029e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    private final void zzal(final zzmg zzmgVar, final int i, final int i2, boolean z, int i3, long j, int i4, boolean z2) {
        int i5;
        boolean z3;
        boolean z4;
        Pair pair;
        boolean z5;
        int i6;
        boolean zBooleanValue;
        final int iIntValue;
        final zzbu zzbuVar;
        zzby zzbyVarZza;
        List list;
        int i7;
        zzcd zzcdVar;
        int i8;
        zzdc zzdcVarZzn;
        zzca zzcaVarZzu;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        zzzn zzznVar;
        zzzn zzznVar2;
        zzcp zzcpVar;
        zzm zzmVar;
        zzdc zzdcVarZzn2;
        boolean z10;
        zzdc zzdcVarZzn3;
        boolean z11;
        int i9;
        boolean z12;
        ?? r10;
        zzdc zzdcVarZzn4;
        int iZzd;
        boolean z13;
        zzdc zzdcVarZzn5;
        boolean z14;
        long j2;
        zzdc zzdcVarZzn6;
        boolean z15;
        boolean zZzo;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int i10;
        boolean z21;
        boolean z22;
        zzcp zzcpVarZze;
        zzcz zzczVar;
        int i11;
        Object obj;
        zzbu zzbuVar2;
        Object obj2;
        int i12;
        long jZzaa;
        long jZzaa2;
        int iZzd2;
        Object obj3;
        zzbu zzbuVar3;
        Object obj4;
        int iZza;
        long jZzu;
        long jZzu2;
        final int i13 = i3;
        zzmg zzmgVar2 = this.zzac;
        this.zzac = zzmgVar;
        boolean z23 = !zzmgVar2.zza.equals(zzmgVar.zza);
        zzdc zzdcVar = zzmgVar2.zza;
        zzdc zzdcVar2 = zzmgVar.zza;
        if (!zzdcVar2.zzo() || !zzdcVar.zzo()) {
            if (zzdcVar2.zzo() != zzdcVar.zzo()) {
                pair = new Pair(true, 3);
            } else if (zzdcVar.zze(zzdcVar.zzn(zzmgVar2.zzb.zza, this.zzn).zzd, this.zza, 0L).zzc.equals(zzdcVar2.zze(zzdcVar2.zzn(zzmgVar.zzb.zza, this.zzn).zzd, this.zza, 0L).zzc)) {
                if (!z) {
                    i5 = i13;
                    z3 = false;
                } else if (i13 != 0) {
                    i5 = i13;
                    z3 = true;
                } else if (zzmgVar2.zzb.zzd < zzmgVar.zzb.zzd) {
                    pair = new Pair(true, 0);
                    i13 = 0;
                    z4 = true;
                } else {
                    z3 = true;
                    i5 = 0;
                }
                z4 = z3;
                i13 = i5;
                pair = new Pair(false, -1);
            } else {
                if (z) {
                    if (i13 == 0) {
                        i13 = 0;
                        z4 = true;
                        i6 = 1;
                    } else {
                        z4 = true;
                        z5 = true;
                    }
                    pair = new Pair(true, Integer.valueOf(i6));
                } else {
                    z4 = false;
                    z5 = false;
                }
                if (z4 && i13 == 1) {
                    z4 = z5;
                    i6 = 2;
                } else {
                    if (!z23) {
                        throw new IllegalStateException();
                    }
                    i6 = 3;
                }
                pair = new Pair(true, Integer.valueOf(i6));
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (zzmgVar.zza.zzo()) {
                    zzbuVar = null;
                } else {
                    zzbuVar = zzmgVar.zza.zze(zzmgVar.zza.zzn(zzmgVar.zzb.zza, this.zzn).zzd, this.zza, 0L).zze;
                }
                this.zzab = zzca.zza;
            } else {
                zzbuVar = null;
            }
            if (zBooleanValue || !zzmgVar2.zzj.equals(zzmgVar.zzj)) {
                zzbyVarZza = this.zzab.zza();
                list = zzmgVar.zzj;
                for (i7 = 0; i7 < list.size(); i7++) {
                    zzcdVar = (zzcd) list.get(i7);
                    for (i8 = 0; i8 < zzcdVar.zza(); i8++) {
                        zzcdVar.zzb(i8).zza(zzbyVarZza);
                    }
                }
                this.zzab = zzbyVarZza.zzu();
            }
            zzdcVarZzn = zzn();
            if (zzdcVarZzn.zzo()) {
                zzcaVarZzu = this.zzab;
            } else {
                zzbu zzbuVar4 = zzdcVarZzn.zze(zzd(), this.zza, 0L).zze;
                zzby zzbyVarZza2 = this.zzab.zza();
                zzbyVarZza2.zzb(zzbuVar4.zzg);
                zzcaVarZzu = zzbyVarZza2.zzu();
            }
            z6 = !zzcaVarZzu.equals(this.zzI);
            this.zzI = zzcaVarZzu;
            if (zzmgVar2.zzl != zzmgVar.zzl) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (zzmgVar2.zze != zzmgVar.zze) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8 || z7) {
                zzam();
            }
            if (zzmgVar2.zzg != zzmgVar.zzg) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z23) {
                this.zzl.zzd(0, new zzfe() { // from class: com.google.android.gms.internal.ads.zzju
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj5) {
                        int i14 = zzkw.zzd;
                        ((zzcq) obj5).zzp(zzmgVar.zza, i);
                    }
                });
            }
            if (z4) {
                zzczVar = new zzcz();
                if (zzmgVar2.zza.zzo()) {
                    i11 = i4;
                    obj = null;
                    zzbuVar2 = null;
                    obj2 = null;
                    i12 = -1;
                } else {
                    Object obj5 = zzmgVar2.zzb.zza;
                    zzmgVar2.zza.zzn(obj5, zzczVar);
                    int i14 = zzczVar.zzd;
                    int iZza2 = zzmgVar2.zza.zza(obj5);
                    obj2 = obj5;
                    obj = zzmgVar2.zza.zze(i14, this.zza, 0L).zzc;
                    zzbuVar2 = this.zza.zze;
                    i11 = i14;
                    i12 = iZza2;
                }
                if (i13 == 0) {
                    if (zzmgVar2.zzb.zzb()) {
                        zzvo zzvoVar = zzmgVar2.zzb;
                        jZzaa = zzczVar.zzh(zzvoVar.zzb, zzvoVar.zzc);
                        jZzaa2 = zzaa(zzmgVar2);
                    } else {
                        if (zzmgVar2.zzb.zze != -1) {
                            jZzaa = zzaa(this.zzac);
                        } else {
                            jZzaa = zzczVar.zze;
                        }
                        jZzaa2 = jZzaa;
                    }
                } else if (zzmgVar2.zzb.zzb()) {
                    jZzaa = zzmgVar2.zzr;
                    jZzaa2 = zzaa(zzmgVar2);
                } else {
                    jZzaa = zzmgVar2.zzr;
                    jZzaa2 = jZzaa;
                }
                int i15 = zzgd.zza;
                zzvo zzvoVar2 = zzmgVar2.zzb;
                final zzcs zzcsVar = new zzcs(obj, i11, zzbuVar2, obj2, i12, zzgd.zzu(jZzaa), zzgd.zzu(jZzaa2), zzvoVar2.zzb, zzvoVar2.zzc);
                iZzd2 = zzd();
                if (this.zzac.zza.zzo()) {
                    obj3 = null;
                    zzbuVar3 = null;
                    obj4 = null;
                    iZza = -1;
                } else {
                    zzmg zzmgVar3 = this.zzac;
                    Object obj6 = zzmgVar3.zzb.zza;
                    zzmgVar3.zza.zzn(obj6, this.zzn);
                    iZza = this.zzac.zza.zza(obj6);
                    obj3 = this.zzac.zza.zze(iZzd2, this.zza, 0L).zzc;
                    zzbuVar3 = this.zza.zze;
                    obj4 = obj6;
                }
                jZzu = zzgd.zzu(j);
                if (this.zzac.zzb.zzb()) {
                    jZzu2 = zzgd.zzu(zzaa(this.zzac));
                } else {
                    jZzu2 = jZzu;
                }
                zzvo zzvoVar3 = this.zzac.zzb;
                final zzcs zzcsVar2 = new zzcs(obj3, iZzd2, zzbuVar3, obj4, iZza, jZzu, jZzu2, zzvoVar3.zzb, zzvoVar3.zzc);
                this.zzl.zzd(11, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjz
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzm(zzcsVar, zzcsVar2, i13);
                    }
                });
            } else {
                z8 = z8;
                z9 = z9;
            }
            if (zBooleanValue) {
                this.zzl.zzd(1, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkb
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzd(zzbuVar, iIntValue);
                    }
                });
            }
            if (zzmgVar2.zzf != zzmgVar.zzf) {
                this.zzl.zzd(10, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkc
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzk(zzmgVar.zzf);
                    }
                });
                if (zzmgVar.zzf != null) {
                    this.zzl.zzd(10, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkd
                        @Override // com.google.android.gms.internal.ads.zzfe
                        public final void zza(Object obj7) {
                            int i16 = zzkw.zzd;
                            ((zzcq) obj7).zzj(zzmgVar.zzf);
                        }
                    });
                }
            }
            zzznVar = zzmgVar2.zzi;
            zzznVar2 = zzmgVar.zzi;
            if (zzznVar != zzznVar2) {
                this.zzi.zzq(zzznVar2.zze);
                this.zzl.zzd(2, new zzfe() { // from class: com.google.android.gms.internal.ads.zzke
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzq(zzmgVar.zzi.zzd);
                    }
                });
            }
            if (z6) {
                final zzca zzcaVar = this.zzI;
                this.zzl.zzd(14, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkf
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zze(zzcaVar);
                    }
                });
            }
            if (z9) {
                this.zzl.zzd(3, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkg
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzb(zzmgVar.zzg);
                    }
                });
            }
            if (z8 || z7) {
                this.zzl.zzd(-1, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkh
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        zzmg zzmgVar4 = zzmgVar;
                        ((zzcq) obj7).zzl(zzmgVar4.zzl, zzmgVar4.zze);
                    }
                });
            }
            if (z8) {
                this.zzl.zzd(4, new zzfe() { // from class: com.google.android.gms.internal.ads.zzki
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzh(zzmgVar.zze);
                    }
                });
            }
            if (z7) {
                this.zzl.zzd(5, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjv
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzf(zzmgVar.zzl, i2);
                    }
                });
            }
            if (zzmgVar2.zzm != zzmgVar.zzm) {
                this.zzl.zzd(6, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjw
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzi(zzmgVar.zzm);
                    }
                });
            }
            if (zzmgVar2.zzi() != zzmgVar.zzi()) {
                this.zzl.zzd(7, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjx
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzc(zzmgVar.zzi());
                    }
                });
            }
            if (!zzmgVar2.zzn.equals(zzmgVar.zzn)) {
                this.zzl.zzd(12, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjy
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        int i16 = zzkw.zzd;
                        ((zzcq) obj7).zzg(zzmgVar.zzn);
                    }
                });
            }
            zzcpVar = this.zzH;
            zzct zzctVar = this.zzg;
            zzcp zzcpVar2 = this.zzc;
            int i16 = zzgd.zza;
            boolean zZzx = zzctVar.zzx();
            zzmVar = (zzm) zzctVar;
            zzdcVarZzn2 = zzmVar.zzn();
            if (zzdcVarZzn2.zzo() && zzdcVarZzn2.zze(zzmVar.zzd(), zzmVar.zza, 0L).zzi) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzdcVarZzn3 = zzmVar.zzn();
            if (zzdcVarZzn3.zzo()) {
                int iZzd3 = zzmVar.zzd();
                zzmVar.zzh();
                zzmVar.zzw();
                z11 = false;
                r10 = 0;
                int iZzk = zzdcVarZzn3.zzk(iZzd3, 0, false);
                i9 = -1;
                z12 = iZzk != -1;
                zzdcVarZzn4 = zzmVar.zzn();
                if (zzdcVarZzn4.zzo()) {
                    z13 = false;
                } else {
                    iZzd = zzmVar.zzd();
                    zzmVar.zzh();
                    zzmVar.zzw();
                    if (zzdcVarZzn4.zzj(iZzd, r10, r10) != i9) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                zzdcVarZzn5 = zzmVar.zzn();
                if (!zzdcVarZzn5.zzo()) {
                    z14 = z13;
                    j2 = 0;
                    boolean z24 = zzdcVarZzn5.zze(zzmVar.zzd(), zzmVar.zza, 0L).zzb();
                    zzdcVarZzn6 = zzmVar.zzn();
                    if (zzdcVarZzn6.zzo() && zzdcVarZzn6.zze(zzmVar.zzd(), zzmVar.zza, j2).zzj) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zZzo = zzctVar.zzn().zzo();
                    zzcn zzcnVar = new zzcn();
                    zzcnVar.zzb(zzcpVar2);
                    boolean z25 = !zZzx;
                    zzcnVar.zzd(4, z25);
                    if (z10 || zZzx) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    zzcnVar.zzd(5, z16);
                    if (z12 || zZzx) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    zzcnVar.zzd(6, z17);
                    if (!zZzo || (!(z12 || !z24 || z10) || zZzx)) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    zzcnVar.zzd(7, z18);
                    if (z14 || zZzx) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    zzcnVar.zzd(8, z19);
                    if (!zZzo || (!(z14 || (z24 && z15)) || zZzx)) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    zzcnVar.zzd(9, z20);
                    zzcnVar.zzd(10, z25);
                    if (z10 || zZzx) {
                        i10 = 11;
                        z21 = false;
                    } else {
                        i10 = 11;
                        z21 = true;
                    }
                    zzcnVar.zzd(i10, z21);
                    if (z10 || zZzx) {
                        z22 = false;
                    } else {
                        z22 = true;
                    }
                    zzcnVar.zzd(12, z22);
                    zzcpVarZze = zzcnVar.zze();
                    this.zzH = zzcpVarZze;
                    if (!zzcpVarZze.equals(zzcpVar)) {
                        this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                            @Override // com.google.android.gms.internal.ads.zzfe
                            public final void zza(Object obj7) {
                                this.zza.zzU((zzcq) obj7);
                            }
                        });
                    }
                    this.zzl.zzc();
                    boolean z26 = zzmgVar2.zzo;
                    boolean z27 = zzmgVar.zzo;
                }
                z14 = z13;
                j2 = 0;
                zzdcVarZzn6 = zzmVar.zzn();
                if (zzdcVarZzn6.zzo()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zZzo = zzctVar.zzn().zzo();
                zzcn zzcnVar2 = new zzcn();
                zzcnVar2.zzb(zzcpVar2);
                boolean z28 = !zZzx;
                zzcnVar2.zzd(4, z28);
                if (z10) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzcnVar2.zzd(5, z16);
                if (z12) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzcnVar2.zzd(6, z17);
                if (zZzo) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzcnVar2.zzd(7, z18);
                if (z14) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzcnVar2.zzd(8, z19);
                if (zZzo) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzcnVar2.zzd(9, z20);
                zzcnVar2.zzd(10, z28);
                if (z10) {
                    i10 = 11;
                    z21 = false;
                } else {
                    i10 = 11;
                    z21 = false;
                }
                zzcnVar2.zzd(i10, z21);
                if (z10) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                zzcnVar2.zzd(12, z22);
                zzcpVarZze = zzcnVar2.zze();
                this.zzH = zzcpVarZze;
                if (!zzcpVarZze.equals(zzcpVar)) {
                    this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                        @Override // com.google.android.gms.internal.ads.zzfe
                        public final void zza(Object obj7) {
                            this.zza.zzU((zzcq) obj7);
                        }
                    });
                }
                this.zzl.zzc();
                boolean z29 = zzmgVar2.zzo;
                boolean z210 = zzmgVar.zzo;
            }
            i9 = -1;
            z11 = false;
            r10 = z11;
            zzdcVarZzn4 = zzmVar.zzn();
            if (zzdcVarZzn4.zzo()) {
                z13 = false;
            } else {
                iZzd = zzmVar.zzd();
                zzmVar.zzh();
                zzmVar.zzw();
                if (zzdcVarZzn4.zzj(iZzd, r10, r10) != i9) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            zzdcVarZzn5 = zzmVar.zzn();
            if (!zzdcVarZzn5.zzo()) {
                z14 = z13;
                j2 = 0;
                if (zzdcVarZzn5.zze(zzmVar.zzd(), zzmVar.zza, 0L).zzb()) {
                }
                zzdcVarZzn6 = zzmVar.zzn();
                if (zzdcVarZzn6.zzo()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zZzo = zzctVar.zzn().zzo();
                zzcn zzcnVar3 = new zzcn();
                zzcnVar3.zzb(zzcpVar2);
                boolean z211 = !zZzx;
                zzcnVar3.zzd(4, z211);
                if (z10) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzcnVar3.zzd(5, z16);
                if (z12) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzcnVar3.zzd(6, z17);
                if (zZzo) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzcnVar3.zzd(7, z18);
                if (z14) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzcnVar3.zzd(8, z19);
                if (zZzo) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzcnVar3.zzd(9, z20);
                zzcnVar3.zzd(10, z211);
                if (z10) {
                    i10 = 11;
                    z21 = false;
                } else {
                    i10 = 11;
                    z21 = false;
                }
                zzcnVar3.zzd(i10, z21);
                if (z10) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                zzcnVar3.zzd(12, z22);
                zzcpVarZze = zzcnVar3.zze();
                this.zzH = zzcpVarZze;
                if (!zzcpVarZze.equals(zzcpVar)) {
                    this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                        @Override // com.google.android.gms.internal.ads.zzfe
                        public final void zza(Object obj7) {
                            this.zza.zzU((zzcq) obj7);
                        }
                    });
                }
                this.zzl.zzc();
                boolean z212 = zzmgVar2.zzo;
                boolean z213 = zzmgVar.zzo;
            }
            z14 = z13;
            j2 = 0;
            zzdcVarZzn6 = zzmVar.zzn();
            if (zzdcVarZzn6.zzo()) {
                z15 = false;
            } else {
                z15 = false;
            }
            zZzo = zzctVar.zzn().zzo();
            zzcn zzcnVar4 = new zzcn();
            zzcnVar4.zzb(zzcpVar2);
            boolean z214 = !zZzx;
            zzcnVar4.zzd(4, z214);
            if (z10) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzcnVar4.zzd(5, z16);
            if (z12) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzcnVar4.zzd(6, z17);
            if (zZzo) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzcnVar4.zzd(7, z18);
            if (z14) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzcnVar4.zzd(8, z19);
            if (zZzo) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzcnVar4.zzd(9, z20);
            zzcnVar4.zzd(10, z214);
            if (z10) {
                i10 = 11;
                z21 = false;
            } else {
                i10 = 11;
                z21 = false;
            }
            zzcnVar4.zzd(i10, z21);
            if (z10) {
                z22 = false;
            } else {
                z22 = false;
            }
            zzcnVar4.zzd(12, z22);
            zzcpVarZze = zzcnVar4.zze();
            this.zzH = zzcpVarZze;
            if (!zzcpVarZze.equals(zzcpVar)) {
                this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj7) {
                        this.zza.zzU((zzcq) obj7);
                    }
                });
            }
            this.zzl.zzc();
            boolean z215 = zzmgVar2.zzo;
            boolean z216 = zzmgVar.zzo;
        }
        pair = new Pair(false, -1);
        z4 = z;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (zzmgVar.zza.zzo()) {
                zzbuVar = zzmgVar.zza.zze(zzmgVar.zza.zzn(zzmgVar.zzb.zza, this.zzn).zzd, this.zza, 0L).zze;
            } else {
                zzbuVar = null;
            }
            this.zzab = zzca.zza;
        } else {
            zzbuVar = null;
        }
        if (zBooleanValue) {
            zzbyVarZza = this.zzab.zza();
            list = zzmgVar.zzj;
            while (i7 < list.size()) {
                zzcdVar = (zzcd) list.get(i7);
                while (i8 < zzcdVar.zza()) {
                    zzcdVar.zzb(i8).zza(zzbyVarZza);
                }
            }
            this.zzab = zzbyVarZza.zzu();
        } else {
            zzbyVarZza = this.zzab.zza();
            list = zzmgVar.zzj;
            while (i7 < list.size()) {
                zzcdVar = (zzcd) list.get(i7);
                while (i8 < zzcdVar.zza()) {
                    zzcdVar.zzb(i8).zza(zzbyVarZza);
                }
            }
            this.zzab = zzbyVarZza.zzu();
        }
        zzdcVarZzn = zzn();
        if (zzdcVarZzn.zzo()) {
            zzcaVarZzu = this.zzab;
        } else {
            zzbu zzbuVar5 = zzdcVarZzn.zze(zzd(), this.zza, 0L).zze;
            zzby zzbyVarZza3 = this.zzab.zza();
            zzbyVarZza3.zzb(zzbuVar5.zzg);
            zzcaVarZzu = zzbyVarZza3.zzu();
        }
        z6 = !zzcaVarZzu.equals(this.zzI);
        this.zzI = zzcaVarZzu;
        if (zzmgVar2.zzl != zzmgVar.zzl) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (zzmgVar2.zze != zzmgVar.zze) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8) {
            zzam();
        } else {
            zzam();
        }
        if (zzmgVar2.zzg != zzmgVar.zzg) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z23) {
            this.zzl.zzd(0, new zzfe() { // from class: com.google.android.gms.internal.ads.zzju
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj7) {
                    int i17 = zzkw.zzd;
                    ((zzcq) obj7).zzp(zzmgVar.zza, i);
                }
            });
        }
        if (z4) {
            zzczVar = new zzcz();
            if (zzmgVar2.zza.zzo()) {
                Object obj7 = zzmgVar2.zzb.zza;
                zzmgVar2.zza.zzn(obj7, zzczVar);
                int i17 = zzczVar.zzd;
                int iZza3 = zzmgVar2.zza.zza(obj7);
                obj2 = obj7;
                obj = zzmgVar2.zza.zze(i17, this.zza, 0L).zzc;
                zzbuVar2 = this.zza.zze;
                i11 = i17;
                i12 = iZza3;
            } else {
                i11 = i4;
                obj = null;
                zzbuVar2 = null;
                obj2 = null;
                i12 = -1;
            }
            if (i13 == 0) {
                if (zzmgVar2.zzb.zzb()) {
                    zzvo zzvoVar4 = zzmgVar2.zzb;
                    jZzaa = zzczVar.zzh(zzvoVar4.zzb, zzvoVar4.zzc);
                    jZzaa2 = zzaa(zzmgVar2);
                } else {
                    if (zzmgVar2.zzb.zze != -1) {
                        jZzaa = zzaa(this.zzac);
                    } else {
                        jZzaa = zzczVar.zze;
                    }
                    jZzaa2 = jZzaa;
                }
            } else if (zzmgVar2.zzb.zzb()) {
                jZzaa = zzmgVar2.zzr;
                jZzaa2 = zzaa(zzmgVar2);
            } else {
                jZzaa = zzmgVar2.zzr;
                jZzaa2 = jZzaa;
            }
            int i18 = zzgd.zza;
            zzvo zzvoVar5 = zzmgVar2.zzb;
            final zzcs zzcsVar3 = new zzcs(obj, i11, zzbuVar2, obj2, i12, zzgd.zzu(jZzaa), zzgd.zzu(jZzaa2), zzvoVar5.zzb, zzvoVar5.zzc);
            iZzd2 = zzd();
            if (this.zzac.zza.zzo()) {
                zzmg zzmgVar4 = this.zzac;
                Object obj8 = zzmgVar4.zzb.zza;
                zzmgVar4.zza.zzn(obj8, this.zzn);
                iZza = this.zzac.zza.zza(obj8);
                obj3 = this.zzac.zza.zze(iZzd2, this.zza, 0L).zzc;
                zzbuVar3 = this.zza.zze;
                obj4 = obj8;
            } else {
                obj3 = null;
                zzbuVar3 = null;
                obj4 = null;
                iZza = -1;
            }
            jZzu = zzgd.zzu(j);
            if (this.zzac.zzb.zzb()) {
                jZzu2 = zzgd.zzu(zzaa(this.zzac));
            } else {
                jZzu2 = jZzu;
            }
            zzvo zzvoVar6 = this.zzac.zzb;
            final zzcs zzcsVar4 = new zzcs(obj3, iZzd2, zzbuVar3, obj4, iZza, jZzu, jZzu2, zzvoVar6.zzb, zzvoVar6.zzc);
            this.zzl.zzd(11, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjz
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzm(zzcsVar3, zzcsVar4, i13);
                }
            });
        } else {
            z8 = z8;
            z9 = z9;
        }
        if (zBooleanValue) {
            this.zzl.zzd(1, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkb
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzd(zzbuVar, iIntValue);
                }
            });
        }
        if (zzmgVar2.zzf != zzmgVar.zzf) {
            this.zzl.zzd(10, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkc
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzk(zzmgVar.zzf);
                }
            });
            if (zzmgVar.zzf != null) {
                this.zzl.zzd(10, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkd
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj9) {
                        int i19 = zzkw.zzd;
                        ((zzcq) obj9).zzj(zzmgVar.zzf);
                    }
                });
            }
        }
        zzznVar = zzmgVar2.zzi;
        zzznVar2 = zzmgVar.zzi;
        if (zzznVar != zzznVar2) {
            this.zzi.zzq(zzznVar2.zze);
            this.zzl.zzd(2, new zzfe() { // from class: com.google.android.gms.internal.ads.zzke
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzq(zzmgVar.zzi.zzd);
                }
            });
        }
        if (z6) {
            final zzca zzcaVar2 = this.zzI;
            this.zzl.zzd(14, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkf
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zze(zzcaVar2);
                }
            });
        }
        if (z9) {
            this.zzl.zzd(3, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkg
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzb(zzmgVar.zzg);
                }
            });
        }
        if (z8) {
            this.zzl.zzd(-1, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkh
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    zzmg zzmgVar5 = zzmgVar;
                    ((zzcq) obj9).zzl(zzmgVar5.zzl, zzmgVar5.zze);
                }
            });
        } else {
            this.zzl.zzd(-1, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkh
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    zzmg zzmgVar5 = zzmgVar;
                    ((zzcq) obj9).zzl(zzmgVar5.zzl, zzmgVar5.zze);
                }
            });
        }
        if (z8) {
            this.zzl.zzd(4, new zzfe() { // from class: com.google.android.gms.internal.ads.zzki
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzh(zzmgVar.zze);
                }
            });
        }
        if (z7) {
            this.zzl.zzd(5, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjv
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzf(zzmgVar.zzl, i2);
                }
            });
        }
        if (zzmgVar2.zzm != zzmgVar.zzm) {
            this.zzl.zzd(6, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjw
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzi(zzmgVar.zzm);
                }
            });
        }
        if (zzmgVar2.zzi() != zzmgVar.zzi()) {
            this.zzl.zzd(7, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjx
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzc(zzmgVar.zzi());
                }
            });
        }
        if (!zzmgVar2.zzn.equals(zzmgVar.zzn)) {
            this.zzl.zzd(12, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjy
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    int i19 = zzkw.zzd;
                    ((zzcq) obj9).zzg(zzmgVar.zzn);
                }
            });
        }
        zzcpVar = this.zzH;
        zzct zzctVar2 = this.zzg;
        zzcp zzcpVar3 = this.zzc;
        int i19 = zzgd.zza;
        boolean zZzx2 = zzctVar2.zzx();
        zzmVar = (zzm) zzctVar2;
        zzdcVarZzn2 = zzmVar.zzn();
        if (zzdcVarZzn2.zzo()) {
            z10 = false;
        } else {
            z10 = false;
        }
        zzdcVarZzn3 = zzmVar.zzn();
        if (zzdcVarZzn3.zzo()) {
            int iZzd4 = zzmVar.zzd();
            zzmVar.zzh();
            zzmVar.zzw();
            z11 = false;
            r10 = 0;
            int iZzk2 = zzdcVarZzn3.zzk(iZzd4, 0, false);
            i9 = -1;
            if (iZzk2 != -1) {
            }
            zzdcVarZzn4 = zzmVar.zzn();
            if (zzdcVarZzn4.zzo()) {
                z13 = false;
            } else {
                iZzd = zzmVar.zzd();
                zzmVar.zzh();
                zzmVar.zzw();
                if (zzdcVarZzn4.zzj(iZzd, r10, r10) != i9) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            zzdcVarZzn5 = zzmVar.zzn();
            if (!zzdcVarZzn5.zzo()) {
                z14 = z13;
                j2 = 0;
                if (zzdcVarZzn5.zze(zzmVar.zzd(), zzmVar.zza, 0L).zzb()) {
                }
                zzdcVarZzn6 = zzmVar.zzn();
                if (zzdcVarZzn6.zzo()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zZzo = zzctVar2.zzn().zzo();
                zzcn zzcnVar5 = new zzcn();
                zzcnVar5.zzb(zzcpVar3);
                boolean z217 = !zZzx2;
                zzcnVar5.zzd(4, z217);
                if (z10) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzcnVar5.zzd(5, z16);
                if (z12) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzcnVar5.zzd(6, z17);
                if (zZzo) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzcnVar5.zzd(7, z18);
                if (z14) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzcnVar5.zzd(8, z19);
                if (zZzo) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzcnVar5.zzd(9, z20);
                zzcnVar5.zzd(10, z217);
                if (z10) {
                    i10 = 11;
                    z21 = false;
                } else {
                    i10 = 11;
                    z21 = false;
                }
                zzcnVar5.zzd(i10, z21);
                if (z10) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                zzcnVar5.zzd(12, z22);
                zzcpVarZze = zzcnVar5.zze();
                this.zzH = zzcpVarZze;
                if (!zzcpVarZze.equals(zzcpVar)) {
                    this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                        @Override // com.google.android.gms.internal.ads.zzfe
                        public final void zza(Object obj9) {
                            this.zza.zzU((zzcq) obj9);
                        }
                    });
                }
                this.zzl.zzc();
                boolean z218 = zzmgVar2.zzo;
                boolean z219 = zzmgVar.zzo;
            }
            z14 = z13;
            j2 = 0;
            zzdcVarZzn6 = zzmVar.zzn();
            if (zzdcVarZzn6.zzo()) {
                z15 = false;
            } else {
                z15 = false;
            }
            zZzo = zzctVar2.zzn().zzo();
            zzcn zzcnVar6 = new zzcn();
            zzcnVar6.zzb(zzcpVar3);
            boolean z2110 = !zZzx2;
            zzcnVar6.zzd(4, z2110);
            if (z10) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzcnVar6.zzd(5, z16);
            if (z12) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzcnVar6.zzd(6, z17);
            if (zZzo) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzcnVar6.zzd(7, z18);
            if (z14) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzcnVar6.zzd(8, z19);
            if (zZzo) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzcnVar6.zzd(9, z20);
            zzcnVar6.zzd(10, z2110);
            if (z10) {
                i10 = 11;
                z21 = false;
            } else {
                i10 = 11;
                z21 = false;
            }
            zzcnVar6.zzd(i10, z21);
            if (z10) {
                z22 = false;
            } else {
                z22 = false;
            }
            zzcnVar6.zzd(12, z22);
            zzcpVarZze = zzcnVar6.zze();
            this.zzH = zzcpVarZze;
            if (!zzcpVarZze.equals(zzcpVar)) {
                this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj9) {
                        this.zza.zzU((zzcq) obj9);
                    }
                });
            }
            this.zzl.zzc();
            boolean z2111 = zzmgVar2.zzo;
            boolean z2112 = zzmgVar.zzo;
        }
        i9 = -1;
        z11 = false;
        r10 = z11;
        zzdcVarZzn4 = zzmVar.zzn();
        if (zzdcVarZzn4.zzo()) {
            z13 = false;
        } else {
            iZzd = zzmVar.zzd();
            zzmVar.zzh();
            zzmVar.zzw();
            if (zzdcVarZzn4.zzj(iZzd, r10, r10) != i9) {
                z13 = true;
            } else {
                z13 = false;
            }
        }
        zzdcVarZzn5 = zzmVar.zzn();
        if (!zzdcVarZzn5.zzo()) {
            z14 = z13;
            j2 = 0;
            if (zzdcVarZzn5.zze(zzmVar.zzd(), zzmVar.zza, 0L).zzb()) {
            }
            zzdcVarZzn6 = zzmVar.zzn();
            if (zzdcVarZzn6.zzo()) {
                z15 = false;
            } else {
                z15 = false;
            }
            zZzo = zzctVar2.zzn().zzo();
            zzcn zzcnVar7 = new zzcn();
            zzcnVar7.zzb(zzcpVar3);
            boolean z2113 = !zZzx2;
            zzcnVar7.zzd(4, z2113);
            if (z10) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzcnVar7.zzd(5, z16);
            if (z12) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzcnVar7.zzd(6, z17);
            if (zZzo) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzcnVar7.zzd(7, z18);
            if (z14) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzcnVar7.zzd(8, z19);
            if (zZzo) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzcnVar7.zzd(9, z20);
            zzcnVar7.zzd(10, z2113);
            if (z10) {
                i10 = 11;
                z21 = false;
            } else {
                i10 = 11;
                z21 = false;
            }
            zzcnVar7.zzd(i10, z21);
            if (z10) {
                z22 = false;
            } else {
                z22 = false;
            }
            zzcnVar7.zzd(12, z22);
            zzcpVarZze = zzcnVar7.zze();
            this.zzH = zzcpVarZze;
            if (!zzcpVarZze.equals(zzcpVar)) {
                this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                    @Override // com.google.android.gms.internal.ads.zzfe
                    public final void zza(Object obj9) {
                        this.zza.zzU((zzcq) obj9);
                    }
                });
            }
            this.zzl.zzc();
            boolean z2114 = zzmgVar2.zzo;
            boolean z2115 = zzmgVar.zzo;
        }
        z14 = z13;
        j2 = 0;
        zzdcVarZzn6 = zzmVar.zzn();
        if (zzdcVarZzn6.zzo()) {
            z15 = false;
        } else {
            z15 = false;
        }
        zZzo = zzctVar2.zzn().zzo();
        zzcn zzcnVar8 = new zzcn();
        zzcnVar8.zzb(zzcpVar3);
        boolean z2116 = !zZzx2;
        zzcnVar8.zzd(4, z2116);
        if (z10) {
            z16 = false;
        } else {
            z16 = false;
        }
        zzcnVar8.zzd(5, z16);
        if (z12) {
            z17 = false;
        } else {
            z17 = false;
        }
        zzcnVar8.zzd(6, z17);
        if (zZzo) {
            z18 = false;
        } else {
            z18 = false;
        }
        zzcnVar8.zzd(7, z18);
        if (z14) {
            z19 = false;
        } else {
            z19 = false;
        }
        zzcnVar8.zzd(8, z19);
        if (zZzo) {
            z20 = false;
        } else {
            z20 = false;
        }
        zzcnVar8.zzd(9, z20);
        zzcnVar8.zzd(10, z2116);
        if (z10) {
            i10 = 11;
            z21 = false;
        } else {
            i10 = 11;
            z21 = false;
        }
        zzcnVar8.zzd(i10, z21);
        if (z10) {
            z22 = false;
        } else {
            z22 = false;
        }
        zzcnVar8.zzd(12, z22);
        zzcpVarZze = zzcnVar8.zze();
        this.zzH = zzcpVarZze;
        if (!zzcpVarZze.equals(zzcpVar)) {
            this.zzl.zzd(13, new zzfe() { // from class: com.google.android.gms.internal.ads.zzjt
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj9) {
                    this.zza.zzU((zzcq) obj9);
                }
            });
        }
        this.zzl.zzc();
        boolean z2117 = zzmgVar2.zzo;
        boolean z2118 = zzmgVar.zzo;
    }

    private final void zzam() {
        int iZzf = zzf();
        if (iZzf == 2 || iZzf == 3) {
            zzan();
            boolean z = this.zzac.zzo;
            zzv();
            zzv();
        }
    }

    private final void zzan() {
        this.zze.zzb();
        if (Thread.currentThread() != this.zzs.getThread()) {
            String str = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.zzs.getThread().getName());
            if (this.zzX) {
                throw new IllegalStateException(str);
            }
            zzfk.zzg("ExoPlayerImpl", str, this.zzY ? null : new IllegalStateException());
            this.zzY = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzA(zzna zznaVar) {
        zzan();
        this.zzr.zzQ(zznaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzB(zzvq zzvqVar) {
        zzan();
        List listSingletonList = Collections.singletonList(zzvqVar);
        zzan();
        zzan();
        zzW(this.zzac);
        zzk();
        this.zzC++;
        if (!this.zzo.isEmpty()) {
            int size = this.zzo.size();
            for (int i = size - 1; i >= 0; i--) {
                this.zzo.remove(i);
            }
            this.zzag = this.zzag.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listSingletonList.size(); i2++) {
            zzmd zzmdVar = new zzmd((zzvq) listSingletonList.get(i2), this.zzp);
            arrayList.add(zzmdVar);
            this.zzo.add(i2, new zzkv(zzmdVar.zzb, zzmdVar.zza));
        }
        this.zzag = this.zzag.zzg(0, arrayList.size());
        zzml zzmlVar = new zzml(this.zzo, this.zzag);
        if (!zzmlVar.zzo() && zzmlVar.zzc() < 0) {
            throw new zzar(zzmlVar, -1, -9223372036854775807L);
        }
        int iZzg = zzmlVar.zzg(false);
        zzmg zzmgVarZzad = zzad(this.zzac, zzmlVar, zzac(zzmlVar, iZzg, -9223372036854775807L));
        int i3 = zzmgVarZzad.zze;
        if (iZzg != -1 && i3 != 1) {
            i3 = 4;
            if (!zzmlVar.zzo() && iZzg < zzmlVar.zzc()) {
                i3 = 2;
            }
        }
        zzmg zzmgVarZze = zzmgVarZzad.zze(i3);
        this.zzk.zzq(arrayList, iZzg, zzgd.zzr(-9223372036854775807L), this.zzag);
        zzal(zzmgVarZze, 0, 1, (this.zzac.zzb.zza.equals(zzmgVarZze.zzb.zza) || this.zzac.zza.zzo()) ? false : true, 4, zzZ(zzmgVarZze), -1, false);
    }

    public final zzjh zzE() {
        zzan();
        return this.zzac.zzf;
    }

    final /* synthetic */ void zzS(zzlf zzlfVar) {
        long j;
        boolean z;
        int i = this.zzC - zzlfVar.zzb;
        this.zzC = i;
        boolean z2 = true;
        if (zzlfVar.zzc) {
            this.zzD = zzlfVar.zzd;
            this.zzE = true;
        }
        if (zzlfVar.zze) {
            this.zzF = zzlfVar.zzf;
        }
        if (i == 0) {
            zzdc zzdcVar = zzlfVar.zza.zza;
            if (!this.zzac.zza.zzo() && zzdcVar.zzo()) {
                this.zzad = -1;
                this.zzae = 0L;
            }
            if (!zzdcVar.zzo()) {
                List listZzw = ((zzml) zzdcVar).zzw();
                zzeq.zzf(listZzw.size() == this.zzo.size());
                for (int i2 = 0; i2 < listZzw.size(); i2++) {
                    ((zzkv) this.zzo.get(i2)).zzc((zzdc) listZzw.get(i2));
                }
            }
            if (this.zzE) {
                if (zzlfVar.zza.zzb.equals(this.zzac.zzb) && zzlfVar.zza.zzd == this.zzac.zzr) {
                    z2 = false;
                }
                if (!z2) {
                    j = -9223372036854775807L;
                } else if (zzdcVar.zzo() || zzlfVar.zza.zzb.zzb()) {
                    j = zzlfVar.zza.zzd;
                } else {
                    zzmg zzmgVar = zzlfVar.zza;
                    zzvo zzvoVar = zzmgVar.zzb;
                    j = zzmgVar.zzd;
                    zzab(zzdcVar, zzvoVar, j);
                }
                z = z2;
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            this.zzE = false;
            zzal(zzlfVar.zza, 1, this.zzF, z, this.zzD, j, -1, false);
        }
    }

    final /* synthetic */ void zzT(final zzlf zzlfVar) {
        this.zzj.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzS(zzlfVar);
            }
        });
    }

    final /* synthetic */ void zzU(zzcq zzcqVar) {
        zzcqVar.zza(this.zzH);
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final void zza(int i, long j, int i2, boolean z) {
        zzan();
        if (i == -1) {
            return;
        }
        zzeq.zzd(i >= 0);
        zzdc zzdcVar = this.zzac.zza;
        if (zzdcVar.zzo() || i < zzdcVar.zzc()) {
            this.zzr.zzu();
            this.zzC++;
            if (zzx()) {
                zzfk.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzlf zzlfVar = new zzlf(this.zzac);
                zzlfVar.zza(1);
                this.zzaf.zza.zzT(zzlfVar);
                return;
            }
            zzmg zzmgVarZze = this.zzac;
            int i3 = zzmgVarZze.zze;
            if (i3 == 3 || (i3 == 4 && !zzdcVar.zzo())) {
                zzmgVarZze = this.zzac.zze(2);
            }
            int iZzd = zzd();
            zzmg zzmgVarZzad = zzad(zzmgVarZze, zzdcVar, zzac(zzdcVar, i, j));
            this.zzk.zzl(zzdcVar, i, zzgd.zzr(j));
            zzal(zzmgVarZzad, 0, 1, true, 1, zzZ(zzmgVarZzad), iZzd, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzb() {
        zzan();
        if (zzx()) {
            return this.zzac.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzc() {
        zzan();
        if (zzx()) {
            return this.zzac.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzd() {
        zzan();
        int iZzW = zzW(this.zzac);
        if (iZzW == -1) {
            return 0;
        }
        return iZzW;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zze() {
        zzan();
        if (this.zzac.zza.zzo()) {
            return 0;
        }
        zzmg zzmgVar = this.zzac;
        return zzmgVar.zza.zza(zzmgVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzf() {
        zzan();
        return this.zzac.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzg() {
        zzan();
        return this.zzac.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzh() {
        zzan();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzi() {
        zzan();
        if (zzx()) {
            zzmg zzmgVar = this.zzac;
            return zzmgVar.zzk.equals(zzmgVar.zzb) ? zzgd.zzu(this.zzac.zzp) : zzl();
        }
        zzan();
        if (this.zzac.zza.zzo()) {
            return this.zzae;
        }
        zzmg zzmgVar2 = this.zzac;
        long j = 0;
        if (zzmgVar2.zzk.zzd != zzmgVar2.zzb.zzd) {
            return zzgd.zzu(zzmgVar2.zza.zze(zzd(), this.zza, 0L).zzo);
        }
        long j2 = zzmgVar2.zzp;
        if (this.zzac.zzk.zzb()) {
            zzmg zzmgVar3 = this.zzac;
            zzmgVar3.zza.zzn(zzmgVar3.zzk.zza, this.zzn).zzi(this.zzac.zzk.zzb);
        } else {
            j = j2;
        }
        zzmg zzmgVar4 = this.zzac;
        zzab(zzmgVar4.zza, zzmgVar4.zzk, j);
        return zzgd.zzu(j);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzj() {
        zzan();
        return zzY(this.zzac);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzk() {
        zzan();
        return zzgd.zzu(zzZ(this.zzac));
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzl() {
        zzan();
        if (zzx()) {
            zzmg zzmgVar = this.zzac;
            zzvo zzvoVar = zzmgVar.zzb;
            zzmgVar.zza.zzn(zzvoVar.zza, this.zzn);
            return zzgd.zzu(this.zzn.zzh(zzvoVar.zzb, zzvoVar.zzc));
        }
        zzdc zzdcVarZzn = zzn();
        if (zzdcVarZzn.zzo()) {
            return -9223372036854775807L;
        }
        return zzgd.zzu(zzdcVarZzn.zze(zzd(), this.zza, 0L).zzo);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzm() {
        zzan();
        return zzgd.zzu(this.zzac.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdc zzn() {
        zzan();
        return this.zzac.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdp zzo() {
        zzan();
        return this.zzac.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzp() {
        zzan();
        zziv zzivVar = this.zzy;
        boolean zZzv = zzv();
        int iZzb = zzivVar.zzb(zZzv, 2);
        zzak(zZzv, iZzb, zzX(zZzv, iZzb));
        zzmg zzmgVar = this.zzac;
        if (zzmgVar.zze != 1) {
            return;
        }
        zzmg zzmgVarZzd = zzmgVar.zzd(null);
        zzmg zzmgVarZze = zzmgVarZzd.zze(true == zzmgVarZzd.zza.zzo() ? 4 : 2);
        this.zzC++;
        this.zzk.zzk();
        zzal(zzmgVarZze, 1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzq() {
        zzfk.zze("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0-alpha01] [" + zzgd.zze + "] [" + zzbv.zza() + "]");
        zzan();
        this.zzy.zzd();
        if (!this.zzk.zzp()) {
            zzfh zzfhVar = this.zzl;
            zzfhVar.zzd(10, new zzfe() { // from class: com.google.android.gms.internal.ads.zzkk
                @Override // com.google.android.gms.internal.ads.zzfe
                public final void zza(Object obj) {
                    ((zzcq) obj).zzj(zzjh.zzd(new zzli(1), PointerIconCompat.TYPE_HELP));
                }
            });
            zzfhVar.zzc();
        }
        this.zzl.zze();
        this.zzj.zze(null);
        this.zzt.zzf(this.zzr);
        boolean z = this.zzac.zzo;
        zzmg zzmgVarZze = this.zzac.zze(1);
        this.zzac = zzmgVarZze;
        zzmg zzmgVarZza = zzmgVarZze.zza(zzmgVarZze.zzb);
        this.zzac = zzmgVarZza;
        zzmgVarZza.zzp = zzmgVarZza.zzr;
        this.zzac.zzq = 0L;
        this.zzr.zzP();
        this.zzi.zzj();
        Surface surface = this.zzN;
        if (surface != null) {
            surface.release();
            this.zzN = null;
        }
        this.zzW = zzek.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzr(boolean z) {
        zzan();
        int iZzb = this.zzy.zzb(z, zzf());
        zzak(z, iZzb, zzX(z, iZzb));
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzs(Surface surface) {
        zzan();
        zzai(surface);
        int i = surface == null ? 0 : -1;
        zzaf(i, i);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzt(float f) {
        zzan();
        final float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.zzU == fMax) {
            return;
        }
        this.zzU = fMax;
        zzah();
        zzfh zzfhVar = this.zzl;
        zzfhVar.zzd(22, new zzfe() { // from class: com.google.android.gms.internal.ads.zzka
            @Override // com.google.android.gms.internal.ads.zzfe
            public final void zza(Object obj) {
                int i = zzkw.zzd;
                ((zzcq) obj).zzs(fMax);
            }
        });
        zzfhVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzu() {
        zzan();
        this.zzy.zzb(zzv(), 1);
        zzaj(null);
        this.zzW = new zzek(zzgbc.zzm(), this.zzac.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzv() {
        zzan();
        return this.zzac.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzw() {
        zzan();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzx() {
        zzan();
        return this.zzac.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final int zzy() {
        zzan();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzz(zzna zznaVar) {
        this.zzr.zzt(zznaVar);
    }
}
