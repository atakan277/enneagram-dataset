package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaoe implements zzaoc {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzafa zzc;
    private final zzapr zzd;
    private final zzfu zze;
    private final zzaor zzf;
    private final boolean[] zzg;
    private final zzaod zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    public zzaoe() {
        throw null;
    }

    zzaoe(zzapr zzaprVar) {
        zzfu zzfuVar;
        this.zzd = zzaprVar;
        this.zzg = new boolean[4];
        this.zzh = new zzaod(128);
        if (zzaprVar != null) {
            this.zzf = new zzaor(178, 128);
            zzfuVar = new zzfu();
        } else {
            zzfuVar = null;
            this.zzf = null;
        }
        this.zze = zzfuVar;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu zzfuVar) {
        long j;
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        long j2;
        double d;
        int i5;
        int i6;
        zzeq.zzb(this.zzc);
        int iZzd = zzfuVar.zzd();
        int iZze = zzfuVar.zze();
        byte[] bArrZzM = zzfuVar.zzM();
        this.zzi += (long) zzfuVar.zzb();
        this.zzc.zzq(zzfuVar, zzfuVar.zzb());
        while (true) {
            int iZza = zzgr.zza(bArrZzM, iZzd, iZze, this.zzg);
            if (iZza == iZze) {
                break;
            }
            int i7 = iZza + 3;
            int i8 = zzfuVar.zzM()[i7] & 255;
            int i9 = iZza - iZzd;
            if (!this.zzk) {
                if (i9 > 0) {
                    this.zzh.zza(bArrZzM, iZzd, iZza);
                }
                if (this.zzh.zzc(i8, i9 < 0 ? -i9 : 0)) {
                    zzaod zzaodVar = this.zzh;
                    String str = this.zzb;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzaodVar.zzc, zzaodVar.zza);
                    int i10 = bArrCopyOf[4] & 255;
                    int i11 = bArrCopyOf[5] & 255;
                    int i12 = bArrCopyOf[6] & 255;
                    int i13 = i11 & 15;
                    int i14 = (i11 >> 4) | (i10 << 4);
                    int i15 = (bArrCopyOf[7] & 240) >> 4;
                    int i16 = (i13 << 8) | i12;
                    if (i15 == 2) {
                        i2 = i16 * 4;
                        i3 = i14 * 3;
                    } else if (i15 != 3) {
                        if (i15 != 4) {
                            f = 1.0f;
                        } else {
                            i2 = i16 * 121;
                            i3 = i14 * 100;
                        }
                        zzal zzalVar = new zzal();
                        zzalVar.zzK(str);
                        zzalVar.zzX("video/mpeg2");
                        zzalVar.zzac(i14);
                        zzalVar.zzI(i16);
                        zzalVar.zzT(f);
                        zzalVar.zzL(Collections.singletonList(bArrCopyOf));
                        zzan zzanVarZzad = zzalVar.zzad();
                        i4 = (bArrCopyOf[7] & Ascii.SI) - 1;
                        j2 = 0;
                        if (i4 >= 0 && i4 < 8) {
                            d = zza[i4];
                            byte b = bArrCopyOf[zzaodVar.zzb + 9];
                            i5 = (b & 96) >> 5;
                            i6 = b & Ascii.US;
                            if (i5 != i6) {
                                d *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                            }
                            j2 = (long) (1000000.0d / d);
                        }
                        Pair pairCreate = Pair.create(zzanVarZzad, Long.valueOf(j2));
                        this.zzc.zzl((zzan) pairCreate.first);
                        this.zzl = ((Long) pairCreate.second).longValue();
                        this.zzk = true;
                    } else {
                        i2 = i16 * 16;
                        i3 = i14 * 9;
                    }
                    f = i2 / i3;
                    zzal zzalVar2 = new zzal();
                    zzalVar2.zzK(str);
                    zzalVar2.zzX("video/mpeg2");
                    zzalVar2.zzac(i14);
                    zzalVar2.zzI(i16);
                    zzalVar2.zzT(f);
                    zzalVar2.zzL(Collections.singletonList(bArrCopyOf));
                    zzan zzanVarZzad2 = zzalVar2.zzad();
                    i4 = (bArrCopyOf[7] & Ascii.SI) - 1;
                    j2 = 0;
                    if (i4 >= 0) {
                        d = zza[i4];
                        byte b2 = bArrCopyOf[zzaodVar.zzb + 9];
                        i5 = (b2 & 96) >> 5;
                        i6 = b2 & Ascii.US;
                        if (i5 != i6) {
                            d *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                        }
                        j2 = (long) (1000000.0d / d);
                    }
                    Pair pairCreate2 = Pair.create(zzanVarZzad2, Long.valueOf(j2));
                    this.zzc.zzl((zzan) pairCreate2.first);
                    this.zzl = ((Long) pairCreate2.second).longValue();
                    this.zzk = true;
                }
            }
            zzaor zzaorVar = this.zzf;
            if (zzaorVar != null) {
                if (i9 > 0) {
                    zzaorVar.zza(bArrZzM, iZzd, iZza);
                    i = 0;
                } else {
                    i = -i9;
                }
                if (this.zzf.zzd(i)) {
                    zzaor zzaorVar2 = this.zzf;
                    int iZzb = zzgr.zzb(zzaorVar2.zza, zzaorVar2.zzb);
                    zzfu zzfuVar2 = this.zze;
                    int i17 = zzgd.zza;
                    zzfuVar2.zzI(this.zzf.zza, iZzb);
                    this.zzd.zza(this.zzo, this.zze);
                }
                if (i8 == 178) {
                    if (zzfuVar.zzM()[iZza + 2] == 1) {
                        this.zzf.zzc(178);
                    }
                    i8 = 178;
                }
            }
            if (i8 == 0 || i8 == 179) {
                int i18 = iZze - iZza;
                if (this.zzq && this.zzk) {
                    long j3 = this.zzo;
                    if (j3 != -9223372036854775807L) {
                        j = -9223372036854775807L;
                        this.zzc.zzs(j3, this.zzp ? 1 : 0, ((int) (this.zzi - this.zzn)) - i18, i18, null);
                    } else {
                        j = -9223372036854775807L;
                    }
                } else {
                    j = -9223372036854775807L;
                }
                if (!this.zzj || this.zzq) {
                    this.zzn = this.zzi - ((long) i18);
                    long j4 = this.zzm;
                    if (j4 == j) {
                        long j5 = this.zzo;
                        j4 = j5 != j ? j5 + this.zzl : j;
                    }
                    this.zzo = j4;
                    this.zzp = false;
                    this.zzm = j;
                    this.zzj = true;
                }
                this.zzq = i8 == 0;
            } else {
                if (i8 == 184) {
                    this.zzp = true;
                }
                iZze = iZze;
                bArrZzM = bArrZzM;
            }
            iZze = iZze;
            bArrZzM = bArrZzM;
            iZzd = i7;
        }
        if (!this.zzk) {
            this.zzh.zza(bArrZzM, iZzd, iZze);
        }
        zzaor zzaorVar3 = this.zzf;
        if (zzaorVar3 != null) {
            zzaorVar3.zza(bArrZzM, iZzd, iZze);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx zzadxVar, zzapo zzapoVar) {
        zzapoVar.zzc();
        this.zzb = zzapoVar.zzb();
        this.zzc = zzadxVar.zzw(zzapoVar.zza(), 2);
        zzapr zzaprVar = this.zzd;
        if (zzaprVar != null) {
            zzaprVar.zzb(zzadxVar, zzapoVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long j, int i) {
        this.zzm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        zzgr.zzf(this.zzg);
        this.zzh.zzb();
        zzaor zzaorVar = this.zzf;
        if (zzaorVar != null) {
            zzaorVar.zzb();
        }
        this.zzi = 0L;
        this.zzj = false;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
    }
}
