package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzakd implements zzadu {

    @Deprecated
    public static final zzaea zza = new zzaea() { // from class: com.google.android.gms.internal.ads.zzajz
        @Override // com.google.android.gms.internal.ads.zzaea
        public final /* synthetic */ zzadu[] zza(Uri uri, Map map) {
            zzaea zzaeaVar = zzakd.zza;
            return new zzadu[]{new zzakd(zzalt.zza, 32)};
        }
    };
    private static final byte[] zzb = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzan zzc;
    private zzakc zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private zzadx zzF;
    private zzafa[] zzG;
    private zzafa[] zzH;
    private boolean zzI;
    private final zzalt zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzfu zzg;
    private final zzfu zzh;
    private final zzfu zzi;
    private final byte[] zzj;
    private final zzfu zzk;
    private final zzagu zzl;
    private final zzfu zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private zzgbc zzp;
    private int zzq;
    private int zzr;
    private long zzs;
    private int zzt;
    private zzfu zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zzal zzalVar = new zzal();
        zzalVar.zzX("application/x-emsg");
        zzc = zzalVar.zzad();
    }

    @Deprecated
    public zzakd() {
        this(zzalt.zza, 32, null, null, zzgbc.zzm(), null);
    }

    private static int zza(int i) throws zzch {
        if (i >= 0) {
            return i;
        }
        throw zzch.zza("Unexpected negative value: " + i, null);
    }

    private static zzae zzg(List list) {
        int i;
        ArrayList arrayList;
        UUID[] uuidArr;
        zzakl zzaklVar;
        int size = list.size();
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < size) {
            zzajn zzajnVar = (zzajn) list.get(i2);
            if (zzajnVar.zzd == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArrZzM = zzajnVar.zza.zzM();
                zzfu zzfuVar = new zzfu(bArrZzM);
                if (zzfuVar.zze() < 32) {
                    i = i2;
                    arrayList = arrayList2;
                    zzaklVar = null;
                } else {
                    zzfuVar.zzK(0);
                    int iZzb = zzfuVar.zzb();
                    int iZzg = zzfuVar.zzg();
                    if (iZzg != iZzb) {
                        zzfk.zzf("PsshAtomUtil", "Advertised atom size (" + iZzg + ") does not match buffer size: " + iZzb);
                    } else {
                        int iZzg2 = zzfuVar.zzg();
                        if (iZzg2 != 1886614376) {
                            zzfk.zzf("PsshAtomUtil", "Atom type is not pssh: " + iZzg2);
                        } else {
                            int iZze = zzajo.zze(zzfuVar.zzg());
                            if (iZze > 1) {
                                zzfk.zzf("PsshAtomUtil", "Unsupported pssh version: " + iZze);
                            } else {
                                UUID uuid = new UUID(zzfuVar.zzt(), zzfuVar.zzt());
                                if (iZze == 1) {
                                    int iZzp = zzfuVar.zzp();
                                    uuidArr = new UUID[iZzp];
                                    int i3 = 0;
                                    while (i3 < iZzp) {
                                        uuidArr[i3] = new UUID(zzfuVar.zzt(), zzfuVar.zzt());
                                        i3++;
                                        i2 = i2;
                                        arrayList2 = arrayList2;
                                    }
                                    i = i2;
                                    arrayList = arrayList2;
                                } else {
                                    i = i2;
                                    arrayList = arrayList2;
                                    uuidArr = null;
                                }
                                int iZzp2 = zzfuVar.zzp();
                                int iZzb2 = zzfuVar.zzb();
                                if (iZzp2 != iZzb2) {
                                    zzfk.zzf("PsshAtomUtil", "Atom data size (" + iZzp2 + ") does not match the bytes left: " + iZzb2);
                                    zzaklVar = null;
                                } else {
                                    byte[] bArr = new byte[iZzp2];
                                    zzfuVar.zzG(bArr, 0, iZzp2);
                                    zzaklVar = new zzakl(uuid, iZze, bArr, uuidArr);
                                }
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList2;
                    zzaklVar = null;
                }
                UUID uuid2 = zzaklVar == null ? null : zzaklVar.zza;
                if (uuid2 == null) {
                    zzfk.zzf("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = arrayList;
                    arrayList2.add(new zzad(uuid2, null, "video/mp4", bArrZzM));
                }
                i2 = i + 1;
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new zzae(arrayList2);
    }

    private final void zzh() {
        this.zzq = 0;
        this.zzt = 0;
    }

    private static void zzi(zzfu zzfuVar, int i, zzakr zzakrVar) throws zzch {
        zzfuVar.zzK(i + 8);
        int iZzg = zzfuVar.zzg() & ViewCompat.MEASURED_SIZE_MASK;
        if ((iZzg & 1) != 0) {
            throw zzch.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzg & 2) != 0;
        int iZzp = zzfuVar.zzp();
        if (iZzp == 0) {
            Arrays.fill(zzakrVar.zzl, 0, zzakrVar.zze, false);
            return;
        }
        int i2 = zzakrVar.zze;
        if (iZzp != i2) {
            throw zzch.zza("Senc sample count " + iZzp + " is different from fragment sample count" + i2, null);
        }
        Arrays.fill(zzakrVar.zzl, 0, iZzp, z);
        zzakrVar.zza(zzfuVar.zzb());
        zzfu zzfuVar2 = zzakrVar.zzn;
        zzfuVar.zzG(zzfuVar2.zzM(), 0, zzfuVar2.zze());
        zzakrVar.zzn.zzK(0);
        zzakrVar.zzo = false;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x0635  */
    private final void zzj(long j) throws zzch {
        zzakd zzakdVar;
        SparseArray sparseArray;
        zzajm zzajmVar;
        int i;
        int i2;
        byte[] bArr;
        int i3;
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        boolean z;
        zzakr zzakrVar;
        int i5;
        zzajm zzajmVar2;
        zzakc zzakcVar;
        int i6;
        boolean z2;
        int i7;
        int iZzg;
        long[] jArr;
        final zzakd zzakdVar2 = this;
        while (!zzakdVar2.zzn.isEmpty() && ((zzajm) zzakdVar2.zzn.peek()).zza == j) {
            zzajm zzajmVar3 = (zzajm) zzakdVar2.zzn.pop();
            int i8 = zzajmVar3.zzd;
            int i9 = 12;
            int i10 = 8;
            if (i8 == 1836019574) {
                zzae zzaeVarZzg = zzg(zzajmVar3.zzb);
                zzajm zzajmVarZza = zzajmVar3.zza(1836475768);
                zzajmVarZza.getClass();
                SparseArray sparseArray2 = new SparseArray();
                int size = zzajmVarZza.zzb.size();
                long jZzu = -9223372036854775807L;
                int i11 = 0;
                while (i11 < size) {
                    zzajn zzajnVar = (zzajn) zzajmVarZza.zzb.get(i11);
                    int i12 = zzajnVar.zzd;
                    if (i12 == 1953654136) {
                        zzfu zzfuVar = zzajnVar.zza;
                        zzfuVar.zzK(i9);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzfuVar.zzg()), new zzajy(zzfuVar.zzg() - 1, zzfuVar.zzg(), zzfuVar.zzg(), zzfuVar.zzg()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzajy) pairCreate.second);
                    } else if (i12 == 1835362404) {
                        zzfu zzfuVar2 = zzajnVar.zza;
                        zzfuVar2.zzK(8);
                        jZzu = zzajo.zze(zzfuVar2.zzg()) == 0 ? zzfuVar2.zzu() : zzfuVar2.zzv();
                    }
                    i11++;
                    i9 = 12;
                }
                List listZzd = zzajw.zzd(zzajmVar3, new zzaej(), jZzu, zzaeVarZzg, false, false, new zzfxu() { // from class: com.google.android.gms.internal.ads.zzaka
                    @Override // com.google.android.gms.internal.ads.zzfxu
                    public final Object apply(Object obj) {
                        return (zzakp) obj;
                    }
                });
                int size2 = listZzd.size();
                if (zzakdVar2.zzf.size() == 0) {
                    for (int i13 = 0; i13 < size2; i13++) {
                        zzaks zzaksVar = (zzaks) listZzd.get(i13);
                        zzakp zzakpVar = zzaksVar.zza;
                        zzakdVar2.zzf.put(zzakpVar.zza, new zzakc(zzakdVar2.zzF.zzw(i13, zzakpVar.zzb), zzaksVar, zzk(sparseArray2, zzakpVar.zza)));
                        zzakdVar2.zzy = Math.max(zzakdVar2.zzy, zzakpVar.zze);
                    }
                    zzakdVar2.zzF.zzD();
                } else {
                    zzeq.zzf(zzakdVar2.zzf.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        zzaks zzaksVar2 = (zzaks) listZzd.get(i14);
                        zzakp zzakpVar2 = zzaksVar2.zza;
                        ((zzakc) zzakdVar2.zzf.get(zzakpVar2.zza)).zzh(zzaksVar2, zzk(sparseArray2, zzakpVar2.zza));
                    }
                }
            } else {
                if (i8 == 1836019558) {
                    SparseArray sparseArray3 = zzakdVar2.zzf;
                    byte[] bArr4 = zzakdVar2.zzj;
                    int size3 = zzajmVar3.zzc.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        zzajm zzajmVar4 = (zzajm) zzajmVar3.zzc.get(i15);
                        if (zzajmVar4.zzd == 1953653094) {
                            zzajn zzajnVarZzb = zzajmVar4.zzb(1952868452);
                            zzajnVarZzb.getClass();
                            zzfu zzfuVar3 = zzajnVarZzb.zza;
                            zzfuVar3.zzK(i10);
                            int iZzg2 = zzfuVar3.zzg() & ViewCompat.MEASURED_SIZE_MASK;
                            zzakc zzakcVar2 = (zzakc) sparseArray3.get(zzfuVar3.zzg());
                            if (zzakcVar2 == null) {
                                zzakcVar2 = null;
                            } else {
                                if ((iZzg2 & 1) != 0) {
                                    long jZzv = zzfuVar3.zzv();
                                    zzakr zzakrVar2 = zzakcVar2.zzb;
                                    zzakrVar2.zzb = jZzv;
                                    zzakrVar2.zzc = jZzv;
                                }
                                zzajy zzajyVar = zzakcVar2.zze;
                                zzakcVar2.zzb.zza = new zzajy((iZzg2 & 2) != 0 ? zzfuVar3.zzg() - 1 : zzajyVar.zza, (iZzg2 & 8) != 0 ? zzfuVar3.zzg() : zzajyVar.zzb, (iZzg2 & 16) != 0 ? zzfuVar3.zzg() : zzajyVar.zzc, (iZzg2 & 32) != 0 ? zzfuVar3.zzg() : zzajyVar.zzd);
                            }
                            if (zzakcVar2 == null) {
                                sparseArray = sparseArray3;
                                zzajmVar = zzajmVar3;
                                i = size3;
                                i2 = i15;
                                bArr = bArr4;
                            } else {
                                zzakr zzakrVar3 = zzakcVar2.zzb;
                                long j2 = zzakrVar3.zzp;
                                boolean z3 = zzakrVar3.zzq;
                                zzakcVar2.zzi();
                                zzakcVar2.zzl = true;
                                zzajn zzajnVarZzb2 = zzajmVar4.zzb(1952867444);
                                if (zzajnVarZzb2 != null) {
                                    zzfu zzfuVar4 = zzajnVarZzb2.zza;
                                    zzfuVar4.zzK(i10);
                                    zzakrVar3.zzp = zzajo.zze(zzfuVar4.zzg()) == 1 ? zzfuVar4.zzv() : zzfuVar4.zzu();
                                    zzakrVar3.zzq = true;
                                } else {
                                    zzakrVar3.zzp = j2;
                                    zzakrVar3.zzq = z3;
                                }
                                List list = zzajmVar4.zzb;
                                int size4 = list.size();
                                int i16 = 0;
                                int i17 = 0;
                                int i18 = 0;
                                while (true) {
                                    i3 = 1953658222;
                                    if (i16 >= size4) {
                                        break;
                                    }
                                    zzajn zzajnVar2 = (zzajn) list.get(i16);
                                    SparseArray sparseArray4 = sparseArray3;
                                    if (zzajnVar2.zzd == 1953658222) {
                                        zzfu zzfuVar5 = zzajnVar2.zza;
                                        zzfuVar5.zzK(12);
                                        int iZzp = zzfuVar5.zzp();
                                        if (iZzp > 0) {
                                            i18 += iZzp;
                                            i17++;
                                        }
                                    }
                                    i16++;
                                    sparseArray3 = sparseArray4;
                                }
                                sparseArray = sparseArray3;
                                zzakcVar2.zzh = 0;
                                zzakcVar2.zzg = 0;
                                zzakcVar2.zzf = 0;
                                zzakr zzakrVar4 = zzakcVar2.zzb;
                                zzakrVar4.zzd = i17;
                                zzakrVar4.zze = i18;
                                if (zzakrVar4.zzg.length < i17) {
                                    zzakrVar4.zzf = new long[i17];
                                    zzakrVar4.zzg = new int[i17];
                                }
                                if (zzakrVar4.zzh.length < i18) {
                                    int i19 = (i18 * 125) / 100;
                                    zzakrVar4.zzh = new int[i19];
                                    zzakrVar4.zzi = new long[i19];
                                    zzakrVar4.zzj = new boolean[i19];
                                    zzakrVar4.zzl = new boolean[i19];
                                }
                                int i20 = 0;
                                int i21 = 0;
                                int i22 = 0;
                                while (true) {
                                    long j3 = 0;
                                    if (i20 >= size4) {
                                        break;
                                    }
                                    zzajn zzajnVar3 = (zzajn) list.get(i20);
                                    if (zzajnVar3.zzd == i3) {
                                        int i23 = i21 + 1;
                                        zzfu zzfuVar6 = zzajnVar3.zza;
                                        zzfuVar6.zzK(8);
                                        int iZzg3 = zzfuVar6.zzg() & ViewCompat.MEASURED_SIZE_MASK;
                                        zzakp zzakpVar3 = zzakcVar2.zzd.zza;
                                        zzakr zzakrVar5 = zzakcVar2.zzb;
                                        zzajy zzajyVar2 = zzakrVar5.zza;
                                        int i24 = zzgd.zza;
                                        zzakrVar5.zzg[i21] = zzfuVar6.zzp();
                                        long[] jArr2 = zzakrVar5.zzf;
                                        long j4 = zzakrVar5.zzb;
                                        jArr2[i21] = j4;
                                        if ((iZzg3 & 1) != 0) {
                                            jArr2[i21] = j4 + ((long) zzfuVar6.zzg());
                                        }
                                        boolean z4 = (iZzg3 & 4) != 0;
                                        int iZzg4 = zzajyVar2.zzd;
                                        if (z4) {
                                            iZzg4 = zzfuVar6.zzg();
                                        }
                                        int i25 = iZzg3 & 256;
                                        int i26 = iZzg3 & 512;
                                        int i27 = iZzg3 & 1024;
                                        int i28 = iZzg3 & 2048;
                                        int i29 = iZzg4;
                                        long[] jArr3 = zzakpVar3.zzh;
                                        if (jArr3 != null) {
                                            i5 = i15;
                                            zzajmVar2 = zzajmVar4;
                                            if (jArr3.length != 1 || (jArr = zzakpVar3.zzi) == null) {
                                                z2 = z4;
                                                i6 = i28;
                                                zzakcVar = zzakcVar2;
                                            } else {
                                                long j5 = jArr3[0];
                                                if (j5 == 0) {
                                                    z2 = z4;
                                                    i6 = i28;
                                                    zzakcVar = zzakcVar2;
                                                } else {
                                                    long j6 = j5 + jArr[0];
                                                    i6 = i28;
                                                    z2 = z4;
                                                    zzakcVar = zzakcVar2;
                                                    if (zzgd.zzt(j6, 1000000L, zzakpVar3.zzd, RoundingMode.FLOOR) >= zzakpVar3.zze) {
                                                    }
                                                }
                                                j3 = zzakpVar3.zzi[0];
                                            }
                                        } else {
                                            i5 = i15;
                                            zzajmVar2 = zzajmVar4;
                                            i6 = i28;
                                            zzakcVar = zzakcVar2;
                                            z2 = z4;
                                        }
                                        int[] iArr = zzakrVar5.zzh;
                                        long[] jArr4 = zzakrVar5.zzi;
                                        boolean[] zArr = zzakrVar5.zzj;
                                        int i30 = zzakrVar5.zzg[i21] + i22;
                                        zzakr zzakrVar6 = zzakrVar3;
                                        long j7 = zzakpVar3.zzc;
                                        zzakrVar = zzakrVar6;
                                        long j8 = zzakrVar5.zzp;
                                        while (i22 < i30) {
                                            int iZzg5 = i25 != 0 ? zzfuVar6.zzg() : zzajyVar2.zzb;
                                            zza(iZzg5);
                                            int iZzg6 = i26 != 0 ? zzfuVar6.zzg() : zzajyVar2.zzc;
                                            zza(iZzg6);
                                            if (i27 != 0) {
                                                i7 = i30;
                                                iZzg = zzfuVar6.zzg();
                                            } else {
                                                i7 = i30;
                                                if (i22 != 0) {
                                                    iZzg = zzajyVar2.zzd;
                                                } else if (z2) {
                                                    iZzg = i29;
                                                    i22 = 0;
                                                } else {
                                                    i22 = 0;
                                                    iZzg = zzajyVar2.zzd;
                                                }
                                            }
                                            long jZzt = zzgd.zzt((((long) (i6 != 0 ? zzfuVar6.zzg() : 0)) + j8) - j3, 1000000L, j7, RoundingMode.FLOOR);
                                            jArr4[i22] = jZzt;
                                            long j9 = j7;
                                            if (!zzakrVar5.zzq) {
                                                jArr4[i22] = jZzt + zzakcVar.zzd.zzh;
                                            }
                                            iArr[i22] = iZzg6;
                                            zArr[i22] = 1 == (((iZzg >> 16) & 1) ^ 1);
                                            j8 += (long) iZzg5;
                                            i22++;
                                            j7 = j9;
                                            i25 = i25;
                                            i26 = i26;
                                            i30 = i7;
                                            i6 = i6;
                                            zzajyVar2 = zzajyVar2;
                                        }
                                        int i31 = i30;
                                        zzakrVar5.zzp = j8;
                                        i21 = i23;
                                        i22 = i31;
                                    } else {
                                        i20 = i20;
                                        zzakrVar = zzakrVar3;
                                        i5 = i15;
                                        zzajmVar2 = zzajmVar4;
                                        zzakcVar = zzakcVar2;
                                    }
                                    i20++;
                                    list = list;
                                    size3 = size3;
                                    size4 = size4;
                                    zzajmVar3 = zzajmVar3;
                                    bArr4 = bArr4;
                                    i15 = i5;
                                    zzajmVar4 = zzajmVar2;
                                    zzakcVar2 = zzakcVar;
                                    zzakrVar3 = zzakrVar;
                                    i3 = 1953658222;
                                }
                                zzajmVar = zzajmVar3;
                                byte[] bArr5 = bArr4;
                                zzakr zzakrVar7 = zzakrVar3;
                                i = size3;
                                i2 = i15;
                                zzajm zzajmVar5 = zzajmVar4;
                                zzakp zzakpVar4 = zzakcVar2.zzd.zza;
                                zzajy zzajyVar3 = zzakrVar7.zza;
                                zzajyVar3.getClass();
                                zzakq zzakqVarZza = zzakpVar4.zza(zzajyVar3.zza);
                                zzajn zzajnVarZzb3 = zzajmVar5.zzb(1935763834);
                                if (zzajnVarZzb3 != null) {
                                    zzakqVarZza.getClass();
                                    zzfu zzfuVar7 = zzajnVarZzb3.zza;
                                    zzfuVar7.zzK(8);
                                    if ((zzfuVar7.zzg() & 1) == 1) {
                                        zzfuVar7.zzL(8);
                                    }
                                    int iZzm = zzfuVar7.zzm();
                                    int iZzp2 = zzfuVar7.zzp();
                                    int i32 = zzakrVar7.zze;
                                    if (iZzp2 > i32) {
                                        throw zzch.zza("Saiz sample count " + iZzp2 + " is greater than fragment sample count" + i32, null);
                                    }
                                    int i33 = zzakqVarZza.zzd;
                                    if (iZzm == 0) {
                                        boolean[] zArr2 = zzakrVar7.zzl;
                                        i4 = 0;
                                        for (int i34 = 0; i34 < iZzp2; i34++) {
                                            int iZzm2 = zzfuVar7.zzm();
                                            i4 += iZzm2;
                                            zArr2[i34] = iZzm2 > i33;
                                        }
                                        z = false;
                                    } else {
                                        boolean z5 = iZzm > i33;
                                        i4 = iZzm * iZzp2;
                                        z = false;
                                        Arrays.fill(zzakrVar7.zzl, 0, iZzp2, z5);
                                    }
                                    Arrays.fill(zzakrVar7.zzl, iZzp2, zzakrVar7.zze, z);
                                    if (i4 > 0) {
                                        zzakrVar7.zza(i4);
                                    }
                                }
                                zzajn zzajnVarZzb4 = zzajmVar5.zzb(1935763823);
                                if (zzajnVarZzb4 != null) {
                                    zzfu zzfuVar8 = zzajnVarZzb4.zza;
                                    zzfuVar8.zzK(8);
                                    int iZzg7 = zzfuVar8.zzg();
                                    if ((iZzg7 & 1) == 1) {
                                        zzfuVar8.zzL(8);
                                    }
                                    int iZzp3 = zzfuVar8.zzp();
                                    if (iZzp3 != 1) {
                                        throw zzch.zza("Unexpected saio entry count: " + iZzp3, null);
                                    }
                                    zzakrVar7.zzc += zzajo.zze(iZzg7) == 0 ? zzfuVar8.zzu() : zzfuVar8.zzv();
                                }
                                zzajn zzajnVarZzb5 = zzajmVar5.zzb(1936027235);
                                if (zzajnVarZzb5 != null) {
                                    zzi(zzajnVarZzb5.zza, 0, zzakrVar7);
                                }
                                String str = zzakqVarZza != null ? zzakqVarZza.zzb : null;
                                zzfu zzfuVar9 = null;
                                zzfu zzfuVar10 = null;
                                for (int i35 = 0; i35 < zzajmVar5.zzb.size(); i35++) {
                                    zzajn zzajnVar4 = (zzajn) zzajmVar5.zzb.get(i35);
                                    zzfu zzfuVar11 = zzajnVar4.zza;
                                    int i36 = zzajnVar4.zzd;
                                    if (i36 == 1935828848) {
                                        zzfuVar11.zzK(12);
                                        if (zzfuVar11.zzg() == 1936025959) {
                                            zzfuVar9 = zzfuVar11;
                                        }
                                    } else if (i36 == 1936158820) {
                                        zzfuVar11.zzK(12);
                                        if (zzfuVar11.zzg() == 1936025959) {
                                            zzfuVar10 = zzfuVar11;
                                        }
                                    }
                                }
                                if (zzfuVar9 != null && zzfuVar10 != null) {
                                    zzfuVar9.zzK(8);
                                    int iZze = zzajo.zze(zzfuVar9.zzg());
                                    zzfuVar9.zzL(4);
                                    if (iZze == 1) {
                                        zzfuVar9.zzL(4);
                                    }
                                    if (zzfuVar9.zzg() != 1) {
                                        throw zzch.zzc("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    zzfuVar10.zzK(8);
                                    int iZze2 = zzajo.zze(zzfuVar10.zzg());
                                    zzfuVar10.zzL(4);
                                    if (iZze2 == 1) {
                                        if (zzfuVar10.zzu() == 0) {
                                            throw zzch.zzc("Variable length description in sgpd found (unsupported)");
                                        }
                                    } else if (iZze2 >= 2) {
                                        zzfuVar10.zzL(4);
                                    }
                                    if (zzfuVar10.zzu() != 1) {
                                        throw zzch.zzc("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    zzfuVar10.zzL(1);
                                    int iZzm3 = zzfuVar10.zzm();
                                    int i37 = (iZzm3 & 240) >> 4;
                                    int i38 = iZzm3 & 15;
                                    if (zzfuVar10.zzm() == 1) {
                                        int iZzm4 = zzfuVar10.zzm();
                                        byte[] bArr6 = new byte[16];
                                        zzfuVar10.zzG(bArr6, 0, 16);
                                        if (iZzm4 == 0) {
                                            int iZzm5 = zzfuVar10.zzm();
                                            byte[] bArr7 = new byte[iZzm5];
                                            zzfuVar10.zzG(bArr7, 0, iZzm5);
                                            bArr3 = bArr7;
                                        } else {
                                            bArr3 = null;
                                        }
                                        zzakrVar7.zzk = true;
                                        zzakrVar7.zzm = new zzakq(true, str, iZzm4, bArr6, i37, i38, bArr3);
                                    }
                                }
                                int size5 = zzajmVar5.zzb.size();
                                int i39 = 0;
                                while (i39 < size5) {
                                    zzajn zzajnVar5 = (zzajn) zzajmVar5.zzb.get(i39);
                                    if (zzajnVar5.zzd == 1970628964) {
                                        zzfu zzfuVar12 = zzajnVar5.zza;
                                        zzfuVar12.zzK(8);
                                        bArr2 = bArr5;
                                        zzfuVar12.zzG(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, zzb)) {
                                            zzi(zzfuVar12, 16, zzakrVar7);
                                        }
                                    } else {
                                        bArr2 = bArr5;
                                    }
                                    i39++;
                                    bArr5 = bArr2;
                                }
                                bArr = bArr5;
                            }
                        } else {
                            sparseArray = sparseArray3;
                            zzajmVar = zzajmVar3;
                            i = size3;
                            i2 = i15;
                            bArr = bArr4;
                        }
                        bArr4 = bArr;
                        size3 = i;
                        zzajmVar3 = zzajmVar;
                        i10 = 8;
                        i15 = i2 + 1;
                        sparseArray3 = sparseArray;
                    }
                    zzae zzaeVarZzg2 = zzg(zzajmVar3.zzb);
                    zzakdVar = this;
                    if (zzaeVarZzg2 != null) {
                        int size6 = zzakdVar.zzf.size();
                        for (int i40 = 0; i40 < size6; i40++) {
                            zzakc zzakcVar3 = (zzakc) zzakdVar.zzf.valueAt(i40);
                            zzakp zzakpVar5 = zzakcVar3.zzd.zza;
                            zzajy zzajyVar4 = zzakcVar3.zzb.zza;
                            int i41 = zzgd.zza;
                            zzakq zzakqVarZza2 = zzakpVar5.zza(zzajyVar4.zza);
                            zzae zzaeVarZzb = zzaeVarZzg2.zzb(zzakqVarZza2 != null ? zzakqVarZza2.zzb : null);
                            zzal zzalVarZzb = zzakcVar3.zzd.zza.zzf.zzb();
                            zzalVarZzb.zzE(zzaeVarZzb);
                            zzakcVar3.zza.zzl(zzalVarZzb.zzad());
                        }
                    }
                    if (zzakdVar.zzx != -9223372036854775807L) {
                        int size7 = zzakdVar.zzf.size();
                        for (int i42 = 0; i42 < size7; i42++) {
                            zzakc zzakcVar4 = (zzakc) zzakdVar.zzf.valueAt(i42);
                            long j10 = zzakdVar.zzx;
                            int i43 = zzakcVar4.zzf;
                            while (true) {
                                zzakr zzakrVar8 = zzakcVar4.zzb;
                                if (i43 >= zzakrVar8.zze || zzakrVar8.zzi[i43] > j10) {
                                    break;
                                }
                                if (zzakrVar8.zzj[i43]) {
                                    zzakcVar4.zzi = i43;
                                }
                                i43++;
                            }
                        }
                        zzakdVar.zzx = -9223372036854775807L;
                    }
                } else {
                    zzakdVar = zzakdVar2;
                    if (!zzakdVar.zzn.isEmpty()) {
                        ((zzajm) zzakdVar.zzn.peek()).zzc(zzajmVar3);
                    }
                }
                zzakdVar2 = zzakdVar;
            }
        }
        zzh();
    }

    private static final zzajy zzk(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzajy) sparseArray.valueAt(0);
        }
        zzajy zzajyVar = (zzajy) sparseArray.get(i);
        zzajyVar.getClass();
        return zzajyVar;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0270  */
    /* JADX WARN: Code duplicated, block: B:108:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    /* JADX WARN: Code duplicated, block: B:390:0x0235 A[EDGE_INSN: B:390:0x0235->B:96:0x0235 BREAK  A[LOOP:7: B:63:0x0140->B:65:0x0146], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0140 A[LOOP:7: B:63:0x0140->B:65:0x0146, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:65:0x0146 A[LOOP:7: B:63:0x0140->B:65:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:75:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01da  */
    /* JADX WARN: Code duplicated, block: B:93:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x023f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0244  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v10 */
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
    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv zzadvVar, zzaeq zzaeqVar) throws IOException {
        int i;
        ?? r9;
        zzakc zzakcVar;
        zzakp zzakpVar;
        zzafa zzafaVar;
        long jZze;
        int i2;
        byte[] bArrZzM;
        int i3;
        int i4;
        int i5;
        int iZzf;
        int iZzg;
        boolean z;
        String str;
        zzakq zzakqVarZzf;
        zzaez zzaezVar;
        zzakb zzakbVar;
        long j;
        int i6;
        int i7;
        int i8;
        int iZzc;
        long jZzt;
        long jZzt2;
        String str2;
        String str3;
        long jZzu;
        long j2;
        long jZzv;
        long jZzv2;
        while (true) {
            int i9 = this.zzq;
            i = 1;
            r9 = 0;
            if (i9 == 0) {
                if (this.zzt == 0) {
                    if (!zzadvVar.zzn(this.zzm.zzM(), 0, 8, true)) {
                        return -1;
                    }
                    this.zzt = 8;
                    this.zzm.zzK(0);
                    this.zzs = this.zzm.zzu();
                    this.zzr = this.zzm.zzg();
                }
                long j3 = this.zzs;
                if (j3 == 1) {
                    ((zzadi) zzadvVar).zzn(this.zzm.zzM(), 8, 8, false);
                    this.zzt += 8;
                    this.zzs = this.zzm.zzv();
                } else if (j3 == 0) {
                    long jZzd = zzadvVar.zzd();
                    if (jZzd == -1) {
                        jZzd = !this.zzn.isEmpty() ? ((zzajm) this.zzn.peek()).zza : -1L;
                    }
                    if (jZzd != -1) {
                        this.zzs = (jZzd - zzadvVar.zzf()) + ((long) this.zzt);
                    }
                }
                long j4 = this.zzs;
                long j5 = this.zzt;
                if (j4 < j5) {
                    throw zzch.zzc("Atom size less than header length (unsupported).");
                }
                long jZzf = zzadvVar.zzf() - j5;
                int i10 = this.zzr;
                if ((i10 == 1836019558 || i10 == 1835295092) && !this.zzI) {
                    this.zzF.zzO(new zzaes(this.zzy, jZzf));
                    this.zzI = true;
                }
                if (this.zzr == 1836019558) {
                    int size = this.zzf.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        zzakr zzakrVar = ((zzakc) this.zzf.valueAt(i11)).zzb;
                        zzakrVar.zzc = jZzf;
                        zzakrVar.zzb = jZzf;
                    }
                }
                int i12 = this.zzr;
                if (i12 == 1835295092) {
                    this.zzA = null;
                    this.zzv = jZzf + this.zzs;
                    this.zzq = 2;
                } else if (i12 == 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1836019558 || i12 == 1953653094 || i12 == 1836475768 || i12 == 1701082227) {
                    long jZzf2 = (zzadvVar.zzf() + this.zzs) - 8;
                    this.zzn.push(new zzajm(i12, jZzf2));
                    if (this.zzs == this.zzt) {
                        zzj(jZzf2);
                    } else {
                        zzh();
                    }
                } else if (i12 == 1751411826 || i12 == 1835296868 || i12 == 1836476516 || i12 == 1936286840 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1668576371 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1937011571 || i12 == 1952867444 || i12 == 1952868452 || i12 == 1953196132 || i12 == 1953654136 || i12 == 1953658222 || i12 == 1886614376 || i12 == 1935763834 || i12 == 1935763823 || i12 == 1936027235 || i12 == 1970628964 || i12 == 1935828848 || i12 == 1936158820 || i12 == 1701606260 || i12 == 1835362404 || i12 == 1701671783) {
                    if (this.zzt != 8) {
                        throw zzch.zzc("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.zzs > 2147483647L) {
                        throw zzch.zzc("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    zzfu zzfuVar = new zzfu((int) this.zzs);
                    System.arraycopy(this.zzm.zzM(), 0, zzfuVar.zzM(), 0, 8);
                    this.zzu = zzfuVar;
                    this.zzq = 1;
                } else {
                    if (this.zzs > 2147483647L) {
                        throw zzch.zzc("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.zzu = null;
                    this.zzq = 1;
                }
            } else if (i9 != 1) {
                long j6 = Long.MAX_VALUE;
                if (i9 != 2) {
                    zzakcVar = this.zzA;
                    if (zzakcVar != null) {
                        break;
                    }
                    SparseArray sparseArray = this.zzf;
                    int size2 = sparseArray.size();
                    long j7 = Long.MAX_VALUE;
                    zzakc zzakcVar2 = null;
                    for (int i13 = 0; i13 < size2; i13++) {
                        zzakc zzakcVar3 = (zzakc) sparseArray.valueAt(i13);
                        if ((zzakcVar3.zzl || zzakcVar3.zzf != zzakcVar3.zzd.zzb) && (!zzakcVar3.zzl || zzakcVar3.zzh != zzakcVar3.zzb.zzd)) {
                            long jZzd2 = zzakcVar3.zzd();
                            if (jZzd2 < j7) {
                                zzakcVar2 = zzakcVar3;
                                j7 = jZzd2;
                            }
                        }
                    }
                    if (zzakcVar2 != null) {
                        int iZzd = (int) (zzakcVar2.zzd() - zzadvVar.zzf());
                        if (iZzd < 0) {
                            zzfk.zzf("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZzd = 0;
                        }
                        ((zzadi) zzadvVar).zzo(iZzd, false);
                        this.zzA = zzakcVar2;
                        zzakcVar = zzakcVar2;
                        break;
                    }
                    int iZzf2 = (int) (this.zzv - zzadvVar.zzf());
                    if (iZzf2 < 0) {
                        throw zzch.zza("Offset to end of mdat was negative.", null);
                    }
                    ((zzadi) zzadvVar).zzo(iZzf2, false);
                    zzh();
                } else {
                    int size3 = this.zzf.size();
                    zzakc zzakcVar4 = null;
                    for (int i14 = 0; i14 < size3; i14++) {
                        zzakr zzakrVar2 = ((zzakc) this.zzf.valueAt(i14)).zzb;
                        if (zzakrVar2.zzo) {
                            long j8 = zzakrVar2.zzc;
                            if (j8 < j6) {
                                zzakcVar4 = (zzakc) this.zzf.valueAt(i14);
                                j6 = j8;
                            }
                        }
                    }
                    if (zzakcVar4 == null) {
                        this.zzq = 3;
                    } else {
                        int iZzf3 = (int) (j6 - zzadvVar.zzf());
                        if (iZzf3 < 0) {
                            throw zzch.zza("Offset to encryption data was negative.", null);
                        }
                        zzadi zzadiVar = (zzadi) zzadvVar;
                        zzadiVar.zzo(iZzf3, false);
                        zzakr zzakrVar3 = zzakcVar4.zzb;
                        zzfu zzfuVar2 = zzakrVar3.zzn;
                        zzadiVar.zzn(zzfuVar2.zzM(), 0, zzfuVar2.zze(), false);
                        zzakrVar3.zzn.zzK(0);
                        zzakrVar3.zzo = false;
                    }
                }
            } else {
                int i15 = ((int) this.zzs) - this.zzt;
                zzfu zzfuVar3 = this.zzu;
                if (zzfuVar3 != null) {
                    ((zzadi) zzadvVar).zzn(zzfuVar3.zzM(), 8, i15, false);
                    zzajn zzajnVar = new zzajn(this.zzr, zzfuVar3);
                    long jZzf3 = zzadvVar.zzf();
                    if (this.zzn.isEmpty()) {
                        int i16 = zzajnVar.zzd;
                        if (i16 == 1936286840) {
                            zzfu zzfuVar4 = zzajnVar.zza;
                            zzfuVar4.zzK(8);
                            int iZze = zzajo.zze(zzfuVar4.zzg());
                            zzfuVar4.zzL(4);
                            long jZzu2 = zzfuVar4.zzu();
                            if (iZze == 0) {
                                jZzv = zzfuVar4.zzu();
                                jZzv2 = zzfuVar4.zzu();
                            } else {
                                jZzv = zzfuVar4.zzv();
                                jZzv2 = zzfuVar4.zzv();
                            }
                            long j9 = jZzf3 + jZzv2;
                            long jZzt3 = zzgd.zzt(jZzv, 1000000L, jZzu2, RoundingMode.FLOOR);
                            zzfuVar4.zzL(2);
                            int iZzq = zzfuVar4.zzq();
                            int[] iArr = new int[iZzq];
                            long[] jArr = new long[iZzq];
                            long[] jArr2 = new long[iZzq];
                            long[] jArr3 = new long[iZzq];
                            long jZzt4 = jZzt3;
                            int i17 = 0;
                            while (i17 < iZzq) {
                                int iZzg2 = zzfuVar4.zzg();
                                if ((iZzg2 & Integer.MIN_VALUE) != 0) {
                                    throw zzch.zza("Unhandled indirect reference", null);
                                }
                                long jZzu3 = zzfuVar4.zzu();
                                iArr[i17] = iZzg2 & Integer.MAX_VALUE;
                                jArr[i17] = j9;
                                jArr3[i17] = jZzt4;
                                long j10 = jZzv + jZzu3;
                                long[] jArr4 = jArr3;
                                int i18 = i17;
                                long[] jArr5 = jArr2;
                                int[] iArr2 = iArr;
                                jZzt4 = zzgd.zzt(j10, 1000000L, jZzu2, RoundingMode.FLOOR);
                                jArr5[i18] = jZzt4 - jArr4[i18];
                                zzfuVar4.zzL(4);
                                j9 += (long) iArr2[i18];
                                i17 = i18 + 1;
                                iArr = iArr2;
                                jArr2 = jArr5;
                                jArr3 = jArr4;
                                jZzv = j10;
                                jArr = jArr;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jZzt3), new zzadg(iArr, jArr, jArr2, jArr3));
                            this.zzz = ((Long) pairCreate.first).longValue();
                            this.zzF.zzO((zzaet) pairCreate.second);
                            this.zzI = true;
                        } else if (i16 == 1701671783) {
                            zzfu zzfuVar5 = zzajnVar.zza;
                            if (this.zzG.length != 0) {
                                zzfuVar5.zzK(8);
                                int iZze2 = zzajo.zze(zzfuVar5.zzg());
                                if (iZze2 == 0) {
                                    String strZzx = zzfuVar5.zzx((char) 0);
                                    strZzx.getClass();
                                    String strZzx2 = zzfuVar5.zzx((char) 0);
                                    strZzx2.getClass();
                                    long jZzu4 = zzfuVar5.zzu();
                                    jZzt = zzgd.zzt(zzfuVar5.zzu(), 1000000L, jZzu4, RoundingMode.FLOOR);
                                    long j11 = this.zzz;
                                    long j12 = j11 != -9223372036854775807L ? j11 + jZzt : -9223372036854775807L;
                                    jZzt2 = zzgd.zzt(zzfuVar5.zzu(), 1000L, jZzu4, RoundingMode.FLOOR);
                                    str2 = strZzx;
                                    str3 = strZzx2;
                                    jZzu = zzfuVar5.zzu();
                                    j2 = j12;
                                } else if (iZze2 != 1) {
                                    zzfk.zzf("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iZze2);
                                } else {
                                    long jZzu5 = zzfuVar5.zzu();
                                    long jZzt5 = zzgd.zzt(zzfuVar5.zzv(), 1000000L, jZzu5, RoundingMode.FLOOR);
                                    long jZzt6 = zzgd.zzt(zzfuVar5.zzu(), 1000L, jZzu5, RoundingMode.FLOOR);
                                    long jZzu6 = zzfuVar5.zzu();
                                    String strZzx3 = zzfuVar5.zzx((char) 0);
                                    strZzx3.getClass();
                                    String strZzx4 = zzfuVar5.zzx((char) 0);
                                    strZzx4.getClass();
                                    jZzt2 = jZzt6;
                                    jZzu = jZzu6;
                                    str2 = strZzx3;
                                    str3 = strZzx4;
                                    j2 = jZzt5;
                                    jZzt = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[zzfuVar5.zzb()];
                                zzfuVar5.zzG(bArr, 0, zzfuVar5.zzb());
                                zzfu zzfuVar6 = new zzfu(this.zzl.zza(new zzagt(str2, str3, jZzt2, jZzu, bArr)));
                                int iZzb = zzfuVar6.zzb();
                                for (zzafa zzafaVar2 : this.zzG) {
                                    zzfuVar6.zzK(0);
                                    zzafaVar2.zzq(zzfuVar6, iZzb);
                                }
                                if (j2 == -9223372036854775807L) {
                                    this.zzo.addLast(new zzakb(jZzt, true, iZzb));
                                    this.zzw += iZzb;
                                } else if (this.zzo.isEmpty()) {
                                    for (zzafa zzafaVar3 : this.zzG) {
                                        zzafaVar3.zzs(j2, 1, iZzb, 0, null);
                                    }
                                } else {
                                    this.zzo.addLast(new zzakb(j2, false, iZzb));
                                    this.zzw += iZzb;
                                }
                            }
                        }
                    } else {
                        ((zzajm) this.zzn.peek()).zzd(zzajnVar);
                    }
                } else {
                    ((zzadi) zzadvVar).zzo(i15, false);
                }
                zzj(zzadvVar.zzf());
            }
        }
        char c = 6;
        if (this.zzq == 3) {
            int iZzb2 = zzakcVar.zzb();
            this.zzB = iZzb2;
            if (zzakcVar.zzf < zzakcVar.zzi) {
                ((zzadi) zzadvVar).zzo(iZzb2, false);
                zzakq zzakqVarZzf2 = zzakcVar.zzf();
                if (zzakqVarZzf2 != null) {
                    zzfu zzfuVar7 = zzakcVar.zzb.zzn;
                    int i19 = zzakqVarZzf2.zzd;
                    if (i19 != 0) {
                        zzfuVar7.zzL(i19);
                    }
                    if (zzakcVar.zzb.zzb(zzakcVar.zzf)) {
                        zzfuVar7.zzL(zzfuVar7.zzq() * 6);
                    }
                }
                if (!zzakcVar.zzk()) {
                    this.zzA = null;
                }
            } else {
                if (zzakcVar.zzd.zza.zzg == 1) {
                    this.zzB = iZzb2 - 8;
                    ((zzadi) zzadvVar).zzo(8, false);
                }
                if ("audio/ac4".equals(zzakcVar.zzd.zza.zzf.zzn)) {
                    this.zzC = zzakcVar.zzc(this.zzB, 7);
                    zzacw.zzb(this.zzB, this.zzk);
                    zzakcVar.zza.zzq(this.zzk, 7);
                    iZzc = this.zzC + 7;
                    this.zzC = iZzc;
                } else {
                    iZzc = zzakcVar.zzc(this.zzB, 0);
                    this.zzC = iZzc;
                }
                this.zzB += iZzc;
                this.zzq = 4;
                this.zzD = 0;
                zzakpVar = zzakcVar.zzd.zza;
                zzafaVar = zzakcVar.zza;
                jZze = zzakcVar.zze();
                i2 = zzakpVar.zzj;
                if (i2 == 0) {
                    while (true) {
                        i7 = this.zzC;
                        i8 = this.zzB;
                        if (i7 < i8) {
                            break;
                        }
                        this.zzC += zzafaVar.zzf(zzadvVar, i8 - i7, false);
                    }
                } else {
                    bArrZzM = this.zzh.zzM();
                    bArrZzM[0] = 0;
                    bArrZzM[1] = 0;
                    bArrZzM[2] = 0;
                    i3 = i2 + 1;
                    i4 = 4 - i2;
                    while (this.zzC < this.zzB) {
                        i5 = this.zzD;
                        if (i5 == 0) {
                            ((zzadi) zzadvVar).zzn(bArrZzM, i4, i3, r9);
                            this.zzh.zzK(r9);
                            iZzg = this.zzh.zzg();
                            if (iZzg > 0) {
                                throw zzch.zza("Invalid NAL length", null);
                            }
                            this.zzD = iZzg - 1;
                            this.zzg.zzK(r9);
                            zzafaVar.zzq(this.zzg, 4);
                            zzafaVar.zzq(this.zzh, i);
                            if (this.zzH.length > 0) {
                                str = zzakpVar.zzf.zzn;
                                byte b = bArrZzM[4];
                                byte[] bArr2 = zzgr.zza;
                                if (("video/avc".equals(str) || (b & Ascii.US) != c) && !("video/hevc".equals(str) && ((b & 126) >> i) == 39)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            this.zzE = z;
                            this.zzC += 5;
                            this.zzB += i4;
                        } else {
                            if (this.zzE) {
                                this.zzi.zzH(i5);
                                ((zzadi) zzadvVar).zzn(this.zzi.zzM(), 0, this.zzD, false);
                                zzafaVar.zzq(this.zzi, this.zzD);
                                iZzf = this.zzD;
                                zzfu zzfuVar8 = this.zzi;
                                int iZzb3 = zzgr.zzb(zzfuVar8.zzM(), zzfuVar8.zze());
                                this.zzi.zzK("video/hevc".equals(zzakpVar.zzf.zzn) ? 1 : 0);
                                this.zzi.zzJ(iZzb3);
                                zzadf.zza(jZze, this.zzi, this.zzH);
                            } else {
                                iZzf = zzafaVar.zzf(zzadvVar, i5, false);
                            }
                            this.zzC += iZzf;
                            this.zzD -= iZzf;
                            c = 6;
                            i = 1;
                        }
                        r9 = 0;
                    }
                }
                int iZza = zzakcVar.zza();
                zzakqVarZzf = zzakcVar.zzf();
                if (zzakqVarZzf != null) {
                    zzaezVar = zzakqVarZzf.zzc;
                } else {
                    zzaezVar = null;
                }
                zzafaVar.zzs(jZze, iZza, this.zzB, 0, zzaezVar);
                while (!this.zzo.isEmpty()) {
                    zzakbVar = (zzakb) this.zzo.removeFirst();
                    this.zzw -= zzakbVar.zzc;
                    j = zzakbVar.zza;
                    if (zzakbVar.zzb) {
                        j += jZze;
                    }
                    for (zzafa zzafaVar4 : this.zzG) {
                        zzafaVar4.zzs(j, 1, zzakbVar.zzc, this.zzw, null);
                    }
                }
                if (!zzakcVar.zzk()) {
                    this.zzA = null;
                }
            }
        } else {
            zzakpVar = zzakcVar.zzd.zza;
            zzafaVar = zzakcVar.zza;
            jZze = zzakcVar.zze();
            i2 = zzakpVar.zzj;
            if (i2 == 0) {
                while (true) {
                    i7 = this.zzC;
                    i8 = this.zzB;
                    if (i7 < i8) {
                        break;
                        break;
                    }
                    this.zzC += zzafaVar.zzf(zzadvVar, i8 - i7, false);
                }
            } else {
                bArrZzM = this.zzh.zzM();
                bArrZzM[0] = 0;
                bArrZzM[1] = 0;
                bArrZzM[2] = 0;
                i3 = i2 + 1;
                i4 = 4 - i2;
                while (this.zzC < this.zzB) {
                    i5 = this.zzD;
                    if (i5 == 0) {
                        ((zzadi) zzadvVar).zzn(bArrZzM, i4, i3, r9);
                        this.zzh.zzK(r9);
                        iZzg = this.zzh.zzg();
                        if (iZzg > 0) {
                            throw zzch.zza("Invalid NAL length", null);
                        }
                        this.zzD = iZzg - 1;
                        this.zzg.zzK(r9);
                        zzafaVar.zzq(this.zzg, 4);
                        zzafaVar.zzq(this.zzh, i);
                        if (this.zzH.length > 0) {
                            str = zzakpVar.zzf.zzn;
                            byte b2 = bArrZzM[4];
                            byte[] bArr3 = zzgr.zza;
                            if ("video/avc".equals(str)) {
                                z = false;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        this.zzE = z;
                        this.zzC += 5;
                        this.zzB += i4;
                    } else {
                        if (this.zzE) {
                            this.zzi.zzH(i5);
                            ((zzadi) zzadvVar).zzn(this.zzi.zzM(), 0, this.zzD, false);
                            zzafaVar.zzq(this.zzi, this.zzD);
                            iZzf = this.zzD;
                            zzfu zzfuVar9 = this.zzi;
                            int iZzb4 = zzgr.zzb(zzfuVar9.zzM(), zzfuVar9.zze());
                            this.zzi.zzK("video/hevc".equals(zzakpVar.zzf.zzn) ? 1 : 0);
                            this.zzi.zzJ(iZzb4);
                            zzadf.zza(jZze, this.zzi, this.zzH);
                        } else {
                            iZzf = zzafaVar.zzf(zzadvVar, i5, false);
                        }
                        this.zzC += iZzf;
                        this.zzD -= iZzf;
                        c = 6;
                        i = 1;
                    }
                    r9 = 0;
                }
            }
            int iZza2 = zzakcVar.zza();
            zzakqVarZzf = zzakcVar.zzf();
            if (zzakqVarZzf != null) {
                zzaezVar = zzakqVarZzf.zzc;
            } else {
                zzaezVar = null;
            }
            zzafaVar.zzs(jZze, iZza2, this.zzB, 0, zzaezVar);
            while (!this.zzo.isEmpty()) {
                zzakbVar = (zzakb) this.zzo.removeFirst();
                this.zzw -= zzakbVar.zzc;
                j = zzakbVar.zza;
                if (zzakbVar.zzb) {
                    j += jZze;
                }
                while (i6 < r6) {
                    zzafaVar4.zzs(j, 1, zzakbVar.zzc, this.zzw, null);
                }
            }
            if (!zzakcVar.zzk()) {
                this.zzA = null;
            }
        }
        this.zzq = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx zzadxVar) {
        this.zzF = zzadxVar;
        zzh();
        zzafa[] zzafaVarArr = new zzafa[2];
        this.zzG = zzafaVarArr;
        int i = 0;
        zzafa[] zzafaVarArr2 = (zzafa[]) zzgd.zzP(zzafaVarArr, 0);
        this.zzG = zzafaVarArr2;
        for (zzafa zzafaVar : zzafaVarArr2) {
            zzafaVar.zzl(zzc);
        }
        this.zzH = new zzafa[this.zze.size()];
        int i2 = 100;
        while (i < this.zzH.length) {
            int i3 = i2 + 1;
            zzafa zzafaVarZzw = this.zzF.zzw(i2, 3);
            zzafaVarZzw.zzl((zzan) this.zze.get(i));
            this.zzH[i] = zzafaVarZzw;
            i++;
            i2 = i3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long j, long j2) {
        int size = this.zzf.size();
        for (int i = 0; i < size; i++) {
            ((zzakc) this.zzf.valueAt(i)).zzi();
        }
        this.zzo.clear();
        this.zzw = 0;
        this.zzx = j2;
        this.zzn.clear();
        zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv zzadvVar) throws IOException {
        zzaex zzaexVarZza = zzako.zza(zzadvVar);
        this.zzp = zzaexVarZza != null ? zzgbc.zzn(zzaexVarZza) : zzgbc.zzm();
        return zzaexVarZza == null;
    }

    public zzakd(zzalt zzaltVar, int i) {
        this(zzaltVar, 32, null, null, zzgbc.zzm(), null);
    }

    public zzakd(zzalt zzaltVar, int i, zzgb zzgbVar, zzakp zzakpVar, List list, zzafa zzafaVar) {
        this.zzd = zzaltVar;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzagu();
        this.zzm = new zzfu(16);
        this.zzg = new zzfu(zzgr.zza);
        this.zzh = new zzfu(5);
        this.zzi = new zzfu();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzfu(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzp = zzgbc.zzm();
        this.zzy = -9223372036854775807L;
        this.zzx = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzF = zzadx.zza;
        this.zzG = new zzafa[0];
        this.zzH = new zzafa[0];
    }
}
