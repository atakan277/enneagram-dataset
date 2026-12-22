package com.google.android.gms.internal.auth;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.soloader.Elf64;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.CharCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes3.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i, int i2, zzfx zzfxVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = iArr2;
        this.zzi = i4;
        this.zzj = i5;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i, int i2) {
        zzhj.zzn(obj, zzl(i2) & 1048575, i);
    }

    private final void zzB(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzo(i) & 1048575, obj2);
        zzz(obj, i);
    }

    private final void zzC(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzo(i2) & 1048575, obj2);
        zzA(obj, i, i2);
    }

    private final boolean zzD(Object obj, Object obj2, int i) {
        return zzE(obj, i) == zzE(obj2, i);
    }

    private final boolean zzE(Object obj, int i) {
        int iZzl = zzl(i);
        long j = iZzl & 1048575;
        if (j != 1048575) {
            return (zzhj.zzc(obj, j) & (1 << (iZzl >>> 20))) != 0;
        }
        int iZzo = zzo(i);
        long j2 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j2)) != 0;
            case 2:
                return zzhj.zzd(obj, j2) != 0;
            case 3:
                return zzhj.zzd(obj, j2) != 0;
            case 4:
                return zzhj.zzc(obj, j2) != 0;
            case 5:
                return zzhj.zzd(obj, j2) != 0;
            case 6:
                return zzhj.zzc(obj, j2) != 0;
            case 7:
                return zzhj.zzt(obj, j2);
            case 8:
                Object objZzf = zzhj.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzef) {
                    return !zzef.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhj.zzf(obj, j2) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j2));
            case 11:
                return zzhj.zzc(obj, j2) != 0;
            case 12:
                return zzhj.zzc(obj, j2) != 0;
            case 13:
                return zzhj.zzc(obj, j2) != 0;
            case 14:
                return zzhj.zzd(obj, j2) != 0;
            case 15:
                return zzhj.zzc(obj, j2) != 0;
            case 16:
                return zzhj.zzd(obj, j2) != 0;
            case 17:
                return zzhj.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzE(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzG(Object obj, int i, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i, int i2) {
        return zzhj.zzc(obj, (long) (zzl(i2) & 1048575)) == i;
    }

    static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzhaVarZzd = zzha.zzd();
        zzevVar.zzc = zzhaVarZzd;
        return zzhaVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0252  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:128:0x026d  */
    static zzga zzj(Class cls, zzfu zzfuVar, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        Field fieldZzv;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZzv2;
        int i24;
        Object obj2;
        Field fieldZzv3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (!(zzfuVar instanceof zzgh)) {
            throw null;
        }
        zzgh zzghVar = (zzgh) zzfuVar;
        String strZzd = zzghVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if (strZzd.charAt(i29) < 55296) {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i31 = iCharAt3 & 8191;
            int i32 = 13;
            while (true) {
                i28 = i30 + 1;
                cCharAt13 = strZzd.charAt(i30);
                if (cCharAt13 < 55296) {
                    break;
                }
                i31 |= (cCharAt13 & 8191) << i32;
                i32 += 13;
                i30 = i28;
            }
            iCharAt3 = i31 | (cCharAt13 << i32);
            i30 = i28;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i5 = 0;
        } else {
            int i33 = i30 + 1;
            int iCharAt4 = strZzd.charAt(i30);
            if (iCharAt4 >= 55296) {
                int i34 = iCharAt4 & 8191;
                int i35 = 13;
                while (true) {
                    i14 = i33 + 1;
                    cCharAt8 = strZzd.charAt(i33);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt8 & 8191) << i35;
                    i35 += 13;
                    i33 = i14;
                }
                iCharAt4 = i34 | (cCharAt8 << i35);
                i33 = i14;
            }
            int i36 = i33 + 1;
            int iCharAt5 = strZzd.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt7 = strZzd.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt5 = i37 | (cCharAt7 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strZzd.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt6 = strZzd.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt6 = i40 | (cCharAt6 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strZzd.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt5 = strZzd.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt7 = i43 | (cCharAt5 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            iCharAt = strZzd.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt4 = strZzd.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt = i46 | (cCharAt4 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt2 = strZzd.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt3 = strZzd.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt2 = i49 | (cCharAt3 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strZzd.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt2 = strZzd.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt8 = i52 | (cCharAt2 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strZzd.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    cCharAt = strZzd.charAt(i54);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i55 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                iCharAt9 = i55 | (cCharAt << i56);
                i54 = i7;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i3 = iCharAt6;
            i4 = iCharAt9;
            i5 = iCharAt4;
            i6 = iCharAt7;
            i30 = i54;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzghVar.zze();
        Class<?> cls2 = zzghVar.zza().getClass();
        int i57 = i4 + iCharAt2;
        int i58 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i58];
        int i59 = 0;
        int i60 = 0;
        int i61 = i4;
        int i62 = i57;
        while (i30 < length) {
            int i63 = i30 + 1;
            int iCharAt10 = strZzd.charAt(i30);
            if (iCharAt10 >= c) {
                int i64 = iCharAt10 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i27 = i65 + 1;
                    cCharAt12 = strZzd.charAt(i65);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i27;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i15 = i27;
            } else {
                i15 = i63;
            }
            int i67 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i68 = iCharAt11 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i26 = i69 + 1;
                    cCharAt11 = strZzd.charAt(i69);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i26;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i16 = i26;
            } else {
                i16 = i67;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i59] = i60;
                i59++;
            }
            int i71 = iCharAt11 & 255;
            if (i71 >= 51) {
                int i72 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i73 = iCharAt12 & 8191;
                    int i74 = 13;
                    while (true) {
                        i25 = i72 + 1;
                        cCharAt10 = strZzd.charAt(i72);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i73 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i72 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i73 | (cCharAt10 << i74);
                    i72 = i25;
                }
                int i75 = i71 - 51;
                int i76 = i72;
                if (i75 == 9 || i75 == 17) {
                    int i77 = i60 / 3;
                    i22 = i2 + 1;
                    objArr[i77 + i77 + 1] = objArrZze[i2];
                } else {
                    if (i75 == 12 && (zzghVar.zzc() == 1 || (iCharAt11 & 2048) != 0)) {
                        int i78 = i60 / 3;
                        i22 = i2 + 1;
                        objArr[i78 + i78 + 1] = objArrZze[i2];
                    }
                    i23 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i23];
                    if (obj instanceof Field) {
                        fieldZzv2 = (Field) obj;
                    } else {
                        fieldZzv2 = zzv(cls2, (String) obj);
                        objArrZze[i23] = fieldZzv2;
                    }
                    int i79 = i3;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                    i24 = i23 + 1;
                    obj2 = objArrZze[i24];
                    if (obj2 instanceof Field) {
                        fieldZzv3 = (Field) obj2;
                    } else {
                        fieldZzv3 = zzv(cls2, (String) obj2);
                        objArrZze[i24] = fieldZzv3;
                    }
                    strZzd = strZzd;
                    i17 = i79;
                    i18 = i2;
                    i19 = i76;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv3);
                    i20 = 0;
                }
                i2 = i22;
                i23 = iCharAt12 + iCharAt12;
                obj = objArrZze[i23];
                if (obj instanceof Field) {
                    fieldZzv2 = (Field) obj;
                } else {
                    fieldZzv2 = zzv(cls2, (String) obj);
                    objArrZze[i23] = fieldZzv2;
                }
                int i710 = i3;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                i24 = i23 + 1;
                obj2 = objArrZze[i24];
                if (obj2 instanceof Field) {
                    fieldZzv3 = (Field) obj2;
                } else {
                    fieldZzv3 = zzv(cls2, (String) obj2);
                    objArrZze[i24] = fieldZzv3;
                }
                strZzd = strZzd;
                i17 = i710;
                i18 = i2;
                i19 = i76;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv3);
                i20 = 0;
            } else {
                i17 = i3;
                i18 = i2 + 1;
                Field fieldZzv4 = zzv(cls2, (String) objArrZze[i2]);
                if (i71 == 9 || i71 == 17) {
                    i17 = i17;
                    int i80 = i60 / 3;
                    objArr[i80 + i80 + 1] = fieldZzv4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i17 = i17;
                        int i81 = i60 / 3;
                        i21 = i2 + 2;
                        objArr[i81 + i81 + 1] = objArrZze[i18];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        i17 = i17;
                        if (zzghVar.zzc() == 1 || (iCharAt11 & 2048) != 0) {
                            int i82 = i60 / 3;
                            i21 = i2 + 2;
                            objArr[i82 + i82 + 1] = objArrZze[i18];
                        }
                    } else if (i71 == 50) {
                        int i83 = i61 + 1;
                        iArr[i61] = i60;
                        int i84 = i60 / 3;
                        int i85 = i2 + 2;
                        int i86 = i84 + i84;
                        objArr[i86] = objArrZze[i18];
                        if ((iCharAt11 & 2048) != 0) {
                            i18 = i2 + 3;
                            objArr[i86 + 1] = objArrZze[i85];
                            i61 = i83;
                        } else {
                            i61 = i83;
                            i18 = i85;
                        }
                    }
                    i18 = i21;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzv4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i71 > 17) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    int i87 = i16 + 1;
                    int iCharAt13 = strZzd.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i88 = iCharAt13 & 8191;
                        int i89 = 13;
                        while (true) {
                            i19 = i87 + 1;
                            cCharAt9 = strZzd.charAt(i87);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i88 |= (cCharAt9 & 8191) << i89;
                            i89 += 13;
                            i87 = i19;
                        }
                        iCharAt13 = i88 | (cCharAt9 << i89);
                    } else {
                        i19 = i87;
                    }
                    int i90 = i5 + i5 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i90];
                    if (obj3 instanceof Field) {
                        fieldZzv = (Field) obj3;
                    } else {
                        fieldZzv = zzv(cls2, (String) obj3);
                        objArrZze[i90] = fieldZzv;
                    }
                    i20 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv);
                }
                if (i71 >= 18 && i71 <= 49) {
                    iArr[i62] = iObjectFieldOffset3;
                    i62++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i91 = i60 + 1;
            iArr2[i60] = iCharAt10;
            int i92 = i60 + 2;
            iArr2[i91] = iObjectFieldOffset2 | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i71 << 20);
            i60 += 3;
            iArr2[i92] = (i20 << 20) | iObjectFieldOffset;
            i2 = i18;
            i30 = i19;
            length = length;
            i3 = i17;
            strZzd = strZzd;
            i6 = i6;
            c = 55296;
        }
        return new zzga(iArr2, objArr, i3, i6, zzghVar.zza(), zzghVar.zzc(), false, iArr, i4, i57, zzgcVar, zzflVar, zzgzVar, zzemVar, zzfsVar);
    }

    private static int zzk(Object obj, long j) {
        return ((Integer) zzhj.zzf(obj, j)).intValue();
    }

    private final int zzl(int i) {
        return this.zzc[i + 2];
    }

    private final int zzm(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzhj.zzf(obj, j)).longValue();
    }

    private final zzey zzq(int i) {
        int i2 = i / 3;
        return (zzey) this.zzd[i2 + i2 + 1];
    }

    private final zzgi zzr(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgi zzgiVar = (zzgi) this.zzd[i3];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzgiVarZzb = zzgf.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzgiVarZzb;
        return zzgiVarZzb;
    }

    private final Object zzs(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzt(Object obj, int i) {
        zzgi zzgiVarZzr = zzr(i);
        int iZzo = zzo(i) & 1048575;
        if (!zzE(obj, i)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i, int i2) {
        zzgi zzgiVarZzr = zzr(i2);
        if (!zzI(obj, i, i2)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i2) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzx(Object obj, Object obj2, int i) {
        if (zzE(obj2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i);
            if (!zzE(obj, i)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzz(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzI(obj2, i2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i);
            if (!zzI(obj, i2, i)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzA(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i) {
        int iZzl = zzl(i);
        long j = 1048575 & iZzl;
        if (j == 1048575) {
            return;
        }
        zzhj.zzn(obj, j, (1 << (iZzl >>> 20)) | zzhj.zzc(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzo = zzo(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzo;
            int iHashCode = 37;
            switch (zzn(iZzo)) {
                case 0:
                    i = i2 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j));
                    byte[] bArr = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i2 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j));
                    i2 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i2 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr2 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i2 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr3 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i2 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr4 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i2 * 53;
                    iFloatToIntBits = zzfa.zza(zzhj.zzt(obj, j));
                    i2 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i2 * 53;
                    iFloatToIntBits = ((String) zzhj.zzf(obj, j)).hashCode();
                    i2 = i + iFloatToIntBits;
                    break;
                case 9:
                    Object objZzf = zzhj.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i2 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i2 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr5 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i2 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i2 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr6 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i2 = i + iFloatToIntBits;
                    break;
                case 17:
                    Object objZzf2 = zzhj.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i2 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i2 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i2 = i + iFloatToIntBits;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j)).floatValue());
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr8 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr9 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr10 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j)).booleanValue());
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = ((String) zzhj.zzf(obj, j)).hashCode();
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr11 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr12 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i2 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzI(obj, i4, i3)) {
                        i = i2 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i2 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        return (i2 * 53) + this.zzl.zzb(obj).hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0267  */
    /* JADX WARN: Code duplicated, block: B:107:0x0282  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02db  */
    /* JADX WARN: Code duplicated, block: B:129:0x0308  */
    /* JADX WARN: Code duplicated, block: B:130:0x030a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0414  */
    /* JADX WARN: Code duplicated, block: B:171:0x041b  */
    /* JADX WARN: Code duplicated, block: B:177:0x045c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0473  */
    /* JADX WARN: Code duplicated, block: B:182:0x047a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0488  */
    /* JADX WARN: Code duplicated, block: B:187:0x048e  */
    /* JADX WARN: Code duplicated, block: B:189:0x049f  */
    /* JADX WARN: Code duplicated, block: B:190:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:192:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:194:0x04cd A[LOOP:3: B:193:0x04cb->B:194:0x04cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:203:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:205:0x0501 A[LOOP:4: B:202:0x04f7->B:205:0x0501, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:206:0x050f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0514  */
    /* JADX WARN: Code duplicated, block: B:210:0x051f A[LOOP:5: B:209:0x051d->B:210:0x051f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x0535 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0537  */
    /* JADX WARN: Code duplicated, block: B:218:0x0548  */
    /* JADX WARN: Code duplicated, block: B:220:0x0550 A[LOOP:6: B:217:0x0546->B:220:0x0550, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:222:0x056d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0572  */
    /* JADX WARN: Code duplicated, block: B:225:0x057f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x0581  */
    /* JADX WARN: Code duplicated, block: B:229:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:233:0x05af  */
    /* JADX WARN: Code duplicated, block: B:235:0x05c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:238:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:242:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:243:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:246:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:249:0x0614  */
    /* JADX WARN: Code duplicated, block: B:252:0x0628  */
    /* JADX WARN: Code duplicated, block: B:254:0x0639  */
    /* JADX WARN: Code duplicated, block: B:256:0x0645  */
    /* JADX WARN: Code duplicated, block: B:258:0x064d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0651 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x0653  */
    /* JADX WARN: Code duplicated, block: B:262:0x0659  */
    /* JADX WARN: Code duplicated, block: B:265:0x0663  */
    /* JADX WARN: Code duplicated, block: B:267:0x066b  */
    /* JADX WARN: Code duplicated, block: B:269:0x0673  */
    /* JADX WARN: Code duplicated, block: B:271:0x0677 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:282:0x069b  */
    /* JADX WARN: Code duplicated, block: B:283:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:285:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:286:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:287:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:289:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:291:0x0705  */
    /* JADX WARN: Code duplicated, block: B:293:0x070d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x070f  */
    /* JADX WARN: Code duplicated, block: B:295:0x0713  */
    /* JADX WARN: Code duplicated, block: B:298:0x0720  */
    /* JADX WARN: Code duplicated, block: B:300:0x0728  */
    /* JADX WARN: Code duplicated, block: B:302:0x0730 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x074b  */
    /* JADX WARN: Code duplicated, block: B:311:0x0753 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0755  */
    /* JADX WARN: Code duplicated, block: B:313:0x0759  */
    /* JADX WARN: Code duplicated, block: B:315:0x0761  */
    /* JADX WARN: Code duplicated, block: B:318:0x076e  */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0776  */
    /* JADX WARN: Code duplicated, block: B:322:0x077e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x078c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:336:0x07ae A[PHI: r3 r7 r8 r9 r32
      0x07ae: PHI (r3v64 char) = (r3v59 char), (r3v61 char), (r3v62 char), (r3v63 char), (r3v66 char) binds: [B:400:0x08cc, B:390:0x0893, B:374:0x0846, B:350:0x07e8, B:288:0x06fb] A[DONT_GENERATE, DONT_INLINE]
      0x07ae: PHI (r7v20 int) = (r7v16 int), (r7v17 int), (r7v18 int), (r7v19 int), (r7v22 int) binds: [B:400:0x08cc, B:390:0x0893, B:374:0x0846, B:350:0x07e8, B:288:0x06fb] A[DONT_GENERATE, DONT_INLINE]
      0x07ae: PHI (r8v28 int) = (r8v24 int), (r8v25 int), (r8v26 int), (r8v27 int), (r8v30 int) binds: [B:400:0x08cc, B:390:0x0893, B:374:0x0846, B:350:0x07e8, B:288:0x06fb] A[DONT_GENERATE, DONT_INLINE]
      0x07ae: PHI (r9v23 int) = (r9v19 int), (r9v20 int), (r9v21 int), (r9v22 int), (r9v25 int) binds: [B:400:0x08cc, B:390:0x0893, B:374:0x0846, B:350:0x07e8, B:288:0x06fb] A[DONT_GENERATE, DONT_INLINE]
      0x07ae: PHI (r32v18 sun.misc.Unsafe) = 
      (r32v14 sun.misc.Unsafe)
      (r32v15 sun.misc.Unsafe)
      (r32v16 sun.misc.Unsafe)
      (r32v17 sun.misc.Unsafe)
      (r32v20 sun.misc.Unsafe)
     binds: [B:400:0x08cc, B:390:0x0893, B:374:0x0846, B:350:0x07e8, B:288:0x06fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:337:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:339:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:341:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:343:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:344:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:350:0x07e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:353:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:354:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:357:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:359:0x0807  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:361:0x0811  */
    /* JADX WARN: Code duplicated, block: B:362:0x0813  */
    /* JADX WARN: Code duplicated, block: B:364:0x0819  */
    /* JADX WARN: Code duplicated, block: B:366:0x0827  */
    /* JADX WARN: Code duplicated, block: B:368:0x0832 A[LOOP:14: B:367:0x0830->B:368:0x0832, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:373:0x0845  */
    /* JADX WARN: Code duplicated, block: B:375:0x0848  */
    /* JADX WARN: Code duplicated, block: B:377:0x0855  */
    /* JADX WARN: Code duplicated, block: B:379:0x085d A[LOOP:15: B:376:0x0853->B:379:0x085d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:380:0x0867  */
    /* JADX WARN: Code duplicated, block: B:382:0x0875  */
    /* JADX WARN: Code duplicated, block: B:384:0x0880 A[LOOP:16: B:383:0x087e->B:384:0x0880, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:389:0x0892  */
    /* JADX WARN: Code duplicated, block: B:391:0x0895  */
    /* JADX WARN: Code duplicated, block: B:393:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:395:0x08aa A[LOOP:17: B:392:0x08a0->B:395:0x08aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:396:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:398:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:400:0x08cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:401:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:402:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:404:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:406:0x08fd A[LOOP:18: B:405:0x08fb->B:406:0x08fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:411:0x0910 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x0912  */
    /* JADX WARN: Code duplicated, block: B:414:0x091f  */
    /* JADX WARN: Code duplicated, block: B:416:0x0927 A[LOOP:19: B:413:0x091d->B:416:0x0927, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:417:0x0931  */
    /* JADX WARN: Code duplicated, block: B:419:0x0942  */
    /* JADX WARN: Code duplicated, block: B:421:0x094d A[LOOP:20: B:420:0x094b->B:421:0x094d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:426:0x0964  */
    /* JADX WARN: Code duplicated, block: B:428:0x0967  */
    /* JADX WARN: Code duplicated, block: B:430:0x0978  */
    /* JADX WARN: Code duplicated, block: B:432:0x0980 A[LOOP:21: B:429:0x0976->B:432:0x0980, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:433:0x098e  */
    /* JADX WARN: Code duplicated, block: B:435:0x099f  */
    /* JADX WARN: Code duplicated, block: B:437:0x09aa A[LOOP:22: B:436:0x09a8->B:437:0x09aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:442:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:444:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:446:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:448:0x09dc A[LOOP:23: B:445:0x09d2->B:448:0x09dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:451:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:453:0x09f6 A[LOOP:1: B:450:0x09ec->B:453:0x09f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:454:0x0a0a A[PHI: r0 r7 r8 r9 r10 r11 r12 r32
      0x0a0a: PHI (r0v28 com.google.android.gms.internal.auth.zzga<T>) = 
      (r0v1 com.google.android.gms.internal.auth.zzga<T>)
      (r0v1 com.google.android.gms.internal.auth.zzga<T>)
      (r0v1 com.google.android.gms.internal.auth.zzga<T>)
      (r0v1 com.google.android.gms.internal.auth.zzga<T>)
      (r0v8 com.google.android.gms.internal.auth.zzga<T>)
      (r0v11 com.google.android.gms.internal.auth.zzga<T>)
      (r0v27 com.google.android.gms.internal.auth.zzga<T>)
      (r0v1 com.google.android.gms.internal.auth.zzga<T>)
     binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r7v29 int) = (r7v12 int), (r7v14 int), (r7v15 int), (r7v20 int), (r7v23 int), (r7v25 int), (r7v27 int), (r7v33 int) binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r8v47 int) = (r8v20 int), (r8v22 int), (r8v23 int), (r8v28 int), (r8v32 int), (r8v37 int), (r8v43 int), (r8v49 int) binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r9v39 int) = (r9v15 int), (r9v17 int), (r9v18 int), (r9v23 int), (r9v27 int), (r9v31 int), (r9v37 int), (r9v41 int) binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r10v110 int) = (r10v74 int), (r10v76 int), (r10v77 int), (r10v89 int), (r10v100 int), (r10v103 int), (r10v108 int), (r10v113 int) binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r11v97 byte[]) = 
      (r11v62 byte[])
      (r11v64 byte[])
      (r11v65 byte[])
      (r11v76 byte[])
      (r11v84 byte[])
      (r11v87 byte[])
      (r11v95 byte[])
      (r11v100 byte[])
     binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r12v48 com.google.android.gms.internal.auth.zzdt) = 
      (r12v22 com.google.android.gms.internal.auth.zzdt)
      (r12v24 com.google.android.gms.internal.auth.zzdt)
      (r12v25 com.google.android.gms.internal.auth.zzdt)
      (r12v27 com.google.android.gms.internal.auth.zzdt)
      (r12v36 com.google.android.gms.internal.auth.zzdt)
      (r12v40 com.google.android.gms.internal.auth.zzdt)
      (r12v46 com.google.android.gms.internal.auth.zzdt)
      (r12v51 com.google.android.gms.internal.auth.zzdt)
     binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]
      0x0a0a: PHI (r32v27 sun.misc.Unsafe) = 
      (r32v10 sun.misc.Unsafe)
      (r32v12 sun.misc.Unsafe)
      (r32v13 sun.misc.Unsafe)
      (r32v18 sun.misc.Unsafe)
      (r32v21 sun.misc.Unsafe)
      (r32v23 sun.misc.Unsafe)
      (r32v25 sun.misc.Unsafe)
      (r32v29 sun.misc.Unsafe)
     binds: [B:443:0x09c1, B:427:0x0965, B:411:0x0910, B:336:0x07ae, B:286:0x06e0, B:282:0x069b, B:253:0x062a, B:188:0x049d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:460:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a80 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:472:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:474:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:475:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:477:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:478:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:480:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:481:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:489:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:490:0x0b13  */
    /* JADX WARN: Code duplicated, block: B:492:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:496:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:497:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:499:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:501:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:503:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:504:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:513:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:515:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:517:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:518:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:520:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:522:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:523:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:525:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:526:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:528:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:529:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:531:0x0c14  */
    /* JADX WARN: Code duplicated, block: B:533:0x0c29  */
    /* JADX WARN: Code duplicated, block: B:535:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:536:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:538:0x0c52  */
    /* JADX WARN: Code duplicated, block: B:539:0x0c67 A[PHI: r5 r6 r11 r30
      0x0c67: PHI (r5v60 com.google.android.gms.internal.auth.zzdt) = 
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
      (r5v57 com.google.android.gms.internal.auth.zzdt)
      (r5v53 com.google.android.gms.internal.auth.zzdt)
     binds: [B:537:0x0c50, B:534:0x0c31, B:530:0x0c12, B:527:0x0bf8, B:524:0x0bdd, B:521:0x0bc1, B:514:0x0b9a, B:500:0x0b62, B:498:0x0b56, B:471:0x0a80] A[DONT_GENERATE, DONT_INLINE]
      0x0c67: PHI (r6v55 byte[]) = 
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v48 byte[])
      (r6v52 byte[])
      (r6v48 byte[])
     binds: [B:537:0x0c50, B:534:0x0c31, B:530:0x0c12, B:527:0x0bf8, B:524:0x0bdd, B:521:0x0bc1, B:514:0x0b9a, B:500:0x0b62, B:498:0x0b56, B:471:0x0a80] A[DONT_GENERATE, DONT_INLINE]
      0x0c67: PHI (r11v60 int) = 
      (r11v40 int)
      (r11v41 int)
      (r11v42 int)
      (r11v43 int)
      (r11v44 int)
      (r11v45 int)
      (r11v47 int)
      (r11v48 int)
      (r11v53 int)
      (r11v61 int)
     binds: [B:537:0x0c50, B:534:0x0c31, B:530:0x0c12, B:527:0x0bf8, B:524:0x0bdd, B:521:0x0bc1, B:514:0x0b9a, B:500:0x0b62, B:498:0x0b56, B:471:0x0a80] A[DONT_GENERATE, DONT_INLINE]
      0x0c67: PHI (r30v14 int) = 
      (r30v0 int)
      (r30v1 int)
      (r30v2 int)
      (r30v3 int)
      (r30v4 int)
      (r30v5 int)
      (r30v7 int)
      (r30v8 int)
      (r30v10 int)
      (r30v15 int)
     binds: [B:537:0x0c50, B:534:0x0c31, B:530:0x0c12, B:527:0x0bf8, B:524:0x0bdd, B:521:0x0bc1, B:514:0x0b9a, B:500:0x0b62, B:498:0x0b56, B:471:0x0a80] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:541:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:542:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:544:0x0c81 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:580:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0408 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x04df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0530 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0696 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0691 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x068c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x0687 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0746 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0741 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x07a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x07a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x079c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0797 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x07e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x088d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x090b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x095f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x09bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0a0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0a3e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x030f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x035e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x02c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0457 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0a2a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x0a21 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x0a0b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x055e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x055e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x060c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x05f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x061a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x067f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0679 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x07a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0736 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0784 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x07a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0780 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:730:0x0a0b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:0x09ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x09ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:0x021f A[EDGE_INSN: B:749:0x021f->B:745:0x021f BREAK  A[LOOP:26: B:87:0x0232->B:90:0x023c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0207  */
    /* JADX WARN: Code duplicated, block: B:80:0x020e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0216 A[LOOP:24: B:79:0x020c->B:82:0x0216, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    /* JADX WARN: Code duplicated, block: B:88:0x0234  */
    /* JADX WARN: Code duplicated, block: B:90:0x023c A[LOOP:26: B:87:0x0232->B:90:0x023c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x024d  */
    /* JADX WARN: Code duplicated, block: B:98:0x025f  */
    final int zzb(Object obj, byte[] bArr, int i, int i2, int i3, zzdt zzdtVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        int iZzm;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int iZzn;
        int i14;
        int i15;
        long j;
        int i16;
        int i17;
        int i18;
        int i19;
        byte[] bArr2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        byte[] bArr3;
        int i26;
        boolean z;
        int i27;
        int iZzh;
        int i28;
        int iZzh2;
        int i29;
        int length;
        char[] cArr;
        int i30;
        int i31;
        byte b;
        byte b2;
        int i32;
        byte b3;
        int i33;
        int i34;
        int i35;
        Unsafe unsafe2;
        zzdt zzdtVar2;
        int i36;
        byte[] bArr4;
        int i37;
        int i38;
        zzez zzezVarZzd;
        byte[] bArr5;
        zzdt zzdtVar3;
        Unsafe unsafe3;
        long j2;
        int i39;
        int i40;
        int iZzk;
        boolean z2;
        int iZzh3;
        int i41;
        int i42;
        int i43;
        zzey zzeyVarZzq;
        Unsafe unsafe4;
        Object object;
        int i44;
        long j3;
        Unsafe unsafe5;
        int i45;
        zzez zzezVarZzd2;
        zzez zzezVar;
        byte[] bArr6;
        zzdt zzdtVar4;
        int i46;
        int i47;
        zzek zzekVar;
        int i48;
        int iZzh4;
        zzek zzekVar2;
        int i49;
        zzer zzerVar;
        int iZzh5;
        zzer zzerVar2;
        int i50;
        zzfm zzfmVar;
        int iZzh6;
        zzfm zzfmVar2;
        int i51;
        char c;
        zzfm zzfmVar3;
        int iZzh7;
        zzfm zzfmVar4;
        int i52;
        zzew zzewVar;
        int iZzh8;
        zzew zzewVar2;
        int i53;
        zzdv zzdvVar;
        boolean z3;
        int iZzh9;
        boolean z4;
        zzdv zzdvVar2;
        int i54;
        boolean z5;
        int iZzh10;
        int i55;
        int i56;
        int iZzh11;
        int i57;
        int i58;
        int i59;
        int iZzh12;
        int i60;
        int i61;
        int i62;
        int i63;
        int iZzh13;
        int i64;
        int iZzj;
        zzey zzeyVarZzq2;
        zzgz zzgzVar;
        int i65;
        Iterator it;
        Object objZzc;
        int iIntValue;
        int size;
        Object objZzc2;
        int i66;
        int i67;
        int iIntValue2;
        int i68;
        zzew zzewVar3;
        int iZzh14;
        zzew zzewVar4;
        int i69;
        zzfm zzfmVar5;
        int iZzh15;
        zzfm zzfmVar6;
        int i70;
        zzgi zzgiVarZzr;
        int i71;
        int iZzh16;
        zzga<T> zzgaVar = this;
        Object obj2 = obj;
        byte[] bArr7 = bArr;
        i2 = i2;
        zzdt zzdtVar5 = zzdtVar;
        zzw(obj);
        Unsafe unsafe6 = zzb;
        int i72 = 0;
        int i73 = -1;
        int iZzg = i;
        int i74 = -1;
        int i75 = 0;
        int i76 = 0;
        int i77 = 0;
        int i78 = 1048575;
        while (true) {
            if (iZzg < i2) {
                int i79 = iZzg + 1;
                byte b4 = bArr7[iZzg];
                if (b4 < 0) {
                    int iZzi = zzdu.zzi(b4, bArr7, i79, zzdtVar5);
                    i4 = zzdtVar5.zza;
                    i79 = iZzi;
                } else {
                    i4 = b4;
                }
                int i80 = i4 >>> 3;
                if (i80 > i74) {
                    iZzm = (i80 < zzgaVar.zze || i80 > zzgaVar.zzf) ? i73 : zzgaVar.zzm(i80, i75 / 3);
                } else {
                    if (i80 < zzgaVar.zze || i80 > zzgaVar.zzf) {
                        i5 = i73;
                    } else {
                        iZzm = zzgaVar.zzm(i80, i72);
                    }
                    if (i5 == i73) {
                        i6 = i80;
                        i7 = i77;
                        i78 = i78;
                        i8 = i73;
                        i9 = i72;
                        i10 = i9;
                        unsafe = unsafe6;
                        i11 = i79;
                        i76 = i4;
                    } else {
                        i12 = i4 & 7;
                        iArr = zzgaVar.zzc;
                        i13 = iArr[i5 + 1];
                        iZzn = zzn(i13);
                        i14 = i80;
                        i15 = i4;
                        j = i13 & 1048575;
                        if (iZzn <= 17) {
                            int i81 = iArr[i5 + 2];
                            i16 = 1 << (i81 >>> 20);
                            i17 = 1048575;
                            i18 = i81 & 1048575;
                            if (i18 != i78) {
                                if (i78 != 1048575) {
                                    unsafe6.putInt(obj2, i78, i77);
                                    i17 = 1048575;
                                }
                                if (i18 == i17) {
                                    i35 = 0;
                                } else {
                                    i35 = unsafe6.getInt(obj2, i18);
                                }
                                i19 = i35;
                                i78 = i18;
                            } else {
                                i19 = i77;
                                i78 = i78;
                            }
                            switch (iZzn) {
                                case 0:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i21 = i79;
                                    i22 = i14;
                                    if (i12 == 1) {
                                        zzhj.zzl(obj2, j, Double.longBitsToDouble(zzdu.zzn(bArr2, i21)));
                                        iZzg = i21 + 8;
                                        i77 = i19 | i16;
                                        i74 = i22;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i14 = i22;
                                        i23 = i21;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3 || i3 == 0) {
                                            int i82 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i82;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                        } else {
                                            iZzg = i11;
                                            i78 = i78;
                                            i77 = i7;
                                        }
                                    }
                                    break;
                                case 1:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i21 = i79;
                                    i22 = i14;
                                    if (i12 == 5) {
                                        zzhj.zzm(obj2, j, Float.intBitsToFloat(zzdu.zzb(bArr2, i21)));
                                        iZzg = i21 + 4;
                                        i77 = i19 | i16;
                                        i74 = i22;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i14 = i22;
                                        i23 = i21;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i83 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i83;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i21 = i79;
                                    i22 = i14;
                                    if (i12 == 0) {
                                        int iZzk2 = zzdu.zzk(bArr2, i21, zzdtVar5);
                                        unsafe6.putLong(obj, j, zzdtVar5.zzb);
                                        i77 = i19 | i16;
                                        i74 = i22;
                                        iZzg = iZzk2;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i14 = i22;
                                        i23 = i21;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i84 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i84;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i21 = i79;
                                    i22 = i14;
                                    if (i12 == 0) {
                                        iZzg = zzdu.zzh(bArr2, i21, zzdtVar5);
                                        unsafe6.putInt(obj2, j, zzdtVar5.zza);
                                        i77 = i19 | i16;
                                        i74 = i22;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i14 = i22;
                                        i23 = i21;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i85 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i85;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i22 = i14;
                                    if (i12 == 1) {
                                        i21 = i79;
                                        unsafe6.putLong(obj, j, zzdu.zzn(bArr2, i79));
                                        iZzg = i21 + 8;
                                        i77 = i19 | i16;
                                        i74 = i22;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i14 = i22;
                                        i23 = i79;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i86 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i86;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i24 = i14;
                                    i25 = 0;
                                    if (i12 == 5) {
                                        unsafe6.putInt(obj2, j, zzdu.zzb(bArr2, i79));
                                        iZzg = i79 + 4;
                                        i77 = i19 | i16;
                                        i74 = i24;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i78 = i78;
                                        i76 = i15;
                                        i2 = i2;
                                        i72 = i25;
                                        i73 = -1;
                                    } else {
                                        i14 = i24;
                                        i23 = i79;
                                        i10 = i25;
                                        bArr3 = bArr2;
                                        zzdtVar5 = zzdtVar5;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i87 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i87;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 7:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i24 = i14;
                                    i25 = 0;
                                    if (i12 == 0) {
                                        iZzg = zzdu.zzk(bArr2, i79, zzdtVar5);
                                        if (zzdtVar5.zzb != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        zzhj.zzk(obj2, j, z);
                                        i77 = i19 | i16;
                                        i74 = i24;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i78 = i78;
                                        i76 = i15;
                                        i2 = i2;
                                        i72 = i25;
                                        i73 = -1;
                                    } else {
                                        i14 = i24;
                                        i23 = i79;
                                        i10 = i25;
                                        bArr3 = bArr2;
                                        zzdtVar5 = zzdtVar5;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i88 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i88;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 8:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i27 = i14;
                                    if (i12 == 2) {
                                        if ((i13 & 536870912) != 0) {
                                            iZzh2 = zzdu.zzh(bArr2, i79, zzdtVar5);
                                            i29 = zzdtVar5.zza;
                                            if (i29 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i29 == 0) {
                                                zzdtVar5.zzc = "";
                                                iZzg = iZzh2;
                                                i24 = i27;
                                                i25 = 0;
                                            } else {
                                                int i89 = zzhn.zza;
                                                length = bArr2.length;
                                                if ((((length - iZzh2) - i29) | iZzh2 | i29) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i29)));
                                                }
                                                iZzg = iZzh2 + i29;
                                                cArr = new char[i29];
                                                i30 = 0;
                                                while (iZzh2 < iZzg) {
                                                    b3 = bArr2[iZzh2];
                                                    if (zzhk.zzd(b3)) {
                                                        iZzh2++;
                                                        cArr[i30] = (char) b3;
                                                        i30++;
                                                    } else {
                                                        while (iZzh2 < iZzg) {
                                                            i31 = iZzh2 + 1;
                                                            b = bArr2[iZzh2];
                                                            if (zzhk.zzd(b)) {
                                                                cArr[i30] = (char) b;
                                                                i30++;
                                                                iZzh2 = i31;
                                                                while (iZzh2 < iZzg) {
                                                                    b2 = bArr2[iZzh2];
                                                                    if (zzhk.zzd(b2)) {
                                                                    }
                                                                    iZzh2++;
                                                                    cArr[i30] = (char) b2;
                                                                    i30++;
                                                                }
                                                            } else {
                                                                i32 = i27;
                                                                if (b < -32) {
                                                                    if (i31 < iZzg) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    iZzh2 += 2;
                                                                    zzhk.zzc(b, bArr2[i31], cArr, i30);
                                                                    i30++;
                                                                } else if (b < -16) {
                                                                    if (i31 < iZzg - 1) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    int i90 = iZzh2 + 2;
                                                                    iZzh2 += 3;
                                                                    zzhk.zzb(b, bArr2[i31], bArr2[i90], cArr, i30);
                                                                    i27 = i32;
                                                                    i30++;
                                                                } else {
                                                                    if (i31 < iZzg - 2) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    byte b5 = bArr2[i31];
                                                                    int i91 = iZzh2 + 3;
                                                                    byte b6 = bArr2[iZzh2 + 2];
                                                                    iZzh2 += 4;
                                                                    zzhk.zza(b, b5, b6, bArr2[i91], cArr, i30);
                                                                    i30 += 2;
                                                                }
                                                                i27 = i32;
                                                            }
                                                            break;
                                                        }
                                                        i24 = i27;
                                                        i25 = 0;
                                                        zzdtVar5.zzc = new String(cArr, 0, i30);
                                                    }
                                                }
                                                while (iZzh2 < iZzg) {
                                                    i31 = iZzh2 + 1;
                                                    b = bArr2[iZzh2];
                                                    if (zzhk.zzd(b)) {
                                                        cArr[i30] = (char) b;
                                                        i30++;
                                                        iZzh2 = i31;
                                                        while (iZzh2 < iZzg) {
                                                            b2 = bArr2[iZzh2];
                                                            if (zzhk.zzd(b2)) {
                                                            }
                                                            iZzh2++;
                                                            cArr[i30] = (char) b2;
                                                            i30++;
                                                        }
                                                    } else {
                                                        i32 = i27;
                                                        if (b < -32) {
                                                            if (i31 < iZzg) {
                                                                throw zzfb.zzb();
                                                            }
                                                            iZzh2 += 2;
                                                            zzhk.zzc(b, bArr2[i31], cArr, i30);
                                                            i30++;
                                                        } else if (b < -16) {
                                                            if (i31 < iZzg - 1) {
                                                                throw zzfb.zzb();
                                                            }
                                                            int i92 = iZzh2 + 2;
                                                            iZzh2 += 3;
                                                            zzhk.zzb(b, bArr2[i31], bArr2[i92], cArr, i30);
                                                            i27 = i32;
                                                            i30++;
                                                        } else {
                                                            if (i31 < iZzg - 2) {
                                                                throw zzfb.zzb();
                                                            }
                                                            byte b7 = bArr2[i31];
                                                            int i93 = iZzh2 + 3;
                                                            byte b8 = bArr2[iZzh2 + 2];
                                                            iZzh2 += 4;
                                                            zzhk.zza(b, b7, b8, bArr2[i93], cArr, i30);
                                                            i30 += 2;
                                                        }
                                                        i27 = i32;
                                                    }
                                                    break;
                                                }
                                                i24 = i27;
                                                i25 = 0;
                                                zzdtVar5.zzc = new String(cArr, 0, i30);
                                            }
                                        } else {
                                            i24 = i27;
                                            i25 = 0;
                                            iZzh = zzdu.zzh(bArr2, i79, zzdtVar5);
                                            i28 = zzdtVar5.zza;
                                            if (i28 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i28 == 0) {
                                                zzdtVar5.zzc = "";
                                            } else {
                                                zzdtVar5.zzc = new String(bArr2, iZzh, i28, zzfa.zzb);
                                                iZzh += i28;
                                            }
                                            iZzg = iZzh;
                                        }
                                        unsafe6.putObject(obj2, j, zzdtVar5.zzc);
                                        i77 = i19 | i16;
                                        i74 = i24;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i78 = i78;
                                        i76 = i15;
                                        i2 = i2;
                                        i72 = i25;
                                        i73 = -1;
                                    } else {
                                        i23 = i79;
                                        i14 = i27;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i810 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i810;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 9:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i27 = i14;
                                    i33 = i15;
                                    if (i12 == 2) {
                                        Object objZzt = zzgaVar.zzt(obj2, i20);
                                        i15 = i33;
                                        iZzg = zzdu.zzm(objZzt, zzgaVar.zzr(i20), bArr, i79, i2, zzdtVar);
                                        zzgaVar.zzB(obj2, i20, objZzt);
                                        i77 = i19 | i16;
                                        i74 = i27;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i23 = i79;
                                        i76 = i33;
                                        i14 = i27;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i811 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i811;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 10:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i27 = i14;
                                    i33 = i15;
                                    if (i12 == 2) {
                                        iZzg = zzdu.zza(bArr2, i79, zzdtVar5);
                                        unsafe6.putObject(obj2, j, zzdtVar5.zzc);
                                        i77 = i19 | i16;
                                        i76 = i33;
                                        i74 = i27;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i23 = i79;
                                        i76 = i33;
                                        i14 = i27;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i812 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i812;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 12:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i27 = i14;
                                    if (i12 == 0) {
                                        iZzg = zzdu.zzh(bArr2, i79, zzdtVar5);
                                        i34 = zzdtVar5.zza;
                                        zzey zzeyVarZzq3 = zzgaVar.zzq(i20);
                                        if ((i13 & Integer.MIN_VALUE) != 0 || zzeyVarZzq3 == null || zzeyVarZzq3.zza()) {
                                            i33 = i15;
                                            unsafe6.putInt(obj2, j, i34);
                                            i77 = i19 | i16;
                                            i76 = i33;
                                            i74 = i27;
                                            bArr7 = bArr2;
                                            i75 = i20;
                                            i73 = -1;
                                            i72 = 0;
                                            i2 = i2;
                                        } else {
                                            zzc(obj).zzh(i15, Long.valueOf(i34));
                                            i76 = i15;
                                            i74 = i27;
                                            i75 = i20;
                                            i77 = i19;
                                            i78 = i78;
                                            i73 = -1;
                                            i2 = i2;
                                            bArr7 = bArr2;
                                            i72 = 0;
                                        }
                                    } else {
                                        i23 = i79;
                                        i14 = i27;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i813 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i813;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 15:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i27 = i14;
                                    if (i12 == 0) {
                                        iZzg = zzdu.zzh(bArr2, i79, zzdtVar5);
                                        unsafe6.putInt(obj2, j, zzej.zzb(zzdtVar5.zza));
                                        i77 = i19 | i16;
                                        i74 = i27;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        i23 = i79;
                                        i14 = i27;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i814 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i814;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                case 16:
                                    if (i12 == 0) {
                                        bArr2 = bArr;
                                        int iZzk3 = zzdu.zzk(bArr2, i79, zzdtVar5);
                                        i20 = i5;
                                        i27 = i14;
                                        unsafe6.putLong(obj, j, zzej.zzc(zzdtVar5.zzb));
                                        i77 = i19 | i16;
                                        iZzg = iZzk3;
                                        i74 = i27;
                                        bArr7 = bArr2;
                                        i75 = i20;
                                        i76 = i15;
                                        i73 = -1;
                                        i72 = 0;
                                        i2 = i2;
                                    } else {
                                        bArr3 = bArr;
                                        i26 = i5;
                                        i23 = i79;
                                        zzdtVar5 = zzdtVar5;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i815 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i815;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                                default:
                                    bArr2 = bArr;
                                    i20 = i5;
                                    i21 = i79;
                                    i22 = i14;
                                    if (i12 == 3) {
                                        Object objZzt2 = zzgaVar.zzt(obj2, i20);
                                        i76 = i15;
                                        int iZzl = zzdu.zzl(objZzt2, zzgaVar.zzr(i20), bArr, i21, i2, (i22 << 3) | 4, zzdtVar);
                                        zzgaVar.zzB(obj2, i20, objZzt2);
                                        int i94 = i19 | i16;
                                        unsafe6 = unsafe6;
                                        i2 = i2;
                                        i75 = i20;
                                        bArr7 = bArr2;
                                        zzdtVar5 = zzdtVar5;
                                        i78 = i78;
                                        i73 = -1;
                                        i72 = 0;
                                        i74 = i22;
                                        i77 = i94;
                                        iZzg = iZzl;
                                    } else {
                                        i14 = i22;
                                        i23 = i21;
                                        bArr3 = bArr2;
                                        i26 = i20;
                                        i76 = i15;
                                        i8 = -1;
                                        i10 = 0;
                                        i11 = i23;
                                        i9 = i26;
                                        unsafe = unsafe6;
                                        i6 = i14;
                                        i7 = i19;
                                        if (i76 == i3) {
                                        }
                                        int i816 = i6;
                                        iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                        bArr7 = bArr;
                                        zzdtVar5 = zzdtVar;
                                        i75 = i9;
                                        i74 = i816;
                                        i76 = i76;
                                        i78 = i78;
                                        i73 = i8;
                                        i72 = i10;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                    }
                                    break;
                            }
                        } else {
                            i78 = i78;
                            unsafe2 = unsafe6;
                            zzdtVar2 = zzdtVar5;
                            i8 = -1;
                            i10 = 0;
                            i36 = i5;
                            i7 = i77;
                            bArr4 = bArr7;
                            i37 = i79;
                            i76 = i15;
                            if (iZzn == 27) {
                                if (i12 == 2) {
                                    zzezVarZzd = (zzez) unsafe2.getObject(obj2, j);
                                    if (!zzezVarZzd.zzc()) {
                                        int size2 = zzezVarZzd.size();
                                        zzezVarZzd = zzezVarZzd.zzd(size2 != 0 ? size2 + size2 : 10);
                                        unsafe2.putObject(obj2, j, zzezVarZzd);
                                    }
                                    i75 = i36;
                                    i74 = i14;
                                    int iZze = zzdu.zze(zzgaVar.zzr(i36), i76, bArr, i37, i2, zzezVarZzd, zzdtVar);
                                    unsafe6 = unsafe2;
                                    zzdtVar5 = zzdtVar2;
                                    iZzg = iZze;
                                    i2 = i2;
                                    i78 = i78;
                                    i73 = -1;
                                    i72 = 0;
                                    bArr7 = bArr4;
                                    i77 = i7;
                                } else {
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i11 = i37;
                                    i38 = i36;
                                    i9 = i38;
                                    if (i76 == i3) {
                                    }
                                    int i817 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i817;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                            } else if (iZzn <= 49) {
                                i44 = i14;
                                j3 = i13;
                                unsafe5 = zzb;
                                i45 = i36;
                                zzezVarZzd2 = (zzez) unsafe5.getObject(obj2, j);
                                if (zzezVarZzd2.zzc()) {
                                    int size3 = zzezVarZzd2.size();
                                    zzezVarZzd2 = zzezVarZzd2.zzd(size3 != 0 ? size3 + size3 : 10);
                                    unsafe5.putObject(obj2, j, zzezVarZzd2);
                                }
                                zzezVar = zzezVarZzd2;
                                switch (iZzn) {
                                    case 18:
                                    case 35:
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (i12 == 2) {
                                            zzekVar2 = (zzek) zzezVar;
                                            iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                            i49 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i49) {
                                                zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, iZzg)));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i49) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i12 == 1) {
                                            zzekVar = (zzek) zzezVar;
                                            zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, i46)));
                                            i48 = i46 + 8;
                                            while (i48 < i2) {
                                                iZzh4 = zzdu.zzh(bArr6, i48, zzdtVar4);
                                                if (i76 == zzdtVar4.zza) {
                                                    zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, iZzh4)));
                                                    i48 = iZzh4 + 8;
                                                } else {
                                                    iZzg = i48;
                                                }
                                            }
                                            iZzg = i48;
                                        } else {
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (i12 == 2) {
                                            zzerVar2 = (zzer) zzezVar;
                                            iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                            i50 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i50) {
                                                zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, iZzg)));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i50) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i12 == 5) {
                                            zzerVar = (zzer) zzezVar;
                                            zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, i46)));
                                            i48 = i46 + 4;
                                            while (i48 < i2) {
                                                iZzh5 = zzdu.zzh(bArr6, i48, zzdtVar4);
                                                if (i76 == zzdtVar4.zza) {
                                                    zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, iZzh5)));
                                                    i48 = iZzh5 + 4;
                                                } else {
                                                    iZzg = i48;
                                                }
                                            }
                                            iZzg = i48;
                                        } else {
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (i12 == 2) {
                                            zzfmVar2 = (zzfm) zzezVar;
                                            iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                            i51 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i51) {
                                                iZzg = zzdu.zzk(bArr6, iZzg, zzdtVar4);
                                                zzfmVar2.zze(zzdtVar4.zzb);
                                            }
                                            if (iZzg != i51) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i12 == 0) {
                                            zzfmVar = (zzfm) zzezVar;
                                            iZzg = zzdu.zzk(bArr6, i46, zzdtVar4);
                                            zzfmVar.zze(zzdtVar4.zzb);
                                            while (iZzg < i2) {
                                                iZzh6 = zzdu.zzh(bArr6, iZzg, zzdtVar4);
                                                if (i76 == zzdtVar4.zza) {
                                                    iZzg = zzdu.zzk(bArr6, iZzh6, zzdtVar4);
                                                    zzfmVar.zze(zzdtVar4.zzb);
                                                }
                                            }
                                        } else {
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        c = CharCompanionObject.MAX_VALUE;
                                        if (i12 == 2) {
                                            iZzg = zzdu.zzf(bArr4, i46, zzezVar, zzdtVar2);
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                        } else if (i12 == 0) {
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            iZzg = zzdu.zzj(i76, bArr, i46, i2, zzezVar, zzdtVar);
                                        } else {
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        c = CharCompanionObject.MAX_VALUE;
                                        if (i12 == 2) {
                                            if (i12 == 1) {
                                                zzfmVar3 = (zzfm) zzezVar;
                                                zzfmVar3.zze(zzdu.zzn(bArr4, i46));
                                                iZzg = i46 + 8;
                                                while (iZzg < i2) {
                                                    iZzh7 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        zzfmVar3.zze(zzdu.zzn(bArr4, iZzh7));
                                                        iZzg = iZzh7 + 8;
                                                    }
                                                }
                                            }
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            zzfmVar4 = (zzfm) zzezVar;
                                            iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                            i52 = zzdtVar2.zza + iZzg;
                                            while (iZzg < i52) {
                                                zzfmVar4.zze(zzdu.zzn(bArr4, iZzg));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i52) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        c = CharCompanionObject.MAX_VALUE;
                                        if (i12 == 2) {
                                            if (i12 == 5) {
                                                zzewVar = (zzew) zzezVar;
                                                zzewVar.zze(zzdu.zzb(bArr4, i46));
                                                iZzg = i46 + 4;
                                                while (iZzg < i2) {
                                                    iZzh8 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        zzewVar.zze(zzdu.zzb(bArr4, iZzh8));
                                                        iZzg = iZzh8 + 4;
                                                    }
                                                }
                                            }
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            zzewVar2 = (zzew) zzezVar;
                                            iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                            i53 = zzdtVar2.zza + iZzg;
                                            while (iZzg < i53) {
                                                zzewVar2.zze(zzdu.zzb(bArr4, iZzg));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i53) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        c = CharCompanionObject.MAX_VALUE;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                zzdvVar = (zzdv) zzezVar;
                                                iZzg = zzdu.zzk(bArr4, i46, zzdtVar2);
                                                if (zzdtVar2.zzb != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                zzdvVar.zze(z3);
                                                while (iZzg < i2) {
                                                    iZzh9 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        iZzg = zzdu.zzk(bArr4, iZzh9, zzdtVar2);
                                                        if (zzdtVar2.zzb != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zzdvVar.zze(z4);
                                                    }
                                                }
                                            }
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            zzdvVar2 = (zzdv) zzezVar;
                                            iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                            i54 = zzdtVar2.zza + iZzg;
                                            while (iZzg < i54) {
                                                iZzg = zzdu.zzk(bArr4, iZzg, zzdtVar2);
                                                if (zzdtVar2.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                zzdvVar2.zze(z5);
                                            }
                                            if (iZzg != i54) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 26:
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        c = CharCompanionObject.MAX_VALUE;
                                        if (i12 == 2) {
                                            if ((536870912 & j3) == 0) {
                                                iZzh10 = zzdu.zzh(bArr4, i46, zzdtVar2);
                                                i59 = zzdtVar2.zza;
                                                if (i59 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i59 == 0) {
                                                    zzezVar.add("");
                                                } else {
                                                    zzezVar.add(new String(bArr4, iZzh10, i59, zzfa.zzb));
                                                    iZzh10 += i59;
                                                }
                                                while (iZzh10 < i2) {
                                                    iZzh12 = zzdu.zzh(bArr4, iZzh10, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        iZzh10 = zzdu.zzh(bArr4, iZzh12, zzdtVar2);
                                                        i60 = zzdtVar2.zza;
                                                        if (i60 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i60 == 0) {
                                                            zzezVar.add("");
                                                        } else {
                                                            zzezVar.add(new String(bArr4, iZzh10, i60, zzfa.zzb));
                                                            iZzh10 += i60;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzh10 = zzdu.zzh(bArr4, i46, zzdtVar2);
                                                i55 = zzdtVar2.zza;
                                                if (i55 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i55 == 0) {
                                                    zzezVar.add("");
                                                } else {
                                                    i56 = iZzh10 + i55;
                                                    if (zzhn.zzc(bArr4, iZzh10, i56)) {
                                                        throw zzfb.zzb();
                                                    }
                                                    zzezVar.add(new String(bArr4, iZzh10, i55, zzfa.zzb));
                                                    iZzh10 = i56;
                                                }
                                                while (iZzh10 < i2) {
                                                    iZzh11 = zzdu.zzh(bArr4, iZzh10, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        iZzh10 = zzdu.zzh(bArr4, iZzh11, zzdtVar2);
                                                        i57 = zzdtVar2.zza;
                                                        if (i57 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i57 == 0) {
                                                            zzezVar.add("");
                                                        } else {
                                                            i58 = iZzh10 + i57;
                                                            if (zzhn.zzc(bArr4, iZzh10, i58)) {
                                                                throw zzfb.zzb();
                                                            }
                                                            zzezVar.add(new String(bArr4, iZzh10, i57, zzfa.zzb));
                                                            iZzh10 = i58;
                                                        }
                                                    }
                                                }
                                            }
                                            iZzg = iZzh10;
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 27:
                                        i76 = i76;
                                        if (i12 == 2) {
                                            zzgaVar = this;
                                            i46 = i37;
                                            unsafe = unsafe2;
                                            i9 = i45;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            i47 = i44;
                                            iZzg = zzdu.zze(zzgaVar.zzr(i45), i76, bArr, i37, i2, zzezVar, zzdtVar);
                                        } else {
                                            i46 = i37;
                                            unsafe = unsafe2;
                                            zzgaVar = this;
                                            bArr6 = bArr4;
                                            i9 = i45;
                                            zzdtVar4 = zzdtVar2;
                                            i47 = i44;
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 28:
                                        i76 = i76;
                                        bArr4 = bArr4;
                                        zzdtVar2 = zzdtVar2;
                                        i61 = i37;
                                        i62 = i44;
                                        i45 = i45;
                                        if (i12 == 2) {
                                            iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                            i63 = zzdtVar2.zza;
                                            if (i63 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i63 <= bArr4.length - iZzg) {
                                                throw zzfb.zzf();
                                            }
                                            if (i63 == 0) {
                                                zzezVar.add(zzef.zzb);
                                            } else {
                                                zzezVar.add(zzef.zzk(bArr4, iZzg, i63));
                                                iZzg += i63;
                                            }
                                            while (iZzg < i2) {
                                                iZzh13 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    bArr6 = bArr4;
                                                    i9 = i45;
                                                    i46 = i61;
                                                    unsafe = unsafe2;
                                                    zzdtVar4 = zzdtVar2;
                                                    i47 = i62;
                                                    zzgaVar = this;
                                                    if (iZzg != i46) {
                                                        i76 = i76;
                                                        obj2 = obj;
                                                        i74 = i47;
                                                        i75 = i9;
                                                        i76 = i76;
                                                        zzdtVar5 = zzdtVar4;
                                                        i2 = i2;
                                                        i78 = i78;
                                                        i73 = -1;
                                                        i77 = i7;
                                                        unsafe6 = unsafe;
                                                        bArr7 = bArr6;
                                                        i72 = 0;
                                                    } else {
                                                        i76 = i76;
                                                        obj2 = obj;
                                                        i11 = iZzg;
                                                        i6 = i47;
                                                        i76 = i76;
                                                    }
                                                    break;
                                                } else {
                                                    iZzg = zzdu.zzh(bArr4, iZzh13, zzdtVar2);
                                                    i64 = zzdtVar2.zza;
                                                    if (i64 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i64 <= bArr4.length - iZzg) {
                                                        throw zzfb.zzf();
                                                    }
                                                    if (i64 == 0) {
                                                        zzezVar.add(zzef.zzb);
                                                    } else {
                                                        zzezVar.add(zzef.zzk(bArr4, iZzg, i64));
                                                        iZzg += i64;
                                                    }
                                                }
                                            }
                                            bArr6 = bArr4;
                                            i9 = i45;
                                            i46 = i61;
                                            unsafe = unsafe2;
                                            zzdtVar4 = zzdtVar2;
                                            i47 = i62;
                                            zzgaVar = this;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            bArr6 = bArr4;
                                            i9 = i45;
                                            i46 = i61;
                                            unsafe = unsafe2;
                                            zzdtVar4 = zzdtVar2;
                                            i47 = i62;
                                            zzgaVar = this;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i61 = i37;
                                        if (i12 == 2) {
                                            iZzj = zzdu.zzf(bArr4, i61, zzezVar, zzdtVar2);
                                        } else if (i12 == 0) {
                                            zzgaVar = this;
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            i46 = i61;
                                            i47 = i44;
                                            i9 = i45;
                                            unsafe = unsafe2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            iZzj = zzdu.zzj(i76, bArr, i61, i2, zzezVar, zzdtVar);
                                        }
                                        zzeyVarZzq2 = zzgaVar.zzq(i45);
                                        zzgzVar = zzgaVar.zzl;
                                        int i95 = zzgk.zza;
                                        if (zzeyVarZzq2 != null) {
                                            i65 = iZzj;
                                            i62 = i44;
                                        } else if (zzezVar instanceof RandomAccess) {
                                            size = zzezVar.size();
                                            objZzc2 = null;
                                            i66 = 0;
                                            i67 = 0;
                                            while (i66 < size) {
                                                int i96 = iZzj;
                                                iIntValue2 = ((Integer) zzezVar.get(i66)).intValue();
                                                if (zzeyVarZzq2.zza()) {
                                                    if (i66 != i67) {
                                                        zzezVar.set(i67, Integer.valueOf(iIntValue2));
                                                    }
                                                    i67++;
                                                    i68 = i44;
                                                } else {
                                                    i68 = i44;
                                                    objZzc2 = zzgk.zzc(obj2, i68, iIntValue2, objZzc2, zzgzVar);
                                                }
                                                i66++;
                                                iZzj = i96;
                                                i44 = i68;
                                            }
                                            i65 = iZzj;
                                            i62 = i44;
                                            if (i67 != size) {
                                                zzezVar.subList(i67, size).clear();
                                            }
                                        } else {
                                            i65 = iZzj;
                                            i62 = i44;
                                            it = zzezVar.iterator();
                                            objZzc = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzeyVarZzq2.zza()) {
                                                    objZzc = zzgk.zzc(obj2, i62, iIntValue, objZzc, zzgzVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzg = i65;
                                        bArr6 = bArr4;
                                        i9 = i45;
                                        i46 = i61;
                                        unsafe = unsafe2;
                                        zzdtVar4 = zzdtVar2;
                                        i47 = i62;
                                        zzgaVar = this;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i61 = i37;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                zzewVar3 = (zzew) zzezVar;
                                                iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                                zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                while (iZzg < i2) {
                                                    iZzh14 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        iZzg = zzdu.zzh(bArr4, iZzh14, zzdtVar2);
                                                        zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                    }
                                                }
                                            }
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            i46 = i61;
                                            i47 = i44;
                                            i9 = i45;
                                            unsafe = unsafe2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            zzewVar4 = (zzew) zzezVar;
                                            iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                            i69 = zzdtVar2.zza + iZzg;
                                            while (iZzg < i69) {
                                                iZzg = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                zzewVar4.zze(zzej.zzb(zzdtVar2.zza));
                                            }
                                            if (iZzg != i69) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i61;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i12 == 2) {
                                            i61 = i37;
                                            if (i12 == 0) {
                                                zzfmVar5 = (zzfm) zzezVar;
                                                iZzg = zzdu.zzk(bArr4, i61, zzdtVar2);
                                                zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                while (iZzg < i2) {
                                                    iZzh15 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                    if (i76 == zzdtVar2.zza) {
                                                        iZzg = zzdu.zzk(bArr4, iZzh15, zzdtVar2);
                                                        zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                    }
                                                }
                                            }
                                            i76 = i76;
                                            bArr6 = bArr4;
                                            zzdtVar4 = zzdtVar2;
                                            i46 = i61;
                                            i47 = i44;
                                            i9 = i45;
                                            unsafe = unsafe2;
                                            iZzg = i46;
                                            if (iZzg != i46) {
                                                i76 = i76;
                                                obj2 = obj;
                                                i74 = i47;
                                                i75 = i9;
                                                i76 = i76;
                                                zzdtVar5 = zzdtVar4;
                                                i2 = i2;
                                                i78 = i78;
                                                i73 = -1;
                                                i77 = i7;
                                                unsafe6 = unsafe;
                                                bArr7 = bArr6;
                                                i72 = 0;
                                            } else {
                                                i76 = i76;
                                                obj2 = obj;
                                                i11 = iZzg;
                                                i6 = i47;
                                                i76 = i76;
                                            }
                                        } else {
                                            zzfmVar6 = (zzfm) zzezVar;
                                            i61 = i37;
                                            iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                            i70 = zzdtVar2.zza + iZzg;
                                            while (iZzg < i70) {
                                                iZzg = zzdu.zzk(bArr4, iZzg, zzdtVar2);
                                                zzfmVar6.zze(zzej.zzc(zzdtVar2.zzb));
                                            }
                                            if (iZzg != i70) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i61;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                    default:
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i37;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        if (i12 == 3) {
                                            zzgiVarZzr = zzgaVar.zzr(i9);
                                            i71 = (i76 & (-8)) | 4;
                                            iZzg = zzdu.zzc(zzgiVarZzr, bArr, i46, i2, i71, zzdtVar);
                                            zzezVar.add(zzdtVar4.zzc);
                                            while (iZzg < i2) {
                                                iZzh16 = zzdu.zzh(bArr6, iZzg, zzdtVar4);
                                                if (i76 == zzdtVar4.zza) {
                                                    iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzh16, i2, i71, zzdtVar);
                                                    zzezVar.add(zzdtVar4.zzc);
                                                }
                                            }
                                        } else {
                                            iZzg = i46;
                                        }
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                        break;
                                }
                            } else {
                                unsafe = unsafe2;
                                i38 = i36;
                                i6 = i14;
                                bArr5 = bArr4;
                                zzdtVar3 = zzdtVar2;
                                if (iZzn == 50) {
                                    obj2 = obj;
                                    unsafe3 = zzb;
                                    j2 = iArr[i38 + 2] & 1048575;
                                    switch (iZzn) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 1) {
                                                unsafe3.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr5, i39))));
                                                iZzg = i39 + 8;
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i818 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i818;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 5) {
                                                unsafe3.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr5, i39))));
                                                iZzg = i39 + 4;
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i819 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i819;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 53:
                                        case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 0) {
                                                iZzk = zzdu.zzk(bArr5, i39, zzdtVar3);
                                                unsafe3.putObject(obj2, j, Long.valueOf(zzdtVar3.zzb));
                                                unsafe3.putInt(obj2, j2, i6);
                                                iZzg = iZzk;
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8110 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8110;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 55:
                                        case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 0) {
                                                iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                                unsafe3.putObject(obj2, j, Integer.valueOf(zzdtVar3.zza));
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8111 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8111;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 56:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 1) {
                                                unsafe3.putObject(obj2, j, Long.valueOf(zzdu.zzn(bArr5, i39)));
                                                iZzg = i39 + 8;
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8112 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8112;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 5) {
                                                unsafe3.putObject(obj2, j, Integer.valueOf(zzdu.zzb(bArr5, i39)));
                                                iZzg = i39 + 4;
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8113 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8113;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 0) {
                                                iZzk = zzdu.zzk(bArr5, i39, zzdtVar3);
                                                if (zzdtVar3.zzb != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                unsafe3.putObject(obj2, j, Boolean.valueOf(z2));
                                                unsafe3.putInt(obj2, j2, i6);
                                                iZzg = iZzk;
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8114 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8114;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 59:
                                            i39 = i37;
                                            i40 = i38;
                                            if (i12 == 2) {
                                                iZzh3 = zzdu.zzh(bArr5, i39, zzdtVar3);
                                                i41 = zzdtVar3.zza;
                                                if (i41 == 0) {
                                                    unsafe3.putObject(obj2, j, "");
                                                } else {
                                                    if ((i13 & 536870912) == 0 && !zzhn.zzc(bArr5, iZzh3, iZzh3 + i41)) {
                                                        throw zzfb.zzb();
                                                    }
                                                    unsafe3.putObject(obj2, j, new String(bArr5, iZzh3, i41, zzfa.zzb));
                                                    iZzh3 += i41;
                                                }
                                                unsafe3.putInt(obj2, j2, i6);
                                                iZzg = iZzh3;
                                            } else {
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8115 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8115;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 60:
                                            i39 = i37;
                                            i42 = i38;
                                            if (i12 == 2) {
                                                Object objZzu = zzgaVar.zzu(obj2, i6, i42);
                                                iZzg = zzdu.zzm(objZzu, zzgaVar.zzr(i42), bArr, i39, i2, zzdtVar);
                                                zzgaVar.zzC(obj2, i6, i42, objZzu);
                                                bArr5 = bArr;
                                                zzdtVar3 = zzdtVar;
                                                i40 = i42;
                                            } else {
                                                bArr5 = bArr;
                                                zzdtVar3 = zzdtVar;
                                                i40 = i42;
                                                iZzg = i39;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8116 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8116;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            i39 = i37;
                                            i42 = i38;
                                            if (i12 == 2) {
                                                iZzg = zzdu.zza(bArr5, i39, zzdtVar3);
                                                unsafe3.putObject(obj2, j, zzdtVar3.zzc);
                                                unsafe3.putInt(obj2, j2, i6);
                                                i40 = i42;
                                                if (iZzg != i39) {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i74 = i6;
                                                    zzdtVar5 = zzdtVar3;
                                                    bArr7 = bArr5;
                                                    i78 = i78;
                                                    i73 = -1;
                                                    i72 = 0;
                                                    i77 = i7;
                                                    i75 = i40;
                                                } else {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i11 = iZzg;
                                                    i9 = i40;
                                                    if (i76 == i3) {
                                                    }
                                                    int i8117 = i6;
                                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                    bArr7 = bArr;
                                                    zzdtVar5 = zzdtVar;
                                                    i75 = i9;
                                                    i74 = i8117;
                                                    i76 = i76;
                                                    i78 = i78;
                                                    i73 = i8;
                                                    i72 = i10;
                                                    i77 = i7;
                                                }
                                            }
                                            i40 = i42;
                                            iZzg = i39;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i8118 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i8118;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 63:
                                            i39 = i37;
                                            i42 = i38;
                                            if (i12 == 0) {
                                                iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                                i43 = zzdtVar3.zza;
                                                zzeyVarZzq = zzgaVar.zzq(i42);
                                                if (zzeyVarZzq != null || zzeyVarZzq.zza()) {
                                                    unsafe3.putObject(obj2, j, Integer.valueOf(i43));
                                                    unsafe3.putInt(obj2, j2, i6);
                                                } else {
                                                    zzc(obj).zzh(i76, Long.valueOf(i43));
                                                }
                                                i40 = i42;
                                                if (iZzg != i39) {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i74 = i6;
                                                    zzdtVar5 = zzdtVar3;
                                                    bArr7 = bArr5;
                                                    i78 = i78;
                                                    i73 = -1;
                                                    i72 = 0;
                                                    i77 = i7;
                                                    i75 = i40;
                                                } else {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i11 = iZzg;
                                                    i9 = i40;
                                                    if (i76 == i3) {
                                                    }
                                                    int i8119 = i6;
                                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                    bArr7 = bArr;
                                                    zzdtVar5 = zzdtVar;
                                                    i75 = i9;
                                                    i74 = i8119;
                                                    i76 = i76;
                                                    i78 = i78;
                                                    i73 = i8;
                                                    i72 = i10;
                                                    i77 = i7;
                                                }
                                            }
                                            i40 = i42;
                                            iZzg = i39;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81110 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81110;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 66:
                                            i39 = i37;
                                            i42 = i38;
                                            if (i12 == 0) {
                                                iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                                unsafe3.putObject(obj2, j, Integer.valueOf(zzej.zzb(zzdtVar3.zza)));
                                                unsafe3.putInt(obj2, j2, i6);
                                                i40 = i42;
                                                if (iZzg != i39) {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i74 = i6;
                                                    zzdtVar5 = zzdtVar3;
                                                    bArr7 = bArr5;
                                                    i78 = i78;
                                                    i73 = -1;
                                                    i72 = 0;
                                                    i77 = i7;
                                                    i75 = i40;
                                                } else {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i11 = iZzg;
                                                    i9 = i40;
                                                    if (i76 == i3) {
                                                    }
                                                    int i81111 = i6;
                                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                    bArr7 = bArr;
                                                    zzdtVar5 = zzdtVar;
                                                    i75 = i9;
                                                    i74 = i81111;
                                                    i76 = i76;
                                                    i78 = i78;
                                                    i73 = i8;
                                                    i72 = i10;
                                                    i77 = i7;
                                                }
                                            }
                                            i40 = i42;
                                            iZzg = i39;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81112 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81112;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 67:
                                            i39 = i37;
                                            i42 = i38;
                                            if (i12 == 0) {
                                                iZzg = zzdu.zzk(bArr5, i39, zzdtVar3);
                                                unsafe3.putObject(obj2, j, Long.valueOf(zzej.zzc(zzdtVar3.zzb)));
                                                unsafe3.putInt(obj2, j2, i6);
                                                i40 = i42;
                                                if (iZzg != i39) {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i74 = i6;
                                                    zzdtVar5 = zzdtVar3;
                                                    bArr7 = bArr5;
                                                    i78 = i78;
                                                    i73 = -1;
                                                    i72 = 0;
                                                    i77 = i7;
                                                    i75 = i40;
                                                } else {
                                                    i6 = i6;
                                                    i76 = i76;
                                                    i11 = iZzg;
                                                    i9 = i40;
                                                    if (i76 == i3) {
                                                    }
                                                    int i81113 = i6;
                                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                    bArr7 = bArr;
                                                    zzdtVar5 = zzdtVar;
                                                    i75 = i9;
                                                    i74 = i81113;
                                                    i76 = i76;
                                                    i78 = i78;
                                                    i73 = i8;
                                                    i72 = i10;
                                                    i77 = i7;
                                                }
                                            }
                                            i40 = i42;
                                            iZzg = i39;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81114 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81114;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                        case 68:
                                            if (i12 == 3) {
                                                Object objZzu2 = zzgaVar.zzu(obj2, i6, i38);
                                                int iZzl2 = zzdu.zzl(objZzu2, zzgaVar.zzr(i38), bArr, i37, i2, (i76 & (-8)) | 4, zzdtVar);
                                                zzgaVar.zzC(obj2, i6, i38, objZzu2);
                                                i40 = i38;
                                                iZzg = iZzl2;
                                                i39 = i37;
                                            }
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81115 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81115;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                                break;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                                break;
                                            }
                                        default:
                                            i39 = i37;
                                            i40 = i38;
                                            iZzg = i39;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81116 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81116;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i12 == 2) {
                                        unsafe4 = zzb;
                                        Object objZzs = zzgaVar.zzs(i38);
                                        object = unsafe4.getObject(obj, j);
                                        if (!((zzfr) object).zze()) {
                                            zzfr zzfrVarZzb = zzfr.zza().zzb();
                                            zzfs.zza(zzfrVarZzb, object);
                                            unsafe4.putObject(obj, j, zzfrVarZzb);
                                        }
                                        throw null;
                                    }
                                    i11 = i37;
                                    obj2 = obj;
                                    i9 = i38;
                                    if (i76 == i3) {
                                    }
                                    int i81117 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i81117;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                }
                                unsafe6 = unsafe;
                            }
                        }
                    }
                    if (i76 == i3) {
                    }
                    int i81118 = i6;
                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                    bArr7 = bArr;
                    zzdtVar5 = zzdtVar;
                    i75 = i9;
                    i74 = i81118;
                    i76 = i76;
                    i78 = i78;
                    i73 = i8;
                    i72 = i10;
                    i77 = i7;
                    unsafe6 = unsafe;
                }
                i5 = iZzm;
                if (i5 == i73) {
                    i6 = i80;
                    i7 = i77;
                    i78 = i78;
                    i8 = i73;
                    i9 = i72;
                    i10 = i9;
                    unsafe = unsafe6;
                    i11 = i79;
                    i76 = i4;
                } else {
                    i12 = i4 & 7;
                    iArr = zzgaVar.zzc;
                    i13 = iArr[i5 + 1];
                    iZzn = zzn(i13);
                    i14 = i80;
                    i15 = i4;
                    j = i13 & 1048575;
                    if (iZzn <= 17) {
                        int i820 = iArr[i5 + 2];
                        i16 = 1 << (i820 >>> 20);
                        i17 = 1048575;
                        i18 = i820 & 1048575;
                        if (i18 != i78) {
                            if (i78 != 1048575) {
                                unsafe6.putInt(obj2, i78, i77);
                                i17 = 1048575;
                            }
                            if (i18 == i17) {
                                i35 = 0;
                            } else {
                                i35 = unsafe6.getInt(obj2, i18);
                            }
                            i19 = i35;
                            i78 = i18;
                        } else {
                            i19 = i77;
                            i78 = i78;
                        }
                        switch (iZzn) {
                            case 0:
                                bArr2 = bArr;
                                i20 = i5;
                                i21 = i79;
                                i22 = i14;
                                if (i12 == 1) {
                                    zzhj.zzl(obj2, j, Double.longBitsToDouble(zzdu.zzn(bArr2, i21)));
                                    iZzg = i21 + 8;
                                    i77 = i19 | i16;
                                    i74 = i22;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i14 = i22;
                                    i23 = i21;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i81119 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i81119;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i20 = i5;
                                i21 = i79;
                                i22 = i14;
                                if (i12 == 5) {
                                    zzhj.zzm(obj2, j, Float.intBitsToFloat(zzdu.zzb(bArr2, i21)));
                                    iZzg = i21 + 4;
                                    i77 = i19 | i16;
                                    i74 = i22;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i14 = i22;
                                    i23 = i21;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811110 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811110;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i20 = i5;
                                i21 = i79;
                                i22 = i14;
                                if (i12 == 0) {
                                    int iZzk4 = zzdu.zzk(bArr2, i21, zzdtVar5);
                                    unsafe6.putLong(obj, j, zzdtVar5.zzb);
                                    i77 = i19 | i16;
                                    i74 = i22;
                                    iZzg = iZzk4;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i14 = i22;
                                    i23 = i21;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811111 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811111;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i20 = i5;
                                i21 = i79;
                                i22 = i14;
                                if (i12 == 0) {
                                    iZzg = zzdu.zzh(bArr2, i21, zzdtVar5);
                                    unsafe6.putInt(obj2, j, zzdtVar5.zza);
                                    i77 = i19 | i16;
                                    i74 = i22;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i14 = i22;
                                    i23 = i21;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811112 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811112;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i20 = i5;
                                i22 = i14;
                                if (i12 == 1) {
                                    i21 = i79;
                                    unsafe6.putLong(obj, j, zzdu.zzn(bArr2, i79));
                                    iZzg = i21 + 8;
                                    i77 = i19 | i16;
                                    i74 = i22;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i14 = i22;
                                    i23 = i79;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811113 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811113;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i20 = i5;
                                i24 = i14;
                                i25 = 0;
                                if (i12 == 5) {
                                    unsafe6.putInt(obj2, j, zzdu.zzb(bArr2, i79));
                                    iZzg = i79 + 4;
                                    i77 = i19 | i16;
                                    i74 = i24;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i78 = i78;
                                    i76 = i15;
                                    i2 = i2;
                                    i72 = i25;
                                    i73 = -1;
                                } else {
                                    i14 = i24;
                                    i23 = i79;
                                    i10 = i25;
                                    bArr3 = bArr2;
                                    zzdtVar5 = zzdtVar5;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811114 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811114;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i20 = i5;
                                i24 = i14;
                                i25 = 0;
                                if (i12 == 0) {
                                    iZzg = zzdu.zzk(bArr2, i79, zzdtVar5);
                                    if (zzdtVar5.zzb != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzhj.zzk(obj2, j, z);
                                    i77 = i19 | i16;
                                    i74 = i24;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i78 = i78;
                                    i76 = i15;
                                    i2 = i2;
                                    i72 = i25;
                                    i73 = -1;
                                } else {
                                    i14 = i24;
                                    i23 = i79;
                                    i10 = i25;
                                    bArr3 = bArr2;
                                    zzdtVar5 = zzdtVar5;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811115 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811115;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i20 = i5;
                                i27 = i14;
                                if (i12 == 2) {
                                    if ((i13 & 536870912) != 0) {
                                        iZzh2 = zzdu.zzh(bArr2, i79, zzdtVar5);
                                        i29 = zzdtVar5.zza;
                                        if (i29 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i29 == 0) {
                                            zzdtVar5.zzc = "";
                                            iZzg = iZzh2;
                                            i24 = i27;
                                            i25 = 0;
                                        } else {
                                            int i821 = zzhn.zza;
                                            length = bArr2.length;
                                            if ((((length - iZzh2) - i29) | iZzh2 | i29) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i29)));
                                            }
                                            iZzg = iZzh2 + i29;
                                            cArr = new char[i29];
                                            i30 = 0;
                                            while (iZzh2 < iZzg) {
                                                b3 = bArr2[iZzh2];
                                                if (zzhk.zzd(b3)) {
                                                    iZzh2++;
                                                    cArr[i30] = (char) b3;
                                                    i30++;
                                                } else {
                                                    while (iZzh2 < iZzg) {
                                                        i31 = iZzh2 + 1;
                                                        b = bArr2[iZzh2];
                                                        if (zzhk.zzd(b)) {
                                                            cArr[i30] = (char) b;
                                                            i30++;
                                                            iZzh2 = i31;
                                                            while (iZzh2 < iZzg) {
                                                                b2 = bArr2[iZzh2];
                                                                if (zzhk.zzd(b2)) {
                                                                }
                                                                iZzh2++;
                                                                cArr[i30] = (char) b2;
                                                                i30++;
                                                            }
                                                        } else {
                                                            i32 = i27;
                                                            if (b < -32) {
                                                                if (i31 < iZzg) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                iZzh2 += 2;
                                                                zzhk.zzc(b, bArr2[i31], cArr, i30);
                                                                i30++;
                                                            } else if (b < -16) {
                                                                if (i31 < iZzg - 1) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                int i97 = iZzh2 + 2;
                                                                iZzh2 += 3;
                                                                zzhk.zzb(b, bArr2[i31], bArr2[i97], cArr, i30);
                                                                i27 = i32;
                                                                i30++;
                                                            } else {
                                                                if (i31 < iZzg - 2) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                byte b9 = bArr2[i31];
                                                                int i98 = iZzh2 + 3;
                                                                byte b10 = bArr2[iZzh2 + 2];
                                                                iZzh2 += 4;
                                                                zzhk.zza(b, b9, b10, bArr2[i98], cArr, i30);
                                                                i30 += 2;
                                                            }
                                                            i27 = i32;
                                                        }
                                                        break;
                                                    }
                                                    i24 = i27;
                                                    i25 = 0;
                                                    zzdtVar5.zzc = new String(cArr, 0, i30);
                                                }
                                            }
                                            while (iZzh2 < iZzg) {
                                                i31 = iZzh2 + 1;
                                                b = bArr2[iZzh2];
                                                if (zzhk.zzd(b)) {
                                                    cArr[i30] = (char) b;
                                                    i30++;
                                                    iZzh2 = i31;
                                                    while (iZzh2 < iZzg) {
                                                        b2 = bArr2[iZzh2];
                                                        if (zzhk.zzd(b2)) {
                                                        }
                                                        iZzh2++;
                                                        cArr[i30] = (char) b2;
                                                        i30++;
                                                    }
                                                } else {
                                                    i32 = i27;
                                                    if (b < -32) {
                                                        if (i31 < iZzg) {
                                                            throw zzfb.zzb();
                                                        }
                                                        iZzh2 += 2;
                                                        zzhk.zzc(b, bArr2[i31], cArr, i30);
                                                        i30++;
                                                    } else if (b < -16) {
                                                        if (i31 < iZzg - 1) {
                                                            throw zzfb.zzb();
                                                        }
                                                        int i99 = iZzh2 + 2;
                                                        iZzh2 += 3;
                                                        zzhk.zzb(b, bArr2[i31], bArr2[i99], cArr, i30);
                                                        i27 = i32;
                                                        i30++;
                                                    } else {
                                                        if (i31 < iZzg - 2) {
                                                            throw zzfb.zzb();
                                                        }
                                                        byte b11 = bArr2[i31];
                                                        int i910 = iZzh2 + 3;
                                                        byte b12 = bArr2[iZzh2 + 2];
                                                        iZzh2 += 4;
                                                        zzhk.zza(b, b11, b12, bArr2[i910], cArr, i30);
                                                        i30 += 2;
                                                    }
                                                    i27 = i32;
                                                }
                                                break;
                                            }
                                            i24 = i27;
                                            i25 = 0;
                                            zzdtVar5.zzc = new String(cArr, 0, i30);
                                        }
                                    } else {
                                        i24 = i27;
                                        i25 = 0;
                                        iZzh = zzdu.zzh(bArr2, i79, zzdtVar5);
                                        i28 = zzdtVar5.zza;
                                        if (i28 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i28 == 0) {
                                            zzdtVar5.zzc = "";
                                        } else {
                                            zzdtVar5.zzc = new String(bArr2, iZzh, i28, zzfa.zzb);
                                            iZzh += i28;
                                        }
                                        iZzg = iZzh;
                                    }
                                    unsafe6.putObject(obj2, j, zzdtVar5.zzc);
                                    i77 = i19 | i16;
                                    i74 = i24;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i78 = i78;
                                    i76 = i15;
                                    i2 = i2;
                                    i72 = i25;
                                    i73 = -1;
                                } else {
                                    i23 = i79;
                                    i14 = i27;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811116 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811116;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i20 = i5;
                                i27 = i14;
                                i33 = i15;
                                if (i12 == 2) {
                                    Object objZzt3 = zzgaVar.zzt(obj2, i20);
                                    i15 = i33;
                                    iZzg = zzdu.zzm(objZzt3, zzgaVar.zzr(i20), bArr, i79, i2, zzdtVar);
                                    zzgaVar.zzB(obj2, i20, objZzt3);
                                    i77 = i19 | i16;
                                    i74 = i27;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i23 = i79;
                                    i76 = i33;
                                    i14 = i27;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811117 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811117;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i20 = i5;
                                i27 = i14;
                                i33 = i15;
                                if (i12 == 2) {
                                    iZzg = zzdu.zza(bArr2, i79, zzdtVar5);
                                    unsafe6.putObject(obj2, j, zzdtVar5.zzc);
                                    i77 = i19 | i16;
                                    i76 = i33;
                                    i74 = i27;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i23 = i79;
                                    i76 = i33;
                                    i14 = i27;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811118 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811118;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i20 = i5;
                                i27 = i14;
                                if (i12 == 0) {
                                    iZzg = zzdu.zzh(bArr2, i79, zzdtVar5);
                                    i34 = zzdtVar5.zza;
                                    zzey zzeyVarZzq4 = zzgaVar.zzq(i20);
                                    if ((i13 & Integer.MIN_VALUE) != 0) {
                                    }
                                    i33 = i15;
                                    unsafe6.putInt(obj2, j, i34);
                                    i77 = i19 | i16;
                                    i76 = i33;
                                    i74 = i27;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i23 = i79;
                                    i14 = i27;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i811119 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i811119;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i20 = i5;
                                i27 = i14;
                                if (i12 == 0) {
                                    iZzg = zzdu.zzh(bArr2, i79, zzdtVar5);
                                    unsafe6.putInt(obj2, j, zzej.zzb(zzdtVar5.zza));
                                    i77 = i19 | i16;
                                    i74 = i27;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    i23 = i79;
                                    i14 = i27;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i8111110 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i8111110;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            case 16:
                                if (i12 == 0) {
                                    bArr2 = bArr;
                                    int iZzk5 = zzdu.zzk(bArr2, i79, zzdtVar5);
                                    i20 = i5;
                                    i27 = i14;
                                    unsafe6.putLong(obj, j, zzej.zzc(zzdtVar5.zzb));
                                    i77 = i19 | i16;
                                    iZzg = iZzk5;
                                    i74 = i27;
                                    bArr7 = bArr2;
                                    i75 = i20;
                                    i76 = i15;
                                    i73 = -1;
                                    i72 = 0;
                                    i2 = i2;
                                } else {
                                    bArr3 = bArr;
                                    i26 = i5;
                                    i23 = i79;
                                    zzdtVar5 = zzdtVar5;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i8111111 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i8111111;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                            default:
                                bArr2 = bArr;
                                i20 = i5;
                                i21 = i79;
                                i22 = i14;
                                if (i12 == 3) {
                                    Object objZzt4 = zzgaVar.zzt(obj2, i20);
                                    i76 = i15;
                                    int iZzl3 = zzdu.zzl(objZzt4, zzgaVar.zzr(i20), bArr, i21, i2, (i22 << 3) | 4, zzdtVar);
                                    zzgaVar.zzB(obj2, i20, objZzt4);
                                    int i911 = i19 | i16;
                                    unsafe6 = unsafe6;
                                    i2 = i2;
                                    i75 = i20;
                                    bArr7 = bArr2;
                                    zzdtVar5 = zzdtVar5;
                                    i78 = i78;
                                    i73 = -1;
                                    i72 = 0;
                                    i74 = i22;
                                    i77 = i911;
                                    iZzg = iZzl3;
                                } else {
                                    i14 = i22;
                                    i23 = i21;
                                    bArr3 = bArr2;
                                    i26 = i20;
                                    i76 = i15;
                                    i8 = -1;
                                    i10 = 0;
                                    i11 = i23;
                                    i9 = i26;
                                    unsafe = unsafe6;
                                    i6 = i14;
                                    i7 = i19;
                                    if (i76 == i3) {
                                    }
                                    int i8111112 = i6;
                                    iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                    bArr7 = bArr;
                                    zzdtVar5 = zzdtVar;
                                    i75 = i9;
                                    i74 = i8111112;
                                    i76 = i76;
                                    i78 = i78;
                                    i73 = i8;
                                    i72 = i10;
                                    i77 = i7;
                                    unsafe6 = unsafe;
                                }
                                break;
                        }
                    } else {
                        i78 = i78;
                        unsafe2 = unsafe6;
                        zzdtVar2 = zzdtVar5;
                        i8 = -1;
                        i10 = 0;
                        i36 = i5;
                        i7 = i77;
                        bArr4 = bArr7;
                        i37 = i79;
                        i76 = i15;
                        if (iZzn == 27) {
                            if (i12 == 2) {
                                zzezVarZzd = (zzez) unsafe2.getObject(obj2, j);
                                if (!zzezVarZzd.zzc()) {
                                    int size4 = zzezVarZzd.size();
                                    zzezVarZzd = zzezVarZzd.zzd(size4 != 0 ? size4 + size4 : 10);
                                    unsafe2.putObject(obj2, j, zzezVarZzd);
                                }
                                i75 = i36;
                                i74 = i14;
                                int iZze2 = zzdu.zze(zzgaVar.zzr(i36), i76, bArr, i37, i2, zzezVarZzd, zzdtVar);
                                unsafe6 = unsafe2;
                                zzdtVar5 = zzdtVar2;
                                iZzg = iZze2;
                                i2 = i2;
                                i78 = i78;
                                i73 = -1;
                                i72 = 0;
                                bArr7 = bArr4;
                                i77 = i7;
                            } else {
                                i6 = i14;
                                unsafe = unsafe2;
                                i11 = i37;
                                i38 = i36;
                                i9 = i38;
                                if (i76 == i3) {
                                }
                                int i8111113 = i6;
                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                bArr7 = bArr;
                                zzdtVar5 = zzdtVar;
                                i75 = i9;
                                i74 = i8111113;
                                i76 = i76;
                                i78 = i78;
                                i73 = i8;
                                i72 = i10;
                                i77 = i7;
                                unsafe6 = unsafe;
                            }
                        } else if (iZzn <= 49) {
                            i44 = i14;
                            j3 = i13;
                            unsafe5 = zzb;
                            i45 = i36;
                            zzezVarZzd2 = (zzez) unsafe5.getObject(obj2, j);
                            if (zzezVarZzd2.zzc()) {
                                int size5 = zzezVarZzd2.size();
                                zzezVarZzd2 = zzezVarZzd2.zzd(size5 != 0 ? size5 + size5 : 10);
                                unsafe5.putObject(obj2, j, zzezVarZzd2);
                            }
                            zzezVar = zzezVarZzd2;
                            switch (iZzn) {
                                case 18:
                                case 35:
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (i12 == 2) {
                                        zzekVar2 = (zzek) zzezVar;
                                        iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                        i49 = zzdtVar4.zza + iZzg;
                                        while (iZzg < i49) {
                                            zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, iZzg)));
                                            iZzg += 8;
                                        }
                                        if (iZzg != i49) {
                                            throw zzfb.zzf();
                                        }
                                    } else if (i12 == 1) {
                                        zzekVar = (zzek) zzezVar;
                                        zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, i46)));
                                        i48 = i46 + 8;
                                        while (i48 < i2) {
                                            iZzh4 = zzdu.zzh(bArr6, i48, zzdtVar4);
                                            if (i76 == zzdtVar4.zza) {
                                                zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr6, iZzh4)));
                                                i48 = iZzh4 + 8;
                                            } else {
                                                iZzg = i48;
                                            }
                                        }
                                        iZzg = i48;
                                    } else {
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 19:
                                case 36:
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (i12 == 2) {
                                        zzerVar2 = (zzer) zzezVar;
                                        iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                        i50 = zzdtVar4.zza + iZzg;
                                        while (iZzg < i50) {
                                            zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, iZzg)));
                                            iZzg += 4;
                                        }
                                        if (iZzg != i50) {
                                            throw zzfb.zzf();
                                        }
                                    } else if (i12 == 5) {
                                        zzerVar = (zzer) zzezVar;
                                        zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, i46)));
                                        i48 = i46 + 4;
                                        while (i48 < i2) {
                                            iZzh5 = zzdu.zzh(bArr6, i48, zzdtVar4);
                                            if (i76 == zzdtVar4.zza) {
                                                zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr6, iZzh5)));
                                                i48 = iZzh5 + 4;
                                            } else {
                                                iZzg = i48;
                                            }
                                        }
                                        iZzg = i48;
                                    } else {
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 20:
                                case 21:
                                case 37:
                                case 38:
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (i12 == 2) {
                                        zzfmVar2 = (zzfm) zzezVar;
                                        iZzg = zzdu.zzh(bArr6, i46, zzdtVar4);
                                        i51 = zzdtVar4.zza + iZzg;
                                        while (iZzg < i51) {
                                            iZzg = zzdu.zzk(bArr6, iZzg, zzdtVar4);
                                            zzfmVar2.zze(zzdtVar4.zzb);
                                        }
                                        if (iZzg != i51) {
                                            throw zzfb.zzf();
                                        }
                                    } else if (i12 == 0) {
                                        zzfmVar = (zzfm) zzezVar;
                                        iZzg = zzdu.zzk(bArr6, i46, zzdtVar4);
                                        zzfmVar.zze(zzdtVar4.zzb);
                                        while (iZzg < i2) {
                                            iZzh6 = zzdu.zzh(bArr6, iZzg, zzdtVar4);
                                            if (i76 == zzdtVar4.zza) {
                                                iZzg = zzdu.zzk(bArr6, iZzh6, zzdtVar4);
                                                zzfmVar.zze(zzdtVar4.zzb);
                                            }
                                        }
                                    } else {
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 22:
                                case 29:
                                case 39:
                                case 43:
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    c = CharCompanionObject.MAX_VALUE;
                                    if (i12 == 2) {
                                        iZzg = zzdu.zzf(bArr4, i46, zzezVar, zzdtVar2);
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                    } else if (i12 == 0) {
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = zzdu.zzj(i76, bArr, i46, i2, zzezVar, zzdtVar);
                                    } else {
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 23:
                                case 32:
                                case 40:
                                case 46:
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    c = CharCompanionObject.MAX_VALUE;
                                    if (i12 == 2) {
                                        if (i12 == 1) {
                                            zzfmVar3 = (zzfm) zzezVar;
                                            zzfmVar3.zze(zzdu.zzn(bArr4, i46));
                                            iZzg = i46 + 8;
                                            while (iZzg < i2) {
                                                iZzh7 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    zzfmVar3.zze(zzdu.zzn(bArr4, iZzh7));
                                                    iZzg = iZzh7 + 8;
                                                }
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        zzfmVar4 = (zzfm) zzezVar;
                                        iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                        i52 = zzdtVar2.zza + iZzg;
                                        while (iZzg < i52) {
                                            zzfmVar4.zze(zzdu.zzn(bArr4, iZzg));
                                            iZzg += 8;
                                        }
                                        if (iZzg != i52) {
                                            throw zzfb.zzf();
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 24:
                                case 31:
                                case 41:
                                case 45:
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    c = CharCompanionObject.MAX_VALUE;
                                    if (i12 == 2) {
                                        if (i12 == 5) {
                                            zzewVar = (zzew) zzezVar;
                                            zzewVar.zze(zzdu.zzb(bArr4, i46));
                                            iZzg = i46 + 4;
                                            while (iZzg < i2) {
                                                iZzh8 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    zzewVar.zze(zzdu.zzb(bArr4, iZzh8));
                                                    iZzg = iZzh8 + 4;
                                                }
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        zzewVar2 = (zzew) zzezVar;
                                        iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                        i53 = zzdtVar2.zza + iZzg;
                                        while (iZzg < i53) {
                                            zzewVar2.zze(zzdu.zzb(bArr4, iZzg));
                                            iZzg += 4;
                                        }
                                        if (iZzg != i53) {
                                            throw zzfb.zzf();
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 25:
                                case 42:
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    c = CharCompanionObject.MAX_VALUE;
                                    if (i12 == 2) {
                                        if (i12 == 0) {
                                            zzdvVar = (zzdv) zzezVar;
                                            iZzg = zzdu.zzk(bArr4, i46, zzdtVar2);
                                            if (zzdtVar2.zzb != 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            zzdvVar.zze(z3);
                                            while (iZzg < i2) {
                                                iZzh9 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    iZzg = zzdu.zzk(bArr4, iZzh9, zzdtVar2);
                                                    if (zzdtVar2.zzb != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    zzdvVar.zze(z4);
                                                }
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        zzdvVar2 = (zzdv) zzezVar;
                                        iZzg = zzdu.zzh(bArr4, i46, zzdtVar2);
                                        i54 = zzdtVar2.zza + iZzg;
                                        while (iZzg < i54) {
                                            iZzg = zzdu.zzk(bArr4, iZzg, zzdtVar2);
                                            if (zzdtVar2.zzb != 0) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            zzdvVar2.zze(z5);
                                        }
                                        if (iZzg != i54) {
                                            throw zzfb.zzf();
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 26:
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    c = CharCompanionObject.MAX_VALUE;
                                    if (i12 == 2) {
                                        if ((536870912 & j3) == 0) {
                                            iZzh10 = zzdu.zzh(bArr4, i46, zzdtVar2);
                                            i59 = zzdtVar2.zza;
                                            if (i59 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i59 == 0) {
                                                zzezVar.add("");
                                            } else {
                                                zzezVar.add(new String(bArr4, iZzh10, i59, zzfa.zzb));
                                                iZzh10 += i59;
                                            }
                                            while (iZzh10 < i2) {
                                                iZzh12 = zzdu.zzh(bArr4, iZzh10, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    iZzh10 = zzdu.zzh(bArr4, iZzh12, zzdtVar2);
                                                    i60 = zzdtVar2.zza;
                                                    if (i60 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i60 == 0) {
                                                        zzezVar.add("");
                                                    } else {
                                                        zzezVar.add(new String(bArr4, iZzh10, i60, zzfa.zzb));
                                                        iZzh10 += i60;
                                                    }
                                                }
                                            }
                                        } else {
                                            iZzh10 = zzdu.zzh(bArr4, i46, zzdtVar2);
                                            i55 = zzdtVar2.zza;
                                            if (i55 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i55 == 0) {
                                                zzezVar.add("");
                                            } else {
                                                i56 = iZzh10 + i55;
                                                if (zzhn.zzc(bArr4, iZzh10, i56)) {
                                                    throw zzfb.zzb();
                                                }
                                                zzezVar.add(new String(bArr4, iZzh10, i55, zzfa.zzb));
                                                iZzh10 = i56;
                                            }
                                            while (iZzh10 < i2) {
                                                iZzh11 = zzdu.zzh(bArr4, iZzh10, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    iZzh10 = zzdu.zzh(bArr4, iZzh11, zzdtVar2);
                                                    i57 = zzdtVar2.zza;
                                                    if (i57 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i57 == 0) {
                                                        zzezVar.add("");
                                                    } else {
                                                        i58 = iZzh10 + i57;
                                                        if (zzhn.zzc(bArr4, iZzh10, i58)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        zzezVar.add(new String(bArr4, iZzh10, i57, zzfa.zzb));
                                                        iZzh10 = i58;
                                                    }
                                                }
                                            }
                                        }
                                        iZzg = iZzh10;
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    iZzg = i46;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 27:
                                    i76 = i76;
                                    if (i12 == 2) {
                                        zzgaVar = this;
                                        i46 = i37;
                                        unsafe = unsafe2;
                                        i9 = i45;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i47 = i44;
                                        iZzg = zzdu.zze(zzgaVar.zzr(i45), i76, bArr, i37, i2, zzezVar, zzdtVar);
                                    } else {
                                        i46 = i37;
                                        unsafe = unsafe2;
                                        zzgaVar = this;
                                        bArr6 = bArr4;
                                        i9 = i45;
                                        zzdtVar4 = zzdtVar2;
                                        i47 = i44;
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 28:
                                    i76 = i76;
                                    bArr4 = bArr4;
                                    zzdtVar2 = zzdtVar2;
                                    i61 = i37;
                                    i62 = i44;
                                    i45 = i45;
                                    if (i12 == 2) {
                                        iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                        i63 = zzdtVar2.zza;
                                        if (i63 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i63 <= bArr4.length - iZzg) {
                                            throw zzfb.zzf();
                                        }
                                        if (i63 == 0) {
                                            zzezVar.add(zzef.zzb);
                                        } else {
                                            zzezVar.add(zzef.zzk(bArr4, iZzg, i63));
                                            iZzg += i63;
                                        }
                                        while (iZzg < i2) {
                                            iZzh13 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                            if (i76 == zzdtVar2.zza) {
                                                bArr6 = bArr4;
                                                i9 = i45;
                                                i46 = i61;
                                                unsafe = unsafe2;
                                                zzdtVar4 = zzdtVar2;
                                                i47 = i62;
                                                zzgaVar = this;
                                                if (iZzg != i46) {
                                                    i76 = i76;
                                                    obj2 = obj;
                                                    i74 = i47;
                                                    i75 = i9;
                                                    i76 = i76;
                                                    zzdtVar5 = zzdtVar4;
                                                    i2 = i2;
                                                    i78 = i78;
                                                    i73 = -1;
                                                    i77 = i7;
                                                    unsafe6 = unsafe;
                                                    bArr7 = bArr6;
                                                    i72 = 0;
                                                } else {
                                                    i76 = i76;
                                                    obj2 = obj;
                                                    i11 = iZzg;
                                                    i6 = i47;
                                                    i76 = i76;
                                                }
                                                break;
                                            } else {
                                                iZzg = zzdu.zzh(bArr4, iZzh13, zzdtVar2);
                                                i64 = zzdtVar2.zza;
                                                if (i64 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i64 <= bArr4.length - iZzg) {
                                                    throw zzfb.zzf();
                                                }
                                                if (i64 == 0) {
                                                    zzezVar.add(zzef.zzb);
                                                } else {
                                                    zzezVar.add(zzef.zzk(bArr4, iZzg, i64));
                                                    iZzg += i64;
                                                }
                                            }
                                        }
                                        bArr6 = bArr4;
                                        i9 = i45;
                                        i46 = i61;
                                        unsafe = unsafe2;
                                        zzdtVar4 = zzdtVar2;
                                        i47 = i62;
                                        zzgaVar = this;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        bArr6 = bArr4;
                                        i9 = i45;
                                        i46 = i61;
                                        unsafe = unsafe2;
                                        zzdtVar4 = zzdtVar2;
                                        i47 = i62;
                                        zzgaVar = this;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    }
                                    break;
                                case 30:
                                case 44:
                                    i61 = i37;
                                    if (i12 == 2) {
                                        iZzj = zzdu.zzf(bArr4, i61, zzezVar, zzdtVar2);
                                    } else if (i12 == 0) {
                                        zzgaVar = this;
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i61;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        iZzj = zzdu.zzj(i76, bArr, i61, i2, zzezVar, zzdtVar);
                                    }
                                    zzeyVarZzq2 = zzgaVar.zzq(i45);
                                    zzgzVar = zzgaVar.zzl;
                                    int i912 = zzgk.zza;
                                    if (zzeyVarZzq2 != null) {
                                        i65 = iZzj;
                                        i62 = i44;
                                    } else if (zzezVar instanceof RandomAccess) {
                                        size = zzezVar.size();
                                        objZzc2 = null;
                                        i66 = 0;
                                        i67 = 0;
                                        while (i66 < size) {
                                            int i913 = iZzj;
                                            iIntValue2 = ((Integer) zzezVar.get(i66)).intValue();
                                            if (zzeyVarZzq2.zza()) {
                                                if (i66 != i67) {
                                                    zzezVar.set(i67, Integer.valueOf(iIntValue2));
                                                }
                                                i67++;
                                                i68 = i44;
                                            } else {
                                                i68 = i44;
                                                objZzc2 = zzgk.zzc(obj2, i68, iIntValue2, objZzc2, zzgzVar);
                                            }
                                            i66++;
                                            iZzj = i913;
                                            i44 = i68;
                                        }
                                        i65 = iZzj;
                                        i62 = i44;
                                        if (i67 != size) {
                                            zzezVar.subList(i67, size).clear();
                                        }
                                    } else {
                                        i65 = iZzj;
                                        i62 = i44;
                                        it = zzezVar.iterator();
                                        objZzc = null;
                                        while (it.hasNext()) {
                                            iIntValue = ((Integer) it.next()).intValue();
                                            if (!zzeyVarZzq2.zza()) {
                                                objZzc = zzgk.zzc(obj2, i62, iIntValue, objZzc, zzgzVar);
                                                it.remove();
                                            }
                                        }
                                    }
                                    iZzg = i65;
                                    bArr6 = bArr4;
                                    i9 = i45;
                                    i46 = i61;
                                    unsafe = unsafe2;
                                    zzdtVar4 = zzdtVar2;
                                    i47 = i62;
                                    zzgaVar = this;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 33:
                                case 47:
                                    i61 = i37;
                                    if (i12 == 2) {
                                        if (i12 == 0) {
                                            zzewVar3 = (zzew) zzezVar;
                                            iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                            zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                            while (iZzg < i2) {
                                                iZzh14 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    iZzg = zzdu.zzh(bArr4, iZzh14, zzdtVar2);
                                                    zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                }
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i61;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        zzewVar4 = (zzew) zzezVar;
                                        iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                        i69 = zzdtVar2.zza + iZzg;
                                        while (iZzg < i69) {
                                            iZzg = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                            zzewVar4.zze(zzej.zzb(zzdtVar2.zza));
                                        }
                                        if (iZzg != i69) {
                                            throw zzfb.zzf();
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i61;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                case 34:
                                case 48:
                                    if (i12 == 2) {
                                        i61 = i37;
                                        if (i12 == 0) {
                                            zzfmVar5 = (zzfm) zzezVar;
                                            iZzg = zzdu.zzk(bArr4, i61, zzdtVar2);
                                            zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                            while (iZzg < i2) {
                                                iZzh15 = zzdu.zzh(bArr4, iZzg, zzdtVar2);
                                                if (i76 == zzdtVar2.zza) {
                                                    iZzg = zzdu.zzk(bArr4, iZzh15, zzdtVar2);
                                                    zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                }
                                            }
                                        }
                                        i76 = i76;
                                        bArr6 = bArr4;
                                        zzdtVar4 = zzdtVar2;
                                        i46 = i61;
                                        i47 = i44;
                                        i9 = i45;
                                        unsafe = unsafe2;
                                        iZzg = i46;
                                        if (iZzg != i46) {
                                            i76 = i76;
                                            obj2 = obj;
                                            i74 = i47;
                                            i75 = i9;
                                            i76 = i76;
                                            zzdtVar5 = zzdtVar4;
                                            i2 = i2;
                                            i78 = i78;
                                            i73 = -1;
                                            i77 = i7;
                                            unsafe6 = unsafe;
                                            bArr7 = bArr6;
                                            i72 = 0;
                                        } else {
                                            i76 = i76;
                                            obj2 = obj;
                                            i11 = iZzg;
                                            i6 = i47;
                                            i76 = i76;
                                        }
                                    } else {
                                        zzfmVar6 = (zzfm) zzezVar;
                                        i61 = i37;
                                        iZzg = zzdu.zzh(bArr4, i61, zzdtVar2);
                                        i70 = zzdtVar2.zza + iZzg;
                                        while (iZzg < i70) {
                                            iZzg = zzdu.zzk(bArr4, iZzg, zzdtVar2);
                                            zzfmVar6.zze(zzej.zzc(zzdtVar2.zzb));
                                        }
                                        if (iZzg != i70) {
                                            throw zzfb.zzf();
                                        }
                                    }
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i61;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                                default:
                                    i76 = i76;
                                    bArr6 = bArr4;
                                    zzdtVar4 = zzdtVar2;
                                    i46 = i37;
                                    i47 = i44;
                                    i9 = i45;
                                    unsafe = unsafe2;
                                    if (i12 == 3) {
                                        zzgiVarZzr = zzgaVar.zzr(i9);
                                        i71 = (i76 & (-8)) | 4;
                                        iZzg = zzdu.zzc(zzgiVarZzr, bArr, i46, i2, i71, zzdtVar);
                                        zzezVar.add(zzdtVar4.zzc);
                                        while (iZzg < i2) {
                                            iZzh16 = zzdu.zzh(bArr6, iZzg, zzdtVar4);
                                            if (i76 == zzdtVar4.zza) {
                                                iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzh16, i2, i71, zzdtVar);
                                                zzezVar.add(zzdtVar4.zzc);
                                            }
                                        }
                                    } else {
                                        iZzg = i46;
                                    }
                                    if (iZzg != i46) {
                                        i76 = i76;
                                        obj2 = obj;
                                        i74 = i47;
                                        i75 = i9;
                                        i76 = i76;
                                        zzdtVar5 = zzdtVar4;
                                        i2 = i2;
                                        i78 = i78;
                                        i73 = -1;
                                        i77 = i7;
                                        unsafe6 = unsafe;
                                        bArr7 = bArr6;
                                        i72 = 0;
                                    } else {
                                        i76 = i76;
                                        obj2 = obj;
                                        i11 = iZzg;
                                        i6 = i47;
                                        i76 = i76;
                                    }
                                    break;
                            }
                        } else {
                            unsafe = unsafe2;
                            i38 = i36;
                            i6 = i14;
                            bArr5 = bArr4;
                            zzdtVar3 = zzdtVar2;
                            if (iZzn == 50) {
                                obj2 = obj;
                                unsafe3 = zzb;
                                j2 = iArr[i38 + 2] & 1048575;
                                switch (iZzn) {
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 1) {
                                            unsafe3.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr5, i39))));
                                            iZzg = i39 + 8;
                                            unsafe3.putInt(obj2, j2, i6);
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111114 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111114;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 5) {
                                            unsafe3.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr5, i39))));
                                            iZzg = i39 + 4;
                                            unsafe3.putInt(obj2, j2, i6);
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111115 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111115;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 53:
                                    case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 0) {
                                            iZzk = zzdu.zzk(bArr5, i39, zzdtVar3);
                                            unsafe3.putObject(obj2, j, Long.valueOf(zzdtVar3.zzb));
                                            unsafe3.putInt(obj2, j2, i6);
                                            iZzg = iZzk;
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111116 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111116;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 55:
                                    case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 0) {
                                            iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                            unsafe3.putObject(obj2, j, Integer.valueOf(zzdtVar3.zza));
                                            unsafe3.putInt(obj2, j2, i6);
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111117 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111117;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 56:
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 1) {
                                            unsafe3.putObject(obj2, j, Long.valueOf(zzdu.zzn(bArr5, i39)));
                                            iZzg = i39 + 8;
                                            unsafe3.putInt(obj2, j2, i6);
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111118 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111118;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 57:
                                    case 64:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 5) {
                                            unsafe3.putObject(obj2, j, Integer.valueOf(zzdu.zzb(bArr5, i39)));
                                            iZzg = i39 + 4;
                                            unsafe3.putInt(obj2, j2, i6);
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i8111119 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i8111119;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 0) {
                                            iZzk = zzdu.zzk(bArr5, i39, zzdtVar3);
                                            if (zzdtVar3.zzb != 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            unsafe3.putObject(obj2, j, Boolean.valueOf(z2));
                                            unsafe3.putInt(obj2, j2, i6);
                                            iZzg = iZzk;
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111110 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111110;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 59:
                                        i39 = i37;
                                        i40 = i38;
                                        if (i12 == 2) {
                                            iZzh3 = zzdu.zzh(bArr5, i39, zzdtVar3);
                                            i41 = zzdtVar3.zza;
                                            if (i41 == 0) {
                                                unsafe3.putObject(obj2, j, "");
                                            } else {
                                                if ((i13 & 536870912) == 0) {
                                                }
                                                unsafe3.putObject(obj2, j, new String(bArr5, iZzh3, i41, zzfa.zzb));
                                                iZzh3 += i41;
                                            }
                                            unsafe3.putInt(obj2, j2, i6);
                                            iZzg = iZzh3;
                                        } else {
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111111 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111111;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 60:
                                        i39 = i37;
                                        i42 = i38;
                                        if (i12 == 2) {
                                            Object objZzu3 = zzgaVar.zzu(obj2, i6, i42);
                                            iZzg = zzdu.zzm(objZzu3, zzgaVar.zzr(i42), bArr, i39, i2, zzdtVar);
                                            zzgaVar.zzC(obj2, i6, i42, objZzu3);
                                            bArr5 = bArr;
                                            zzdtVar3 = zzdtVar;
                                            i40 = i42;
                                        } else {
                                            bArr5 = bArr;
                                            zzdtVar3 = zzdtVar;
                                            i40 = i42;
                                            iZzg = i39;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111112 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111112;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                        i39 = i37;
                                        i42 = i38;
                                        if (i12 == 2) {
                                            iZzg = zzdu.zza(bArr5, i39, zzdtVar3);
                                            unsafe3.putObject(obj2, j, zzdtVar3.zzc);
                                            unsafe3.putInt(obj2, j2, i6);
                                            i40 = i42;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81111113 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81111113;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                        }
                                        i40 = i42;
                                        iZzg = i39;
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111114 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111114;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 63:
                                        i39 = i37;
                                        i42 = i38;
                                        if (i12 == 0) {
                                            iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                            i43 = zzdtVar3.zza;
                                            zzeyVarZzq = zzgaVar.zzq(i42);
                                            if (zzeyVarZzq != null) {
                                                unsafe3.putObject(obj2, j, Integer.valueOf(i43));
                                                unsafe3.putInt(obj2, j2, i6);
                                            } else {
                                                unsafe3.putObject(obj2, j, Integer.valueOf(i43));
                                                unsafe3.putInt(obj2, j2, i6);
                                            }
                                            i40 = i42;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81111115 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81111115;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                        }
                                        i40 = i42;
                                        iZzg = i39;
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111116 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111116;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 66:
                                        i39 = i37;
                                        i42 = i38;
                                        if (i12 == 0) {
                                            iZzg = zzdu.zzh(bArr5, i39, zzdtVar3);
                                            unsafe3.putObject(obj2, j, Integer.valueOf(zzej.zzb(zzdtVar3.zza)));
                                            unsafe3.putInt(obj2, j2, i6);
                                            i40 = i42;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81111117 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81111117;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                        }
                                        i40 = i42;
                                        iZzg = i39;
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i81111118 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i81111118;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 67:
                                        i39 = i37;
                                        i42 = i38;
                                        if (i12 == 0) {
                                            iZzg = zzdu.zzk(bArr5, i39, zzdtVar3);
                                            unsafe3.putObject(obj2, j, Long.valueOf(zzej.zzc(zzdtVar3.zzb)));
                                            unsafe3.putInt(obj2, j2, i6);
                                            i40 = i42;
                                            if (iZzg != i39) {
                                                i6 = i6;
                                                i76 = i76;
                                                i74 = i6;
                                                zzdtVar5 = zzdtVar3;
                                                bArr7 = bArr5;
                                                i78 = i78;
                                                i73 = -1;
                                                i72 = 0;
                                                i77 = i7;
                                                i75 = i40;
                                            } else {
                                                i6 = i6;
                                                i76 = i76;
                                                i11 = iZzg;
                                                i9 = i40;
                                                if (i76 == i3) {
                                                }
                                                int i81111119 = i6;
                                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                                bArr7 = bArr;
                                                zzdtVar5 = zzdtVar;
                                                i75 = i9;
                                                i74 = i81111119;
                                                i76 = i76;
                                                i78 = i78;
                                                i73 = i8;
                                                i72 = i10;
                                                i77 = i7;
                                            }
                                        }
                                        i40 = i42;
                                        iZzg = i39;
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i811111110 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i811111110;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                    case 68:
                                        if (i12 == 3) {
                                            Object objZzu4 = zzgaVar.zzu(obj2, i6, i38);
                                            int iZzl4 = zzdu.zzl(objZzu4, zzgaVar.zzr(i38), bArr, i37, i2, (i76 & (-8)) | 4, zzdtVar);
                                            zzgaVar.zzC(obj2, i6, i38, objZzu4);
                                            i40 = i38;
                                            iZzg = iZzl4;
                                            i39 = i37;
                                        }
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i811111111 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i811111111;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                            break;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                            break;
                                        }
                                    default:
                                        i39 = i37;
                                        i40 = i38;
                                        iZzg = i39;
                                        if (iZzg != i39) {
                                            i6 = i6;
                                            i76 = i76;
                                            i74 = i6;
                                            zzdtVar5 = zzdtVar3;
                                            bArr7 = bArr5;
                                            i78 = i78;
                                            i73 = -1;
                                            i72 = 0;
                                            i77 = i7;
                                            i75 = i40;
                                        } else {
                                            i6 = i6;
                                            i76 = i76;
                                            i11 = iZzg;
                                            i9 = i40;
                                            if (i76 == i3) {
                                            }
                                            int i811111112 = i6;
                                            iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                            bArr7 = bArr;
                                            zzdtVar5 = zzdtVar;
                                            i75 = i9;
                                            i74 = i811111112;
                                            i76 = i76;
                                            i78 = i78;
                                            i73 = i8;
                                            i72 = i10;
                                            i77 = i7;
                                        }
                                        break;
                                }
                            } else {
                                if (i12 == 2) {
                                    unsafe4 = zzb;
                                    Object objZzs2 = zzgaVar.zzs(i38);
                                    object = unsafe4.getObject(obj, j);
                                    if (!((zzfr) object).zze()) {
                                        zzfr zzfrVarZzb2 = zzfr.zza().zzb();
                                        zzfs.zza(zzfrVarZzb2, object);
                                        unsafe4.putObject(obj, j, zzfrVarZzb2);
                                    }
                                    throw null;
                                }
                                i11 = i37;
                                obj2 = obj;
                                i9 = i38;
                                if (i76 == i3) {
                                }
                                int i811111113 = i6;
                                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                                bArr7 = bArr;
                                zzdtVar5 = zzdtVar;
                                i75 = i9;
                                i74 = i811111113;
                                i76 = i76;
                                i78 = i78;
                                i73 = i8;
                                i72 = i10;
                                i77 = i7;
                            }
                            unsafe6 = unsafe;
                        }
                    }
                }
                if (i76 == i3) {
                }
                int i811111114 = i6;
                iZzg = zzdu.zzg(i76, bArr, i11, i2, zzc(obj), zzdtVar);
                bArr7 = bArr;
                zzdtVar5 = zzdtVar;
                i75 = i9;
                i74 = i811111114;
                i76 = i76;
                i78 = i78;
                i73 = i8;
                i72 = i10;
                i77 = i7;
                unsafe6 = unsafe;
            } else {
                i3 = i3;
                unsafe = unsafe6;
            }
        }
        if (i78 != 1048575) {
            unsafe.putInt(obj2, i78, i77);
        }
        for (int i100 = zzgaVar.zzi; i100 < zzgaVar.zzj; i100++) {
            int i101 = zzgaVar.zzh[i100];
            int i102 = zzgaVar.zzc[i101];
            Object objZzf = zzhj.zzf(obj2, zzgaVar.zzo(i101) & 1048575);
            if (objZzf != null && zzgaVar.zzq(i101) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iZzg != i2) {
                throw zzfb.zzd();
            }
        } else if (iZzg > i2 || i76 != i3) {
            throw zzfb.zzd();
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(Integer.MAX_VALUE);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzo = zzo(i);
                int i2 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j = i2;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 17:
                                if (zzE(obj, i)) {
                                    zzr(i).zze(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                this.zzk.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzI(obj, this.zzc[i], i)) {
                        zzr(i).zze(zzb.getObject(obj, j));
                    }
                } else if (zzE(obj, i)) {
                    zzr(i).zze(zzb.getObject(obj, j));
                }
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzo = zzo(i);
            int i2 = this.zzc[i];
            long j = 1048575 & iZzo;
            switch (zzn(iZzo)) {
                case 0:
                    if (zzE(obj2, i)) {
                        zzhj.zzl(obj, j, zzhj.zza(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 1:
                    if (zzE(obj2, i)) {
                        zzhj.zzm(obj, j, zzhj.zzb(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 2:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 3:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 4:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 5:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 6:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 7:
                    if (zzE(obj2, i)) {
                        zzhj.zzk(obj, j, zzhj.zzt(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 8:
                    if (zzE(obj2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 9:
                    zzx(obj, obj2, i);
                    break;
                case 10:
                    if (zzE(obj2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 11:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 12:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 13:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 14:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 15:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 16:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 17:
                    zzx(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    this.zzk.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzgk.zza;
                    zzhj.zzp(obj, j, zzfs.zza(zzhj.zzf(obj, j), zzhj.zzf(obj2, j)));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                case 53:
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                case 55:
                case 56:
                case 57:
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                case 59:
                    if (zzI(obj2, i2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzA(obj, i2, i);
                    }
                    break;
                case 60:
                    zzy(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzI(obj2, i2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzA(obj, i2, i);
                    }
                    break;
                case 68:
                    zzy(obj, obj2, i);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i, i2, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzf;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzo = zzo(i);
            long j = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i) || Double.doubleToLongBits(zzhj.zza(obj, j)) != Double.doubleToLongBits(zzhj.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i) || Float.floatToIntBits(zzhj.zzb(obj, j)) != Float.floatToIntBits(zzhj.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i) || zzhj.zzt(obj, j) != zzhj.zzt(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j));
                    break;
                case 50:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                case 53:
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                case 55:
                case 56:
                case 57:
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                case 59:
                case 60:
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZzl = zzl(i) & 1048575;
                    if (zzhj.zzc(obj, jZzl) != zzhj.zzc(obj2, jZzl) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[LOOP:1: B:45:0x00af->B:50:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i;
        int i2;
        List list;
        zzgi zzgiVarZzr;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzi) {
            int i7 = this.zzh[i5];
            int i8 = this.zzc[i7];
            int iZzo = zzo(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzo) != 0 && !zzF(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzF(obj, i7, i, i2, i11) && !zzG(obj, iZzo, zzr(i7))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgiVarZzr = zzr(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzgiVarZzr.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzI(obj, i8, i7) && !zzG(obj, iZzo, zzr(i7))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzgiVarZzr = zzr(i7);
                    while (i3 < list.size()) {
                        if (!zzgiVarZzr.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn == 50 && !((zzfr) zzhj.zzf(obj, iZzo & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return true;
    }
}
