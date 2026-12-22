package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.core.internal.view.SupportMenu;
import androidx.work.WorkRequest;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzajw {
    private static final byte[] zza;

    static {
        int i = zzgd.zza;
        zza = "OpusHead".getBytes(zzfxs.zzc);
    }

    public static zzcd zza(zzajm zzajmVar) {
        zzgh zzghVar;
        zzajn zzajnVarZzb = zzajmVar.zzb(1751411826);
        zzajn zzajnVarZzb2 = zzajmVar.zzb(1801812339);
        zzajn zzajnVarZzb3 = zzajmVar.zzb(1768715124);
        if (zzajnVarZzb != null && zzajnVarZzb2 != null && zzajnVarZzb3 != null && zzg(zzajnVarZzb.zza) == 1835299937) {
            zzfu zzfuVar = zzajnVarZzb2.zza;
            zzfuVar.zzK(12);
            int iZzg = zzfuVar.zzg();
            String[] strArr = new String[iZzg];
            for (int i = 0; i < iZzg; i++) {
                int iZzg2 = zzfuVar.zzg();
                zzfuVar.zzL(4);
                strArr[i] = zzfuVar.zzA(iZzg2 - 8, zzfxs.zzc);
            }
            zzfu zzfuVar2 = zzajnVarZzb3.zza;
            zzfuVar2.zzK(8);
            ArrayList arrayList = new ArrayList();
            while (zzfuVar2.zzb() > 8) {
                int iZzd = zzfuVar2.zzd() + zzfuVar2.zzg();
                int iZzg3 = zzfuVar2.zzg() - 1;
                if (iZzg3 < 0 || iZzg3 >= iZzg) {
                    zzfk.zzf("AtomParsers", "Skipped metadata with unknown key index: " + iZzg3);
                } else {
                    String str = strArr[iZzg3];
                    int i2 = zzakf.zzb;
                    while (true) {
                        int iZzd2 = zzfuVar2.zzd();
                        if (iZzd2 >= iZzd) {
                            zzghVar = null;
                            break;
                        }
                        int iZzg4 = zzfuVar2.zzg();
                        if (zzfuVar2.zzg() == 1684108385) {
                            int iZzg5 = zzfuVar2.zzg();
                            int iZzg6 = zzfuVar2.zzg();
                            int i3 = iZzg4 - 16;
                            byte[] bArr = new byte[i3];
                            zzfuVar2.zzG(bArr, 0, i3);
                            zzghVar = new zzgh(str, bArr, iZzg6, iZzg5);
                            break;
                        }
                        zzfuVar2.zzK(iZzd2 + iZzg4);
                    }
                    if (zzghVar != null) {
                        arrayList.add(zzghVar);
                    }
                }
                zzfuVar2.zzK(iZzd);
            }
            if (!arrayList.isEmpty()) {
                return new zzcd(arrayList);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    public static zzcd zzb(zzajn zzajnVar) {
        int iZzn;
        zzfu zzfuVar = zzajnVar.zza;
        zzfuVar.zzK(8);
        zzcd zzcdVar = new zzcd(-9223372036854775807L, new zzcc[0]);
        while (zzfuVar.zzb() >= 8) {
            int iZzd = zzfuVar.zzd();
            int iZzg = zzfuVar.zzg() + iZzd;
            int iZzg2 = zzfuVar.zzg();
            zzcd zzcdVar2 = null;
            if (iZzg2 == 1835365473) {
                zzfuVar.zzK(iZzd);
                zzfuVar.zzL(8);
                zze(zzfuVar);
                while (zzfuVar.zzd() < iZzg) {
                    int iZzd2 = zzfuVar.zzd();
                    int iZzg3 = zzfuVar.zzg() + iZzd2;
                    if (zzfuVar.zzg() == 1768715124) {
                        zzfuVar.zzK(iZzd2);
                        zzfuVar.zzL(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzfuVar.zzd() < iZzg3) {
                            zzcc zzccVarZza = zzakf.zza(zzfuVar);
                            if (zzccVarZza != null) {
                                arrayList.add(zzccVarZza);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzcdVar2 = new zzcd(arrayList);
                            break;
                        }
                        break;
                    }
                    zzfuVar.zzK(iZzg3);
                }
                zzcdVar = zzcdVar.zzd(zzcdVar2);
            } else if (iZzg2 == 1936553057) {
                zzfuVar.zzK(iZzd);
                zzfuVar.zzL(12);
                while (zzfuVar.zzd() < iZzg) {
                    int iZzd3 = zzfuVar.zzd();
                    int iZzg4 = zzfuVar.zzg();
                    if (zzfuVar.zzg() == 1935766900) {
                        if (iZzg4 < 16) {
                            break;
                        }
                        zzfuVar.zzL(4);
                        int i = -1;
                        int i2 = 0;
                        for (int i3 = 0; i3 < 2; i3++) {
                            int iZzm = zzfuVar.zzm();
                            int iZzm2 = zzfuVar.zzm();
                            if (iZzm == 0) {
                                i = iZzm2;
                            } else if (iZzm == 1) {
                                i2 = iZzm2;
                            }
                        }
                        if (i == 12) {
                            iZzn = 240;
                        } else if (i == 13) {
                            iZzn = 120;
                        } else if (i == 21 && zzfuVar.zzb() >= 8 && zzfuVar.zzd() + 8 <= iZzg) {
                            int iZzg5 = zzfuVar.zzg();
                            int iZzg6 = zzfuVar.zzg();
                            if (iZzg5 < 12 || iZzg6 != 1936877170) {
                                iZzn = -2147483647;
                            } else {
                                iZzn = zzfuVar.zzn();
                            }
                        } else {
                            iZzn = -2147483647;
                        }
                        if (iZzn == -2147483647) {
                            break;
                        }
                        zzcdVar2 = new zzcd(-9223372036854775807L, new zzaim(iZzn, i2));
                        break;
                    }
                    zzfuVar.zzK(iZzd3 + iZzg4);
                }
                zzcdVar = zzcdVar.zzd(zzcdVar2);
            } else if (iZzg2 == -1451722374) {
                zzcdVar = zzcdVar.zzd(zzi(zzfuVar));
            }
            zzfuVar.zzK(iZzg);
        }
        return zzcdVar;
    }

    public static zzgn zzc(zzfu zzfuVar) {
        long jZzt;
        long jZzt2;
        zzfuVar.zzK(8);
        if (zzajo.zze(zzfuVar.zzg()) == 0) {
            jZzt = zzfuVar.zzu();
            jZzt2 = zzfuVar.zzu();
        } else {
            jZzt = zzfuVar.zzt();
            jZzt2 = zzfuVar.zzt();
        }
        return new zzgn(jZzt, jZzt2, zzfuVar.zzu());
    }

    /* JADX WARN: Code duplicated, block: B:309:0x0627 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0629  */
    /* JADX WARN: Code duplicated, block: B:311:0x062c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0720  */
    /* JADX WARN: Code duplicated, block: B:356:0x0725  */
    /* JADX WARN: Code duplicated, block: B:359:0x0730 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:360:0x0732  */
    /* JADX WARN: Code duplicated, block: B:361:0x0736  */
    /* JADX WARN: Code duplicated, block: B:363:0x0739  */
    /* JADX WARN: Code duplicated, block: B:366:0x0741  */
    /* JADX WARN: Code duplicated, block: B:369:0x0748  */
    /* JADX WARN: Code duplicated, block: B:371:0x0758  */
    /* JADX WARN: Code duplicated, block: B:373:0x075b  */
    /* JADX WARN: Code duplicated, block: B:375:0x075f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:376:0x0761  */
    /* JADX WARN: Code duplicated, block: B:377:0x0764  */
    /* JADX WARN: Code duplicated, block: B:379:0x0768  */
    /* JADX WARN: Code duplicated, block: B:383:0x0777  */
    /* JADX WARN: Code duplicated, block: B:384:0x0779  */
    /* JADX WARN: Code duplicated, block: B:518:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:519:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Instruction removed from duplicated block: B:366:0x0741, please report this as an issue */
    public static List zzd(zzajm zzajmVar, zzaej zzaejVar, long j, zzae zzaeVar, boolean z, boolean z2, zzfxu zzfxuVar) throws zzch {
        int i;
        long j2;
        int i2;
        int i3;
        ArrayList arrayList;
        zzajm zzajmVar2;
        long[] jArr;
        long[] jArr2;
        zzakp zzakpVar;
        Pair pairCreate;
        String str;
        zzae zzaeVarZzb;
        int i4;
        String str2;
        byte[] bArrCopyOfRange;
        String str3;
        byte[] bArrArray;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean zZzo;
        boolean z4;
        zzt zztVarZzg;
        int iZzd;
        int iZzd2;
        int iZzd3;
        int i11;
        int iZzd4;
        int i12;
        int i13;
        List list;
        float f;
        boolean z5;
        String str4;
        int i14;
        int i15;
        int i16;
        int i17;
        String str5;
        boolean z6;
        String str6;
        String str7;
        zzgbc zzgbcVarZzn;
        long j3;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int i18 = 0;
        while (i18 < zzajmVar.zzc.size()) {
            zzajm zzajmVar3 = (zzajm) zzajmVar.zzc.get(i18);
            if (zzajmVar3.zzd != 1953653099) {
                arrayList2 = arrayList3;
                i3 = i18;
            } else {
                zzajn zzajnVarZzb = zzajmVar.zzb(1836476516);
                zzajnVarZzb.getClass();
                zzajm zzajmVarZza = zzajmVar3.zza(1835297121);
                zzajmVarZza.getClass();
                zzajn zzajnVarZzb2 = zzajmVarZza.zzb(1751411826);
                zzajnVarZzb2.getClass();
                int iZzg = zzg(zzajnVarZzb2.zza);
                if (iZzg == 1936684398) {
                    i = 1;
                } else if (iZzg == 1986618469) {
                    i = 2;
                } else if (iZzg == 1952807028 || iZzg == 1935832172 || iZzg == 1937072756 || iZzg == 1668047728) {
                    i = 3;
                } else {
                    i = iZzg == 1835365473 ? 5 : -1;
                }
                if (i == -1) {
                    arrayList = arrayList3;
                    i3 = i18;
                    zzajmVar2 = zzajmVar3;
                    zzakpVar = null;
                } else {
                    zzajn zzajnVarZzb3 = zzajmVar3.zzb(1953196132);
                    zzajnVarZzb3.getClass();
                    zzfu zzfuVar = zzajnVarZzb3.zza;
                    zzfuVar.zzK(8);
                    int iZze = zzajo.zze(zzfuVar.zzg());
                    zzfuVar.zzL(iZze == 0 ? 8 : 16);
                    int iZzg2 = zzfuVar.zzg();
                    zzfuVar.zzL(4);
                    int iZzd5 = zzfuVar.zzd();
                    int i19 = 0;
                    while (true) {
                        int i20 = iZze == 0 ? 4 : 8;
                        if (i19 >= i20) {
                            zzfuVar.zzL(i20);
                        } else {
                            if (zzfuVar.zzM()[iZzd5 + i19] != -1) {
                                long jZzu = iZze == 0 ? zzfuVar.zzu() : zzfuVar.zzv();
                                if (jZzu != 0) {
                                    j2 = jZzu;
                                    break;
                                }
                                break;
                            }
                            i19++;
                        }
                        j2 = -9223372036854775807L;
                        break;
                    }
                    zzfuVar.zzL(16);
                    int iZzg3 = zzfuVar.zzg();
                    int iZzg4 = zzfuVar.zzg();
                    zzfuVar.zzL(4);
                    int iZzg5 = zzfuVar.zzg();
                    int iZzg6 = zzfuVar.zzg();
                    int i21 = 65536;
                    if (iZzg3 != 0) {
                        if (iZzg3 == 0) {
                            i21 = iZzg5;
                        } else if (iZzg4 == -65536) {
                            if (iZzg5 == 65536) {
                                i21 = iZzg5;
                            } else if (iZzg6 == 0) {
                                i2 = 270;
                            }
                            iZzg3 = 0;
                            iZzg4 = SupportMenu.CATEGORY_MASK;
                        } else {
                            i21 = iZzg5;
                            iZzg3 = 0;
                        }
                        if (iZzg3 != -65536 && iZzg4 == 0 && i21 == 0 && iZzg6 == -65536) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        if (iZzg4 == 65536) {
                            if (iZzg5 == -65536) {
                                if (iZzg6 == 0) {
                                    i2 = 90;
                                } else {
                                    iZzg5 = SupportMenu.CATEGORY_MASK;
                                }
                            }
                            iZzg3 = 0;
                            iZzg4 = 65536;
                        } else {
                            iZzg3 = 0;
                        }
                        if (iZzg3 == 0) {
                            i21 = iZzg5;
                        } else if (iZzg4 == -65536) {
                            if (iZzg5 == 65536) {
                                i21 = iZzg5;
                            } else if (iZzg6 == 0) {
                                i2 = 270;
                            }
                            iZzg3 = 0;
                            iZzg4 = SupportMenu.CATEGORY_MASK;
                        } else {
                            i21 = iZzg5;
                            iZzg3 = 0;
                        }
                        if (iZzg3 != -65536) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                    }
                    zzajv zzajvVar = new zzajv(iZzg2, j2, i2);
                    long j4 = j == -9223372036854775807L ? zzajvVar.zzb : j;
                    long j5 = zzc(zzajnVarZzb.zza).zzc;
                    long jZzt = j4 != -9223372036854775807L ? zzgd.zzt(j4, 1000000L, j5, RoundingMode.FLOOR) : -9223372036854775807L;
                    zzajm zzajmVarZza2 = zzajmVarZza.zza(1835626086);
                    zzajmVarZza2.getClass();
                    zzajm zzajmVarZza3 = zzajmVarZza2.zza(1937007212);
                    zzajmVarZza3.getClass();
                    zzajn zzajnVarZzb4 = zzajmVarZza.zzb(1835296868);
                    zzajnVarZzb4.getClass();
                    zzfu zzfuVar2 = zzajnVarZzb4.zza;
                    zzfuVar2.zzK(8);
                    int iZze2 = zzajo.zze(zzfuVar2.zzg());
                    zzfuVar2.zzL(iZze2 == 0 ? 8 : 16);
                    int i22 = iZze2 == 0 ? 4 : 8;
                    long jZzu2 = zzfuVar2.zzu();
                    zzfuVar2.zzL(i22);
                    int iZzq = zzfuVar2.zzq();
                    StringBuilder sb = new StringBuilder();
                    sb.append((char) (((iZzq >> 10) & 31) + 96));
                    sb.append((char) (((iZzq >> 5) & 31) + 96));
                    sb.append((char) ((iZzq & 31) + 96));
                    Pair pairCreate2 = Pair.create(Long.valueOf(jZzu2), sb.toString());
                    zzajn zzajnVarZzb5 = zzajmVarZza3.zzb(1937011556);
                    if (zzajnVarZzb5 == null) {
                        throw zzch.zza("Malformed sample table (stbl) missing sample description (stsd)", null);
                    }
                    int i23 = zzajvVar.zza;
                    int i24 = zzajvVar.zzc;
                    String str8 = (String) pairCreate2.second;
                    zzfu zzfuVar3 = zzajnVarZzb5.zza;
                    zzfuVar3.zzK(12);
                    int iZzg7 = zzfuVar3.zzg();
                    i3 = i18;
                    zzajs zzajsVar = new zzajs(iZzg7);
                    arrayList = arrayList3;
                    int i25 = 0;
                    while (i25 < iZzg7) {
                        zzajv zzajvVar2 = zzajvVar;
                        int iZzd6 = zzfuVar3.zzd();
                        zzajm zzajmVar4 = zzajmVar3;
                        int iZzg8 = zzfuVar3.zzg();
                        zzady.zzb(iZzg8 > 0, "childAtomSize must be positive");
                        int iZzg9 = zzfuVar3.zzg();
                        int i26 = iZzg7;
                        if (iZzg9 == 1635148593 || iZzg9 == 1635148595 || iZzg9 == 1701733238 || iZzg9 == 1831958048 || iZzg9 == 1836070006 || iZzg9 == 1752589105 || iZzg9 == 1751479857 || iZzg9 == 1932670515 || iZzg9 == 1211250227 || iZzg9 == 1987063864 || iZzg9 == 1987063865 || iZzg9 == 1635135537 || iZzg9 == 1685479798 || iZzg9 == 1685479729 || iZzg9 == 1685481573 || iZzg9 == 1685481521) {
                            str = str8;
                            int i27 = i24;
                            i = i;
                            int i28 = i23;
                            pairCreate2 = pairCreate2;
                            j5 = j5;
                            i26 = i26;
                            zzfuVar3.zzK(iZzd6 + 16);
                            zzfuVar3.zzL(16);
                            int iZzq2 = zzfuVar3.zzq();
                            int iZzq3 = zzfuVar3.zzq();
                            zzfuVar3.zzL(50);
                            int iZzd7 = zzfuVar3.zzd();
                            if (iZzg9 == 1701733238) {
                                Pair pairZzh = zzh(zzfuVar3, iZzd6, iZzg8);
                                if (pairZzh != null) {
                                    int iIntValue = ((Integer) pairZzh.first).intValue();
                                    zzaeVarZzb = zzaeVar == null ? null : zzaeVar.zzb(((zzakq) pairZzh.second).zzb);
                                    zzajsVar.zza[i25] = (zzakq) pairZzh.second;
                                    iZzg9 = iIntValue;
                                } else {
                                    zzaeVarZzb = zzaeVar;
                                    iZzg9 = 1701733238;
                                }
                                zzfuVar3.zzK(iZzd7);
                            } else {
                                zzaeVarZzb = zzaeVar;
                            }
                            if (iZzg9 == 1831958048) {
                                int i29 = iZzg9;
                                str2 = "video/mpeg";
                                i4 = i29;
                            } else {
                                i4 = 1211250227;
                                if (iZzg9 == 1211250227) {
                                    str2 = "video/3gpp";
                                } else {
                                    i4 = iZzg9;
                                    str2 = null;
                                }
                            }
                            int i30 = iZzd7;
                            zzae zzaeVar2 = zzaeVarZzb;
                            i25 = i25;
                            ByteBuffer byteBufferZzl = null;
                            float fZzp = 1.0f;
                            String str9 = null;
                            byte[] bArr = null;
                            int iZzb = -1;
                            int iZza = -1;
                            zzajq zzajqVar = null;
                            boolean z7 = false;
                            int i31 = 8;
                            int i32 = 8;
                            int i33 = -1;
                            List listZzn = null;
                            int i34 = -1;
                            while (true) {
                                if (i30 - iZzd6 >= iZzg8) {
                                    bArrCopyOfRange = bArr;
                                    break;
                                }
                                zzfuVar3.zzK(i30);
                                int iZzd8 = zzfuVar3.zzd();
                                int iZzg10 = zzfuVar3.zzg();
                                if (iZzg10 == 0) {
                                    bArrCopyOfRange = bArr;
                                    if (zzfuVar3.zzd() - iZzd6 == iZzg8) {
                                        break;
                                    }
                                    i5 = 0;
                                } else {
                                    bArrCopyOfRange = bArr;
                                    i5 = iZzg10;
                                }
                                zzady.zzb(i5 > 0, "childAtomSize must be positive");
                                int iZzg11 = zzfuVar3.zzg();
                                if (iZzg11 == 1635148611) {
                                    int i35 = iZzd8 + 8;
                                    zzady.zzb(str2 == null, null);
                                    zzfuVar3.zzK(i35);
                                    zzacx zzacxVarZza = zzacx.zza(zzfuVar3);
                                    list = zzacxVarZza.zza;
                                    zzajsVar.zzc = zzacxVarZza.zzb;
                                    if (z7) {
                                        f = fZzp;
                                        z6 = true;
                                    } else {
                                        f = zzacxVarZza.zzj;
                                        z6 = false;
                                    }
                                    str4 = zzacxVarZza.zzk;
                                    iZza = zzacxVarZza.zzg;
                                    i14 = zzacxVarZza.zzh;
                                    i15 = zzacxVarZza.zzi;
                                    z7 = z6;
                                    i16 = zzacxVarZza.zze;
                                    i17 = zzacxVarZza.zzf;
                                    str5 = "video/avc";
                                } else {
                                    if (iZzg11 == 1752589123) {
                                        int i36 = iZzd8 + 8;
                                        zzady.zzb(str2 == null, null);
                                        zzfuVar3.zzK(i36);
                                        zzaek zzaekVarZza = zzaek.zza(zzfuVar3);
                                        list = zzaekVarZza.zza;
                                        zzajsVar.zzc = zzaekVarZza.zzb;
                                        if (z7) {
                                            f = fZzp;
                                            z5 = true;
                                        } else {
                                            f = zzaekVarZza.zzh;
                                            z5 = false;
                                        }
                                        str4 = zzaekVarZza.zzi;
                                        iZza = zzaekVarZza.zze;
                                        i14 = zzaekVarZza.zzf;
                                        i15 = zzaekVarZza.zzg;
                                        z7 = z5;
                                        i16 = zzaekVarZza.zzc;
                                        i17 = zzaekVarZza.zzd;
                                        str5 = "video/hevc";
                                    } else if (iZzg11 == 1685480259 || iZzg11 == 1685485123) {
                                        i6 = i4;
                                        iZzq2 = iZzq2;
                                        iZzq3 = iZzq3;
                                        fZzp = fZzp;
                                        str9 = str9;
                                        zzajsVar = zzajsVar;
                                        zzado zzadoVarZza = zzado.zza(zzfuVar3);
                                        if (zzadoVarZza != null) {
                                            str2 = "video/dolby-vision";
                                            str9 = zzadoVarZza.zza;
                                            fZzp = fZzp;
                                        } else {
                                            fZzp = fZzp;
                                            str9 = str9;
                                        }
                                    } else if (iZzg11 == 1987076931) {
                                        zzady.zzb(str2 == null, null);
                                        zzfuVar3.zzK(iZzd8 + 12);
                                        zzfuVar3.zzL(2);
                                        int iZzm = zzfuVar3.zzm();
                                        int i37 = iZzm >> 4;
                                        int i38 = iZzm & 1;
                                        int iZzm2 = zzfuVar3.zzm();
                                        int iZzm3 = zzfuVar3.zzm();
                                        iZza = zzt.zza(iZzm2);
                                        int i39 = 1 != i38 ? 2 : 1;
                                        int iZzb2 = zzt.zzb(iZzm3);
                                        i6 = i4;
                                        i33 = i39;
                                        i31 = i37;
                                        i32 = i31;
                                        str2 = i4 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                        iZzb = iZzb2;
                                    } else {
                                        i6 = i4;
                                        if (iZzg11 == 1635135811) {
                                            zzfuVar3.zzK(iZzd8 + 8);
                                            zzr zzrVar = new zzr();
                                            byte[] bArrZzM = zzfuVar3.zzM();
                                            zzft zzftVar = new zzft(bArrZzM, bArrZzM.length);
                                            zzftVar.zzk(zzfuVar3.zzd() * 8);
                                            zzftVar.zzn(1);
                                            int iZzd9 = zzftVar.zzd(3);
                                            zzftVar.zzm(6);
                                            boolean zZzo2 = zzftVar.zzo();
                                            boolean zZzo3 = zzftVar.zzo();
                                            if (iZzd9 != 2) {
                                                i7 = 1;
                                                if (iZzd9 <= 2) {
                                                    if (true != zZzo2) {
                                                        i8 = 8;
                                                    } else {
                                                        i8 = 10;
                                                    }
                                                    zzrVar.zzf(i8);
                                                    zzrVar.zza(i8);
                                                }
                                            } else if (zZzo2) {
                                                int i40 = true != zZzo3 ? 10 : 12;
                                                zzrVar.zzf(i40);
                                                zzrVar.zza(i40);
                                                i7 = 1;
                                            } else {
                                                zZzo2 = false;
                                                iZzd9 = 2;
                                                i7 = 1;
                                                if (iZzd9 <= 2) {
                                                    if (true != zZzo2) {
                                                        i8 = 8;
                                                    } else {
                                                        i8 = 10;
                                                    }
                                                    zzrVar.zzf(i8);
                                                    zzrVar.zza(i8);
                                                }
                                            }
                                            zzftVar.zzm(13);
                                            zzftVar.zzl();
                                            int iZzd10 = zzftVar.zzd(4);
                                            if (iZzd10 != i7) {
                                                zzfk.zze("AtomParsers", "Unsupported obu_type: " + iZzd10);
                                                zztVarZzg = zzrVar.zzg();
                                            } else if (zzftVar.zzo()) {
                                                zzfk.zze("AtomParsers", "Unsupported obu_extension_flag");
                                                zztVarZzg = zzrVar.zzg();
                                            } else {
                                                boolean zZzo4 = zzftVar.zzo();
                                                zzftVar.zzl();
                                                if (!zZzo4 || zzftVar.zzd(8) <= 127) {
                                                    int iZzd11 = zzftVar.zzd(3);
                                                    zzftVar.zzl();
                                                    if (zzftVar.zzo()) {
                                                        zzfk.zze("AtomParsers", "Unsupported reduced_still_picture_header");
                                                        zztVarZzg = zzrVar.zzg();
                                                    } else if (zzftVar.zzo()) {
                                                        zzfk.zze("AtomParsers", "Unsupported timing_info_present_flag");
                                                        zztVarZzg = zzrVar.zzg();
                                                    } else {
                                                        if (zzftVar.zzo()) {
                                                            zzfk.zze("AtomParsers", "Unsupported initial_display_delay_present_flag");
                                                            zztVarZzg = zzrVar.zzg();
                                                        } else {
                                                            int i41 = 5;
                                                            int iZzd12 = zzftVar.zzd(5);
                                                            int i42 = 0;
                                                            while (i42 <= iZzd12) {
                                                                zzftVar.zzm(12);
                                                                if (zzftVar.zzd(i41) > 7) {
                                                                    zzftVar.zzl();
                                                                }
                                                                i42++;
                                                                i41 = 5;
                                                            }
                                                            int iZzd13 = zzftVar.zzd(4);
                                                            int iZzd14 = zzftVar.zzd(4);
                                                            zzftVar.zzm(iZzd13 + 1);
                                                            zzftVar.zzm(iZzd14 + 1);
                                                            if (zzftVar.zzo()) {
                                                                zzftVar.zzm(7);
                                                            }
                                                            zzftVar.zzm(7);
                                                            boolean zZzo5 = zzftVar.zzo();
                                                            if (zZzo5) {
                                                                zzftVar.zzm(2);
                                                            }
                                                            if (zzftVar.zzo()) {
                                                                i9 = 1;
                                                            } else {
                                                                i9 = 1;
                                                                if (zzftVar.zzd(1) > 0) {
                                                                }
                                                                if (zZzo5) {
                                                                    i10 = 3;
                                                                    zzftVar.zzm(3);
                                                                } else {
                                                                    i10 = 3;
                                                                }
                                                                zzftVar.zzm(i10);
                                                                zZzo = zzftVar.zzo();
                                                                if (iZzd11 == 2) {
                                                                    z4 = iZzd11 != 1;
                                                                    if (zzftVar.zzo()) {
                                                                        iZzd = zzftVar.zzd(8);
                                                                        iZzd2 = zzftVar.zzd(8);
                                                                        iZzd3 = zzftVar.zzd(8);
                                                                        if (z4) {
                                                                            i11 = 1;
                                                                        } else {
                                                                            i11 = 1;
                                                                            if (iZzd == 1) {
                                                                                i12 = 13;
                                                                                if (iZzd2 == 13) {
                                                                                    if (iZzd3 == 0) {
                                                                                        iZzd4 = 1;
                                                                                        iZzd = 1;
                                                                                    } else {
                                                                                        iZzd2 = 13;
                                                                                    }
                                                                                }
                                                                                iZzd = 1;
                                                                            }
                                                                            zzrVar.zzc(zzt.zza(iZzd));
                                                                            if (iZzd4 == i11) {
                                                                                i13 = 1;
                                                                            } else {
                                                                                i13 = 2;
                                                                            }
                                                                            zzrVar.zzb(i13);
                                                                            zzrVar.zzd(zzt.zzb(i12));
                                                                        }
                                                                        iZzd4 = zzftVar.zzd(i11);
                                                                        i12 = iZzd2;
                                                                        zzrVar.zzc(zzt.zza(iZzd));
                                                                        if (iZzd4 == i11) {
                                                                            i13 = 1;
                                                                        } else {
                                                                            i13 = 2;
                                                                        }
                                                                        zzrVar.zzb(i13);
                                                                        zzrVar.zzd(zzt.zzb(i12));
                                                                    }
                                                                    zztVarZzg = zzrVar.zzg();
                                                                } else if (zZzo) {
                                                                    zzftVar.zzl();
                                                                }
                                                                if (zzftVar.zzo()) {
                                                                }
                                                                if (zzftVar.zzo()) {
                                                                    iZzd = zzftVar.zzd(8);
                                                                    iZzd2 = zzftVar.zzd(8);
                                                                    iZzd3 = zzftVar.zzd(8);
                                                                    if (z4) {
                                                                        i11 = 1;
                                                                        if (iZzd == 1) {
                                                                            i12 = 13;
                                                                            if (iZzd2 == 13) {
                                                                                if (iZzd3 == 0) {
                                                                                    iZzd4 = 1;
                                                                                    iZzd = 1;
                                                                                } else {
                                                                                    iZzd2 = 13;
                                                                                }
                                                                            }
                                                                            iZzd = 1;
                                                                        }
                                                                        zzrVar.zzc(zzt.zza(iZzd));
                                                                        if (iZzd4 == i11) {
                                                                            i13 = 1;
                                                                        } else {
                                                                            i13 = 2;
                                                                        }
                                                                        zzrVar.zzb(i13);
                                                                        zzrVar.zzd(zzt.zzb(i12));
                                                                    } else {
                                                                        i11 = 1;
                                                                    }
                                                                    iZzd4 = zzftVar.zzd(i11);
                                                                    i12 = iZzd2;
                                                                    zzrVar.zzc(zzt.zza(iZzd));
                                                                    if (iZzd4 == i11) {
                                                                        i13 = 1;
                                                                    } else {
                                                                        i13 = 2;
                                                                    }
                                                                    zzrVar.zzb(i13);
                                                                    zzrVar.zzd(zzt.zzb(i12));
                                                                }
                                                                zztVarZzg = zzrVar.zzg();
                                                            }
                                                            if (!zzftVar.zzo()) {
                                                                zzftVar.zzm(i9);
                                                            }
                                                            if (zZzo5) {
                                                                i10 = 3;
                                                                zzftVar.zzm(3);
                                                            } else {
                                                                i10 = 3;
                                                            }
                                                            zzftVar.zzm(i10);
                                                            zZzo = zzftVar.zzo();
                                                            if (iZzd11 == 2) {
                                                                if (iZzd11 != 1) {
                                                                }
                                                                if (zzftVar.zzo()) {
                                                                    iZzd = zzftVar.zzd(8);
                                                                    iZzd2 = zzftVar.zzd(8);
                                                                    iZzd3 = zzftVar.zzd(8);
                                                                    if (z4) {
                                                                        i11 = 1;
                                                                        if (iZzd == 1) {
                                                                            i12 = 13;
                                                                            if (iZzd2 == 13) {
                                                                                if (iZzd3 == 0) {
                                                                                    iZzd4 = 1;
                                                                                    iZzd = 1;
                                                                                } else {
                                                                                    iZzd2 = 13;
                                                                                }
                                                                            }
                                                                            iZzd = 1;
                                                                        }
                                                                        zzrVar.zzc(zzt.zza(iZzd));
                                                                        if (iZzd4 == i11) {
                                                                            i13 = 1;
                                                                        } else {
                                                                            i13 = 2;
                                                                        }
                                                                        zzrVar.zzb(i13);
                                                                        zzrVar.zzd(zzt.zzb(i12));
                                                                    } else {
                                                                        i11 = 1;
                                                                    }
                                                                    iZzd4 = zzftVar.zzd(i11);
                                                                    i12 = iZzd2;
                                                                    zzrVar.zzc(zzt.zza(iZzd));
                                                                    if (iZzd4 == i11) {
                                                                        i13 = 1;
                                                                    } else {
                                                                        i13 = 2;
                                                                    }
                                                                    zzrVar.zzb(i13);
                                                                    zzrVar.zzd(zzt.zzb(i12));
                                                                }
                                                                zztVarZzg = zzrVar.zzg();
                                                            } else if (zZzo) {
                                                                zzftVar.zzl();
                                                            }
                                                            if (zzftVar.zzo()) {
                                                            }
                                                            if (zzftVar.zzo()) {
                                                                iZzd = zzftVar.zzd(8);
                                                                iZzd2 = zzftVar.zzd(8);
                                                                iZzd3 = zzftVar.zzd(8);
                                                                if (z4) {
                                                                    i11 = 1;
                                                                    if (iZzd == 1) {
                                                                        i12 = 13;
                                                                        if (iZzd2 == 13) {
                                                                            if (iZzd3 == 0) {
                                                                                iZzd4 = 1;
                                                                                iZzd = 1;
                                                                            } else {
                                                                                iZzd2 = 13;
                                                                            }
                                                                        }
                                                                        iZzd = 1;
                                                                    }
                                                                    zzrVar.zzc(zzt.zza(iZzd));
                                                                    if (iZzd4 == i11) {
                                                                        i13 = 1;
                                                                    } else {
                                                                        i13 = 2;
                                                                    }
                                                                    zzrVar.zzb(i13);
                                                                    zzrVar.zzd(zzt.zzb(i12));
                                                                } else {
                                                                    i11 = 1;
                                                                }
                                                                iZzd4 = zzftVar.zzd(i11);
                                                                i12 = iZzd2;
                                                                zzrVar.zzc(zzt.zza(iZzd));
                                                                if (iZzd4 == i11) {
                                                                    i13 = 1;
                                                                } else {
                                                                    i13 = 2;
                                                                }
                                                                zzrVar.zzb(i13);
                                                                zzrVar.zzd(zzt.zzb(i12));
                                                            }
                                                            zztVarZzg = zzrVar.zzg();
                                                        }
                                                        int i43 = zztVarZzg.zzf;
                                                        int i44 = zztVarZzg.zze;
                                                        iZza = zztVarZzg.zzd;
                                                        int i45 = zztVarZzg.zzi;
                                                        i32 = zztVarZzg.zzh;
                                                        iZzb = i43;
                                                        i33 = i44;
                                                        i31 = i45;
                                                        str2 = "video/av01";
                                                    }
                                                } else {
                                                    zzfk.zze("AtomParsers", "Excessive obu_size");
                                                    zztVarZzg = zzrVar.zzg();
                                                }
                                            }
                                            int i46 = zztVarZzg.zzf;
                                            int i47 = zztVarZzg.zze;
                                            iZza = zztVarZzg.zzd;
                                            int i48 = zztVarZzg.zzi;
                                            i32 = zztVarZzg.zzh;
                                            iZzb = i46;
                                            i33 = i47;
                                            i31 = i48;
                                            str2 = "video/av01";
                                        } else if (iZzg11 == 1668050025) {
                                            if (byteBufferZzl == null) {
                                                byteBufferZzl = zzl();
                                            }
                                            byteBufferZzl.position(21);
                                            byteBufferZzl.putShort(zzfuVar3.zzD());
                                            byteBufferZzl.putShort(zzfuVar3.zzD());
                                            iZzq2 = iZzq2;
                                            iZzq3 = iZzq3;
                                            zzajsVar = zzajsVar;
                                        } else {
                                            if (iZzg11 == 1835295606) {
                                                if (byteBufferZzl == null) {
                                                    byteBufferZzl = zzl();
                                                }
                                                short sZzD = zzfuVar3.zzD();
                                                short sZzD2 = zzfuVar3.zzD();
                                                short sZzD3 = zzfuVar3.zzD();
                                                short sZzD4 = zzfuVar3.zzD();
                                                zzajsVar = zzajsVar;
                                                short sZzD5 = zzfuVar3.zzD();
                                                fZzp = fZzp;
                                                short sZzD6 = zzfuVar3.zzD();
                                                iZzq3 = iZzq3;
                                                short sZzD7 = zzfuVar3.zzD();
                                                iZzq2 = iZzq2;
                                                short sZzD8 = zzfuVar3.zzD();
                                                long jZzu3 = zzfuVar3.zzu();
                                                long jZzu4 = zzfuVar3.zzu();
                                                str9 = str9;
                                                byteBufferZzl.position(1);
                                                byteBufferZzl.putShort(sZzD5);
                                                byteBufferZzl.putShort(sZzD6);
                                                byteBufferZzl.putShort(sZzD);
                                                byteBufferZzl.putShort(sZzD2);
                                                byteBufferZzl.putShort(sZzD3);
                                                byteBufferZzl.putShort(sZzD4);
                                                byteBufferZzl.putShort(sZzD7);
                                                byteBufferZzl.putShort(sZzD8);
                                                byteBufferZzl.putShort((short) (jZzu3 / WorkRequest.MIN_BACKOFF_MILLIS));
                                                byteBufferZzl.putShort((short) (jZzu4 / WorkRequest.MIN_BACKOFF_MILLIS));
                                            } else {
                                                iZzq2 = iZzq2;
                                                iZzq3 = iZzq3;
                                                fZzp = fZzp;
                                                str9 = str9;
                                                zzajsVar = zzajsVar;
                                                if (iZzg11 == 1681012275) {
                                                    zzady.zzb(str2 == null, null);
                                                    str2 = "video/3gpp";
                                                } else if (iZzg11 == 1702061171) {
                                                    zzady.zzb(str2 == null, null);
                                                    zzajq zzajqVarZzj = zzj(zzfuVar3, iZzd8);
                                                    str2 = zzajqVarZzj.zza;
                                                    byte[] bArr2 = zzajqVarZzj.zzb;
                                                    if (bArr2 != null) {
                                                        zzajqVar = zzajqVarZzj;
                                                        listZzn = zzgbc.zzn(bArr2);
                                                    } else {
                                                        zzajqVar = zzajqVarZzj;
                                                    }
                                                } else if (iZzg11 == 1885434736) {
                                                    zzfuVar3.zzK(iZzd8 + 8);
                                                    fZzp = zzfuVar3.zzp() / zzfuVar3.zzp();
                                                    str9 = str9;
                                                    z7 = true;
                                                } else if (iZzg11 == 1937126244) {
                                                    int i49 = iZzd8 + 8;
                                                    while (true) {
                                                        if (i49 - iZzd8 < i5) {
                                                            zzfuVar3.zzK(i49);
                                                            int iZzg12 = zzfuVar3.zzg() + i49;
                                                            if (zzfuVar3.zzg() == 1886547818) {
                                                                bArrCopyOfRange = Arrays.copyOfRange(zzfuVar3.zzM(), i49, iZzg12);
                                                            } else {
                                                                i49 = iZzg12;
                                                            }
                                                        } else {
                                                            fZzp = fZzp;
                                                            str9 = str9;
                                                            bArrCopyOfRange = null;
                                                        }
                                                    }
                                                } else if (iZzg11 == 1936995172) {
                                                    int iZzm4 = zzfuVar3.zzm();
                                                    zzfuVar3.zzL(3);
                                                    if (iZzm4 == 0) {
                                                        int iZzm5 = zzfuVar3.zzm();
                                                        if (iZzm5 == 0) {
                                                            fZzp = fZzp;
                                                            str9 = str9;
                                                            i34 = 0;
                                                        } else if (iZzm5 == 1) {
                                                            fZzp = fZzp;
                                                            str9 = str9;
                                                            i34 = 1;
                                                        } else if (iZzm5 == 2) {
                                                            fZzp = fZzp;
                                                            str9 = str9;
                                                            i34 = 2;
                                                        } else if (iZzm5 == 3) {
                                                            fZzp = fZzp;
                                                            str9 = str9;
                                                            i34 = 3;
                                                        }
                                                    }
                                                    fZzp = fZzp;
                                                    str9 = str9;
                                                } else {
                                                    if (iZzg11 == 1668246642) {
                                                        if (iZza == -1) {
                                                            if (iZzb == -1) {
                                                                int iZzg13 = zzfuVar3.zzg();
                                                                if (iZzg13 == 1852009592 || iZzg13 == 1852009571) {
                                                                    int iZzq4 = zzfuVar3.zzq();
                                                                    int iZzq5 = zzfuVar3.zzq();
                                                                    zzfuVar3.zzL(2);
                                                                    if (i5 != 19) {
                                                                        z3 = false;
                                                                    } else if ((zzfuVar3.zzm() & 128) != 0) {
                                                                        i5 = 19;
                                                                        z3 = true;
                                                                    } else {
                                                                        i5 = 19;
                                                                        z3 = false;
                                                                    }
                                                                    int iZza2 = zzt.zza(iZzq4);
                                                                    int i50 = true != z3 ? 2 : 1;
                                                                    iZza = iZza2;
                                                                    iZzb = zzt.zzb(iZzq5);
                                                                    i33 = i50;
                                                                } else {
                                                                    zzfk.zzf("AtomParsers", "Unsupported color type: ".concat(zzajo.zzf(iZzg13)));
                                                                    iZzb = -1;
                                                                }
                                                            }
                                                            iZza = -1;
                                                        }
                                                    }
                                                    fZzp = fZzp;
                                                    str9 = str9;
                                                }
                                            }
                                            fZzp = fZzp;
                                            str9 = str9;
                                        }
                                    }
                                    i30 += i5;
                                    iZzd6 = iZzd6;
                                    bArr = bArrCopyOfRange;
                                    iZzg8 = iZzg8;
                                    i4 = i6;
                                    zzajsVar = zzajsVar;
                                    iZzq3 = iZzq3;
                                    iZzq2 = iZzq2;
                                }
                                i6 = i4;
                                iZzq2 = iZzq2;
                                iZzq3 = iZzq3;
                                i32 = i16;
                                listZzn = list;
                                fZzp = f;
                                str9 = str4;
                                i33 = i14;
                                zzajsVar = zzajsVar;
                                iZzb = i15;
                                String str10 = str5;
                                i31 = i17;
                                str2 = str10;
                                i30 += i5;
                                iZzd6 = iZzd6;
                                bArr = bArrCopyOfRange;
                                iZzg8 = iZzg8;
                                i4 = i6;
                                zzajsVar = zzajsVar;
                                iZzq3 = iZzq3;
                                iZzq2 = iZzq2;
                            }
                            iZzd6 = iZzd6;
                            zzajs zzajsVar2 = zzajsVar;
                            iZzg8 = iZzg8;
                            if (str2 == null) {
                                i24 = i27;
                                i23 = i28;
                                zzajsVar = zzajsVar2;
                            } else {
                                zzal zzalVar = new zzal();
                                i23 = i28;
                                zzalVar.zzJ(i23);
                                zzalVar.zzX(str2);
                                zzalVar.zzz(str3);
                                zzalVar.zzac(iZzq2);
                                zzalVar.zzI(iZzq3);
                                zzalVar.zzT(fZzp);
                                i24 = i27;
                                zzalVar.zzW(i24);
                                zzalVar.zzU(bArrCopyOfRange);
                                zzalVar.zzaa(i34);
                                zzalVar.zzL(listZzn);
                                zzalVar.zzE(zzaeVar2);
                                zzr zzrVar2 = new zzr();
                                zzrVar2.zzc(iZza);
                                zzrVar2.zzb(i33);
                                zzrVar2.zzd(iZzb);
                                if (byteBufferZzl != null) {
                                    str3 = str9;
                                    bArrArray = byteBufferZzl.array();
                                } else {
                                    str3 = str9;
                                    bArrArray = null;
                                }
                                zzrVar2.zze(bArrArray);
                                zzrVar2.zzf(i32);
                                zzrVar2.zza(i31);
                                zzalVar.zzA(zzrVar2.zzg());
                                if (zzajqVar != null) {
                                    zzalVar.zzx(zzgea.zze(zzajqVar.zzc));
                                    zzalVar.zzS(zzgea.zze(zzajqVar.zzd));
                                }
                                zzajsVar = zzajsVar2;
                                zzajsVar.zzb = zzalVar.zzad();
                            }
                        } else if (iZzg9 == 1836069985 || iZzg9 == 1701733217 || iZzg9 == 1633889587 || iZzg9 == 1700998451 || iZzg9 == 1633889588 || iZzg9 == 1835823201 || iZzg9 == 1685353315 || iZzg9 == 1685353317 || iZzg9 == 1685353320 || iZzg9 == 1685353324 || iZzg9 == 1685353336 || iZzg9 == 1935764850 || iZzg9 == 1935767394 || iZzg9 == 1819304813 || iZzg9 == 1936684916 || iZzg9 == 1953984371 || iZzg9 == 778924082 || iZzg9 == 778924083 || iZzg9 == 1835557169 || iZzg9 == 1835560241 || iZzg9 == 1634492771 || iZzg9 == 1634492791 || iZzg9 == 1970037111 || iZzg9 == 1332770163 || iZzg9 == 1716281667) {
                            i26 = i26;
                            str = str8;
                            i = i;
                            pairCreate2 = pairCreate2;
                            j5 = j5;
                            zzm(zzfuVar3, iZzg9, iZzd6, iZzg8, i23, str, z2, zzaeVar, zzajsVar, i25);
                            i25 = i25;
                            iZzd6 = iZzd6;
                            zzajsVar = zzajsVar;
                            iZzg8 = iZzg8;
                            i24 = i24;
                            i23 = i23;
                        } else if (iZzg9 == 1414810956 || iZzg9 == 1954034535 || iZzg9 == 2004251764 || iZzg9 == 1937010800 || iZzg9 == 1664495672) {
                            zzfuVar3.zzK(iZzd6 + 16);
                            long j6 = Long.MAX_VALUE;
                            if (iZzg9 == 1414810956) {
                                str7 = "application/ttml+xml";
                            } else {
                                if (iZzg9 == 1954034535) {
                                    int i51 = iZzg8 - 16;
                                    byte[] bArr3 = new byte[i51];
                                    zzfuVar3.zzG(bArr3, 0, i51);
                                    zzgbcVarZzn = zzgbc.zzn(bArr3);
                                    str6 = "application/x-quicktime-tx3g";
                                    j3 = Long.MAX_VALUE;
                                } else if (iZzg9 == 2004251764) {
                                    str7 = "application/x-mp4-vtt";
                                } else {
                                    if (iZzg9 == 1937010800) {
                                        j6 = 0;
                                        str7 = "application/ttml+xml";
                                    } else {
                                        zzajsVar.zzd = 1;
                                        str6 = "application/x-mp4-cea-608";
                                    }
                                    j3 = j6;
                                    zzgbcVarZzn = null;
                                }
                                zzal zzalVar2 = new zzal();
                                zzalVar2.zzJ(i23);
                                zzalVar2.zzX(str6);
                                zzalVar2.zzO(str8);
                                zzalVar2.zzab(j3);
                                zzalVar2.zzL(zzgbcVarZzn);
                                zzajsVar.zzb = zzalVar2.zzad();
                                str = str8;
                            }
                            str6 = str7;
                            j3 = j6;
                            zzgbcVarZzn = null;
                            zzal zzalVar3 = new zzal();
                            zzalVar3.zzJ(i23);
                            zzalVar3.zzX(str6);
                            zzalVar3.zzO(str8);
                            zzalVar3.zzab(j3);
                            zzalVar3.zzL(zzgbcVarZzn);
                            zzajsVar.zzb = zzalVar3.zzad();
                            str = str8;
                        } else {
                            if (iZzg9 == 1835365492) {
                                zzfuVar3.zzK(iZzd6 + 16);
                                zzfuVar3.zzx((char) 0);
                                String strZzx = zzfuVar3.zzx((char) 0);
                                if (strZzx != null) {
                                    zzal zzalVar4 = new zzal();
                                    zzalVar4.zzJ(i23);
                                    zzalVar4.zzX(strZzx);
                                    zzajsVar.zzb = zzalVar4.zzad();
                                }
                            } else if (iZzg9 == 1667329389) {
                                zzal zzalVar5 = new zzal();
                                zzalVar5.zzJ(i23);
                                zzalVar5.zzX("application/x-camera-motion");
                                zzajsVar.zzb = zzalVar5.zzad();
                            }
                            str = str8;
                        }
                        zzfuVar3.zzK(iZzd6 + iZzg8);
                        i25++;
                        zzaeVar = zzaeVar;
                        i24 = i24;
                        i23 = i23;
                        zzajsVar = zzajsVar;
                        iZzg7 = i26;
                        i = i;
                        zzajvVar = zzajvVar2;
                        j5 = j5;
                        str8 = str;
                        zzajmVar3 = zzajmVar4;
                        pairCreate2 = pairCreate2;
                    }
                    int i52 = i;
                    Pair pair = pairCreate2;
                    long j7 = j5;
                    zzajv zzajvVar3 = zzajvVar;
                    zzajs zzajsVar3 = zzajsVar;
                    zzajm zzajmVar5 = zzajmVar3;
                    if (z) {
                        zzajmVar2 = zzajmVar5;
                    } else {
                        zzajmVar2 = zzajmVar5;
                        zzajm zzajmVarZza4 = zzajmVar2.zza(1701082227);
                        if (zzajmVarZza4 != null) {
                            zzajn zzajnVarZzb6 = zzajmVarZza4.zzb(1701606260);
                            if (zzajnVarZzb6 == null) {
                                pairCreate = null;
                            } else {
                                zzfu zzfuVar4 = zzajnVarZzb6.zza;
                                zzfuVar4.zzK(8);
                                int iZze3 = zzajo.zze(zzfuVar4.zzg());
                                int iZzp = zzfuVar4.zzp();
                                long[] jArr3 = new long[iZzp];
                                long[] jArr4 = new long[iZzp];
                                for (int i53 = 0; i53 < iZzp; i53++) {
                                    jArr3[i53] = iZze3 == 1 ? zzfuVar4.zzv() : zzfuVar4.zzu();
                                    jArr4[i53] = iZze3 == 1 ? zzfuVar4.zzt() : zzfuVar4.zzg();
                                    if (zzfuVar4.zzD() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    zzfuVar4.zzL(2);
                                }
                                pairCreate = Pair.create(jArr3, jArr4);
                            }
                            if (pairCreate != null) {
                                jArr = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                            }
                        }
                        if (zzajsVar3.zzb == null) {
                            zzakpVar = null;
                        } else {
                            zzakpVar = new zzakp(zzajvVar3.zza, i52, ((Long) pair.first).longValue(), j7, jZzt, zzajsVar3.zzb, zzajsVar3.zzd, zzajsVar3.zza, zzajsVar3.zzc, jArr, jArr2);
                        }
                    }
                    jArr = null;
                    jArr2 = null;
                    if (zzajsVar3.zzb == null) {
                        zzakpVar = null;
                    } else {
                        zzakpVar = new zzakp(zzajvVar3.zza, i52, ((Long) pair.first).longValue(), j7, jZzt, zzajsVar3.zzb, zzajsVar3.zzd, zzajsVar3.zza, zzajsVar3.zzc, jArr, jArr2);
                    }
                }
                zzakp zzakpVar2 = (zzakp) zzfxuVar.apply(zzakpVar);
                if (zzakpVar2 != null) {
                    zzajm zzajmVarZza5 = zzajmVar2.zza(1835297121);
                    zzajmVarZza5.getClass();
                    zzajm zzajmVarZza6 = zzajmVarZza5.zza(1835626086);
                    zzajmVarZza6.getClass();
                    zzajm zzajmVarZza7 = zzajmVarZza6.zza(1937007212);
                    zzajmVarZza7.getClass();
                    zzaks zzaksVarZzk = zzk(zzakpVar2, zzajmVarZza7, zzaejVar);
                    arrayList2 = arrayList;
                    arrayList2.add(zzaksVarZzk);
                } else {
                    arrayList2 = arrayList;
                }
            }
            i18 = i3 + 1;
            arrayList3 = arrayList2;
        }
        return arrayList3;
    }

    public static void zze(zzfu zzfuVar) {
        int iZzd = zzfuVar.zzd();
        zzfuVar.zzL(4);
        if (zzfuVar.zzg() != 1751411826) {
            iZzd += 4;
        }
        zzfuVar.zzK(iZzd);
    }

    private static int zzf(zzfu zzfuVar) {
        int iZzm = zzfuVar.zzm();
        int i = iZzm & WorkQueueKt.MASK;
        while ((iZzm & 128) == 128) {
            iZzm = zzfuVar.zzm();
            i = (i << 7) | (iZzm & WorkQueueKt.MASK);
        }
        return i;
    }

    private static int zzg(zzfu zzfuVar) {
        zzfuVar.zzK(16);
        return zzfuVar.zzg();
    }

    private static Pair zzh(zzfu zzfuVar, int i, int i2) throws zzch {
        zzakq zzakqVar;
        Pair pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int iZzd = zzfuVar.zzd();
        while (iZzd - i < i2) {
            zzfuVar.zzK(iZzd);
            int iZzg = zzfuVar.zzg();
            zzady.zzb(iZzg > 0, "childAtomSize must be positive");
            if (zzfuVar.zzg() == 1936289382) {
                int i5 = iZzd + 8;
                int i6 = -1;
                int i7 = 0;
                String strZzA = null;
                Integer numValueOf = null;
                while (i5 - iZzd < iZzg) {
                    zzfuVar.zzK(i5);
                    int iZzg2 = zzfuVar.zzg();
                    int iZzg3 = zzfuVar.zzg();
                    if (iZzg3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzfuVar.zzg());
                    } else if (iZzg3 == 1935894637) {
                        zzfuVar.zzL(4);
                        strZzA = zzfuVar.zzA(4, zzfxs.zzc);
                    } else if (iZzg3 == 1935894633) {
                        i6 = i5;
                        i7 = iZzg2;
                    }
                    i5 += iZzg2;
                }
                if ("cenc".equals(strZzA) || "cbc1".equals(strZzA) || "cens".equals(strZzA) || "cbcs".equals(strZzA)) {
                    zzady.zzb(numValueOf != null, "frma atom is mandatory");
                    zzady.zzb(i6 != -1, "schi atom is mandatory");
                    int i8 = i6 + 8;
                    while (true) {
                        if (i8 - i6 >= i7) {
                            zzakqVar = null;
                            break;
                        }
                        zzfuVar.zzK(i8);
                        int iZzg4 = zzfuVar.zzg();
                        if (zzfuVar.zzg() == 1952804451) {
                            int iZze = zzajo.zze(zzfuVar.zzg());
                            zzfuVar.zzL(1);
                            if (iZze == 0) {
                                zzfuVar.zzL(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iZzm = zzfuVar.zzm();
                                int i9 = (iZzm & 240) >> 4;
                                i3 = iZzm & 15;
                                i4 = i9;
                            }
                            boolean z = zzfuVar.zzm() == 1;
                            int iZzm2 = zzfuVar.zzm();
                            byte[] bArr2 = new byte[16];
                            zzfuVar.zzG(bArr2, 0, 16);
                            if (z && iZzm2 == 0) {
                                int iZzm3 = zzfuVar.zzm();
                                byte[] bArr3 = new byte[iZzm3];
                                zzfuVar.zzG(bArr3, 0, iZzm3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zzakqVar = new zzakq(z, strZzA, iZzm2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i8 += iZzg4;
                    }
                    zzady.zzb(zzakqVar != null, "tenc atom is mandatory");
                    int i10 = zzgd.zza;
                    pairCreate = Pair.create(numValueOf, zzakqVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzd += iZzg;
        }
        return null;
    }

    private static zzcd zzi(zzfu zzfuVar) {
        short sZzD = zzfuVar.zzD();
        zzfuVar.zzL(2);
        String strZzA = zzfuVar.zzA(sZzD, zzfxs.zzc);
        int iMax = Math.max(strZzA.lastIndexOf(43), strZzA.lastIndexOf(45));
        try {
            return new zzcd(-9223372036854775807L, new zzgk(Float.parseFloat(strZzA.substring(0, iMax)), Float.parseFloat(strZzA.substring(iMax, strZzA.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzajq zzj(zzfu zzfuVar, int i) {
        zzfuVar.zzK(i + 12);
        zzfuVar.zzL(1);
        zzf(zzfuVar);
        zzfuVar.zzL(2);
        int iZzm = zzfuVar.zzm();
        if ((iZzm & 128) != 0) {
            zzfuVar.zzL(2);
        }
        if ((iZzm & 64) != 0) {
            zzfuVar.zzL(zzfuVar.zzm());
        }
        if ((iZzm & 32) != 0) {
            zzfuVar.zzL(2);
        }
        zzfuVar.zzL(1);
        zzf(zzfuVar);
        String strZzd = zzcg.zzd(zzfuVar.zzm());
        if ("audio/mpeg".equals(strZzd) || "audio/vnd.dts".equals(strZzd) || "audio/vnd.dts.hd".equals(strZzd)) {
            return new zzajq(strZzd, null, -1L, -1L);
        }
        zzfuVar.zzL(4);
        long jZzu = zzfuVar.zzu();
        long jZzu2 = zzfuVar.zzu();
        zzfuVar.zzL(1);
        int iZzf = zzf(zzfuVar);
        byte[] bArr = new byte[iZzf];
        zzfuVar.zzG(bArr, 0, iZzf);
        return new zzajq(strZzd, bArr, jZzu2 <= 0 ? -1L : jZzu2, jZzu > 0 ? jZzu : -1L);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0274 A[DONT_INVERT, LOOP:12: B:102:0x0274->B:106:0x027e, LOOP_START, PHI: r16
      0x0274: PHI (r16v6 int) = (r16v2 int), (r16v7 int) binds: [B:101:0x0272, B:106:0x027e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x0276  */
    /* JADX WARN: Code duplicated, block: B:106:0x027e A[LOOP:12: B:102:0x0274->B:106:0x027e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x0284 A[EDGE_INSN: B:107:0x0284->B:108:0x0285 BREAK  A[LOOP:12: B:102:0x0274->B:106:0x027e]] */
    /* JADX WARN: Code duplicated, block: B:109:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0291  */
    /* JADX WARN: Code duplicated, block: B:115:0x029c  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02af  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:126:0x031c  */
    /* JADX WARN: Code duplicated, block: B:127:0x031f  */
    /* JADX WARN: Code duplicated, block: B:252:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:65:0x0195  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b A[LOOP:10: B:64:0x0193->B:67:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e3 A[ADDED_TO_REGION, LOOP:11: B:74:0x01e3->B:76:0x01e7, LOOP_START, PHI: r16 r23 r25
      0x01e3: PHI (r16v8 int) = (r16v2 int), (r16v9 int) binds: [B:72:0x01de, B:76:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r23v2 int) = (r23v1 int), (r23v6 int) binds: [B:72:0x01de, B:76:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r25v2 int) = (r25v1 int), (r25v3 int) binds: [B:72:0x01de, B:76:0x01e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e7 A[LOOP:11: B:74:0x01e3->B:76:0x01e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:83:0x0209  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:90:0x0219  */
    /* JADX WARN: Code duplicated, block: B:92:0x0220  */
    /* JADX WARN: Code duplicated, block: B:95:0x0235 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0237  */
    /* JADX WARN: Code duplicated, block: B:97:0x0243  */
    private static zzaks zzk(zzakp zzakpVar, zzajm zzajmVar, zzaej zzaejVar) throws zzch {
        zzajr zzajuVar;
        boolean z;
        int iZzp;
        int iZzp2;
        int iZzp3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int i;
        int i2;
        int i3;
        int iZzp4;
        int iZzg;
        int i4;
        long j;
        long j2;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        long[] jArr;
        int[] iArr;
        int i9;
        int[] iArr2;
        int i10;
        long j3;
        String str;
        boolean zZza;
        int i11;
        int iZzc;
        int i12;
        int i13;
        int iZzp5;
        int i14;
        int i15;
        int[] iArr3;
        int i16;
        boolean z3;
        int i17;
        int i18;
        int length;
        zzajn zzajnVarZzb = zzajmVar.zzb(1937011578);
        if (zzajnVarZzb != null) {
            zzajuVar = new zzajt(zzajnVarZzb, zzakpVar.zzf);
        } else {
            zzajn zzajnVarZzb2 = zzajmVar.zzb(1937013298);
            if (zzajnVarZzb2 == null) {
                throw zzch.zza("Track has no sample table size information", null);
            }
            zzajuVar = new zzaju(zzajnVarZzb2);
        }
        int iZzb = zzajuVar.zzb();
        if (iZzb == 0) {
            return new zzaks(zzakpVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        zzajn zzajnVarZzb3 = zzajmVar.zzb(1937007471);
        if (zzajnVarZzb3 == null) {
            zzajnVarZzb3 = zzajmVar.zzb(1668232756);
            zzajnVarZzb3.getClass();
            z = true;
        } else {
            z = false;
        }
        zzajn zzajnVarZzb4 = zzajmVar.zzb(1937011555);
        zzajnVarZzb4.getClass();
        zzajn zzajnVarZzb5 = zzajmVar.zzb(1937011827);
        zzajnVarZzb5.getClass();
        zzajn zzajnVarZzb6 = zzajmVar.zzb(1937011571);
        zzfu zzfuVar = zzajnVarZzb6 != null ? zzajnVarZzb6.zza : null;
        zzajn zzajnVarZzb7 = zzajmVar.zzb(1668576371);
        zzfu zzfuVar2 = zzajnVarZzb7 != null ? zzajnVarZzb7.zza : null;
        zzfu zzfuVar3 = zzajnVarZzb5.zza;
        zzajp zzajpVar = new zzajp(zzajnVarZzb4.zza, zzajnVarZzb3.zza, z);
        zzfuVar3.zzK(12);
        int iZzp6 = zzfuVar3.zzp() - 1;
        int iZzp7 = zzfuVar3.zzp();
        int iZzp8 = zzfuVar3.zzp();
        if (zzfuVar2 != null) {
            zzfuVar2.zzK(12);
            iZzp = zzfuVar2.zzp();
        } else {
            iZzp = 0;
        }
        if (zzfuVar != null) {
            zzfuVar.zzK(12);
            iZzp3 = zzfuVar.zzp();
            if (iZzp3 > 0) {
                iZzp2 = zzfuVar.zzp() - 1;
            } else {
                zzfuVar = null;
                iZzp2 = -1;
            }
        } else {
            iZzp2 = -1;
            iZzp3 = 0;
        }
        int iZza = zzajuVar.zza();
        String str2 = zzakpVar.zzf.zzn;
        if (iZza == -1 || !(("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iZzp6 == 0)) {
            jArrCopyOf = new long[iZzb];
            iArrCopyOf = new int[iZzb];
            jArrCopyOf2 = new long[iZzb];
            iArrCopyOf2 = new int[iZzb];
            i = iZzp6;
            i2 = 0;
            i3 = 0;
            iZzp4 = 0;
            iZzg = 0;
            i4 = 0;
            j = 0;
            j2 = 0;
            while (true) {
                if (i2 < iZzb) {
                    iZzp7 = iZzp7;
                    break;
                }
                zZza = true;
                while (true) {
                    if (i3 != 0) {
                        i11 = i3;
                        break;
                    }
                    zZza = zzajpVar.zza();
                    if (zZza) {
                        i11 = 0;
                        break;
                    }
                    int i19 = iZzp7;
                    long j4 = zzajpVar.zzd;
                    i3 = zzajpVar.zzc;
                    j = j4;
                    iZzp7 = i19;
                    iZzp8 = iZzp8;
                    iZzb = iZzb;
                }
                if (!zZza) {
                    zzfk.zzf("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i2);
                    iZzb = i2;
                    break;
                }
                if (zzfuVar2 != null) {
                    while (iZzp4 == 0) {
                        if (iZzp > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        iZzp--;
                        iZzp4 = zzfuVar2.zzp();
                        iZzg = zzfuVar2.zzg();
                    }
                    iZzp4--;
                }
                int i20 = iZzg;
                jArrCopyOf[i2] = j;
                iZzc = zzajuVar.zzc();
                iArrCopyOf[i2] = iZzc;
                i12 = i4;
                if (iZzc > i12) {
                    i4 = iZzc;
                } else {
                    i4 = i12;
                }
                jArrCopyOf2[i2] = j2 + ((long) i20);
                if (zzfuVar == null) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                iArrCopyOf2[i2] = i13;
                if (i2 == iZzp2) {
                    iArrCopyOf2[i2] = 1;
                    iZzp3--;
                    if (iZzp3 > 0) {
                        zzfuVar.getClass();
                        iZzp2 = zzfuVar.zzp() - 1;
                    }
                }
                int i21 = iZzp2;
                long[] jArr2 = jArrCopyOf2;
                iZzp8 = iZzp8;
                j2 += (long) iZzp8;
                iZzp5 = iZzp7 - 1;
                if (iZzp5 != 0) {
                    if (i > 0) {
                        iZzp5 = zzfuVar3.zzp();
                        i--;
                        iZzp8 = zzfuVar3.zzg();
                    } else {
                        iZzp5 = 0;
                    }
                }
                int[] iArr4 = iArrCopyOf;
                j += (long) iArrCopyOf[i2];
                int i22 = i11 - 1;
                i2++;
                iZzg = i20;
                jArrCopyOf2 = jArr2;
                jArrCopyOf = jArrCopyOf;
                iZzb = iZzb;
                iZzp7 = iZzp5;
                iZzp2 = i21;
                i3 = i22;
                iArrCopyOf = iArr4;
            }
            long j5 = j2 + ((long) iZzg);
            if (zzfuVar2 != null) {
                z2 = true;
                break;
            }
            while (true) {
                if (iZzp > 0) {
                    z2 = true;
                    break;
                }
                if (zzfuVar2.zzp() != 0) {
                    z2 = false;
                    break;
                }
                zzfuVar2.zzg();
                iZzp--;
            }
            if (iZzp3 == 0) {
                if (iZzp7 == 0) {
                    if (i3 == 0) {
                        if (i == 0) {
                            i8 = 0;
                            i6 = 0;
                        } else if (iZzp4 == 0) {
                            i8 = 0;
                            i6 = 0;
                            i7 = 0;
                            zzakpVar = zzakpVar;
                            z2 = z2;
                            jArrCopyOf = jArrCopyOf;
                        } else if (z2) {
                            zzakpVar = zzakpVar;
                            jArrCopyOf = jArrCopyOf;
                        } else {
                            i5 = 0;
                            i8 = 0;
                            z2 = false;
                            i6 = 0;
                            i7 = 0;
                            iZzp4 = 0;
                            zzakpVar = zzakpVar;
                            jArrCopyOf = jArrCopyOf;
                        }
                        jArr = jArrCopyOf;
                        iArr = iArrCopyOf2;
                        i9 = i4;
                        iArr2 = iArrCopyOf;
                        i10 = iZzb;
                        j3 = j5;
                    } else {
                        i8 = 0;
                        i6 = i3;
                    }
                    i7 = i;
                } else {
                    zzakpVar = zzakpVar;
                    z2 = z2;
                    jArrCopyOf = jArrCopyOf;
                    i6 = i3;
                    i7 = i;
                    i8 = iZzp7;
                }
                i5 = 0;
            } else {
                z2 = z2;
                jArrCopyOf = jArrCopyOf;
                i5 = iZzp3;
                i6 = i3;
                i7 = i;
                iZzp4 = iZzp4;
                i8 = iZzp7;
                zzakpVar = zzakpVar;
            }
            int i23 = zzakpVar.zza;
            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
            sb.append(i23);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i5);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i8);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i6);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i7);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(iZzp4);
            if (true != z2) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb.append(str);
            zzfk.zzf("AtomParsers", sb.toString());
            jArr = jArrCopyOf;
            iArr = iArrCopyOf2;
            i9 = i4;
            iArr2 = iArrCopyOf;
            i10 = iZzb;
            j3 = j5;
        } else if (iZzp == 0 && iZzp3 == 0) {
            int i24 = zzajpVar.zza;
            long[] jArr3 = new long[i24];
            int[] iArr5 = new int[i24];
            while (zzajpVar.zza()) {
                int i25 = zzajpVar.zzb;
                jArr3[i25] = zzajpVar.zzd;
                iArr5[i25] = zzajpVar.zzc;
            }
            long j6 = iZzp8;
            int i26 = 8192 / iZza;
            int i27 = 0;
            for (int i28 = 0; i28 < i24; i28++) {
                int i29 = iArr5[i28];
                int i30 = zzgd.zza;
                i27 += ((i29 + i26) - 1) / i26;
            }
            long[] jArr4 = new long[i27];
            int[] iArr6 = new int[i27];
            long[] jArr5 = new long[i27];
            int[] iArr7 = new int[i27];
            int i31 = 0;
            int i32 = 0;
            int iMax = 0;
            int i33 = 0;
            while (i31 < i24) {
                int i34 = iArr5[i31];
                long j7 = jArr3[i31];
                int i35 = i24;
                int i36 = i34;
                while (i36 > 0) {
                    int iMin = Math.min(i26, i36);
                    jArr4[i33] = j7;
                    long[] jArr6 = jArr3;
                    int i37 = iZza * iMin;
                    iArr6[i33] = i37;
                    iMax = Math.max(iMax, i37);
                    jArr5[i33] = ((long) i32) * j6;
                    iArr7[i33] = 1;
                    j7 += (long) iArr6[i33];
                    i32 += iMin;
                    i36 -= iMin;
                    i33++;
                    jArr3 = jArr6;
                    iArr5 = iArr5;
                }
                i31++;
                i24 = i35;
            }
            i10 = iZzb;
            j3 = j6 * ((long) i32);
            jArr = jArr4;
            iArr = iArr7;
            iArr2 = iArr6;
            jArrCopyOf2 = jArr5;
            i9 = iMax;
            zzakpVar = zzakpVar;
        } else {
            iZzp6 = 0;
            jArrCopyOf = new long[iZzb];
            iArrCopyOf = new int[iZzb];
            jArrCopyOf2 = new long[iZzb];
            iArrCopyOf2 = new int[iZzb];
            i = iZzp6;
            i2 = 0;
            i3 = 0;
            iZzp4 = 0;
            iZzg = 0;
            i4 = 0;
            j = 0;
            j2 = 0;
            while (true) {
                if (i2 < iZzb) {
                    iZzp7 = iZzp7;
                    break;
                }
                zZza = true;
                while (true) {
                    if (i3 != 0) {
                        i11 = i3;
                        break;
                    }
                    zZza = zzajpVar.zza();
                    if (zZza) {
                        i11 = 0;
                        break;
                    }
                    int i110 = iZzp7;
                    long j8 = zzajpVar.zzd;
                    i3 = zzajpVar.zzc;
                    j = j8;
                    iZzp7 = i110;
                    iZzp8 = iZzp8;
                    iZzb = iZzb;
                }
                if (!zZza) {
                    zzfk.zzf("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i2);
                    iZzb = i2;
                    break;
                }
                if (zzfuVar2 != null) {
                    while (iZzp4 == 0) {
                        if (iZzp > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        iZzp--;
                        iZzp4 = zzfuVar2.zzp();
                        iZzg = zzfuVar2.zzg();
                    }
                    iZzp4--;
                }
                int i210 = iZzg;
                jArrCopyOf[i2] = j;
                iZzc = zzajuVar.zzc();
                iArrCopyOf[i2] = iZzc;
                i12 = i4;
                if (iZzc > i12) {
                    i4 = iZzc;
                } else {
                    i4 = i12;
                }
                jArrCopyOf2[i2] = j2 + ((long) i210);
                if (zzfuVar == null) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                iArrCopyOf2[i2] = i13;
                if (i2 == iZzp2) {
                    iArrCopyOf2[i2] = 1;
                    iZzp3--;
                    if (iZzp3 > 0) {
                        zzfuVar.getClass();
                        iZzp2 = zzfuVar.zzp() - 1;
                    }
                }
                int i211 = iZzp2;
                long[] jArr7 = jArrCopyOf2;
                iZzp8 = iZzp8;
                j2 += (long) iZzp8;
                iZzp5 = iZzp7 - 1;
                if (iZzp5 != 0) {
                    if (i > 0) {
                        iZzp5 = zzfuVar3.zzp();
                        i--;
                        iZzp8 = zzfuVar3.zzg();
                    } else {
                        iZzp5 = 0;
                    }
                }
                int[] iArr8 = iArrCopyOf;
                j += (long) iArrCopyOf[i2];
                int i212 = i11 - 1;
                i2++;
                iZzg = i210;
                jArrCopyOf2 = jArr7;
                jArrCopyOf = jArrCopyOf;
                iZzb = iZzb;
                iZzp7 = iZzp5;
                iZzp2 = i211;
                i3 = i212;
                iArrCopyOf = iArr8;
            }
            long j9 = j2 + ((long) iZzg);
            if (zzfuVar2 != null) {
                z2 = true;
                break;
            }
            while (true) {
                if (iZzp > 0) {
                    z2 = true;
                    break;
                }
                if (zzfuVar2.zzp() != 0) {
                    z2 = false;
                    break;
                }
                zzfuVar2.zzg();
                iZzp--;
            }
            if (iZzp3 == 0) {
                if (iZzp7 == 0) {
                    if (i3 == 0) {
                        if (i == 0) {
                            i8 = 0;
                            i6 = 0;
                        } else if (iZzp4 == 0) {
                            i8 = 0;
                            i6 = 0;
                            i7 = 0;
                            zzakpVar = zzakpVar;
                            z2 = z2;
                            jArrCopyOf = jArrCopyOf;
                        } else if (z2) {
                            i5 = 0;
                            i8 = 0;
                            z2 = false;
                            i6 = 0;
                            i7 = 0;
                            iZzp4 = 0;
                            zzakpVar = zzakpVar;
                            jArrCopyOf = jArrCopyOf;
                        } else {
                            zzakpVar = zzakpVar;
                            jArrCopyOf = jArrCopyOf;
                        }
                        jArr = jArrCopyOf;
                        iArr = iArrCopyOf2;
                        i9 = i4;
                        iArr2 = iArrCopyOf;
                        i10 = iZzb;
                        j3 = j9;
                    } else {
                        i8 = 0;
                        i6 = i3;
                    }
                    i7 = i;
                } else {
                    zzakpVar = zzakpVar;
                    z2 = z2;
                    jArrCopyOf = jArrCopyOf;
                    i6 = i3;
                    i7 = i;
                    i8 = iZzp7;
                }
                i5 = 0;
            } else {
                z2 = z2;
                jArrCopyOf = jArrCopyOf;
                i5 = iZzp3;
                i6 = i3;
                i7 = i;
                iZzp4 = iZzp4;
                i8 = iZzp7;
                zzakpVar = zzakpVar;
            }
            int i213 = zzakpVar.zza;
            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
            sb2.append(i213);
            sb2.append(": remainingSynchronizationSamples ");
            sb2.append(i5);
            sb2.append(", remainingSamplesAtTimestampDelta ");
            sb2.append(i8);
            sb2.append(", remainingSamplesInChunk ");
            sb2.append(i6);
            sb2.append(", remainingTimestampDeltaChanges ");
            sb2.append(i7);
            sb2.append(", remainingSamplesAtTimestampOffset ");
            sb2.append(iZzp4);
            if (true != z2) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb2.append(str);
            zzfk.zzf("AtomParsers", sb2.toString());
            jArr = jArrCopyOf;
            iArr = iArrCopyOf2;
            i9 = i4;
            iArr2 = iArrCopyOf;
            i10 = iZzb;
            j3 = j9;
        }
        long jZzt = zzgd.zzt(j3, 1000000L, zzakpVar.zzc, RoundingMode.FLOOR);
        long[] jArr8 = zzakpVar.zzh;
        if (jArr8 == null) {
            zzgd.zzF(jArrCopyOf2, 1000000L, zzakpVar.zzc);
            return new zzaks(zzakpVar, jArr, iArr2, i9, jArrCopyOf2, iArr, jZzt);
        }
        if (jArr8.length == 1 && zzakpVar.zzb == 1 && (length = jArrCopyOf2.length) >= 2) {
            long[] jArr9 = zzakpVar.zzi;
            jArr9.getClass();
            long j10 = jArr9[0];
            int i38 = i10;
            long jZzt2 = zzgd.zzt(jArr8[0], zzakpVar.zzc, zzakpVar.zzd, RoundingMode.FLOOR) + j10;
            int i39 = length - 1;
            int iMax2 = Math.max(0, Math.min(4, i39));
            int iMax3 = Math.max(0, Math.min(length - 4, i39));
            long j11 = jArrCopyOf2[0];
            if (j11 > j10 || j10 >= jArrCopyOf2[iMax2] || jArrCopyOf2[iMax3] >= jZzt2 || jZzt2 > j3) {
                i14 = i38;
            } else {
                long jZzt3 = zzgd.zzt(j10 - j11, zzakpVar.zzf.zzB, zzakpVar.zzc, RoundingMode.FLOOR);
                i14 = i38;
                long jZzt4 = zzgd.zzt(j3 - jZzt2, zzakpVar.zzf.zzB, zzakpVar.zzc, RoundingMode.FLOOR);
                if (jZzt3 != 0) {
                    if (jZzt3 <= 2147483647L && jZzt4 <= 2147483647L) {
                        zzaejVar.zza = (int) jZzt3;
                        zzaejVar.zzb = (int) jZzt4;
                        zzgd.zzF(jArrCopyOf2, 1000000L, zzakpVar.zzc);
                        return new zzaks(zzakpVar, jArr, iArr2, i9, jArrCopyOf2, iArr, zzgd.zzt(zzakpVar.zzh[0], 1000000L, zzakpVar.zzd, RoundingMode.FLOOR));
                    }
                } else if (jZzt4 != 0) {
                    jZzt3 = 0;
                    if (jZzt3 <= 2147483647L) {
                        zzaejVar.zza = (int) jZzt3;
                        zzaejVar.zzb = (int) jZzt4;
                        zzgd.zzF(jArrCopyOf2, 1000000L, zzakpVar.zzc);
                        return new zzaks(zzakpVar, jArr, iArr2, i9, jArrCopyOf2, iArr, zzgd.zzt(zzakpVar.zzh[0], 1000000L, zzakpVar.zzd, RoundingMode.FLOOR));
                    }
                }
            }
        } else {
            i14 = i10;
        }
        long[] jArr10 = zzakpVar.zzh;
        int length2 = jArr10.length;
        if (length2 == 1) {
            if (jArr10[0] == 0) {
                long[] jArr11 = zzakpVar.zzi;
                jArr11.getClass();
                long j12 = jArr11[0];
                for (int i40 = 0; i40 < jArrCopyOf2.length; i40++) {
                    jArrCopyOf2[i40] = zzgd.zzt(jArrCopyOf2[i40] - j12, 1000000L, zzakpVar.zzc, RoundingMode.FLOOR);
                }
                return new zzaks(zzakpVar, jArr, iArr2, i9, jArrCopyOf2, iArr, zzgd.zzt(j3 - j12, 1000000L, zzakpVar.zzc, RoundingMode.FLOOR));
            }
            length2 = 1;
        }
        boolean z4 = zzakpVar.zzb == 1;
        long[] jArr12 = zzakpVar.zzi;
        int[] iArr9 = new int[length2];
        int[] iArr10 = new int[length2];
        jArr12.getClass();
        int i41 = 0;
        boolean z5 = false;
        int i42 = 0;
        int i43 = 0;
        while (true) {
            long[] jArr13 = zzakpVar.zzh;
            i15 = i9;
            if (i42 >= jArr13.length) {
                break;
            }
            int[] iArr11 = iArr2;
            long j13 = jArr12[i42];
            if (j13 != -1) {
                int i44 = i41;
                boolean z6 = z5;
                long jZzt5 = zzgd.zzt(jArr13[i42], zzakpVar.zzc, zzakpVar.zzd, RoundingMode.FLOOR);
                int i45 = 1;
                iArr9[i42] = zzgd.zzc(jArrCopyOf2, j13, true, true);
                iArr10[i42] = zzgd.zza(jArrCopyOf2, j13 + jZzt5, z4, false);
                while (true) {
                    i17 = iArr9[i42];
                    i18 = iArr10[i42];
                    if (i17 >= i18 || (iArr[i17] & i45) != 0) {
                        break;
                    }
                    iArr9[i42] = i17 + 1;
                    i45 = 1;
                }
                i16 = i44 + (i18 - i17);
                z3 = z6 | (i43 != i17);
                i43 = i18;
            } else {
                boolean z7 = z5;
                i16 = i41;
                z3 = z7;
            }
            i42++;
            i9 = i15;
            i41 = i16;
            i14 = i14;
            z5 = z3;
            iArr2 = iArr11;
        }
        int[] iArr12 = iArr2;
        boolean z8 = z5;
        int i46 = i41;
        int i47 = 0;
        boolean z9 = z8 | (i46 != i14);
        long[] jArr14 = z9 ? new long[i46] : jArr;
        int[] iArr13 = z9 ? new int[i46] : iArr12;
        int i48 = true == z9 ? 0 : i15;
        int[] iArr14 = z9 ? new int[i46] : iArr;
        long[] jArr15 = new long[i46];
        int i49 = i48;
        long j14 = 0;
        int i50 = 0;
        while (i47 < zzakpVar.zzh.length) {
            long j15 = zzakpVar.zzi[i47];
            int i51 = iArr9[i47];
            int[] iArr15 = iArr9;
            int i52 = iArr10[i47];
            int[] iArr16 = iArr10;
            if (z9) {
                int i53 = i52 - i51;
                System.arraycopy(jArr, i51, jArr14, i50, i53);
                iArr3 = iArr12;
                System.arraycopy(iArr3, i51, iArr13, i50, i53);
                System.arraycopy(iArr, i51, iArr14, i50, i53);
            } else {
                iArr3 = iArr12;
            }
            int i54 = i49;
            while (i51 < i52) {
                int i55 = i52;
                int i56 = i47;
                long jZzt6 = zzgd.zzt(j14, 1000000L, zzakpVar.zzd, RoundingMode.FLOOR);
                long[] jArr16 = jArrCopyOf2;
                int[] iArr17 = iArr;
                long jZzt7 = zzgd.zzt(jArrCopyOf2[i51] - j15, 1000000L, zzakpVar.zzc, RoundingMode.FLOOR);
                int[] iArr18 = iArr14;
                long[] jArr17 = jArr14;
                if (zzakpVar.zzb != 1) {
                    jZzt7 = Math.max(0L, jZzt7);
                }
                jArr15[i50] = jZzt6 + jZzt7;
                if (z9 && iArr13[i50] > i54) {
                    i54 = iArr3[i51];
                }
                i50++;
                i51++;
                i52 = i55;
                iArr13 = iArr13;
                i47 = i56;
                jArrCopyOf2 = jArr16;
                iArr = iArr17;
                iArr14 = iArr18;
                jArr14 = jArr17;
            }
            int i57 = i47;
            j14 += zzakpVar.zzh[i57];
            i47 = i57 + 1;
            i49 = i54;
            iArr12 = iArr3;
            iArr13 = iArr13;
            iArr9 = iArr15;
            jArrCopyOf2 = jArrCopyOf2;
            iArr10 = iArr16;
            jArr = jArr;
            iArr14 = iArr14;
            jArr14 = jArr14;
        }
        return new zzaks(zzakpVar, jArr14, iArr13, i49, jArr15, iArr14, zzgd.zzt(j14, 1000000L, zzakpVar.zzd, RoundingMode.FLOOR));
    }

    private static ByteBuffer zzl() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:133:0x01db  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x0203  */
    /* JADX WARN: Code duplicated, block: B:139:0x0220  */
    /* JADX WARN: Code duplicated, block: B:140:0x0225  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:143:0x0237  */
    /* JADX WARN: Code duplicated, block: B:145:0x0242  */
    /* JADX WARN: Code duplicated, block: B:147:0x024a  */
    /* JADX WARN: Code duplicated, block: B:148:0x024f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0271  */
    /* JADX WARN: Code duplicated, block: B:155:0x0276  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:185:0x0313  */
    /* JADX WARN: Code duplicated, block: B:186:0x0317  */
    /* JADX WARN: Code duplicated, block: B:188:0x032b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0330 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0332  */
    /* JADX WARN: Code duplicated, block: B:194:0x034e  */
    /* JADX WARN: Code duplicated, block: B:209:0x040d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0436  */
    /* JADX WARN: Code duplicated, block: B:212:0x0441  */
    /* JADX WARN: Code duplicated, block: B:214:0x044f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0457  */
    /* JADX WARN: Code duplicated, block: B:225:0x0485  */
    /* JADX WARN: Code duplicated, block: B:227:0x048d A[LOOP:3: B:223:0x047f->B:227:0x048d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:233:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:235:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:237:0x04db A[PHI: r2
      0x04db: PHI (r2v5 int) = (r2v6 int), (r2v13 int), (r2v14 int) binds: [B:211:0x043f, B:209:0x040d, B:208:0x0409] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x033a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0498 A[EDGE_INSN: B:260:0x0498->B:229:0x0498 BREAK  A[LOOP:3: B:223:0x047f->B:227:0x048d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b  */
    private static void zzm(zzfu zzfuVar, int i, int i2, int i3, int i4, String str, boolean z, zzae zzaeVar, zzajs zzajsVar, int i5) throws zzch {
        int iZzq;
        int iZzn;
        int iZzg;
        int iZzp;
        int i6;
        zzae zzaeVarZzb;
        String str2;
        int i7;
        String str3;
        List listZzn;
        zzajq zzajqVarZzj;
        int iZzg2;
        boolean z2;
        int iZzg3;
        int i8;
        int iZzd;
        int i9;
        int i10;
        String str4;
        byte[] bArr;
        String str5;
        String str6;
        zzfu zzfuVar2;
        int i11;
        int i12;
        int iZzm;
        int i13;
        String str7;
        boolean z3;
        int iZzm2;
        byte[] bArr2;
        int iZzm3;
        int i14;
        byte[] bArr3;
        zzfu zzfuVar3 = zzfuVar;
        int i15 = i2;
        int i16 = i3;
        zzfuVar3.zzK(i15 + 16);
        if (z) {
            iZzq = zzfuVar.zzq();
            zzfuVar3.zzL(6);
        } else {
            zzfuVar3.zzL(8);
            iZzq = 0;
        }
        if (iZzq == 0 || iZzq == 1) {
            int iZzq2 = zzfuVar.zzq();
            zzfuVar3.zzL(6);
            iZzn = zzfuVar.zzn();
            zzfuVar3.zzK(zzfuVar.zzd() - 4);
            iZzg = zzfuVar.zzg();
            if (iZzq == 1) {
                zzfuVar3.zzL(16);
            }
            iZzp = iZzq2;
            i6 = -1;
        } else {
            if (iZzq != 2) {
                return;
            }
            zzfuVar3.zzL(16);
            iZzn = (int) Math.round(Double.longBitsToDouble(zzfuVar.zzt()));
            iZzp = zzfuVar.zzp();
            zzfuVar3.zzL(4);
            int iZzp2 = zzfuVar.zzp();
            int iZzp3 = zzfuVar.zzp();
            int i17 = iZzp3 & 1;
            int i18 = iZzp3 & 2;
            if (i17 == 0) {
                if (iZzp2 == 8) {
                    i6 = 3;
                } else if (iZzp2 == 16) {
                    i6 = i18 != 0 ? 268435456 : 2;
                } else if (iZzp2 == 24) {
                    i6 = i18 != 0 ? 1342177280 : 21;
                } else if (iZzp2 == 32) {
                    i6 = i18 != 0 ? 1610612736 : 22;
                } else {
                    i6 = -1;
                }
            } else if (iZzp2 == 32) {
                i6 = 4;
            } else {
                i6 = -1;
            }
            zzfuVar3.zzL(8);
            iZzg = 0;
        }
        int iZzd2 = zzfuVar.zzd();
        int iIntValue = 1701733217;
        int i19 = i;
        if (i19 == 1701733217) {
            Pair pairZzh = zzh(zzfuVar3, i15, i16);
            if (pairZzh != null) {
                iIntValue = ((Integer) pairZzh.first).intValue();
                zzaeVarZzb = zzaeVar == null ? null : zzaeVar.zzb(((zzakq) pairZzh.second).zzb);
                zzajsVar.zza[i5] = (zzakq) pairZzh.second;
            } else {
                zzaeVarZzb = zzaeVar;
            }
            zzfuVar3.zzK(iZzd2);
            i19 = iIntValue;
        } else {
            zzaeVarZzb = zzaeVar;
        }
        String str8 = "audio/mhm1";
        if (i19 == 1633889587) {
            str2 = "audio/ac3";
        } else {
            if (i19 != 1700998451) {
                if (i19 == 1633889588) {
                    i7 = i6;
                    str2 = "audio/ac4";
                } else if (i19 == 1685353315) {
                    str2 = "audio/vnd.dts";
                } else if (i19 == 1685353320 || i19 == 1685353324) {
                    str2 = "audio/vnd.dts.hd";
                } else if (i19 == 1685353317) {
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                } else if (i19 == 1685353336) {
                    str2 = "audio/vnd.dts.uhd;profile=p2";
                } else if (i19 == 1935764850) {
                    str2 = "audio/3gpp";
                } else if (i19 == 1935767394) {
                    str2 = "audio/amr-wb";
                } else if (i19 == 1936684916) {
                    str2 = "audio/raw";
                    i7 = 2;
                } else if (i19 == 1953984371) {
                    str2 = "audio/raw";
                    i7 = 268435456;
                } else if (i19 == 1819304813) {
                    if (i6 == -1) {
                        str2 = "audio/raw";
                        i7 = 2;
                    } else {
                        i7 = i6;
                        str2 = "audio/raw";
                    }
                } else if (i19 == 778924082 || i19 == 778924083) {
                    str2 = "audio/mpeg";
                } else if (i19 == 1835557169) {
                    str2 = "audio/mha1";
                } else if (i19 == 1835560241) {
                    i7 = i6;
                    str2 = "audio/mhm1";
                } else if (i19 == 1634492771) {
                    str2 = "audio/alac";
                } else if (i19 == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (i19 == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (i19 == 1332770163) {
                    str2 = "audio/opus";
                } else if (i19 == 1716281667) {
                    str2 = "audio/flac";
                } else if (i19 == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i7 = i6;
                    str2 = null;
                }
                int i20 = i7;
                str3 = null;
                listZzn = null;
                zzajqVarZzj = null;
                while (iZzd2 - i15 < i16) {
                    zzfuVar3.zzK(iZzd2);
                    iZzg2 = zzfuVar.zzg();
                    if (iZzg2 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String str9 = "childAtomSize must be positive";
                    zzady.zzb(z2, "childAtomSize must be positive");
                    iZzg3 = zzfuVar.zzg();
                    i8 = iZzn;
                    if (iZzg3 == 1835557187) {
                        zzfuVar3.zzK(iZzd2 + 8);
                        zzfuVar3.zzL(1);
                        iZzm3 = zzfuVar.zzm();
                        zzfuVar3.zzL(1);
                        if (Objects.equals(str2, str8)) {
                            i14 = 0;
                            str6 = String.format("mhm1.%02X", Integer.valueOf(iZzm3));
                        } else {
                            i14 = 0;
                            str6 = String.format("mha1.%02X", Integer.valueOf(iZzm3));
                        }
                        int iZzq3 = zzfuVar.zzq();
                        bArr3 = new byte[iZzq3];
                        zzfuVar3.zzG(bArr3, i14, iZzq3);
                        if (listZzn == null) {
                            listZzn = zzgbc.zzn(bArr3);
                        } else {
                            listZzn = zzgbc.zzo(bArr3, (byte[]) listZzn.get(i14));
                        }
                    } else {
                        str8 = str8;
                        if (iZzg3 == 1835557200) {
                            zzfuVar3.zzK(iZzd2 + 8);
                            iZzm2 = zzfuVar.zzm();
                            if (iZzm2 > 0) {
                                bArr2 = new byte[iZzm2];
                                zzfuVar3.zzG(bArr2, 0, iZzm2);
                                if (listZzn == null) {
                                    listZzn = zzgbc.zzn(bArr2);
                                } else {
                                    listZzn = zzgbc.zzo((byte[]) listZzn.get(0), bArr2);
                                }
                                str6 = str3;
                            }
                            i8 = i8;
                            i10 = iZzg;
                            iZzn = i8;
                            str6 = str3;
                        } else {
                            if (iZzg3 == 1702061171) {
                                i8 = i8;
                                iZzd = iZzd2;
                                i9 = -1;
                            } else if (z || iZzg3 != 2002876005) {
                                if (iZzg3 == 1684103987) {
                                    zzfuVar3.zzK(iZzd2 + 8);
                                    zzajsVar.zzb = zzact.zzc(zzfuVar3, Integer.toString(i4), str, zzaeVarZzb);
                                } else if (iZzg3 == 1684366131) {
                                    zzfuVar3.zzK(iZzd2 + 8);
                                    zzajsVar.zzb = zzact.zzd(zzfuVar3, Integer.toString(i4), str, zzaeVarZzb);
                                } else if (iZzg3 == 1684103988) {
                                    zzfuVar3.zzK(iZzd2 + 8);
                                    String string = Integer.toString(i4);
                                    int i21 = zzacw.zza;
                                    zzfuVar3.zzL(1);
                                    iZzm = zzfuVar.zzm() & 32;
                                    zzal zzalVar = new zzal();
                                    zzalVar.zzK(string);
                                    zzalVar.zzX("audio/ac4");
                                    zzalVar.zzy(2);
                                    if (1 != (iZzm >> 5)) {
                                        i13 = 44100;
                                    } else {
                                        i13 = 48000;
                                    }
                                    zzalVar.zzY(i13);
                                    zzalVar.zzE(zzaeVarZzb);
                                    zzalVar.zzO(str);
                                    zzajsVar.zzb = zzalVar.zzad();
                                } else if (iZzg3 != 1684892784) {
                                    if (iZzg3 != 1684305011 || iZzg3 == 1969517683) {
                                        zzal zzalVar2 = new zzal();
                                        zzalVar2.zzJ(i4);
                                        zzalVar2.zzX(str2);
                                        zzalVar2.zzy(iZzp);
                                        i8 = i8;
                                        zzalVar2.zzY(i8);
                                        zzalVar2.zzE(zzaeVarZzb);
                                        zzalVar2.zzO(str);
                                        zzajsVar.zzb = zzalVar2.zzad();
                                    } else if (iZzg3 == 1682927731) {
                                        int i22 = iZzg2 - 8;
                                        byte[] bArr4 = zza;
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i22);
                                        zzfuVar3.zzK(iZzd2 + 8);
                                        zzfuVar3.zzG(bArrCopyOf, bArr4.length, i22);
                                        listZzn = zzaep.zze(bArrCopyOf);
                                        str6 = str3;
                                    } else if (iZzg3 == 1684425825) {
                                        int i23 = iZzg2 - 12;
                                        byte[] bArr5 = new byte[i23 + 4];
                                        bArr5[0] = 102;
                                        bArr5[1] = 76;
                                        bArr5[2] = 97;
                                        bArr5[3] = 67;
                                        zzfuVar3.zzK(iZzd2 + 12);
                                        zzfuVar3.zzG(bArr5, 4, i23);
                                        listZzn = zzgbc.zzn(bArr5);
                                        str6 = str3;
                                        iZzn = i8;
                                        i10 = iZzg;
                                    } else {
                                        if (iZzg3 == 1634492771) {
                                            int i24 = iZzg2 - 12;
                                            byte[] bArr6 = new byte[i24];
                                            zzfuVar3.zzK(iZzd2 + 12);
                                            zzfuVar3.zzG(bArr6, 0, i24);
                                            int i25 = zzes.zza;
                                            zzfu zzfuVar4 = new zzfu(bArr6);
                                            zzfuVar4.zzK(9);
                                            int iZzm4 = zzfuVar4.zzm();
                                            zzfuVar4.zzK(20);
                                            Pair pairCreate = Pair.create(Integer.valueOf(zzfuVar4.zzp()), Integer.valueOf(iZzm4));
                                            int iIntValue2 = ((Integer) pairCreate.first).intValue();
                                            int iIntValue3 = ((Integer) pairCreate.second).intValue();
                                            listZzn = zzgbc.zzn(bArr6);
                                            iZzp = iIntValue3;
                                            iZzn = iIntValue2;
                                            i10 = iZzg;
                                        } else {
                                            i8 = i8;
                                        }
                                        str6 = str3;
                                    }
                                    i10 = iZzg;
                                    iZzn = i8;
                                    str6 = str3;
                                } else {
                                    if (iZzg > 0) {
                                        throw zzch.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZzg, null);
                                    }
                                    str6 = str3;
                                    iZzn = iZzg;
                                    i10 = iZzn;
                                    iZzp = 2;
                                }
                                i8 = i8;
                                i10 = iZzg;
                                iZzn = i8;
                                str6 = str3;
                            } else {
                                iZzd = zzfuVar.zzd();
                                if (iZzd >= iZzd2) {
                                    str7 = null;
                                    z3 = true;
                                } else {
                                    str7 = null;
                                    z3 = false;
                                }
                                zzady.zzb(z3, str7);
                                while (true) {
                                    if (iZzd - iZzd2 >= iZzg2) {
                                        iZzd = -1;
                                        break;
                                    }
                                    zzfuVar3.zzK(iZzd);
                                    int iZzg4 = zzfuVar.zzg();
                                    zzady.zzb(iZzg4 > 0, str9);
                                    String str10 = str9;
                                    if (zzfuVar.zzg() == 1702061171) {
                                        break;
                                    }
                                    iZzd += iZzg4;
                                    str9 = str10;
                                }
                                i9 = -1;
                            }
                            if (iZzd != i9) {
                                zzajqVarZzj = zzj(zzfuVar3, iZzd);
                                str4 = zzajqVarZzj.zza;
                                bArr = zzajqVarZzj.zzb;
                                if (bArr != null) {
                                    i10 = iZzg;
                                } else if ("audio/vorbis".equals(str4)) {
                                    zzfuVar2 = new zzfu(bArr);
                                    zzfuVar2.zzL(1);
                                    i11 = 0;
                                    while (zzfuVar2.zzb() > 0 && zzfuVar2.zzf() == 255) {
                                        zzfuVar2.zzL(1);
                                        i11 += 255;
                                    }
                                    int iZzm5 = i11 + zzfuVar2.zzm();
                                    i12 = 0;
                                    while (true) {
                                        if (zzfuVar2.zzb() > 0) {
                                            i10 = iZzg;
                                            break;
                                        }
                                        i10 = iZzg;
                                        if (zzfuVar2.zzf() == 255) {
                                            break;
                                        }
                                        zzfuVar2.zzL(1);
                                        i12 += 255;
                                        iZzg = i10;
                                    }
                                    int iZzm6 = i12 + zzfuVar2.zzm();
                                    byte[] bArr7 = new byte[iZzm5];
                                    int iZzd3 = zzfuVar2.zzd();
                                    System.arraycopy(bArr, iZzd3, bArr7, 0, iZzm5);
                                    int i26 = iZzd3 + iZzm5 + iZzm6;
                                    int length = bArr.length - i26;
                                    byte[] bArr8 = new byte[length];
                                    System.arraycopy(bArr, i26, bArr8, 0, length);
                                    listZzn = zzgbc.zzo(bArr7, bArr8);
                                } else {
                                    i10 = iZzg;
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        zzacp zzacpVarZza = zzacq.zza(bArr);
                                        iZzn = zzacpVarZza.zza;
                                        iZzp = zzacpVarZza.zzb;
                                        str5 = zzacpVarZza.zzc;
                                    } else {
                                        str5 = str3;
                                        iZzn = i8;
                                    }
                                    listZzn = zzgbc.zzn(bArr);
                                    str6 = str5;
                                    str2 = str4;
                                }
                                str2 = str4;
                            } else {
                                i10 = iZzg;
                            }
                            iZzn = i8;
                            str6 = str3;
                        }
                        iZzd2 += iZzg2;
                        zzfuVar3 = zzfuVar;
                        i15 = i2;
                        str3 = str6;
                        str8 = str8;
                        iZzg = i10;
                        i16 = i3;
                    }
                    iZzn = i8;
                    i10 = iZzg;
                    iZzd2 += iZzg2;
                    zzfuVar3 = zzfuVar;
                    i15 = i2;
                    str3 = str6;
                    str8 = str8;
                    iZzg = i10;
                    i16 = i3;
                }
                int i27 = iZzn;
                if (zzajsVar.zzb == null || str2 == null) {
                }
                zzal zzalVar3 = new zzal();
                zzalVar3.zzJ(i4);
                zzalVar3.zzX(str2);
                zzalVar3.zzz(str3);
                zzalVar3.zzy(iZzp);
                zzalVar3.zzY(i27);
                zzalVar3.zzR(i20);
                zzalVar3.zzL(listZzn);
                zzalVar3.zzE(zzaeVarZzb);
                zzalVar3.zzO(str);
                if (zzajqVarZzj != null) {
                    zzalVar3.zzx(zzgea.zze(zzajqVarZzj.zzc));
                    zzalVar3.zzS(zzgea.zze(zzajqVarZzj.zzd));
                }
                zzajsVar.zzb = zzalVar3.zzad();
                return;
            }
            str2 = "audio/eac3";
        }
        i7 = i6;
        int i28 = i7;
        str3 = null;
        listZzn = null;
        zzajqVarZzj = null;
        while (iZzd2 - i15 < i16) {
            zzfuVar3.zzK(iZzd2);
            iZzg2 = zzfuVar.zzg();
            if (iZzg2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str11 = "childAtomSize must be positive";
            zzady.zzb(z2, "childAtomSize must be positive");
            iZzg3 = zzfuVar.zzg();
            i8 = iZzn;
            if (iZzg3 == 1835557187) {
                zzfuVar3.zzK(iZzd2 + 8);
                zzfuVar3.zzL(1);
                iZzm3 = zzfuVar.zzm();
                zzfuVar3.zzL(1);
                if (Objects.equals(str2, str8)) {
                    i14 = 0;
                    str6 = String.format("mhm1.%02X", Integer.valueOf(iZzm3));
                } else {
                    i14 = 0;
                    str6 = String.format("mha1.%02X", Integer.valueOf(iZzm3));
                }
                int iZzq4 = zzfuVar.zzq();
                bArr3 = new byte[iZzq4];
                zzfuVar3.zzG(bArr3, i14, iZzq4);
                if (listZzn == null) {
                    listZzn = zzgbc.zzn(bArr3);
                } else {
                    listZzn = zzgbc.zzo(bArr3, (byte[]) listZzn.get(i14));
                }
            } else {
                str8 = str8;
                if (iZzg3 == 1835557200) {
                    zzfuVar3.zzK(iZzd2 + 8);
                    iZzm2 = zzfuVar.zzm();
                    if (iZzm2 > 0) {
                        bArr2 = new byte[iZzm2];
                        zzfuVar3.zzG(bArr2, 0, iZzm2);
                        if (listZzn == null) {
                            listZzn = zzgbc.zzn(bArr2);
                        } else {
                            listZzn = zzgbc.zzo((byte[]) listZzn.get(0), bArr2);
                        }
                        str6 = str3;
                    }
                    i8 = i8;
                    i10 = iZzg;
                    iZzn = i8;
                    str6 = str3;
                } else {
                    if (iZzg3 == 1702061171) {
                        if (z) {
                        }
                        if (iZzg3 == 1684103987) {
                            zzfuVar3.zzK(iZzd2 + 8);
                            zzajsVar.zzb = zzact.zzc(zzfuVar3, Integer.toString(i4), str, zzaeVarZzb);
                        } else if (iZzg3 == 1684366131) {
                            zzfuVar3.zzK(iZzd2 + 8);
                            zzajsVar.zzb = zzact.zzd(zzfuVar3, Integer.toString(i4), str, zzaeVarZzb);
                        } else if (iZzg3 == 1684103988) {
                            zzfuVar3.zzK(iZzd2 + 8);
                            String string2 = Integer.toString(i4);
                            int i29 = zzacw.zza;
                            zzfuVar3.zzL(1);
                            iZzm = zzfuVar.zzm() & 32;
                            zzal zzalVar4 = new zzal();
                            zzalVar4.zzK(string2);
                            zzalVar4.zzX("audio/ac4");
                            zzalVar4.zzy(2);
                            if (1 != (iZzm >> 5)) {
                                i13 = 44100;
                            } else {
                                i13 = 48000;
                            }
                            zzalVar4.zzY(i13);
                            zzalVar4.zzE(zzaeVarZzb);
                            zzalVar4.zzO(str);
                            zzajsVar.zzb = zzalVar4.zzad();
                        } else if (iZzg3 != 1684892784) {
                            if (iZzg > 0) {
                                throw zzch.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZzg, null);
                            }
                            str6 = str3;
                            iZzn = iZzg;
                            i10 = iZzn;
                            iZzp = 2;
                        } else if (iZzg3 != 1684305011) {
                            zzal zzalVar5 = new zzal();
                            zzalVar5.zzJ(i4);
                            zzalVar5.zzX(str2);
                            zzalVar5.zzy(iZzp);
                            i8 = i8;
                            zzalVar5.zzY(i8);
                            zzalVar5.zzE(zzaeVarZzb);
                            zzalVar5.zzO(str);
                            zzajsVar.zzb = zzalVar5.zzad();
                            i10 = iZzg;
                            iZzn = i8;
                            str6 = str3;
                        } else {
                            zzal zzalVar6 = new zzal();
                            zzalVar6.zzJ(i4);
                            zzalVar6.zzX(str2);
                            zzalVar6.zzy(iZzp);
                            i8 = i8;
                            zzalVar6.zzY(i8);
                            zzalVar6.zzE(zzaeVarZzb);
                            zzalVar6.zzO(str);
                            zzajsVar.zzb = zzalVar6.zzad();
                            i10 = iZzg;
                            iZzn = i8;
                            str6 = str3;
                        }
                        i8 = i8;
                        i10 = iZzg;
                        iZzn = i8;
                        str6 = str3;
                    } else {
                        i8 = i8;
                        iZzd = iZzd2;
                        i9 = -1;
                    }
                    if (iZzd != i9) {
                        zzajqVarZzj = zzj(zzfuVar3, iZzd);
                        str4 = zzajqVarZzj.zza;
                        bArr = zzajqVarZzj.zzb;
                        if (bArr != null) {
                            i10 = iZzg;
                        } else if ("audio/vorbis".equals(str4)) {
                            zzfuVar2 = new zzfu(bArr);
                            zzfuVar2.zzL(1);
                            i11 = 0;
                            while (zzfuVar2.zzb() > 0) {
                                zzfuVar2.zzL(1);
                                i11 += 255;
                            }
                            int iZzm7 = i11 + zzfuVar2.zzm();
                            i12 = 0;
                            while (true) {
                                if (zzfuVar2.zzb() > 0) {
                                    i10 = iZzg;
                                    break;
                                }
                                i10 = iZzg;
                                if (zzfuVar2.zzf() == 255) {
                                    break;
                                    break;
                                } else {
                                    zzfuVar2.zzL(1);
                                    i12 += 255;
                                    iZzg = i10;
                                }
                            }
                            int iZzm8 = i12 + zzfuVar2.zzm();
                            byte[] bArr9 = new byte[iZzm7];
                            int iZzd4 = zzfuVar2.zzd();
                            System.arraycopy(bArr, iZzd4, bArr9, 0, iZzm7);
                            int i210 = iZzd4 + iZzm7 + iZzm8;
                            int length2 = bArr.length - i210;
                            byte[] bArr10 = new byte[length2];
                            System.arraycopy(bArr, i210, bArr10, 0, length2);
                            listZzn = zzgbc.zzo(bArr9, bArr10);
                        } else {
                            i10 = iZzg;
                            if ("audio/mp4a-latm".equals(str4)) {
                                zzacp zzacpVarZza2 = zzacq.zza(bArr);
                                iZzn = zzacpVarZza2.zza;
                                iZzp = zzacpVarZza2.zzb;
                                str5 = zzacpVarZza2.zzc;
                            } else {
                                str5 = str3;
                                iZzn = i8;
                            }
                            listZzn = zzgbc.zzn(bArr);
                            str6 = str5;
                            str2 = str4;
                        }
                        str2 = str4;
                    } else {
                        i10 = iZzg;
                    }
                    iZzn = i8;
                    str6 = str3;
                }
                iZzd2 += iZzg2;
                zzfuVar3 = zzfuVar;
                i15 = i2;
                str3 = str6;
                str8 = str8;
                iZzg = i10;
                i16 = i3;
            }
            iZzn = i8;
            i10 = iZzg;
            iZzd2 += iZzg2;
            zzfuVar3 = zzfuVar;
            i15 = i2;
            str3 = str6;
            str8 = str8;
            iZzg = i10;
            i16 = i3;
        }
        int i211 = iZzn;
        if (zzajsVar.zzb == null) {
        }
    }
}
