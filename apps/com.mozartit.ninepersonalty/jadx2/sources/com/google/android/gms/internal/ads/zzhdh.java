package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhdh<T> implements zzhdz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhfa.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhde zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhcs zzm;
    private final zzheq zzn;
    private final zzhaz zzo;
    private final zzhdk zzp;
    private final zzhcz zzq;

    private zzhdh(int[] iArr, Object[] objArr, int i, int i2, zzhde zzhdeVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzhdk zzhdkVar, zzhcs zzhcsVar, zzheq zzheqVar, zzhaz zzhazVar, zzhcz zzhczVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzhdeVar instanceof zzhbo;
        boolean z2 = false;
        if (zzhazVar != null && zzhazVar.zzj(zzhdeVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzp = zzhdkVar;
        this.zzm = zzhcsVar;
        this.zzn = zzheqVar;
        this.zzo = zzhazVar;
        this.zzg = zzhdeVar;
        this.zzq = zzhczVar;
    }

    private final Object zzA(Object obj, int i) {
        zzhdz zzhdzVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzhdzVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhdzVarZzx.zze();
        if (object != null) {
            zzhdzVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzhdz zzhdzVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzhdzVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhdzVarZzx.zze();
        if (object != null) {
            zzhdzVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzhdz zzhdzVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object objZze = zzhdzVarZzx.zze();
                    zzhdzVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhdzVarZzx.zze();
                zzhdzVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhdzVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzhdz zzhdzVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzhdzVarZzx.zze();
                    zzhdzVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhdzVarZzx.zze();
                zzhdzVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhdzVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzhdr zzhdrVar) throws IOException {
        long j = i & 1048575;
        if (zzM(i)) {
            zzhfa.zzv(obj, j, zzhdrVar.zzu());
        } else if (this.zzi) {
            zzhfa.zzv(obj, j, zzhdrVar.zzt());
        } else {
            zzhfa.zzv(obj, j, zzhdrVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzhfa.zzt(obj, j, (1 << (iZzr >>> 20)) | zzhfa.zzd(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzhfa.zzt(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzhfa.zzd(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i);
        long j2 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzhfa.zzb(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhfa.zzc(obj, j2)) != 0;
            case 2:
                return zzhfa.zzf(obj, j2) != 0;
            case 3:
                return zzhfa.zzf(obj, j2) != 0;
            case 4:
                return zzhfa.zzd(obj, j2) != 0;
            case 5:
                return zzhfa.zzf(obj, j2) != 0;
            case 6:
                return zzhfa.zzd(obj, j2) != 0;
            case 7:
                return zzhfa.zzz(obj, j2);
            case 8:
                Object objZzh = zzhfa.zzh(obj, j2);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzhac) {
                    return !zzhac.zzb.equals(objZzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhfa.zzh(obj, j2) != null;
            case 10:
                return !zzhac.zzb.equals(zzhfa.zzh(obj, j2));
            case 11:
                return zzhfa.zzd(obj, j2) != 0;
            case 12:
                return zzhfa.zzd(obj, j2) != 0;
            case 13:
                return zzhfa.zzd(obj, j2) != 0;
            case 14:
                return zzhfa.zzf(obj, j2) != 0;
            case 15:
                return zzhfa.zzd(obj, j2) != 0;
            case 16:
                return zzhfa.zzf(obj, j2) != 0;
            case 17:
                return zzhfa.zzh(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzhdz zzhdzVar) {
        return zzhdzVar.zzl(zzhfa.zzh(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzhbo) {
            return ((zzhbo) obj).zzce();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzhfa.zzd(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzhfa.zzh(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzhfi zzhfiVar) throws IOException {
        if (obj instanceof String) {
            zzhfiVar.zzG(i, (String) obj);
        } else {
            zzhfiVar.zzd(i, (zzhac) obj);
        }
    }

    static zzher zzd(Object obj) {
        zzhbo zzhboVar = (zzhbo) obj;
        zzher zzherVar = zzhboVar.zzt;
        if (zzherVar != zzher.zzc()) {
            return zzherVar;
        }
        zzher zzherVarZzf = zzher.zzf();
        zzhboVar.zzt = zzherVarZzf;
        return zzherVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0264  */
    /* JADX WARN: Code duplicated, block: B:126:0x0267  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0281  */
    static zzhdh zzm(Class cls, zzhdb zzhdbVar, zzhdk zzhdkVar, zzhcs zzhcsVar, zzheq zzheqVar, zzhaz zzhazVar, zzhcz zzhczVar) {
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
        int iObjectFieldOffset;
        int i17;
        int i18;
        int iObjectFieldOffset2;
        Field fieldZzC;
        char cCharAt9;
        int i19;
        int i20;
        int i21;
        int i22;
        Object obj;
        Field fieldZzC2;
        int i23;
        Object obj2;
        Field fieldZzC3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        if (!(zzhdbVar instanceof zzhdq)) {
            throw null;
        }
        zzhdq zzhdqVar = (zzhdq) zzhdbVar;
        String strZzd = zzhdqVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i30 = iCharAt3 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt3 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i5 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt4 = strZzd.charAt(i29);
            if (iCharAt4 >= 55296) {
                int i33 = iCharAt4 & 8191;
                int i34 = 13;
                while (true) {
                    i14 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i14;
                }
                iCharAt4 = i33 | (cCharAt8 << i34);
                i32 = i14;
            }
            int i35 = i32 + 1;
            int iCharAt5 = strZzd.charAt(i32);
            if (iCharAt5 >= 55296) {
                int i36 = iCharAt5 & 8191;
                int i37 = 13;
                while (true) {
                    i13 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i13;
                }
                iCharAt5 = i36 | (cCharAt7 << i37);
                i35 = i13;
            }
            int i38 = i35 + 1;
            int iCharAt6 = strZzd.charAt(i35);
            if (iCharAt6 >= 55296) {
                int i39 = iCharAt6 & 8191;
                int i40 = 13;
                while (true) {
                    i12 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i12;
                }
                iCharAt6 = i39 | (cCharAt6 << i40);
                i38 = i12;
            }
            int i41 = i38 + 1;
            int iCharAt7 = strZzd.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i11 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i11;
                }
                iCharAt7 = i42 | (cCharAt5 << i43);
                i41 = i11;
            }
            int i44 = i41 + 1;
            iCharAt = strZzd.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i10 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i10;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i10;
            }
            int i47 = i44 + 1;
            iCharAt2 = strZzd.charAt(i44);
            if (iCharAt2 >= 55296) {
                int i48 = iCharAt2 & 8191;
                int i49 = 13;
                while (true) {
                    i9 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i9;
                }
                iCharAt2 = i48 | (cCharAt3 << i49);
                i47 = i9;
            }
            int i50 = i47 + 1;
            int iCharAt8 = strZzd.charAt(i47);
            if (iCharAt8 >= 55296) {
                int i51 = iCharAt8 & 8191;
                int i52 = 13;
                while (true) {
                    i8 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i8;
                }
                iCharAt8 = i51 | (cCharAt2 << i52);
                i50 = i8;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strZzd.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i7 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i7;
                }
                iCharAt9 = i54 | (cCharAt << i55);
                i53 = i7;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i3 = iCharAt6;
            i4 = iCharAt9;
            i5 = iCharAt4;
            i6 = iCharAt7;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzhdqVar.zze();
        Class<?> cls2 = zzhdqVar.zza().getClass();
        int i56 = i4 + iCharAt2;
        int i57 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i57];
        int i58 = i4;
        int i59 = i56;
        int i60 = 0;
        int i61 = 0;
        while (i29 < length) {
            int i62 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            if (iCharAt10 >= c) {
                int i63 = iCharAt10 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i26 = i64 + 1;
                    cCharAt12 = strZzd.charAt(i64);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i63 |= (cCharAt12 & 8191) << i65;
                    i65 += 13;
                    i64 = i26;
                }
                iCharAt10 = i63 | (cCharAt12 << i65);
                i15 = i26;
            } else {
                i15 = i62;
            }
            int i66 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i67 = iCharAt11 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i25 = i68 + 1;
                    cCharAt11 = strZzd.charAt(i68);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i67 |= (cCharAt11 & 8191) << i69;
                    i69 += 13;
                    i68 = i25;
                }
                iCharAt11 = i67 | (cCharAt11 << i69);
                i16 = i25;
            } else {
                i16 = i66;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i60] = i61;
                i60++;
            }
            int i70 = iCharAt11 & 255;
            int i71 = iCharAt11 & 2048;
            int i72 = length;
            if (i70 >= 51) {
                int i73 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i74 = 13;
                    int i75 = iCharAt12 & 8191;
                    int i76 = i73;
                    while (true) {
                        i24 = i76 + 1;
                        cCharAt10 = strZzd.charAt(i76);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i76 = i24;
                        c2 = 55296;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i74);
                    i20 = i24;
                } else {
                    i20 = i73;
                }
                int i77 = i20;
                int i78 = i70 - 51;
                if (i78 == 9 || i78 == 17) {
                    i21 = i2 + 1;
                    int i79 = i61 / 3;
                    objArr[i79 + i79 + 1] = objArrZze[i2];
                } else {
                    if (i78 == 12) {
                        if (zzhdqVar.zzc() == 1 || i71 != 0) {
                            i21 = i2 + 1;
                            int i80 = i61 / 3;
                            objArr[i80 + i80 + 1] = objArrZze[i2];
                        } else {
                            i71 = 0;
                        }
                    }
                    i22 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i22];
                    if (obj instanceof Field) {
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i22] = fieldZzC2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i23 = i22 + 1;
                    obj2 = objArrZze[i23];
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i23] = fieldZzC3;
                    }
                    strZzd = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC3);
                    i17 = i77;
                    i18 = 0;
                    zzhdqVar = zzhdqVar;
                }
                i2 = i21;
                i22 = iCharAt12 + iCharAt12;
                obj = objArrZze[i22];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i22] = fieldZzC2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i23 = i22 + 1;
                obj2 = objArrZze[i23];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i23] = fieldZzC3;
                }
                strZzd = strZzd;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC3);
                i17 = i77;
                i18 = 0;
                zzhdqVar = zzhdqVar;
            } else {
                int i81 = i2 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i2]);
                if (i70 == 9 || i70 == 17) {
                    zzhdqVar = zzhdqVar;
                    int i82 = i61 / 3;
                    objArr[i82 + i82 + 1] = fieldZzC4.getType();
                } else if (i70 == 27 || i70 == 49) {
                    i19 = i81 + 1;
                    int i83 = i61 / 3;
                    objArr[i83 + i83 + 1] = objArrZze[i81];
                    i81 = i19;
                } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                    zzhdqVar = zzhdqVar;
                    if (zzhdqVar.zzc() == 1 || i71 != 0) {
                        i19 = i81 + 1;
                        int i84 = i61 / 3;
                        objArr[i84 + i84 + 1] = objArrZze[i81];
                        i81 = i19;
                    } else {
                        i71 = 0;
                    }
                } else {
                    if (i70 == 50) {
                        int i85 = i81 + 1;
                        int i86 = i58 + 1;
                        iArr[i58] = i61;
                        int i87 = i61 / 3;
                        int i88 = i87 + i87;
                        objArr[i88] = objArrZze[i81];
                        if (i71 != 0) {
                            i81 = i85 + 1;
                            objArr[i88 + 1] = objArrZze[i85];
                            i58 = i86;
                        } else {
                            i81 = i85;
                            i58 = i86;
                            i71 = 0;
                        }
                    }
                    zzhdqVar = zzhdqVar;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i70 > 17) {
                    i17 = i16;
                    i18 = 0;
                } else {
                    int i89 = i16 + 1;
                    int iCharAt13 = strZzd.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i90 = iCharAt13 & 8191;
                        int i91 = 13;
                        while (true) {
                            i17 = i89 + 1;
                            cCharAt9 = strZzd.charAt(i89);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i90 |= (cCharAt9 & 8191) << i91;
                            i91 += 13;
                            i89 = i17;
                        }
                        iCharAt13 = i90 | (cCharAt9 << i91);
                    } else {
                        i17 = i89;
                    }
                    int i92 = i5 + i5 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i92];
                    if (obj3 instanceof Field) {
                        fieldZzC = (Field) obj3;
                    } else {
                        fieldZzC = zzC(cls2, (String) obj3);
                        objArrZze[i92] = fieldZzC;
                    }
                    i18 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC);
                }
                if (i70 >= 18 && i70 <= 49) {
                    iArr[i59] = iObjectFieldOffset3;
                    i59++;
                }
                i2 = i81;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i93 = i61 + 1;
            iArr2[i61] = iCharAt10;
            int i94 = i93 + 1;
            iArr2[i93] = iObjectFieldOffset2 | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i71 != 0 ? Integer.MIN_VALUE : 0) | (i70 << 20);
            i61 = i94 + 1;
            iArr2[i94] = (i18 << 20) | iObjectFieldOffset;
            i29 = i17;
            length = i72;
            zzhdqVar = zzhdqVar;
            strZzd = strZzd;
            i6 = i6;
            i3 = i3;
            c = 55296;
        }
        zzhdq zzhdqVar2 = zzhdqVar;
        return new zzhdh(iArr2, objArr, i3, i6, zzhdqVar2.zza(), zzhdqVar2.zzc(), false, iArr, i4, i56, zzhdkVar, zzhcsVar, zzheqVar, zzhazVar, zzhczVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzhfa.zzh(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzhfa.zzh(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzhfa.zzh(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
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

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzhfa.zzh(obj, j)).longValue();
    }

    private final zzhbu zzw(int i) {
        int i2 = i / 3;
        return (zzhbu) this.zzd[i2 + i2 + 1];
    }

    private final zzhdz zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzhdz zzhdzVar = (zzhdz) objArr[i3];
        if (zzhdzVar != null) {
            return zzhdzVar;
        }
        zzhdz zzhdzVarZzb = zzhdo.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzhdzVarZzb;
        return zzhdzVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzheq zzheqVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzh = zzhfa.zzh(obj, zzu(i) & 1048575);
        if (objZzh == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Code duplicated, block: B:137:0x038f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0555  */
    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zza(Object obj) {
        int i;
        int i2;
        int i3;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzD5;
        int iZzd;
        int iZzD6;
        int iZzh;
        int iZzg;
        int size;
        int iZzD7;
        int iZzD8;
        int iZzD9;
        int iZze;
        int iZzD10;
        int iZzD11;
        int iZzy;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int iZzu = zzu(i7);
            int iZzt = zzt(iZzu);
            int[] iArr = this.zzc;
            int i9 = iArr[i7];
            int i10 = iArr[i7 + 2];
            int i11 = i10 & i4;
            if (iZzt <= 17) {
                if (i11 != i5) {
                    i6 = i11 == i4 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i10 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            int i12 = iZzu & i4;
            if (iZzt >= zzhbe.DOUBLE_LIST_PACKED.zza()) {
                zzhbe.SINT64_LIST_PACKED.zza();
            }
            long j = i12;
            switch (iZzt) {
                case 0:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 1:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 2:
                    if (zzO(obj, i7, i, i2, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(j2);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 3:
                    if (zzO(obj, i7, i, i2, i3)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(j3);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 4:
                    if (zzO(obj, i7, i, i2, i3)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(j4);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 5:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 6:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 7:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD4 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD4 + 1;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 8:
                    if (zzO(obj, i7, i, i2, i3)) {
                        int i13 = i9 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzhac) {
                            iZzD5 = zzhat.zzD(i13);
                            iZzd = ((zzhac) object).zzd();
                            iZzD6 = zzhat.zzD(iZzd);
                            iZzh = iZzD5 + iZzD6 + iZzd;
                            i8 += iZzh;
                        } else {
                            iZzD3 = zzhat.zzD(i13);
                            iZzE = zzhat.zzC((String) object);
                            iZzh = iZzD3 + iZzE;
                            i8 += iZzh;
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 9:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzh = zzheb.zzh(i9, unsafe.getObject(obj, j), zzx(i7));
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 10:
                    if (zzO(obj, i7, i, i2, i3)) {
                        zzhac zzhacVar = (zzhac) unsafe.getObject(obj, j);
                        iZzD5 = zzhat.zzD(i9 << 3);
                        iZzd = zzhacVar.zzd();
                        iZzD6 = zzhat.zzD(iZzd);
                        iZzh = iZzD5 + iZzD6 + iZzd;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 11:
                    if (zzO(obj, i7, i, i2, i3)) {
                        int i14 = unsafe.getInt(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzD(i14);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 12:
                    if (zzO(obj, i7, i, i2, i3)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(j5);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 13:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 14:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 15:
                    if (zzO(obj, i7, i, i2, i3)) {
                        int i15 = unsafe.getInt(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzD((i15 >> 31) ^ (i15 + i15));
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 16:
                    if (zzO(obj, i7, i, i2, i3)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE((j6 >> 63) ^ (j6 + j6));
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 17:
                    if (zzO(obj, i7, i, i2, i3)) {
                        iZzh = zzhat.zzy(i9, (zzhde) unsafe.getObject(obj, j), zzx(i7));
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 18:
                    iZzh = zzheb.zzd(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 19:
                    iZzh = zzheb.zzb(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i16 = zzheb.zza;
                    if (list.size() == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zzheb.zzg(list) + (list.size() * zzhat.zzD(i9 << 3));
                    }
                    i8 += iZzg;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i17 = zzheb.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zzl(list2);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = zzheb.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zzf(list3);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 23:
                    iZzh = zzheb.zzd(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 24:
                    iZzh = zzheb.zzb(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i19 = zzheb.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzh = 0;
                    } else {
                        iZzh = size2 * (zzhat.zzD(i9 << 3) + 1);
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i20 = zzheb.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zzhat.zzD(i9 << 3) * size3;
                        if (list5 instanceof zzhcm) {
                            zzhcm zzhcmVar = (zzhcm) list5;
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object objZze = zzhcmVar.zze(i21);
                                if (objZze instanceof zzhac) {
                                    int iZzd2 = ((zzhac) objZze).zzd();
                                    iZzg += zzhat.zzD(iZzd2) + iZzd2;
                                } else {
                                    iZzg += zzhat.zzC((String) objZze);
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object obj2 = list5.get(i22);
                                if (obj2 instanceof zzhac) {
                                    int iZzd3 = ((zzhac) obj2).zzd();
                                    iZzg += zzhat.zzD(iZzd3) + iZzd3;
                                } else {
                                    iZzg += zzhat.zzC((String) obj2);
                                }
                            }
                        }
                    }
                    i8 += iZzg;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzhdz zzhdzVarZzx = zzx(i7);
                    int i23 = zzheb.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzD8 = 0;
                    } else {
                        iZzD8 = zzhat.zzD(i9 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj3 = list6.get(i24);
                            if (obj3 instanceof zzhck) {
                                int iZza = ((zzhck) obj3).zza();
                                iZzD8 += zzhat.zzD(iZza) + iZza;
                            } else {
                                iZzD8 += zzhat.zzA((zzhde) obj3, zzhdzVarZzx);
                            }
                        }
                    }
                    i8 += iZzD8;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i25 = zzheb.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzD9 = 0;
                    } else {
                        iZzD9 = size5 * zzhat.zzD(i9 << 3);
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int iZzd4 = ((zzhac) list7.get(i26)).zzd();
                            iZzD9 += zzhat.zzD(iZzd4) + iZzd4;
                        }
                    }
                    i8 += iZzD9;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i27 = zzheb.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zzk(list8);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i28 = zzheb.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zza(list9);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 31:
                    iZzh = zzheb.zzb(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 32:
                    iZzh = zzheb.zzd(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i29 = zzheb.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zzi(list10);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i30 = zzheb.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzheb.zzj(list11);
                        iZzD7 = zzhat.zzD(i9 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i8 += iZzh;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 35:
                    iZze = zzheb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 36:
                    iZze = zzheb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 37:
                    iZze = zzheb.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 38:
                    iZze = zzheb.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 39:
                    iZze = zzheb.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 40:
                    iZze = zzheb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 41:
                    iZze = zzheb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i31 = zzheb.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 43:
                    iZze = zzheb.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 44:
                    iZze = zzheb.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 45:
                    iZze = zzheb.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 46:
                    iZze = zzheb.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 47:
                    iZze = zzheb.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 48:
                    iZze = zzheb.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzD10 = zzhat.zzD(i9 << 3);
                        iZzD11 = zzhat.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i8 += iZzD9;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzhdz zzhdzVarZzx2 = zzx(i7);
                    int i32 = zzheb.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzy = 0;
                    } else {
                        iZzy = 0;
                        for (int i33 = 0; i33 < size6; i33++) {
                            iZzy += zzhat.zzy(i9, (zzhde) list13.get(i33), zzhdzVarZzx2);
                        }
                    }
                    i8 += iZzy;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 50:
                    zzhcy zzhcyVar = (zzhcy) unsafe.getObject(obj, j);
                    if (zzhcyVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzhcyVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                case 51:
                    if (zzR(obj, i9, i7)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 52:
                    if (zzR(obj, i9, i7)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 53:
                    if (zzR(obj, i9, i7)) {
                        long jZzv = zzv(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(jZzv);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 54:
                    if (zzR(obj, i9, i7)) {
                        long jZzv2 = zzv(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(jZzv2);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 55:
                    if (zzR(obj, i9, i7)) {
                        long jZzp = zzp(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(jZzp);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 56:
                    if (zzR(obj, i9, i7)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 57:
                    if (zzR(obj, i9, i7)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 58:
                    if (zzR(obj, i9, i7)) {
                        iZzD4 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD4 + 1;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 59:
                    if (zzR(obj, i9, i7)) {
                        int i34 = i9 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzhac) {
                            iZzD5 = zzhat.zzD(i34);
                            iZzd = ((zzhac) object2).zzd();
                            iZzD6 = zzhat.zzD(iZzd);
                            iZzh = iZzD5 + iZzD6 + iZzd;
                            i8 += iZzh;
                        } else {
                            iZzD3 = zzhat.zzD(i34);
                            iZzE = zzhat.zzC((String) object2);
                            iZzh = iZzD3 + iZzE;
                            i8 += iZzh;
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 60:
                    if (zzR(obj, i9, i7)) {
                        iZzh = zzheb.zzh(i9, unsafe.getObject(obj, j), zzx(i7));
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 61:
                    if (zzR(obj, i9, i7)) {
                        zzhac zzhacVar2 = (zzhac) unsafe.getObject(obj, j);
                        iZzD5 = zzhat.zzD(i9 << 3);
                        iZzd = zzhacVar2.zzd();
                        iZzD6 = zzhat.zzD(iZzd);
                        iZzh = iZzD5 + iZzD6 + iZzd;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 62:
                    if (zzR(obj, i9, i7)) {
                        int iZzp = zzp(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzD(iZzp);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 63:
                    if (zzR(obj, i9, i7)) {
                        long jZzp2 = zzp(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE(jZzp2);
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 64:
                    if (zzR(obj, i9, i7)) {
                        iZzD2 = zzhat.zzD(i9 << 3);
                        iZzh = iZzD2 + 4;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 65:
                    if (zzR(obj, i9, i7)) {
                        iZzD = zzhat.zzD(i9 << 3);
                        iZzh = iZzD + 8;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 66:
                    if (zzR(obj, i9, i7)) {
                        int iZzp2 = zzp(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzD((iZzp2 >> 31) ^ (iZzp2 + iZzp2));
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 67:
                    if (zzR(obj, i9, i7)) {
                        long jZzv3 = zzv(obj, j);
                        iZzD3 = zzhat.zzD(i9 << 3);
                        iZzE = zzhat.zzE((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iZzh = iZzD3 + iZzE;
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 68:
                    if (zzR(obj, i9, i7)) {
                        iZzh = zzhat.zzy(i9, (zzhde) unsafe.getObject(obj, j), zzx(i7));
                        i8 += iZzh;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                default:
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
            }
        }
        zzheq zzheqVar = this.zzn;
        int iZza2 = i8 + zzheqVar.zza(zzheqVar.zzd(obj));
        if (!this.zzh) {
            return iZza2;
        }
        zzhbd zzhbdVarZzb = this.zzo.zzb(obj);
        int iZzc = 0;
        for (int i35 = 0; i35 < zzhbdVarZzb.zza.zzb(); i35++) {
            Map.Entry entryZzg = zzhbdVarZzb.zza.zzg(i35);
            iZzc += zzhbd.zzc((zzhbc) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzhbdVarZzb.zza.zzc()) {
            iZzc += zzhbd.zzc((zzhbc) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int iZzu = zzu(i5);
            int[] iArr = this.zzc;
            int i6 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i7 = iArr[i5];
            long j = i6;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhfa.zzb(obj, j));
                    byte[] bArr = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhfa.zzc(obj, j));
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhfa.zzf(obj, j);
                    byte[] bArr2 = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhfa.zzf(obj, j);
                    byte[] bArr3 = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhfa.zzf(obj, j);
                    byte[] bArr4 = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhcb.zza(zzhfa.zzz(obj, j));
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) zzhfa.zzh(obj, j)).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 9:
                    i3 = i4 * 53;
                    Object objZzh = zzhfa.zzh(obj, j);
                    if (objZzh != null) {
                        iHashCode = objZzh.hashCode();
                    }
                    i4 = i3 + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhfa.zzf(obj, j);
                    byte[] bArr5 = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzd(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhfa.zzf(obj, j);
                    byte[] bArr6 = zzhcb.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i3 = i4 * 53;
                    Object objZzh2 = zzhfa.zzh(obj, j);
                    if (objZzh2 != null) {
                        iHashCode = objZzh2.hashCode();
                    }
                    i4 = i3 + iHashCode;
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
                case 49:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzhcb.zza(zzS(obj, j));
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) zzhfa.zzh(obj, j)).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zzhcb.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzhfa.zzh(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.zzn.zzd(obj).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzo.zzb(obj).zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:380:0x0833 A[PHI: r7 r8 r9 r10 r11 r14
      0x0833: PHI (r7v30 int) = (r7v12 int), (r7v14 int), (r7v15 int), (r7v20 int), (r7v24 int), (r7v28 int), (r7v34 int) binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r8v118 int) = (r8v63 int), (r8v65 int), (r8v66 int), (r8v93 int), (r8v109 int), (r8v116 int), (r8v121 int) binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r9v72 int) = (r9v45 int), (r9v47 int), (r9v48 int), (r9v60 int), (r9v68 int), (r9v70 int), (r9v75 int) binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r10v97 int) = (r10v63 int), (r10v65 int), (r10v66 int), (r10v70 int), (r10v82 int), (r10v89 int), (r10v101 int) binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r11v64 int) = (r11v41 int), (r11v43 int), (r11v44 int), (r11v47 int), (r11v56 int), (r11v62 int), (r11v68 int) binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r14v48 sun.misc.Unsafe) = 
      (r14v27 sun.misc.Unsafe)
      (r14v29 sun.misc.Unsafe)
      (r14v30 sun.misc.Unsafe)
      (r14v32 sun.misc.Unsafe)
      (r14v40 sun.misc.Unsafe)
      (r14v46 sun.misc.Unsafe)
      (r14v51 sun.misc.Unsafe)
     binds: [B:369:0x07ea, B:353:0x0794, B:337:0x0745, B:262:0x05f4, B:213:0x0529, B:180:0x0497, B:139:0x0392] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:466:0x0adf A[PHI: r8 r10 r11 r12 r36
      0x0adf: PHI (r8v58 com.google.android.gms.internal.ads.zzgzn) = 
      (r8v39 com.google.android.gms.internal.ads.zzgzn)
      (r8v40 com.google.android.gms.internal.ads.zzgzn)
      (r8v41 com.google.android.gms.internal.ads.zzgzn)
      (r8v42 com.google.android.gms.internal.ads.zzgzn)
      (r8v43 com.google.android.gms.internal.ads.zzgzn)
      (r8v44 com.google.android.gms.internal.ads.zzgzn)
      (r8v45 com.google.android.gms.internal.ads.zzgzn)
      (r8v46 com.google.android.gms.internal.ads.zzgzn)
      (r8v47 com.google.android.gms.internal.ads.zzgzn)
      (r8v51 com.google.android.gms.internal.ads.zzgzn)
      (r8v59 com.google.android.gms.internal.ads.zzgzn)
     binds: [B:464:0x0ac8, B:461:0x0aa6, B:458:0x0a88, B:455:0x0a6a, B:452:0x0a4c, B:449:0x0a2d, B:442:0x0a05, B:440:0x09f7, B:425:0x09ac, B:421:0x0979, B:397:0x08a4] A[DONT_GENERATE, DONT_INLINE]
      0x0adf: PHI (r10v60 int) = 
      (r10v40 int)
      (r10v41 int)
      (r10v42 int)
      (r10v43 int)
      (r10v44 int)
      (r10v45 int)
      (r10v46 int)
      (r10v47 int)
      (r10v48 int)
      (r10v54 int)
      (r10v61 int)
     binds: [B:464:0x0ac8, B:461:0x0aa6, B:458:0x0a88, B:455:0x0a6a, B:452:0x0a4c, B:449:0x0a2d, B:442:0x0a05, B:440:0x09f7, B:425:0x09ac, B:421:0x0979, B:397:0x08a4] A[DONT_GENERATE, DONT_INLINE]
      0x0adf: PHI (r11v39 int) = 
      (r11v23 int)
      (r11v24 int)
      (r11v25 int)
      (r11v26 int)
      (r11v27 int)
      (r11v28 int)
      (r11v29 int)
      (r11v30 int)
      (r11v31 int)
      (r11v34 int)
      (r11v40 int)
     binds: [B:464:0x0ac8, B:461:0x0aa6, B:458:0x0a88, B:455:0x0a6a, B:452:0x0a4c, B:449:0x0a2d, B:442:0x0a05, B:440:0x09f7, B:425:0x09ac, B:421:0x0979, B:397:0x08a4] A[DONT_GENERATE, DONT_INLINE]
      0x0adf: PHI (r12v33 int) = 
      (r12v14 int)
      (r12v15 int)
      (r12v16 int)
      (r12v17 int)
      (r12v18 int)
      (r12v19 int)
      (r12v20 int)
      (r12v21 int)
      (r12v22 int)
      (r12v26 int)
      (r12v34 int)
     binds: [B:464:0x0ac8, B:461:0x0aa6, B:458:0x0a88, B:455:0x0a6a, B:452:0x0a4c, B:449:0x0a2d, B:442:0x0a05, B:440:0x09f7, B:425:0x09ac, B:421:0x0979, B:397:0x08a4] A[DONT_GENERATE, DONT_INLINE]
      0x0adf: PHI (r36v21 int) = 
      (r36v3 int)
      (r36v4 int)
      (r36v5 int)
      (r36v6 int)
      (r36v7 int)
      (r36v8 int)
      (r36v9 int)
      (r36v10 int)
      (r36v14 int)
      (r36v16 int)
      (r36v22 int)
     binds: [B:464:0x0ac8, B:461:0x0aa6, B:458:0x0a88, B:455:0x0a6a, B:452:0x0a4c, B:449:0x0a2d, B:442:0x0a05, B:440:0x09f7, B:425:0x09ac, B:421:0x0979, B:397:0x08a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:468:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:469:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:528:0x0836 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0846 A[SYNTHETIC] */
    final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzgzn zzgznVar) throws IOException {
        zzhdh<T> zzhdhVar;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Unsafe unsafe2;
        zzgzn zzgznVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iZzk;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Unsafe unsafe3;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Unsafe unsafe4;
        int i36;
        int iZzf;
        Object obj2;
        int i37;
        int iZzj;
        zzhdh<T> zzhdhVar2 = this;
        Object obj3 = obj;
        i2 = i2;
        i3 = i3;
        zzgzn zzgznVar3 = zzgznVar;
        zzD(obj);
        Unsafe unsafe5 = zzb;
        int i38 = -1;
        int iZzg = i;
        int i39 = -1;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        int i43 = 1048575;
        while (true) {
            if (iZzg < i2) {
                int i44 = iZzg + 1;
                int i45 = bArr[iZzg];
                if (i45 < 0) {
                    int iZzi = zzgzo.zzi(i45, bArr, i44, zzgznVar3);
                    i9 = zzgznVar3.zza;
                    i44 = iZzi;
                } else {
                    i9 = i45;
                }
                int i46 = i9 >>> 3;
                int iZzs = i46 > i39 ? (i46 < zzhdhVar2.zze || i46 > zzhdhVar2.zzf) ? -1 : zzhdhVar2.zzs(i46, i40 / 3) : zzhdhVar2.zzq(i46);
                if (iZzs != i38) {
                    int i47 = i9 & 7;
                    int[] iArr = zzhdhVar2.zzc;
                    int i48 = iArr[iZzs + 1];
                    int i49 = i46;
                    int iZzt = zzt(i48);
                    long j = i48 & 1048575;
                    int i50 = i9;
                    if (iZzt <= 17) {
                        int i51 = iArr[iZzs + 2];
                        int i52 = 1 << (i51 >>> 20);
                        int i53 = 1048575;
                        int i54 = i51 & 1048575;
                        if (i54 != i43) {
                            if (i43 != 1048575) {
                                unsafe5.putInt(obj3, i43, i42);
                                i53 = 1048575;
                            }
                            i42 = i54 == i53 ? 0 : unsafe5.getInt(obj3, i54);
                            i12 = i54;
                        } else {
                            i12 = i43;
                        }
                        switch (iZzt) {
                            case 0:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 1) {
                                    iZzg = i44 + 8;
                                    i42 |= i52;
                                    zzhfa.zzr(obj3, j, Double.longBitsToDouble(zzgzo.zzn(bArr, i44)));
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i55 = i44;
                                i41 = i20;
                                i10 = i55;
                                break;
                            case 1:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 5) {
                                    iZzg = i44 + 4;
                                    i42 |= i52;
                                    zzhfa.zzs(obj3, j, Float.intBitsToFloat(zzgzo.zzb(bArr, i44)));
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i56 = i44;
                                i41 = i20;
                                i10 = i56;
                                break;
                            case 2:
                            case 3:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 0) {
                                    i19 = i42 | i52;
                                    iZzk = zzgzo.zzk(bArr, i44, zzgznVar3);
                                    unsafe5.putLong(obj, j, zzgznVar3.zzb);
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i42 = i19;
                                    iZzg = iZzk;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i57 = i44;
                                i41 = i20;
                                i10 = i57;
                                break;
                            case 4:
                            case 11:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 0) {
                                    i42 |= i52;
                                    iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                    unsafe5.putInt(obj3, j, zzgznVar3.zza);
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i58 = i44;
                                i41 = i20;
                                i10 = i58;
                                break;
                            case 5:
                            case 14:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 1) {
                                    iZzk = i44 + 8;
                                    i19 = i42 | i52;
                                    unsafe5.putLong(obj, j, zzgzo.zzn(bArr, i44));
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i42 = i19;
                                    iZzg = iZzk;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i59 = i44;
                                i41 = i20;
                                i10 = i59;
                                break;
                            case 6:
                            case 13:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 5) {
                                    iZzg = i44 + 4;
                                    i42 |= i52;
                                    unsafe5.putInt(obj3, j, zzgzo.zzb(bArr, i44));
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i510 = i44;
                                i41 = i20;
                                i10 = i510;
                                break;
                            case 7:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 0) {
                                    i42 |= i52;
                                    iZzg = zzgzo.zzk(bArr, i44, zzgznVar3);
                                    zzhfa.zzp(obj3, j, zzgznVar3.zzb != 0);
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i511 = i44;
                                i41 = i20;
                                i10 = i511;
                                break;
                            case 8:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 2) {
                                    if (zzM(i48)) {
                                        iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                        int i60 = zzgznVar3.zza;
                                        if (i60 < 0) {
                                            throw zzhcd.zzf();
                                        }
                                        int i61 = i42 | i52;
                                        if (i60 == 0) {
                                            zzgznVar3.zzc = "";
                                        } else {
                                            zzgznVar3.zzc = zzhff.zzh(bArr, iZzg, i60);
                                            iZzg += i60;
                                        }
                                        i42 = i61;
                                    } else {
                                        int i62 = i42 | i52;
                                        int iZzh = zzgzo.zzh(bArr, i44, zzgznVar3);
                                        int i63 = zzgznVar3.zza;
                                        if (i63 < 0) {
                                            throw zzhcd.zzf();
                                        }
                                        if (i63 == 0) {
                                            zzgznVar3.zzc = "";
                                        } else {
                                            zzgznVar3.zzc = new String(bArr, iZzh, i63, zzhcb.zzb);
                                            iZzh += i63;
                                        }
                                        i42 = i62;
                                        iZzg = iZzh;
                                    }
                                    unsafe5.putObject(obj3, j, zzgznVar3.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i512 = i44;
                                i41 = i20;
                                i10 = i512;
                                break;
                            case 9:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 2) {
                                    Object objZzA = zzhdhVar2.zzA(obj3, i16);
                                    iZzg = zzgzo.zzm(objZzA, zzhdhVar2.zzx(i16), bArr, i44, i2, zzgznVar);
                                    zzhdhVar2.zzJ(obj3, i16, objZzA);
                                    i2 = i2;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i42 |= i52;
                                    i43 = i12;
                                    i38 = -1;
                                    i3 = i3;
                                } else {
                                    i42 = i42;
                                    i20 = i18;
                                    i49 = i17;
                                    i21 = i16;
                                    i4 = i3;
                                    i11 = i42;
                                    i13 = i21;
                                    i5 = i2;
                                    zzgznVar2 = zzgznVar3;
                                    i14 = i49;
                                    unsafe2 = unsafe5;
                                    int i513 = i44;
                                    i41 = i20;
                                    i10 = i513;
                                }
                                break;
                            case 10:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 2) {
                                    i42 |= i52;
                                    iZzg = zzgzo.zza(bArr, i44, zzgznVar3);
                                    unsafe5.putObject(obj3, j, zzgznVar3.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i42 = i42;
                                i20 = i18;
                                i49 = i17;
                                i21 = i16;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i514 = i44;
                                i41 = i20;
                                i10 = i514;
                                break;
                            case 12:
                                i16 = iZzs;
                                i17 = i49;
                                if (i47 == 0) {
                                    iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                    int i64 = zzgznVar3.zza;
                                    zzhbu zzhbuVarZzw = zzhdhVar2.zzw(i16);
                                    if ((i48 & Integer.MIN_VALUE) == 0 || zzhbuVarZzw == null || zzhbuVarZzw.zza(i64)) {
                                        i18 = i50;
                                        i42 |= i52;
                                        unsafe5.putInt(obj3, j, i64);
                                    } else {
                                        i18 = i50;
                                        zzd(obj).zzj(i18, Long.valueOf(i64));
                                    }
                                    i2 = i2;
                                    i3 = i3;
                                    i41 = i18;
                                    i39 = i17;
                                    i40 = i16;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i49 = i17;
                                i21 = i16;
                                i20 = i50;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i515 = i44;
                                i41 = i20;
                                i10 = i515;
                                break;
                            case 15:
                                i16 = iZzs;
                                i17 = i49;
                                if (i47 == 0) {
                                    i42 |= i52;
                                    iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                    unsafe5.putInt(obj3, j, zzham.zzF(zzgznVar3.zza));
                                    i39 = i17;
                                    i40 = i16;
                                    i41 = i50;
                                    i43 = i12;
                                    i38 = -1;
                                }
                                i49 = i17;
                                i21 = i16;
                                i20 = i50;
                                i4 = i3;
                                i11 = i42;
                                i13 = i21;
                                i5 = i2;
                                zzgznVar2 = zzgznVar3;
                                i14 = i49;
                                unsafe2 = unsafe5;
                                int i516 = i44;
                                i41 = i20;
                                i10 = i516;
                                break;
                            case 16:
                                if (i47 == 0) {
                                    int i65 = i42 | i52;
                                    int iZzk2 = zzgzo.zzk(bArr, i44, zzgznVar3);
                                    i17 = i49;
                                    i16 = iZzs;
                                    unsafe5.putLong(obj, j, zzham.zzH(zzgznVar3.zzb));
                                    iZzg = iZzk2;
                                    i42 = i65;
                                    i39 = i17;
                                    i40 = i16;
                                    i41 = i50;
                                    i43 = i12;
                                    i38 = -1;
                                } else {
                                    i21 = iZzs;
                                    i20 = i50;
                                    i4 = i3;
                                    i11 = i42;
                                    i13 = i21;
                                    i5 = i2;
                                    zzgznVar2 = zzgznVar3;
                                    i14 = i49;
                                    unsafe2 = unsafe5;
                                    int i517 = i44;
                                    i41 = i20;
                                    i10 = i517;
                                }
                                break;
                            default:
                                i16 = iZzs;
                                i17 = i49;
                                i18 = i50;
                                if (i47 == 3) {
                                    int i66 = i42 | i52;
                                    Object objZzA2 = zzhdhVar2.zzA(obj3, i16);
                                    int iZzl = zzgzo.zzl(objZzA2, zzhdhVar2.zzx(i16), bArr, i44, i2, (i17 << 3) | 4, zzgznVar);
                                    zzhdhVar2.zzJ(obj3, i16, objZzA2);
                                    i3 = i3;
                                    zzgznVar3 = zzgznVar3;
                                    i2 = i2;
                                    unsafe5 = unsafe5;
                                    iZzg = iZzl;
                                    i43 = i12;
                                    i38 = -1;
                                    i42 = i66;
                                    i41 = i18;
                                    i40 = i16;
                                    i39 = i17;
                                } else {
                                    i42 = i42;
                                    i20 = i18;
                                    i49 = i17;
                                    i21 = i16;
                                    i4 = i3;
                                    i11 = i42;
                                    i13 = i21;
                                    i5 = i2;
                                    zzgznVar2 = zzgznVar3;
                                    i14 = i49;
                                    unsafe2 = unsafe5;
                                    int i518 = i44;
                                    i41 = i20;
                                    i10 = i518;
                                }
                                break;
                        }
                    } else {
                        i11 = i42;
                        i12 = i43;
                        Unsafe unsafe6 = unsafe5;
                        int i67 = i2;
                        if (iZzt != 27) {
                            unsafe2 = unsafe6;
                            if (iZzt <= 49) {
                                long j2 = i48;
                                Unsafe unsafe7 = zzb;
                                zzhca zzhcaVarZzf = (zzhca) unsafe7.getObject(obj3, j);
                                if (zzhcaVarZzf.zzc()) {
                                    j2 = j2;
                                } else {
                                    int size = zzhcaVarZzf.size();
                                    zzhcaVarZzf = zzhcaVarZzf.zzf(size == 0 ? 10 : size + size);
                                    unsafe7.putObject(obj3, j, zzhcaVarZzf);
                                }
                                zzhca zzhcaVar = zzhcaVarZzf;
                                switch (iZzt) {
                                    case 18:
                                    case 35:
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (i47 == 2) {
                                            zzhav zzhavVar = (zzhav) zzhcaVar;
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i68 = zzgznVar3.zza + iZzg;
                                            while (iZzg < i68) {
                                                zzhavVar.zzh(Double.longBitsToDouble(zzgzo.zzn(bArr, iZzg)));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i68) {
                                                throw zzhcd.zzj();
                                            }
                                        } else if (i47 == 1) {
                                            i32 = i44 + 8;
                                            zzhav zzhavVar2 = (zzhav) zzhcaVar;
                                            zzhavVar2.zzh(Double.longBitsToDouble(zzgzo.zzn(bArr, i44)));
                                            while (i32 < i31) {
                                                int iZzh2 = zzgzo.zzh(bArr, i32, zzgznVar3);
                                                if (i28 == zzgznVar3.zza) {
                                                    zzhavVar2.zzh(Double.longBitsToDouble(zzgzo.zzn(bArr, iZzh2)));
                                                    i32 = iZzh2 + 8;
                                                } else {
                                                    iZzg = i32;
                                                }
                                            }
                                            iZzg = i32;
                                        } else {
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (i47 == 2) {
                                            zzhbf zzhbfVar = (zzhbf) zzhcaVar;
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i69 = zzgznVar3.zza + iZzg;
                                            while (iZzg < i69) {
                                                zzhbfVar.zzh(Float.intBitsToFloat(zzgzo.zzb(bArr, iZzg)));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i69) {
                                                throw zzhcd.zzj();
                                            }
                                        } else if (i47 == 5) {
                                            i32 = i44 + 4;
                                            zzhbf zzhbfVar2 = (zzhbf) zzhcaVar;
                                            zzhbfVar2.zzh(Float.intBitsToFloat(zzgzo.zzb(bArr, i44)));
                                            while (i32 < i31) {
                                                int iZzh3 = zzgzo.zzh(bArr, i32, zzgznVar3);
                                                if (i28 == zzgznVar3.zza) {
                                                    zzhbfVar2.zzh(Float.intBitsToFloat(zzgzo.zzb(bArr, iZzh3)));
                                                    i32 = iZzh3 + 4;
                                                } else {
                                                    iZzg = i32;
                                                }
                                            }
                                            iZzg = i32;
                                        } else {
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (i47 == 2) {
                                            zzhct zzhctVar = (zzhct) zzhcaVar;
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i70 = zzgznVar3.zza + iZzg;
                                            while (iZzg < i70) {
                                                iZzg = zzgzo.zzk(bArr, iZzg, zzgznVar3);
                                                zzhctVar.zzg(zzgznVar3.zzb);
                                            }
                                            if (iZzg != i70) {
                                                throw zzhcd.zzj();
                                            }
                                        } else if (i47 == 0) {
                                            zzhct zzhctVar2 = (zzhct) zzhcaVar;
                                            iZzg = zzgzo.zzk(bArr, i44, zzgznVar3);
                                            zzhctVar2.zzg(zzgznVar3.zzb);
                                            while (iZzg < i31) {
                                                int iZzh4 = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                if (i28 == zzgznVar3.zza) {
                                                    iZzg = zzgzo.zzk(bArr, iZzh4, zzgznVar3);
                                                    zzhctVar2.zzg(zzgznVar3.zzb);
                                                }
                                            }
                                        } else {
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i28 = i50;
                                        i33 = i44;
                                        i34 = i67;
                                        i35 = iZzs;
                                        unsafe4 = unsafe2;
                                        i36 = i49;
                                        if (i47 == 2) {
                                            iZzf = zzgzo.zzf(bArr, i33, zzhcaVar, zzgznVar3);
                                            i44 = i33;
                                            iZzg = iZzf;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                        } else if (i47 == 0) {
                                            i44 = i33;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            iZzg = zzgzo.zzj(i28, bArr, i44, i2, zzhcaVar, zzgznVar);
                                        } else {
                                            i44 = i33;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i28 = i50;
                                        i33 = i44;
                                        i34 = i67;
                                        i35 = iZzs;
                                        unsafe4 = unsafe2;
                                        i36 = i49;
                                        if (i47 != 2) {
                                            if (i47 == 1) {
                                                iZzf = i33 + 8;
                                                zzhct zzhctVar3 = (zzhct) zzhcaVar;
                                                zzhctVar3.zzg(zzgzo.zzn(bArr, i33));
                                                while (iZzf < i34) {
                                                    int iZzh5 = zzgzo.zzh(bArr, iZzf, zzgznVar3);
                                                    if (i28 == zzgznVar3.zza) {
                                                        zzhctVar3.zzg(zzgzo.zzn(bArr, iZzh5));
                                                        iZzf = iZzh5 + 8;
                                                    }
                                                }
                                            }
                                            i44 = i33;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            zzhct zzhctVar4 = (zzhct) zzhcaVar;
                                            iZzf = zzgzo.zzh(bArr, i33, zzgznVar3);
                                            int i71 = zzgznVar3.zza + iZzf;
                                            while (iZzf < i71) {
                                                zzhctVar4.zzg(zzgzo.zzn(bArr, iZzf));
                                                iZzf += 8;
                                            }
                                            if (iZzf != i71) {
                                                throw zzhcd.zzj();
                                            }
                                        }
                                        i44 = i33;
                                        iZzg = iZzf;
                                        i30 = i36;
                                        i31 = i34;
                                        i29 = i35;
                                        unsafe3 = unsafe4;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i28 = i50;
                                        i33 = i44;
                                        i34 = i67;
                                        i35 = iZzs;
                                        unsafe4 = unsafe2;
                                        i36 = i49;
                                        if (i47 != 2) {
                                            if (i47 == 5) {
                                                iZzf = i33 + 4;
                                                zzhbp zzhbpVar = (zzhbp) zzhcaVar;
                                                zzhbpVar.zzi(zzgzo.zzb(bArr, i33));
                                                while (iZzf < i34) {
                                                    int iZzh6 = zzgzo.zzh(bArr, iZzf, zzgznVar3);
                                                    if (i28 == zzgznVar3.zza) {
                                                        zzhbpVar.zzi(zzgzo.zzb(bArr, iZzh6));
                                                        iZzf = iZzh6 + 4;
                                                    }
                                                }
                                            }
                                            i44 = i33;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            zzhbp zzhbpVar2 = (zzhbp) zzhcaVar;
                                            iZzf = zzgzo.zzh(bArr, i33, zzgznVar3);
                                            int i72 = zzgznVar3.zza + iZzf;
                                            while (iZzf < i72) {
                                                zzhbpVar2.zzi(zzgzo.zzb(bArr, iZzf));
                                                iZzf += 4;
                                            }
                                            if (iZzf != i72) {
                                                throw zzhcd.zzj();
                                            }
                                        }
                                        i44 = i33;
                                        iZzg = iZzf;
                                        i30 = i36;
                                        i31 = i34;
                                        i29 = i35;
                                        unsafe3 = unsafe4;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i28 = i50;
                                        i33 = i44;
                                        i34 = i67;
                                        i35 = iZzs;
                                        unsafe4 = unsafe2;
                                        i36 = i49;
                                        if (i47 != 2) {
                                            if (i47 == 0) {
                                                zzgzp zzgzpVar = (zzgzp) zzhcaVar;
                                                iZzf = zzgzo.zzk(bArr, i33, zzgznVar3);
                                                zzgzpVar.zzg(zzgznVar3.zzb != 0);
                                                while (iZzf < i34) {
                                                    int iZzh7 = zzgzo.zzh(bArr, iZzf, zzgznVar3);
                                                    if (i28 == zzgznVar3.zza) {
                                                        iZzf = zzgzo.zzk(bArr, iZzh7, zzgznVar3);
                                                        zzgzpVar.zzg(zzgznVar3.zzb != 0);
                                                    }
                                                }
                                            }
                                            i44 = i33;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            zzgzp zzgzpVar2 = (zzgzp) zzhcaVar;
                                            iZzf = zzgzo.zzh(bArr, i33, zzgznVar3);
                                            int i73 = zzgznVar3.zza + iZzf;
                                            while (iZzf < i73) {
                                                iZzf = zzgzo.zzk(bArr, iZzf, zzgznVar3);
                                                zzgzpVar2.zzg(zzgznVar3.zzb != 0);
                                            }
                                            if (iZzf != i73) {
                                                throw zzhcd.zzj();
                                            }
                                        }
                                        i44 = i33;
                                        iZzg = iZzf;
                                        i30 = i36;
                                        i31 = i34;
                                        i29 = i35;
                                        unsafe3 = unsafe4;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 26:
                                        i28 = i50;
                                        i33 = i44;
                                        i34 = i67;
                                        i35 = iZzs;
                                        unsafe4 = unsafe2;
                                        i36 = i49;
                                        if (i47 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzf = zzgzo.zzh(bArr, i33, zzgznVar3);
                                                int i74 = zzgznVar3.zza;
                                                if (i74 < 0) {
                                                    throw zzhcd.zzf();
                                                }
                                                if (i74 == 0) {
                                                    obj2 = "";
                                                    zzhcaVar.add(obj2);
                                                } else {
                                                    obj2 = "";
                                                    zzhcaVar.add(new String(bArr, iZzf, i74, zzhcb.zzb));
                                                    iZzf += i74;
                                                }
                                                while (iZzf < i34) {
                                                    int iZzh8 = zzgzo.zzh(bArr, iZzf, zzgznVar3);
                                                    if (i28 == zzgznVar3.zza) {
                                                        iZzf = zzgzo.zzh(bArr, iZzh8, zzgznVar3);
                                                        int i75 = zzgznVar3.zza;
                                                        if (i75 < 0) {
                                                            throw zzhcd.zzf();
                                                        }
                                                        if (i75 == 0) {
                                                            zzhcaVar.add(obj2);
                                                        } else {
                                                            zzhcaVar.add(new String(bArr, iZzf, i75, zzhcb.zzb));
                                                            iZzf += i75;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzf = zzgzo.zzh(bArr, i33, zzgznVar3);
                                                int i76 = zzgznVar3.zza;
                                                if (i76 < 0) {
                                                    throw zzhcd.zzf();
                                                }
                                                if (i76 == 0) {
                                                    zzhcaVar.add("");
                                                } else {
                                                    int i77 = iZzf + i76;
                                                    if (!zzhff.zzj(bArr, iZzf, i77)) {
                                                        throw zzhcd.zzd();
                                                    }
                                                    zzhcaVar.add(new String(bArr, iZzf, i76, zzhcb.zzb));
                                                    iZzf = i77;
                                                }
                                                while (iZzf < i34) {
                                                    int iZzh9 = zzgzo.zzh(bArr, iZzf, zzgznVar3);
                                                    if (i28 == zzgznVar3.zza) {
                                                        iZzf = zzgzo.zzh(bArr, iZzh9, zzgznVar3);
                                                        int i78 = zzgznVar3.zza;
                                                        if (i78 < 0) {
                                                            throw zzhcd.zzf();
                                                        }
                                                        if (i78 == 0) {
                                                            zzhcaVar.add("");
                                                        } else {
                                                            int i79 = iZzf + i78;
                                                            if (!zzhff.zzj(bArr, iZzf, i79)) {
                                                                throw zzhcd.zzd();
                                                            }
                                                            zzhcaVar.add(new String(bArr, iZzf, i78, zzhcb.zzb));
                                                            iZzf = i79;
                                                        }
                                                    }
                                                }
                                            }
                                            i44 = i33;
                                            iZzg = iZzf;
                                            i30 = i36;
                                            i31 = i34;
                                            i29 = i35;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        }
                                        i44 = i33;
                                        i30 = i36;
                                        i31 = i34;
                                        i29 = i35;
                                        unsafe3 = unsafe4;
                                        iZzg = i44;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 27:
                                        i37 = i50;
                                        i44 = i44;
                                        i67 = i67;
                                        unsafe2 = unsafe2;
                                        if (i47 == 2) {
                                            i28 = i37;
                                            int iZze = zzgzo.zze(zzhdhVar2.zzx(iZzs), i37, bArr, i44, i2, zzhcaVar, zzgznVar);
                                            zzgznVar3 = zzgznVar3;
                                            i31 = i67;
                                            i29 = iZzs;
                                            unsafe3 = unsafe2;
                                            iZzg = iZze;
                                            i30 = i49;
                                        } else {
                                            i28 = i37;
                                            unsafe3 = unsafe2;
                                            i30 = i49;
                                            int i80 = i67;
                                            i29 = iZzs;
                                            i31 = i80;
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 28:
                                        i37 = i50;
                                        i44 = i44;
                                        i67 = i67;
                                        unsafe2 = unsafe2;
                                        if (i47 == 2) {
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i81 = zzgznVar3.zza;
                                            if (i81 < 0) {
                                                throw zzhcd.zzf();
                                            }
                                            if (i81 > bArr.length - iZzg) {
                                                throw zzhcd.zzj();
                                            }
                                            if (i81 == 0) {
                                                zzhcaVar.add(zzhac.zzb);
                                            } else {
                                                zzhcaVar.add(zzhac.zzv(bArr, iZzg, i81));
                                                iZzg += i81;
                                            }
                                            while (iZzg < i67) {
                                                int iZzh10 = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                if (i37 != zzgznVar3.zza) {
                                                    i28 = i37;
                                                    unsafe3 = unsafe2;
                                                    i30 = i49;
                                                    int i82 = i67;
                                                    i29 = iZzs;
                                                    i31 = i82;
                                                    if (iZzg != i44) {
                                                        i3 = i3;
                                                        i41 = i28;
                                                        i39 = i30;
                                                        i40 = i29;
                                                        unsafe5 = unsafe3;
                                                        i42 = i11;
                                                        i43 = i12;
                                                        i38 = -1;
                                                        obj3 = obj;
                                                        i2 = i31;
                                                    } else {
                                                        i10 = iZzg;
                                                        i41 = i28;
                                                        i14 = i30;
                                                        i13 = i29;
                                                        zzgznVar2 = zzgznVar3;
                                                        unsafe2 = unsafe3;
                                                        obj3 = obj;
                                                        i5 = i31;
                                                        i4 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZzg = zzgzo.zzh(bArr, iZzh10, zzgznVar3);
                                                    int i83 = zzgznVar3.zza;
                                                    if (i83 < 0) {
                                                        throw zzhcd.zzf();
                                                    }
                                                    if (i83 > bArr.length - iZzg) {
                                                        throw zzhcd.zzj();
                                                    }
                                                    if (i83 == 0) {
                                                        zzhcaVar.add(zzhac.zzb);
                                                    } else {
                                                        zzhcaVar.add(zzhac.zzv(bArr, iZzg, i83));
                                                        iZzg += i83;
                                                    }
                                                }
                                            }
                                            i28 = i37;
                                            unsafe3 = unsafe2;
                                            i30 = i49;
                                            int i84 = i67;
                                            i29 = iZzs;
                                            i31 = i84;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        }
                                        i28 = i37;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        int i85 = i67;
                                        i29 = iZzs;
                                        i31 = i85;
                                        iZzg = i44;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i47 != 2) {
                                            if (i47 == 0) {
                                                iZzj = zzgzo.zzj(i50, bArr, i44, i2, zzhcaVar, zzgznVar);
                                            }
                                            i28 = i50;
                                            i44 = i44;
                                            i29 = iZzs;
                                            unsafe3 = unsafe2;
                                            i30 = i49;
                                            i31 = i67;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            iZzj = zzgzo.zzf(bArr, i44, zzhcaVar, zzgznVar3);
                                        }
                                        int i86 = iZzj;
                                        zzheb.zzo(obj, i49, zzhcaVar, zzhdhVar2.zzw(iZzs), null, zzhdhVar2.zzn);
                                        i28 = i50;
                                        iZzg = i86;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        int i87 = i67;
                                        i29 = iZzs;
                                        i31 = i87;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        if (i47 != 2) {
                                            if (i47 == 0) {
                                                zzhbp zzhbpVar3 = (zzhbp) zzhcaVar;
                                                iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                                zzhbpVar3.zzi(zzham.zzF(zzgznVar3.zza));
                                                while (iZzg < i67) {
                                                    int iZzh11 = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                    if (i50 == zzgznVar3.zza) {
                                                        iZzg = zzgzo.zzh(bArr, iZzh11, zzgznVar3);
                                                        zzhbpVar3.zzi(zzham.zzF(zzgznVar3.zza));
                                                    }
                                                }
                                            }
                                            i28 = i50;
                                            i44 = i44;
                                            i29 = iZzs;
                                            unsafe3 = unsafe2;
                                            i30 = i49;
                                            i31 = i67;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            zzhbp zzhbpVar4 = (zzhbp) zzhcaVar;
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i88 = zzgznVar3.zza + iZzg;
                                            while (iZzg < i88) {
                                                iZzg = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                zzhbpVar4.zzi(zzham.zzF(zzgznVar3.zza));
                                            }
                                            if (iZzg != i88) {
                                                throw zzhcd.zzj();
                                            }
                                        }
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i47 != 2) {
                                            if (i47 == 0) {
                                                zzhct zzhctVar5 = (zzhct) zzhcaVar;
                                                iZzg = zzgzo.zzk(bArr, i44, zzgznVar3);
                                                zzhctVar5.zzg(zzham.zzH(zzgznVar3.zzb));
                                                while (iZzg < i67) {
                                                    int iZzh12 = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                    if (i50 == zzgznVar3.zza) {
                                                        iZzg = zzgzo.zzk(bArr, iZzh12, zzgznVar3);
                                                        zzhctVar5.zzg(zzham.zzH(zzgznVar3.zzb));
                                                    }
                                                }
                                            }
                                            i28 = i50;
                                            i44 = i44;
                                            i29 = iZzs;
                                            unsafe3 = unsafe2;
                                            i30 = i49;
                                            i31 = i67;
                                            iZzg = i44;
                                            if (iZzg != i44) {
                                                i3 = i3;
                                                i41 = i28;
                                                i39 = i30;
                                                i40 = i29;
                                                unsafe5 = unsafe3;
                                                i42 = i11;
                                                i43 = i12;
                                                i38 = -1;
                                                obj3 = obj;
                                                i2 = i31;
                                            } else {
                                                i10 = iZzg;
                                                i41 = i28;
                                                i14 = i30;
                                                i13 = i29;
                                                zzgznVar2 = zzgznVar3;
                                                unsafe2 = unsafe3;
                                                obj3 = obj;
                                                i5 = i31;
                                                i4 = i3;
                                            }
                                        } else {
                                            zzhct zzhctVar6 = (zzhct) zzhcaVar;
                                            iZzg = zzgzo.zzh(bArr, i44, zzgznVar3);
                                            int i89 = zzgznVar3.zza + iZzg;
                                            while (iZzg < i89) {
                                                iZzg = zzgzo.zzk(bArr, iZzg, zzgznVar3);
                                                zzhctVar6.zzg(zzham.zzH(zzgznVar3.zzb));
                                            }
                                            if (iZzg != i89) {
                                                throw zzhcd.zzj();
                                            }
                                        }
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                    default:
                                        i28 = i50;
                                        i44 = i44;
                                        i29 = iZzs;
                                        unsafe3 = unsafe2;
                                        i30 = i49;
                                        i31 = i67;
                                        if (i47 == 3) {
                                            int i90 = (i28 & (-8)) | 4;
                                            zzhdz zzhdzVarZzx = zzhdhVar2.zzx(i29);
                                            iZzg = zzgzo.zzc(zzhdzVarZzx, bArr, i44, i2, i90, zzgznVar);
                                            zzhcaVar.add(zzgznVar3.zzc);
                                            while (iZzg < i31) {
                                                int iZzh13 = zzgzo.zzh(bArr, iZzg, zzgznVar3);
                                                if (i28 == zzgznVar3.zza) {
                                                    iZzg = zzgzo.zzc(zzhdzVarZzx, bArr, iZzh13, i2, i90, zzgznVar);
                                                    zzhcaVar.add(zzgznVar3.zzc);
                                                }
                                            }
                                        } else {
                                            iZzg = i44;
                                        }
                                        if (iZzg != i44) {
                                            i3 = i3;
                                            i41 = i28;
                                            i39 = i30;
                                            i40 = i29;
                                            unsafe5 = unsafe3;
                                            i42 = i11;
                                            i43 = i12;
                                            i38 = -1;
                                            obj3 = obj;
                                            i2 = i31;
                                        } else {
                                            i10 = iZzg;
                                            i41 = i28;
                                            i14 = i30;
                                            i13 = i29;
                                            zzgznVar2 = zzgznVar3;
                                            unsafe2 = unsafe3;
                                            obj3 = obj;
                                            i5 = i31;
                                            i4 = i3;
                                        }
                                        break;
                                }
                            } else {
                                i24 = iZzs;
                                i23 = i49;
                                i22 = i44;
                                if (iZzt != 50) {
                                    i41 = i50;
                                    obj3 = obj;
                                    Unsafe unsafe8 = zzb;
                                    long j3 = iArr[i24 + 2] & 1048575;
                                    switch (iZzt) {
                                        case 51:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 1) {
                                                iZzg = i26 + 8;
                                                unsafe8.putObject(obj3, j, Double.valueOf(Double.longBitsToDouble(zzgzo.zzn(bArr, i26))));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 52:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 5) {
                                                iZzg = i26 + 4;
                                                unsafe8.putObject(obj3, j, Float.valueOf(Float.intBitsToFloat(zzgzo.zzb(bArr, i26))));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                iZzg = zzgzo.zzk(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzgznVar2.zzb));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                iZzg = zzgzo.zzh(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzgznVar2.zza));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 1) {
                                                iZzg = i26 + 8;
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzgzo.zzn(bArr, i26)));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 5) {
                                                iZzg = i26 + 4;
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzgzo.zzb(bArr, i26)));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 58:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                iZzg = zzgzo.zzk(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, Boolean.valueOf(zzgznVar2.zzb != 0));
                                                unsafe8.putInt(obj3, j3, i14);
                                            } else {
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 59:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 2) {
                                                int iZzh14 = zzgzo.zzh(bArr, i26, zzgznVar2);
                                                int i91 = zzgznVar2.zza;
                                                if (i91 == 0) {
                                                    unsafe8.putObject(obj3, j, "");
                                                } else {
                                                    int i92 = iZzh14 + i91;
                                                    if ((i48 & 536870912) != 0 && !zzhff.zzj(bArr, iZzh14, i92)) {
                                                        throw zzhcd.zzd();
                                                    }
                                                    unsafe8.putObject(obj3, j, new String(bArr, iZzh14, i91, zzhcb.zzb));
                                                    iZzh14 = i92;
                                                }
                                                unsafe8.putInt(obj3, j3, i14);
                                                iZzg = iZzh14;
                                            } else {
                                                i25 = i25;
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 60:
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 2) {
                                                Object objZzB = zzB(obj3, i23, i24);
                                                i14 = i23;
                                                iZzg = zzgzo.zzm(objZzB, zzx(i24), bArr, i26, i2, zzgznVar);
                                                zzK(obj3, i14, i24, objZzB);
                                                i25 = i24;
                                                i5 = i2;
                                            } else {
                                                i14 = i23;
                                                i5 = i2;
                                                i25 = i24;
                                                iZzg = i26;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 61:
                                            i27 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 2) {
                                                iZzg = zzgzo.zza(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, zzgznVar2.zzc);
                                                unsafe8.putInt(obj3, j3, i27);
                                                i5 = i2;
                                                i25 = i24;
                                                i14 = i27;
                                                if (iZzg == i26) {
                                                    i41 = i41;
                                                    zzhdhVar2 = this;
                                                    i40 = i25;
                                                    i3 = i3;
                                                    zzgznVar3 = zzgznVar2;
                                                    i2 = i5;
                                                    i39 = i14;
                                                    i42 = i11;
                                                    unsafe5 = unsafe2;
                                                    i43 = i12;
                                                    i38 = -1;
                                                } else {
                                                    i41 = i41;
                                                    i13 = i25;
                                                    i4 = i3;
                                                    i10 = iZzg;
                                                }
                                            }
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 63:
                                            i27 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                iZzg = zzgzo.zzh(bArr, i26, zzgznVar2);
                                                int i93 = zzgznVar2.zza;
                                                zzhbu zzhbuVarZzw2 = zzw(i24);
                                                if (zzhbuVarZzw2 == null || zzhbuVarZzw2.zza(i93)) {
                                                    unsafe8.putObject(obj3, j, Integer.valueOf(i93));
                                                    unsafe8.putInt(obj3, j3, i27);
                                                } else {
                                                    zzd(obj).zzj(i41, Long.valueOf(i93));
                                                }
                                                i5 = i2;
                                                i25 = i24;
                                                i14 = i27;
                                                if (iZzg == i26) {
                                                    i41 = i41;
                                                    zzhdhVar2 = this;
                                                    i40 = i25;
                                                    i3 = i3;
                                                    zzgznVar3 = zzgznVar2;
                                                    i2 = i5;
                                                    i39 = i14;
                                                    i42 = i11;
                                                    unsafe5 = unsafe2;
                                                    i43 = i12;
                                                    i38 = -1;
                                                } else {
                                                    i41 = i41;
                                                    i13 = i25;
                                                    i4 = i3;
                                                    i10 = iZzg;
                                                }
                                            }
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 66:
                                            i27 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                iZzg = zzgzo.zzh(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzham.zzF(zzgznVar2.zza)));
                                                unsafe8.putInt(obj3, j3, i27);
                                                i5 = i2;
                                                i25 = i24;
                                                i14 = i27;
                                                if (iZzg == i26) {
                                                    i41 = i41;
                                                    zzhdhVar2 = this;
                                                    i40 = i25;
                                                    i3 = i3;
                                                    zzgznVar3 = zzgznVar2;
                                                    i2 = i5;
                                                    i39 = i14;
                                                    i42 = i11;
                                                    unsafe5 = unsafe2;
                                                    i43 = i12;
                                                    i38 = -1;
                                                } else {
                                                    i41 = i41;
                                                    i13 = i25;
                                                    i4 = i3;
                                                    i10 = iZzg;
                                                }
                                            }
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 67:
                                            i27 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            if (i47 == 0) {
                                                int iZzk3 = zzgzo.zzk(bArr, i26, zzgznVar2);
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzham.zzH(zzgznVar2.zzb)));
                                                unsafe8.putInt(obj3, j3, i27);
                                                iZzg = iZzk3;
                                                i5 = i2;
                                                i25 = i24;
                                                i14 = i27;
                                                if (iZzg == i26) {
                                                    i41 = i41;
                                                    zzhdhVar2 = this;
                                                    i40 = i25;
                                                    i3 = i3;
                                                    zzgznVar3 = zzgznVar2;
                                                    i2 = i5;
                                                    i39 = i14;
                                                    i42 = i11;
                                                    unsafe5 = unsafe2;
                                                    i43 = i12;
                                                    i38 = -1;
                                                } else {
                                                    i41 = i41;
                                                    i13 = i25;
                                                    i4 = i3;
                                                    i10 = iZzg;
                                                }
                                            }
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i27;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                        case 68:
                                            if (i47 != 3) {
                                                break;
                                            } else {
                                                Object objZzB2 = zzB(obj3, i23, i24);
                                                zzgzn zzgznVar4 = zzgznVar3;
                                                int iZzl2 = zzgzo.zzl(objZzB2, zzx(i24), bArr, i22, i2, (i41 & (-8)) | 4, zzgznVar);
                                                zzK(obj3, i23, i24, objZzB2);
                                                i5 = i2;
                                                i26 = i22;
                                                i25 = i24;
                                                i14 = i23;
                                                iZzg = iZzl2;
                                                zzgznVar2 = zzgznVar4;
                                            }
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                                break;
                                            } else {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                                break;
                                            }
                                        default:
                                            i5 = i2;
                                            i25 = i24;
                                            i14 = i23;
                                            zzgznVar2 = zzgznVar3;
                                            i26 = i22;
                                            iZzg = i26;
                                            if (iZzg == i26) {
                                                i41 = i41;
                                                zzhdhVar2 = this;
                                                i40 = i25;
                                                i3 = i3;
                                                zzgznVar3 = zzgznVar2;
                                                i2 = i5;
                                                i39 = i14;
                                                i42 = i11;
                                                unsafe5 = unsafe2;
                                                i43 = i12;
                                                i38 = -1;
                                            } else {
                                                i41 = i41;
                                                i13 = i25;
                                                i4 = i3;
                                                i10 = iZzg;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i47 == 2) {
                                        Unsafe unsafe9 = zzb;
                                        Object objZzz = zzhdhVar2.zzz(i24);
                                        Object object = unsafe9.getObject(obj, j);
                                        if (zzhcz.zza(object)) {
                                            zzhcy zzhcyVarZzb = zzhcy.zza().zzb();
                                            zzhcz.zzb(zzhcyVarZzb, object);
                                            unsafe9.putObject(obj, j, zzhcyVarZzb);
                                        }
                                        throw null;
                                    }
                                    i41 = i50;
                                    obj3 = obj;
                                    i4 = i3;
                                    i13 = i24;
                                    i5 = i67;
                                    i10 = i22;
                                    i14 = i23;
                                    zzgznVar2 = zzgznVar3;
                                }
                            }
                        } else if (i47 == 2) {
                            zzhca zzhcaVarZzf2 = (zzhca) unsafe6.getObject(obj3, j);
                            if (!zzhcaVarZzf2.zzc()) {
                                int size2 = zzhcaVarZzf2.size();
                                zzhcaVarZzf2 = zzhcaVarZzf2.zzf(size2 == 0 ? 10 : size2 + size2);
                                unsafe6.putObject(obj3, j, zzhcaVarZzf2);
                            }
                            i39 = i49;
                            int iZze2 = zzgzo.zze(zzhdhVar2.zzx(iZzs), i50, bArr, i44, i2, zzhcaVarZzf2, zzgznVar);
                            i3 = i3;
                            zzgznVar3 = zzgznVar3;
                            i2 = i67;
                            unsafe5 = unsafe6;
                            i42 = i11;
                            i43 = i12;
                            i38 = -1;
                            i41 = i50;
                            i40 = iZzs;
                            iZzg = iZze2;
                        } else {
                            i22 = i44;
                            i23 = i49;
                            i41 = i50;
                            unsafe2 = unsafe6;
                            i24 = iZzs;
                            i4 = i3;
                            i13 = i24;
                            i5 = i67;
                            i10 = i22;
                            i14 = i23;
                            zzgznVar2 = zzgznVar3;
                        }
                    }
                } else {
                    i10 = i44;
                    i11 = i42;
                    i12 = i43;
                    i41 = i9;
                    unsafe2 = unsafe5;
                    zzgznVar2 = zzgznVar3;
                    i4 = i3;
                    i5 = i2;
                    i13 = 0;
                    i14 = i46;
                }
                if (i41 != i4 || i4 == 0) {
                    if (!this.zzh || zzgznVar2.zzd == zzhay.zza) {
                        i15 = i41;
                        iZzg = zzgzo.zzg(i15, bArr, i10, i2, zzd(obj), zzgznVar);
                    } else {
                        if (zzgznVar2.zzd.zzc(this.zzg, i14) != null) {
                            throw null;
                        }
                        i15 = i41;
                        iZzg = zzgzo.zzg(i41, bArr, i10, i2, zzd(obj), zzgznVar);
                    }
                    i40 = i13;
                    i39 = i14;
                    zzhdhVar2 = this;
                    i41 = i15;
                    unsafe5 = unsafe2;
                    i42 = i11;
                    i43 = i12;
                    zzgznVar3 = zzgznVar2;
                    i3 = i4;
                    i2 = i5;
                    i38 = -1;
                } else {
                    i8 = 1048575;
                    zzhdhVar = this;
                    i6 = i10;
                    i7 = i41;
                    i42 = i11;
                    unsafe = unsafe2;
                    i43 = i12;
                }
            } else {
                zzhdhVar = zzhdhVar2;
                i4 = i3;
                i5 = i2;
                unsafe = unsafe5;
                i6 = iZzg;
                i7 = i41;
                i8 = 1048575;
            }
        }
        if (i43 != i8) {
            unsafe.putInt(obj3, i43, i42);
        }
        for (int i94 = zzhdhVar.zzk; i94 < zzhdhVar.zzl; i94++) {
            zzy(obj, zzhdhVar.zzj[i94], null, zzhdhVar.zzn, obj);
        }
        if (i4 == 0) {
            if (i6 != i5) {
                throw zzhcd.zzg();
            }
        } else if (i6 > i5 || i7 != i4) {
            throw zzhcd.zzg();
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final Object zze() {
        return ((zzhbo) this.zzg).zzbj();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzhbo) {
                zzhbo zzhboVar = (zzhbo) obj;
                zzhboVar.zzbU();
                zzhboVar.zzbT();
                zzhboVar.zzbW();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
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
                            case 49:
                                this.zzm.zzb(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhcy) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i], i)) {
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            int i2 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzhfa.zzr(obj, j, zzhfa.zzb(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zzhfa.zzs(obj, j, zzhfa.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zzhfa.zzu(obj, j, zzhfa.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zzhfa.zzu(obj, j, zzhfa.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zzhfa.zzu(obj, j, zzhfa.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzhfa.zzp(obj, j, zzhfa.zzz(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zzhfa.zzv(obj, j, zzhfa.zzh(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zzhfa.zzv(obj, j, zzhfa.zzh(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zzhfa.zzu(obj, j, zzhfa.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zzhfa.zzt(obj, j, zzhfa.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zzhfa.zzu(obj, j, zzhfa.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i);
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
                case 49:
                    this.zzm.zzc(obj, obj2, j);
                    break;
                case 50:
                    int i4 = zzheb.zza;
                    zzhfa.zzv(obj, j, zzhcz.zzb(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzR(obj2, i3, i)) {
                        zzhfa.zzv(obj, j, zzhfa.zzh(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i)) {
                        zzhfa.zzv(obj, j, zzhfa.zzh(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i);
                    break;
            }
        }
        zzheb.zzr(this.zzn, obj, obj2);
        if (this.zzh) {
            zzheb.zzq(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x062d  */
    /* JADX WARN: Code duplicated, block: B:171:0x063e A[LOOP:3: B:169:0x063a->B:171:0x063e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0652  */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzh(Object obj, zzhdr zzhdrVar, zzhay zzhayVar) throws Throwable {
        zzheq zzheqVar;
        int i;
        zzheq zzheqVar2;
        Object obj2;
        Object obj3;
        zzhaz zzhazVar;
        zzhay zzhayVar2;
        Object obj4 = obj;
        zzhay zzhayVar3 = zzhayVar;
        zzhayVar.getClass();
        zzD(obj);
        zzheq zzheqVar3 = this.zzn;
        zzhaz zzhazVar2 = this.zzo;
        zzhbd zzhbdVarZzc = null;
        Object objZzc = null;
        while (true) {
            try {
                int iZzc = zzhdrVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    obj3 = objZzc;
                    zzheqVar = zzheqVar3;
                    obj4 = obj4;
                    try {
                        int iZzu = zzu(iZzq);
                        try {
                            switch (zzt(iZzu)) {
                                case 0:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzr(obj4, iZzu & 1048575, zzhdrVar.zza());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 1:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzs(obj4, iZzu & 1048575, zzhdrVar.zzb());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 2:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzu(obj4, iZzu & 1048575, zzhdrVar.zzl());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 3:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzu(obj4, iZzu & 1048575, zzhdrVar.zzo());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 4:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzt(obj4, iZzu & 1048575, zzhdrVar.zzg());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 5:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzu(obj4, iZzu & 1048575, zzhdrVar.zzk());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 6:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzt(obj4, iZzu & 1048575, zzhdrVar.zzf());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 7:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzp(obj4, iZzu & 1048575, zzhdrVar.zzP());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 8:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzG(obj4, iZzu, zzhdrVar);
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 9:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhde zzhdeVar = (zzhde) zzA(obj4, iZzq);
                                    zzhdrVar.zzw(zzhdeVar, zzx(iZzq), zzhayVar2);
                                    zzJ(obj4, iZzq, zzhdeVar);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 10:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzv(obj4, iZzu & 1048575, zzhdrVar.zzp());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 11:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzt(obj4, iZzu & 1048575, zzhdrVar.zzj());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 12:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    int iZze = zzhdrVar.zze();
                                    zzhbu zzhbuVarZzw = zzw(iZzq);
                                    if (zzhbuVarZzw == null || zzhbuVarZzw.zza(iZze)) {
                                        zzhfa.zzt(obj4, iZzu & 1048575, iZze);
                                        zzH(obj4, iZzq);
                                    } else {
                                        objZzc = zzheb.zzp(obj4, iZzc, iZze, objZzc, zzheqVar);
                                    }
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 13:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzt(obj4, iZzu & 1048575, zzhdrVar.zzh());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 14:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzu(obj4, iZzu & 1048575, zzhdrVar.zzm());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 15:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzt(obj4, iZzu & 1048575, zzhdrVar.zzi());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 16:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhfa.zzu(obj4, iZzu & 1048575, zzhdrVar.zzn());
                                    zzH(obj4, iZzq);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 17:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhde zzhdeVar2 = (zzhde) zzA(obj4, iZzq);
                                    zzhdrVar.zzv(zzhdeVar2, zzx(iZzq), zzhayVar2);
                                    zzJ(obj4, iZzq, zzhdeVar2);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 18:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzz(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 19:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzD(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 20:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzG(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 21:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzO(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 22:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzF(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 23:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzC(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 24:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzB(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 25:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzx(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 26:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    if (zzM(iZzu)) {
                                        ((zzhan) zzhdrVar).zzM(this.zzm.zza(obj4, iZzu & 1048575), true);
                                    } else {
                                        ((zzhan) zzhdrVar).zzM(this.zzm.zza(obj4, iZzu & 1048575), false);
                                    }
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 27:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzH(this.zzm.zza(obj4, iZzu & 1048575), zzx(iZzq), zzhayVar2);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 28:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzy(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 29:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzN(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 30:
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    List listZza = this.zzm.zza(obj4, iZzu & 1048575);
                                    zzhdrVar.zzA(listZza);
                                    objZzc = zzheb.zzo(obj, iZzc, listZza, zzw(iZzq), obj3, zzheqVar);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 31:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzI(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 32:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzJ(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 33:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzK(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 34:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzL(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 35:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzz(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 36:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzD(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 37:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzG(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 38:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzO(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 39:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzF(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 40:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzC(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 41:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzB(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 42:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzx(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 43:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhdrVar.zzN(this.zzm.zza(obj4, iZzu & 1048575));
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 44:
                                    List listZza2 = this.zzm.zza(obj4, iZzu & 1048575);
                                    zzhdrVar.zzA(listZza2);
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    objZzc = zzheb.zzo(obj, iZzc, listZza2, zzw(iZzq), obj3, zzheqVar);
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 45:
                                    zzhdrVar.zzI(this.zzm.zza(obj4, iZzu & 1048575));
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 46:
                                    zzhdrVar.zzJ(this.zzm.zza(obj4, iZzu & 1048575));
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 47:
                                    zzhdrVar.zzK(this.zzm.zza(obj4, iZzu & 1048575));
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 48:
                                    zzhdrVar.zzL(this.zzm.zza(obj4, iZzu & 1048575));
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 49:
                                    zzhdrVar.zzE(this.zzm.zza(obj4, iZzu & 1048575), zzx(iZzq), zzhayVar3);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 50:
                                    Object objZzz = zzz(iZzq);
                                    long jZzu = zzu(iZzq) & 1048575;
                                    Object objZzh = zzhfa.zzh(obj4, jZzu);
                                    if (objZzh == null) {
                                        objZzh = zzhcy.zza().zzb();
                                        zzhfa.zzv(obj4, jZzu, objZzh);
                                    } else if (zzhcz.zza(objZzh)) {
                                        Object objZzb = zzhcy.zza().zzb();
                                        zzhcz.zzb(objZzb, objZzh);
                                        zzhfa.zzv(obj4, jZzu, objZzb);
                                        objZzh = objZzb;
                                    }
                                    throw null;
                                case 51:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Double.valueOf(zzhdrVar.zza()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 52:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Float.valueOf(zzhdrVar.zzb()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 53:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhdrVar.zzl()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 54:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhdrVar.zzo()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 55:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhdrVar.zzg()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 56:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhdrVar.zzk()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 57:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhdrVar.zzf()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 58:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Boolean.valueOf(zzhdrVar.zzP()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 59:
                                    zzG(obj4, iZzu, zzhdrVar);
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 60:
                                    zzhde zzhdeVar3 = (zzhde) zzB(obj4, iZzc, iZzq);
                                    zzhdrVar.zzw(zzhdeVar3, zzx(iZzq), zzhayVar3);
                                    zzK(obj4, iZzc, iZzq, zzhdeVar3);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 61:
                                    zzhfa.zzv(obj4, iZzu & 1048575, zzhdrVar.zzp());
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 62:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhdrVar.zzj()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 63:
                                    int iZze2 = zzhdrVar.zze();
                                    zzhbu zzhbuVarZzw2 = zzw(iZzq);
                                    if (zzhbuVarZzw2 == null || zzhbuVarZzw2.zza(iZze2)) {
                                        zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(iZze2));
                                        zzI(obj4, iZzc, iZzq);
                                        objZzc = obj3;
                                        zzhazVar = zzhazVar2;
                                        zzhayVar2 = zzhayVar3;
                                        zzhazVar2 = zzhazVar;
                                        zzhayVar3 = zzhayVar2;
                                    } else {
                                        objZzc = zzheb.zzp(obj4, iZzc, iZze2, obj3, zzheqVar);
                                    }
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 64:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhdrVar.zzh()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 65:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhdrVar.zzm()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 66:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhdrVar.zzi()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 67:
                                    zzhfa.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhdrVar.zzn()));
                                    zzI(obj4, iZzc, iZzq);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                case 68:
                                    zzhde zzhdeVar4 = (zzhde) zzB(obj4, iZzc, iZzq);
                                    zzhdrVar.zzv(zzhdeVar4, zzx(iZzq), zzhayVar3);
                                    zzK(obj4, iZzc, iZzq, zzhdeVar4);
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                                default:
                                    objZzc = obj3;
                                    zzhazVar = zzhazVar2;
                                    zzhayVar2 = zzhayVar3;
                                    if (objZzc == null) {
                                        try {
                                            try {
                                                objZzc = zzheqVar.zzc(obj4);
                                            } catch (zzhcc unused) {
                                                zzheqVar.zzs(zzhdrVar);
                                                if (objZzc == null) {
                                                    objZzc = zzheqVar.zzc(obj4);
                                                }
                                                if (!zzheqVar.zzr(objZzc, zzhdrVar)) {
                                                    for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                                        zzy(obj, this.zzj[i2], objZzc, zzheqVar, obj);
                                                    }
                                                    if (objZzc != null) {
                                                        zzheqVar.zzn(obj4, objZzc);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    }
                                    if (!zzheqVar.zzr(objZzc, zzhdrVar)) {
                                        for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                            zzy(obj, this.zzj[i3], objZzc, zzheqVar, obj);
                                        }
                                    }
                                    zzhazVar2 = zzhazVar;
                                    zzhayVar3 = zzhayVar2;
                                    zzheqVar3 = zzheqVar;
                                    break;
                            }
                        } catch (zzhcc unused2) {
                            objZzc = obj3;
                            zzhazVar = zzhazVar2;
                            zzhayVar2 = zzhayVar3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objZzc = obj3;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                        zzy(obj, this.zzj[i4], objZzc, zzheqVar3, obj);
                    }
                    zzheqVar = zzheqVar3;
                    obj4 = obj4;
                } else {
                    Object objZzd = !this.zzh ? null : zzhazVar2.zzd(zzhayVar3, this.zzg, iZzc);
                    if (objZzd != null) {
                        if (zzhbdVarZzc == null) {
                            zzhbdVarZzc = zzhazVar2.zzc(obj4);
                        }
                        zzhbd zzhbdVar = zzhbdVarZzc;
                        obj3 = objZzc;
                        zzheqVar2 = zzheqVar3;
                        obj2 = obj4;
                        try {
                            objZzc = zzhazVar2.zze(obj, zzhdrVar, objZzd, zzhayVar, zzhbdVar, obj3, zzheqVar2);
                            zzhbdVarZzc = zzhbdVar;
                        } catch (Throwable th3) {
                            th = th3;
                            obj4 = obj2;
                            zzheqVar = zzheqVar2;
                            objZzc = obj3;
                            for (i = this.zzk; i < this.zzl; i++) {
                                zzy(obj, this.zzj[i], objZzc, zzheqVar, obj);
                            }
                            if (objZzc != null) {
                                zzheqVar.zzn(obj4, objZzc);
                            }
                            throw th;
                        }
                    } else {
                        Object obj5 = objZzc;
                        zzheqVar2 = zzheqVar3;
                        obj2 = obj4;
                        zzheqVar2.zzs(zzhdrVar);
                        objZzc = obj5 == null ? zzheqVar2.zzc(obj2) : obj5;
                        try {
                            if (!zzheqVar2.zzr(objZzc, zzhdrVar)) {
                                int i5 = this.zzk;
                                while (i5 < this.zzl) {
                                    zzheq zzheqVar4 = zzheqVar2;
                                    zzy(obj, this.zzj[i5], objZzc, zzheqVar4, obj);
                                    i5++;
                                    obj2 = obj2;
                                    zzheqVar2 = zzheqVar4;
                                }
                                obj4 = obj2;
                                zzheqVar = zzheqVar2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            obj4 = obj2;
                            zzheqVar = zzheqVar2;
                        }
                    }
                    obj4 = obj2;
                    zzheqVar3 = zzheqVar2;
                }
            } catch (Throwable th5) {
                th = th5;
                zzheqVar = zzheqVar3;
                obj4 = obj4;
            }
            while (i < this.zzl) {
                zzy(obj, this.zzj[i], objZzc, zzheqVar, obj);
            }
            if (objZzc != null) {
                zzheqVar.zzn(obj4, objZzc);
            }
            throw th;
        }
        if (objZzc != null) {
            zzheqVar.zzn(obj4, objZzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzgzn zzgznVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzgznVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzj(Object obj, zzhfi zzhfiVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        if (this.zzh) {
            zzhbd zzhbdVarZzb = this.zzo.zzb(obj);
            if (zzhbdVarZzb.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzg = zzhbdVarZzb.zzg();
                entry = (Map.Entry) itZzg.next();
                it = itZzg;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < iArr.length) {
            int iZzu = zzu(i5);
            int[] iArr2 = this.zzc;
            int iZzt = zzt(iZzu);
            int i6 = iArr2[i5];
            if (iZzt <= 17) {
                int i7 = iArr2[i5 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i3) {
                    i4 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                } else {
                    entry = entry;
                }
                i2 = 1 << (i7 >>> 20);
                i = i4;
                entry2 = entry;
            } else {
                i = i4;
                entry2 = entry;
                i2 = 0;
            }
            int i9 = i3;
            while (entry2 != null && this.zzo.zza(entry2) <= i6) {
                this.zzo.zzi(zzhfiVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzf(i6, zzhfa.zzb(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzo(i6, zzhfa.zzc(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzt(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzK(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzr(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzm(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzk(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzb(i6, zzhfa.zzz(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzT(i6, unsafe.getObject(obj, j), zzhfiVar);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzv(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzd(i6, (zzhac) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzI(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzi(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzx(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzz(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzB(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzD(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzhfiVar.zzq(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 18:
                    zzheb.zzv(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 19:
                    zzheb.zzz(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 20:
                    zzheb.zzC(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 21:
                    zzheb.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 22:
                    zzheb.zzB(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 23:
                    zzheb.zzy(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 24:
                    zzheb.zzx(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 25:
                    zzheb.zzt(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 26:
                    zzheb.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 27:
                    zzheb.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, zzx(i5));
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 28:
                    zzheb.zzu(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 29:
                    zzheb.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 30:
                    zzheb.zzw(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 31:
                    zzheb.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 32:
                    zzheb.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 33:
                    zzheb.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 34:
                    zzheb.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, false);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 35:
                    zzheb.zzv(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 36:
                    zzheb.zzz(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 37:
                    zzheb.zzC(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 38:
                    zzheb.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 39:
                    zzheb.zzB(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 40:
                    zzheb.zzy(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 41:
                    zzheb.zzx(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 42:
                    zzheb.zzt(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 43:
                    zzheb.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 44:
                    zzheb.zzw(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 45:
                    zzheb.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 46:
                    zzheb.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 47:
                    zzheb.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 48:
                    zzheb.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 49:
                    zzheb.zzA(this.zzc[i5], (List) unsafe.getObject(obj, j), zzhfiVar, zzx(i5));
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 51:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzf(i6, zzn(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 52:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzo(i6, zzo(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 53:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzt(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 54:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzK(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 55:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzr(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 56:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzm(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 57:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzk(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 58:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzb(i6, zzS(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 59:
                    if (zzR(obj, i6, i5)) {
                        zzT(i6, unsafe.getObject(obj, j), zzhfiVar);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 60:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzv(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 61:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzd(i6, (zzhac) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 62:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzI(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 63:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzi(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 64:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzx(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 65:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzz(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 66:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzB(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 67:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzD(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 68:
                    if (zzR(obj, i6, i5)) {
                        zzhfiVar.zzq(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                default:
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzo.zzi(zzhfiVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zzheq zzheqVar = this.zzn;
        zzheqVar.zzq(zzheqVar.zzd(obj), zzhfiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzL;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzhfa.zzb(obj, j)) != Double.doubleToLongBits(zzhfa.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzhfa.zzc(obj, j)) != Float.floatToIntBits(zzhfa.zzc(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzhfa.zzf(obj, j) != zzhfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzhfa.zzf(obj, j) != zzhfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzhfa.zzf(obj, j) != zzhfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzhfa.zzz(obj, j) != zzhfa.zzz(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzhfa.zzf(obj, j) != zzhfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzhfa.zzd(obj, j) != zzhfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzhfa.zzf(obj, j) != zzhfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j))) {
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
                case 49:
                    zZzL = zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j));
                    break;
                case 50:
                    zZzL = zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzr = zzr(i) & 1048575;
                    if (zzhfa.zzd(obj, jZzr) != zzhfa.zzd(obj2, jZzr) || !zzheb.zzL(zzhfa.zzh(obj, j), zzhfa.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzL) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzhdz zzhdzVarZzx;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i6];
            int i8 = iArr2[i7];
            int iZzu = zzu(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzu) != 0 && !zzO(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i7, i, i2, i11) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzhfa.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhdzVarZzx = zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzhdzVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i8, i7) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzhfa.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzhdzVarZzx = zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzhdzVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzhcy) zzhfa.zzh(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return !this.zzh || this.zzo.zzb(obj).zzl();
    }
}
